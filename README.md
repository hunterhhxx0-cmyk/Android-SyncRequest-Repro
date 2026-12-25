# Android SyncRequest Reproduction

A minimal Android application that exercises the public `SyncRequest.Builder` API with a null account and no permissions declared in the manifest.

## Reproduction

When the app launches, `MainActivity` executes:

```java
SyncRequest request = new SyncRequest.Builder()
        .syncPeriodic(3600L, 300L)
        .setSyncAdapter(null, null)
        .setExtras(new Bundle())
        .build();

ContentResolver.requestSync(request);
```

The app records whether request construction and `ContentResolver.requestSync()` return normally or throw an exception. Exceptions are displayed in the app instead of terminating the process.

## Manifest

The app manifest intentionally declares **no permissions**. This is a minimal reproduction, not a production sync adapter implementation.

## Build APK with GitHub Actions

Every push to `main`, pull request targeting `main`, or manual workflow dispatch runs the Android build.

1. Open the repository's **Actions** tab.
2. Select **Android APK**.
3. Open the completed workflow run.
4. Download the `Android-SyncRequest-Repro-debug` artifact.
5. Extract it to obtain `app-debug.apk`.

## Test environment notes

Record the device model, Android version/API level, and the exact on-screen output when reporting results. Behavior can vary by Android release and system configuration.

## Project

- Language: Java
- Minimum SDK: 23
- Compile SDK: 35
- Target SDK: 28
