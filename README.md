# TrustID Android SDK sample

This checkout contains two modules: `:eidsdk` (the Android library and its checked-in local dependencies) and `:app` (a sample app with NFC/camera entry points). It is a legacy integration example, not a runnable identity service or a production verification claim.

## Build and check without an identity document

Use JDK 17, Android SDK Platform 35, and the checked-in Gradle 8.11.1 wrapper. The sample app's minimum Android version is 26. Run from the repository root:

```sh
./gradlew --version
./gradlew :app:assembleDebug :eidsdk:testDebugUnitTest :app:testDebugUnitTest
```

On Windows, use `gradlew.bat` in place of `./gradlew`. A dependency-resolution error should be investigated against the configured repositories and local library files; it is not a reason to substitute unidentified binary downloads. Third-party local libraries are part of this historical checkout; check their provenance and redistribution terms before reusing them.

APK compilation and JVM tests are offline from camera/NFC features. The sample's hardware paths are a separate integration exercise: use only authorized sandbox hardware and synthetic test data. Do not log, commit, or share personal identity documents, biometric captures, NFC dumps, test keys, or screenshots containing identity information. No release signing is required for the build commands above.
