# Sonora (Mp3Player)

<p align="center">
  <strong>Sleek, 100% offline Android MP3 player with smart song ranking, playlists, Room persistence, and Material 3 AMOLED design.</strong>
</p>

<p align="center">
  <a href="https://github.com/aajli-Abdallah/Mp3Player/releases/tag/v1.2.4"><img src="https://img.shields.io/badge/Release-v1.2.4-indigo.svg" alt="Version 1.2.4" /></a>
  <img src="https://img.shields.io/badge/Platform-Android%208.0%2B%20(API%2026%E2%80%9335)-blue.svg" alt="Android 8.0+" />
  <img src="https://img.shields.io/badge/UI-Jetpack%20Compose%20%7C%20Material%203-blueviolet.svg" alt="Jetpack Compose & Material 3" />
  <img src="https://img.shields.io/badge/Internet-0%20Permissions%20(100%25%20Private)-success.svg" alt="No Internet Required" />
  <img src="https://img.shields.io/badge/License-Copyright%20%C2%A9%202026-amber.svg" alt="Copyright AAJLI Abdallah" />
</p>

---

**Sonora (Mp3Player)** is a lightweight, 100% offline music player for Android built with **Jetpack Compose**, **AndroidX Media3 (ExoPlayer)**, and **Room Database**. It combines clean background playback with an autonomous song-ranking engine, smart deduplication, editable playlists, and portable JSON backups—with zero ads, zero accounts, and zero internet permissions.

---

