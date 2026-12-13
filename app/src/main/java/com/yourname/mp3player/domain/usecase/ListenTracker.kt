package com.yourname.mp3player.domain.usecase

/**
 * Measures how much of a song was REALLY listened to, in media time.
 *
 * It looks at how far the playback position moved between two checks, not at how many
 * timer ticks happened. So it is correct when:
 *  - the app is throttled in the background / screen off (ticks are rare),
 *  - the audio runs faster or slower than 1x,
 *  - the user pauses (position does not move => nothing counted).
 * Seeks are NOT counted: the position jumps faster than the clock allows (or the player
 * reports a discontinuity).
 */
class ListenTracker {

    var playedMs: Long = 0L
        private set

    private var lastPos = -1L
    private var lastWall = 0L

    fun reset() {
        playedMs = 0L
        lastPos = -1L
        lastWall = 0L
    }

    /** Call regularly while playing. [positionMs] = player position, [wallMs] = monotonic clock. */
    fun onTick(positionMs: Long, wallMs: Long) {
        if (lastPos >= 0) {
            val posDelta = positionMs - lastPos
            val wallDelta = wallMs - lastWall
            val limit = (wallDelta * MAX_SPEED).toLong() + SLACK_MS
            if (posDelta in 1L..limit) playedMs += posDelta
        }
        lastPos = positionMs
        lastWall = wallMs
    }

    /** The user (or another controller) sought: the next jump must not be counted. */
    fun onDiscontinuity() {
        lastPos = -1L
    }

    /** At a natural end, the part after the last tick was played too. Safe to call twice. */
    fun creditTail(durationMs: Long) {
        if (lastPos < 0 || durationMs <= 0) return
        val tail = durationMs - lastPos
        if (tail in 1L..MAX_TAIL_MS) playedMs += tail
        lastPos = -1L
    }

    private companion object {
        const val MAX_SPEED = 2.5      // tolerate playback up to ~2x (plus jitter)
        const val SLACK_MS = 1_000L
        const val MAX_TAIL_MS = 15_000L
    }
}
