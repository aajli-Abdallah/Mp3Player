package com.yourname.mp3player.domain.usecase

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ListenTrackerTest {

    private val song = 180_000L

    /** Plays a whole song: the position moves [speed] ms per wall ms, checked every [tickMs]. */
    private fun playThrough(t: ListenTracker, speed: Double = 1.0, tickMs: Long = 500): Long {
        var pos = 0.0
        var wall = 0L
        while (true) {
            wall += tickMs
            pos += tickMs * speed
            if (pos >= song) break
            t.onTick(pos.toLong(), wall)
        }
        t.creditTail(song)
        return t.playedMs
    }

    @Test fun normalPlaybackCompletes() =
        assertTrue(RankingRules.isCompleted(playThrough(ListenTracker()), song))

    @Test fun doubleSpeedStillCompletes() =
        assertTrue(RankingRules.isCompleted(playThrough(ListenTracker(), speed = 2.0), song))

    @Test fun rareTicksInBackgroundStillComplete() =
        assertTrue(RankingRules.isCompleted(playThrough(ListenTracker(), tickMs = 5_000), song))

    @Test fun listenPointStillWorksWithRareTicks() {
        val t = ListenTracker()
        var wall = 0L
        var pos = 0L
        repeat(8) { wall += 5_000; pos += 5_000; t.onTick(pos, wall) } // 40 s of music, ticks every 5 s
        assertTrue(RankingRules.isListen(t.playedMs, song))
    }

    @Test fun seekingForwardIsNotCounted() {
        val t = ListenTracker()
        t.onTick(0, 0); t.onTick(10_000, 10_000)          // 10 s really played
        t.onDiscontinuity()                               // user seeks to 170 s
        t.onTick(170_000, 10_500); t.onTick(171_000, 11_500)
        t.creditTail(song)
        assertTrue(t.playedMs < 40_000)
        assertFalse(RankingRules.isCompleted(t.playedMs, song))
    }

    @Test fun jumpWithoutNotificationIsStillRejected() {
        val t = ListenTracker()
        t.onTick(0, 0); t.onTick(500, 500)
        t.onTick(120_000, 1_000)                          // impossible jump
        assertEquals(500L, t.playedMs)
    }

    @Test fun pauseCountsNothing() {
        val t = ListenTracker()
        t.onTick(0, 0); t.onTick(1_000, 1_000)
        t.onTick(1_500, 21_000)                           // paused ~20 s, 0.5 s played after resume
        assertEquals(1_500L, t.playedMs)
    }

    @Test fun tailIsCreditedOnlyOnce() {
        val t = ListenTracker()
        t.onTick(0, 0); t.onTick(176_000, 176_000)
        t.creditTail(song); val once = t.playedMs
        t.creditTail(song)
        assertEquals(once, t.playedMs)
    }
}
