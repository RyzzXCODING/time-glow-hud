# TimeGlow HUD build verification

## Result

- Build: `./gradlew clean check test build` — **SUCCESS**
- Gradle wrapper: 9.8.2 (Java 25 daemon, Java 21 toolchain)
- Loom: `net.fabricmc.fabric-loom-remap` 1.19.4
- Minecraft: 1.21.11
- Fabric Loader: 0.20.1
- Fabric API: 0.141.6+1.21.11
- Tests: 14 tests, 0 failures, 0 errors, 0 skipped
- Final JAR: `build/libs/timeglow-hud-0.1.0.jar`
- SHA-256: `ddb4b702659e39c1ae239b766b4439a7f2293989d158d5e0591480fc2bf2c722`

## JAR verification

- `META-INF/fabric.mod.json` is present and the version expands to `0.1.0`.
- Mod ID: `timeglow`.
- Name: `TimeGlow HUD`.
- Author: `Alpoyy`.
- Minecraft dependency: `1.21.11`.
- Main entrypoint: `com.alpoyy.timeglow.TimeGlowHUD`.
- Client entrypoint: `com.alpoyy.timeglow.client.TimeGlowClient`.
- Icon: `assets/timeglow/icons/TimeGlow_HUD_Icon_128x128.png`.
- Language file: `assets/timeglow/lang/en_us.json`.
- GUI screens compiled into the JAR: Main Menu, HUD Editor, Appearance, Time Settings, Widget Settings, About.

## Self-tests covered

- Minecraft hour/minute/day arithmetic, including negative ticks and day rollover.
- Phase boundaries at 0/6/18/21 and configurable boundaries.
- 24-hour and 12-hour time formatting.
- Real-world clock/date formatting with configured timezones.
- Config defaults, sanitization, and JSON round-trip with custom values.
- Theme selection and custom color helpers.
- Widget move/resize/clamping and normalized coordinate round-trip.

No Minecraft client runtime launch was performed; verification is compile, unit-test, and JAR-content based.
