# Build NoviMotion Studio APK from your Android phone

This project ZIP is NOT installable. First build an APK using GitHub Actions.

## Simple steps

1. Open github.com in Chrome and sign in.
2. Create a new repository. Name it `NoviMotionStudio`.
3. On the repository page, choose **Add file → Upload files**.
4. Extract this project ZIP using your phone's Files app, then upload the *contents* of the `NoviMotionStudio-v0.3` folder. Keep the `.github` folder and its `workflows` subfolder.
5. Commit the uploaded files to the `main` branch.
6. Open the repository's **Actions** tab. If asked, enable workflows.
7. Choose **Android APK Build**, tap **Run workflow**, then **Run workflow** again.
8. Wait until the run has a green checkmark.
9. Open the completed run and download the artifact named **NoviMotion-debug-apk**.
10. Open the downloaded artifact ZIP in Files and extract it.
11. Install the file named **app-debug.apk** inside it. Do NOT try to install either project ZIP or artifact ZIP.

## If Android says “App not installed” or “There was a problem parsing the package”

- Make sure you extracted the artifact ZIP and selected `app-debug.apk`.
- Delete any incomplete APK download and download the artifact again.
- Check that the build run finished successfully with a green checkmark.
- Make sure your Android version is 8.0 or newer (the app's minimum Android version is 8.0).
- If Android blocks installation, allow your browser or Files app to install unknown apps in Android settings, then retry.
- If the message remains, send the exact error and your Android version. A failed build or incompatible APK must be fixed; repeatedly tapping install will not fix it.

## What this build is

This is an early prototype. It is not yet a full Nova/After Effects/Node Video replacement. Advanced editing, effects rendering and MP4 export are not implemented yet.
