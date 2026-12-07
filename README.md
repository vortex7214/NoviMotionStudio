# NoviMotion Studio v0.3.0

An original Android video-editor prototype with a dark, minimal interface and violet accent.

## Build from a phone
1. Upload this project to a GitHub repository.
2. Open the **Actions** tab and run **Android APK Build**.
3. Download `NoviMotion-debug-apk` from the workflow run's Artifacts section.

The workflow uses Gradle 8.9 and builds `app:assembleDebug`.

## Build locally
Requires JDK 17 and Android SDK 35. Run `gradle assembleDebug` from this folder.

## Current prototype scope
- Home screen, project entry points, media picker
- Editor workspace with preview placeholder, timeline lanes and tool navigation
- Preset browser with original preset concept names/categories
- Android project structure and GitHub Actions APK build workflow

## Not implemented yet
This is not a finished professional editor. Actual multi-clip timeline editing, trimming/splitting, persistent project serialization, real-time effect rendering, keyframe interpolation, compositing/masks, audio mixing, transitions and MP4 encoding/export still need engineering work. Preset categories inspired by common editing workflows (AM/AE/Node Video-style) are not copied presets or assets from those apps.

## Branding
NoviMotion Studio is an independent name and visual identity. The icon is an original geometric N mark. Do not include third-party app logos, proprietary presets, assets, or source code.


For beginner-friendly phone-only instructions, read [BUILD_ON_PHONE.md](BUILD_ON_PHONE.md).


## Login and credits prototype
This revision adds a sign-in screen, a 25-credit starter balance display, and a membership screen showing a proposed 50-credit monthly subscription tier. These are UI prototypes only: authentication is not connected to a secure backend, credits are not persisted or spent, and subscriptions/payments are not active. Before release, connect a secure identity provider and implement purchases with the official Google Play Billing Library. NoviMotion uses original UI and branding rather than copying another app's proprietary screens or assets.
