# Instagram DM Tracker — Project Specification

This file is the permanent reference for this project. Any future work here
must stay within these constraints unless the user explicitly changes them.

## Purpose

A personal Android app that reduces time spent on Instagram. It captures
direct-message notifications posted by `com.instagram.android`, shows them
in a single list, and lets the user tap one to jump straight into the
conversation using the `PendingIntent` already attached to that
notification.

**No feed. No stories. No browsing.** This is not an Instagram client — it
never talks to Instagram at all. It only observes notifications the
Instagram app has already posted to the system, and reuses the intent
Instagram itself attached to them.

## Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose + Material 3
- **Database:** Room (local persistence only)
- **Concurrency:** Kotlin Coroutines
- **minSdk:** 26
- **targetSdk:** 35

### Allowed dependencies

Only Compose, Room, and Kotlin Coroutines, plus the minimal AndroidX
plumbing required to host them (`androidx.core:core-ktx`,
`androidx.activity:activity-compose`, `androidx.lifecycle:lifecycle-runtime-ktx`)
and the Room/KSP annotation-processor toolchain. Nothing else.

**Explicitly excluded:** Retrofit, OkHttp, any HTTP/networking library, any
analytics/crash-reporting SDK, any third-party UI or DI library (no
Hilt/Koin, no Navigation-Compose — two plain Activities are used instead so
no extra library is needed for screen-to-screen navigation). If a future
change seems to need a new dependency, stop and ask before adding it.

## What the app does

1. A `NotificationListenerService` observes notifications system-wide and
   filters for `sbn.packageName == "com.instagram.android"`.
2. Matching notifications (Instagram DMs) are persisted locally via Room —
   sender/title, message preview, timestamp, and a reference to the
   notification's original `PendingIntent` (via `sbn.notification.contentIntent`,
   through `PendingIntent` extras or a lookup keyed off the notification key,
   since a `PendingIntent` itself cannot be stored in a database row).
3. The main screen shows all captured DM notifications as a single list,
   newest first.
4. Tapping a row fires the original `PendingIntent`, which hands off
   directly to Instagram's own conversation screen. The app never renders
   any Instagram content itself.
5. The settings screen exposes local, on-device controls only (e.g. jump to
   the system "Notification access" settings page, clear locally stored
   history). It does not add features beyond that.

## Hard constraints

- **No calls to any Instagram API**, public or private. This app is a
  notification observer, nothing else.
- **No login, no password storage, no credential handling of any kind.**
  The app never authenticates as the user with Instagram.
- **All data stays local on the device.** No network calls, no sync, no
  backend. `android:allowBackup="false"` — no cloud/auto backup either.
  There is no `INTERNET` permission in the manifest, and there must never
  be one.
- **Exactly two screens:** one main screen (the DM list) and one settings
  screen. Nothing more — no onboarding carousel, no extra tabs, no feed
  view, no in-app browser.

## Permissions

- **Notification access** (`NotificationListenerService`) is not a manifest
  `<uses-permission>` — it's a special access the user grants from system
  Settings via `Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS`. The
  service is declared in the manifest with
  `android:permission="android.permission.BIND_NOTIFICATION_LISTENER_SERVICE"`
  so only the OS can bind to it.
- No other permissions are required. In particular, no `INTERNET`, no
  `QUERY_ALL_PACKAGES` (the service only ever inspects the package name on
  incoming `StatusBarNotification` objects — it doesn't need to query
  installed packages).

## Package layout

Base package: `com.dmwatch.instagramnotifications`

```
MainActivity.kt            — main screen host (DM list)
SettingsActivity.kt        — settings screen host
service/
  InstagramDmListenerService.kt   — NotificationListenerService, filters for Instagram DMs
data/                       — Room database, DAOs, entities (local persistence only)
ui/
  screens/                  — Composable screens (main list, settings)
  theme/                    — Compose Material 3 theme (Color/Type/Theme)
```

## Current state

Only the empty project skeleton exists: Gradle setup, manifest with the
service declaration and its binding permission, Compose/Material3 theme
boilerplate, and placeholder Activities/service with no behavior yet
(`// TODO` markers mark where capture, persistence, and list/tap logic will
go). No notification-capture logic, no Room schema, and no UI beyond empty
Compose surfaces have been written yet — that comes in a later pass.
