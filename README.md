# Android SyncRequest API-Path Diagnostic

A minimal Android application that checks how the public `SyncRequest.Builder` and `ContentResolver.requestSync()` APIs behave when given a periodic request with a null account/provider and when the app declares no permissions.

**Important:** This is an API-path diagnostic, not a confirmed reproduction of a platform vulnerability. A normal return from `requestSync()` does not prove that a sync was scheduled, that a permission check was bypassed, or that `system_server` was affected. The app cannot reliably observe or establish a system-server crash.

## What it checks

On launch, `MainActivity`:

1. Records the Android release and API level.
2. Builds a periodic `SyncRequest` using null account/provider values.
3. Calls `ContentResolver.requestSync()`.
4. Displays whether construction or submission returned normally or raised a runtime/security exception.
5. Explicitly labels a normal return as **not a confirmed vulnerability reproduction**.

The app does not attempt to force a system-process failure.

## Manifest

The app manifest intentionally declares no permissions. This is useful context for interpreting the API-path result, but it does not independently demonstrate a permission bypass.

## Interpreting the result

- **requestSync returned normally:** only establishes that the call returned to this app without a synchronous exception. It does not establish that the system accepted or executed the requested sync.
- **SecurityException:** indicates that this call path encountered a permission/security rejection.
- **Other exception:** record the full exception and device/API details for further source-level analysis.

A platform vulnerability assessment requires checking the exact Android framework source revision and validating the relevant permission-check and sync-handler code. Do not infer a system-server crash from this app's UI output alone.

## Build APK with GitHub Actions

Every push to `main`, pull request targeting `main`, or manual workflow dispatch runs the Android build.

1. Open the repository's **Actions** tab.
2. Select **Android APK**.
3. Open the completed workflow run.
4. Download the `Android-SyncRequest-Repro-debug` artifact.
5. Extract it to obtain `app-debug.apk`.

## Test environment notes

When sharing results, record the device model, Android release/API level, and exact on-screen output. Behavior can vary by Android release and system configuration.

## Project

- Language: Java
- Minimum SDK: 23
- Compile SDK: 35
- Target SDK: 28
