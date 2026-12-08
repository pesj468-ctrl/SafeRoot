# SafeRoot

**Root Smarter, Stay Safer.**

SafeRoot is an Android permission and root-status inspection prototype.

## Current status: v0.1.0

This version is a **read-only prototype**. It displays basic device information and checks a small set of common Root indicators. It does not exploit vulnerabilities, obtain Root, patch boot images, or write to system partitions.

A detected indicator is not proof of Root. A clean result is not proof that Root is absent.

## Build

Requirements: JDK 17 and Android SDK / Android Gradle Plugin compatible environment.

```bash
gradle assembleDebug
```

The debug APK is generated at:

`app/build/outputs/apk/debug/app-debug.apk`

## GitHub Actions

Push this project to the `main` branch, or run **Actions → Android APK Build → Run workflow**. Download the `SafeRoot-debug-apk` artifact after the workflow succeeds.

## Safety

Do not use unverified exploit code or flash partitions on a primary device. Future device-specific privilege features must be independently validated and must fail closed when compatibility is uncertain.

## License

MIT. See [LICENSE](LICENSE).