## 📖 Table of Contents
- [Highlights & Principles](#-highlights--principles)
- [Key Features](#-key-features)
  - [Media3 ExoPlayer Playback Engine](#-media3-exoplayer-playback-engine)
  - [Smart Song Ranking System](#-smart-song-ranking-system)
  - [Playlists & Favorites](#-playlists--favorites)
  - [Song Action Menu & Inspector](#-song-action-menu--inspector)
  - [Deduplication & Portable Backup](#-deduplication--portable-backup)
- [Design & User Experience](#-design--user-experience)
- [Privacy & Offline First](#-privacy--offline-first)
- [Technical Architecture](#-technical-architecture)
- [Documentation & Blueprint](#-documentation--blueprint)
- [Changelog & Releases](#-changelog--releases)
- [Roadmap](#-roadmap)
- [Author](#-author)

---

## 💡 Highlights & Principles

- **100% Offline & Private:** Zero internet permissions requested. All playback, ranking scores, favorites, and playlists remain strictly on your device.
- **UI Isolated from ExoPlayer:** UI layers interact exclusively through the `PlayerController` domain contract (`domain/Contracts.kt`).
- **Modular Feature Folders:** Each capability lives in its own `feature/` module (`home`, `library`, `miniplayer`, `nowplaying`, `playlists`, `ranking`, `settings`, `songmenu`).
- **Autonomous Listen Tracking:** `ListenTracker` evaluates valid listens, repeats, and completion bonuses without polling overhead or battery drain.

---

## 🎯 Key Features

### 🎧 Media3 ExoPlayer Playback Engine
- **Background Playback:** Powered by AndroidX `MediaSessionService` with lockscreen and system notification controls.
- **Playback Controls:** Seamless repeat, shuffle, seeking, and real-time duration synchronization.
- **One-Tap Shuffle Play:** Instant full-library shuffle or shuffle directly within active search results.

### 📊 Smart Song Ranking System
- **Scoring Rules:** `+1` point for a valid listen (30s or half of a short track), `+2` points for repeated tracks, and `+2` completion bonus for full plays (&ge;90%).
- **Ranking Tab:** Leaderboard with smart playlists for **Top 10, Top 25, Top 50, Top 100**, **All Ranked**, or custom slider ranges.
- **Save as Playlist:** Freeze any Top N ranking snapshot into an editable user playlist with one tap.

### 📂 Playlists & Favorites
- **Room Database (`sonora.db`):** Fast local persistence powered by Room and KSP.
- **Favorites:** Heart tracks from the song list, Now Playing screen, or playlist views.
- **Playlist Management:** Create, rename, delete, reorder tracks (up/down), and launch playback or shuffle.

### ⚙️ Song Action Menu & Inspector
- **Universal Contextual Menu:** Play Next, Add to Queue, Add to Playlist, Favorite, Hide Song, and Song Info across all screens.
- **Song Info Inspector:** Displays file path, file size, bitrate, sample rate, and date added.

### 🧹 Deduplication & Portable Backup
- **Smart Deduplication:** Eliminates duplicate audio tracks by Title or Title + Artist (configurable in Settings).
- **Hidden Songs:** Hide unwanted audio tracks and unhide anytime from Settings.
- **JSON Backup & Restore:** Export ratings, listening history, favorites, and playlists to a JSON file and restore on any device.

---

## 🎨 Design & User Experience

- **Material 3 Theme Modes:** System default, Light, Dark, and true **AMOLED Black** with violet-to-pink gradient styling.
- **Custom Branding:** Adaptive launcher icon and themed monochrome icon featuring author initials **"AA"** drawn as sound-wave peaks across vinyl grooves.
- **Floating Mini-Player:** Persistent mini-player bar with live progress indicator and rounded album art thumbnails.

---

## 🔒 Privacy & Offline First

Sonora operates **100% offline** with zero internet permissions, zero telemetry, and zero third-party analytics. Audio scanning uses Android `MediaStore`, and user data stays in local Room storage.

---

## 🏗️ Technical Architecture

- **Language:** Kotlin 2.0.21 (JVM 17)
- **UI Toolkit:** Jetpack Compose (BOM `2024.12.01`) with Material 3
- **Media Engine:** AndroidX Media3 `1.5.1` (`media3-exoplayer`, `media3-session`)
- **Local Persistence:** Room `2.6.1` with KSP (`sonora.db`) + `SharedPreferences`
- **Testing:** JUnit 4 unit tests (`app/src/test/`, including `ListenTracker` tests)
- **SDK Target:** Minimum SDK 26 (Android 8.0) &middot; Target SDK 35 (Android 15)
- **Application ID:** `com.yourname.mp3player`

---

## 📚 Documentation & Blueprint

Project milestones and engineering rules are tracked in [`PROGRESS.md`](PROGRESS.md) and [`COPYRIGHT.md`](COPYRIGHT.md).

---

## 📦 Changelog & Releases

All version releases are available under GitHub [Releases](https://github.com/aajli-Abdallah/Mp3Player/releases):
- [Sonora v1.2.4](https://github.com/aajli-Abdallah/Mp3Player/releases/tag/v1.2.4) &ndash; Extracted `ListenTracker` domain use case, unit tests (`junit:4.13.2`), and `Media3PlayerController` refinements.
- [Sonora v1.2.3](https://github.com/aajli-Abdallah/Mp3Player/releases/tag/v1.2.3) &ndash; Room DB playlists, favorites, universal song menu, JSON backup/restore, AMOLED theme, and sound-wave branding.

---

## 🗺️ Roadmap

- [x] **v1.0.x:** MediaStore scanning, Media3 background playback, Now Playing UI, search, Sonora branding.
- [x] **v1.1.0 – v1.2.3:** Smart song ranking, Room DB playlists & favorites, universal song menu, deduplication, JSON backup/restore, AMOLED theme.
- [x] **v1.2.4:** `ListenTracker` extraction and JUnit unit test coverage.
- [ ] **Future:** Equalizer presets, folder browsing, and widget support.

---

## 👤 Author

**AAJLI Abdallah**  
- 📧 Email: [ingenieur.aajli@gmail.com](mailto:ingenieur.aajli@gmail.com)  
- 🐙 GitHub: [@aajli-Abdallah](https://github.com/aajli-Abdallah)  
- 🌐 Website: [aajli.com](https://aajli.com)  

© 2026 AAJLI Abdallah. All rights reserved.
