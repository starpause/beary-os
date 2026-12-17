# BearyOS offline preview

This standalone portrait app packages the [single-phone study](../../icm-workspace/references/launcher/index.html#empty) in Android WebView. It has a separate icon and private storage. The clock uses device time. At launch the night scene appears before 7 am or from 7 pm local time. Lettering and Tutorial completion persist. Connected agents, projects, requests, voice and installation are simulations. Use sample data. A local image selected through Android's picker is for the current preview only.

## Build from the repository root

Use Android SDK platform 34, build tools 35.0.1, a JDK supporting Java 8 output, Bash and zip. Set ANDROID_HOME if the SDK is outside ~/Library/Android/sdk. The build generates an ignored, local test key on first use. Retain it for updates and never use it for releases.

```sh
hosts/beary-preview/build.sh
"${ANDROID_HOME:-$HOME/Library/Android/sdk}/build-tools/35.0.1/aapt" dump badging build/BearyOS.apk
adb -d shell pm list packages com.beary.os
```

Expect com.beary.os, no requested permissions and no existing package for a fresh install. If already present, check its origin and signature before updating. Avoid inherited deployment targets.

```sh
adb -d install build/BearyOS.apk
adb -d shell am start -W -n com.beary.os/.MainActivity
```

## Walkthrough

1. Pick lettering, then skip agent setup. Open Apps. Tutorial should appear first until finished and remain available afterward.
2. Open Workshop. Set up an agent should lead to a simulated sign-in without asking for credentials. Try a sample idea and review its brief.
3. Press Back to retrace the panels one step at a time. From the scene, Back exits. Reopen BearyOS. Expect the saved lettering and a disconnected Workshop.
4. Check that Home still opens the previous Android launcher. To remove only this preview and its preferences, uninstall BearyOS (com.beary.os).

See [D7](../../icm-workspace/records/D7.md) for results and the remaining full engine work.
