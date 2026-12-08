# TrustID Android SDK Sample

A legacy two-module Android example that demonstrates how a sample app exposes camera and NFC screens backed by an identity SDK. It is not a hosted identity service or evidence of production verification.

## Build without opening camera or NFC

1. Install JDK 17 and Android SDK Platform 35. The checked-in wrapper uses Gradle 8.11.1; the sample app's minimum Android API is 26.
2. Use only the authorized local integration dependencies. Verify their provenance and redistribution terms before reusing them.
3. From the repository root, run:

   ```sh
   ./gradlew --version
   ./gradlew :app:assembleDebug :eidsdk:testDebugUnitTest :app:testDebugUnitTest
   ```

   On Windows, use `gradlew.bat` instead. These are development build and JVM test commands, not a hardware acceptance test. Dependency resolution still needs the repositories and local libraries configured by the project.

## Code map

- [`app/`](app) is the sample shell, including selection, camera, and NFC screens.
- [`eidsdk/`](eidsdk) contains the reusable Android library and its integration code.

For any separate hardware check, use authorized sandbox equipment and synthetic test data. Do not collect or commit identity images, biometric captures, NFC dumps, test keys, or screenshots containing personal information.
