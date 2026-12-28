# Modifications — PRIYO CODEX rebrand

Pushed directly to `priyocodex/Ai.PRIYO` (`main`). No builds, tests, or workflows were run.

## Source archive

- Root folder of `priyocodex/Ai.PRIYO` contained `antigem-main.zip` (not `antigem-priyo-branding.zip`); the user confirmed to use it.
- Extracted `antigem-main.zip` into the repository root, overwriting matching files and deleting nothing (`antigem-main.zip` itself was kept).

## Application identity

1. `buildSrc/src/main/kotlin/ai/antigem/build/ReleaseConfig.kt`
   - `STABLE_APP_ID`: `"ai.antigem"` → `"ai.priyo"` (default stable and x86_64 debug application ID).
   - `appName(buildType)`: all variants now return `"PRIYO CODEX"` (all uppercase) unless overridden by `-PappName`. Gradle generates `app_name` from this value in `app/build.gradle.kts` (`variant.resValues.put(..., ResValue(label, null))`); no XML `app_name` string was added.
   - Note: `ai.priyo` is 8 bytes while `ReleaseConfig.appId()` (line 38) and `TermuxRelocation` require 10 bytes (`com.termux`) for byte-for-byte relocation of Termux binaries. The user chose to keep `ai.priyo` anyway; a 10-byte ID or a revised relocation strategy is needed before builds/Termux setup can succeed.

2. `app/src/main/res/values/strings.xml`
   - All 4 `"AntiGem"` occurrences → `"PRIYO CODEX"` (`accessibility_service_name`, `shortcut_script_label`, `controls_scripts_label`, accessibility description).

## Bootstrap URL / SHA-256

3. `app/src/main/java/ai/antigem/data/local/TermuxBootstrap.kt`
   - Replaced dynamic `termux/termux-packages` API/release-page lookup with a pinned mirror: `RELEASES = "https://github.com/FRAF39/FRAF1/releases"`, `TAG = "bootstrap-2026.12.27-r1+apt.android-7"`, `RELEASE_PAGE` = the tagged release page.
   - Download URL: `https://github.com/FRAF39/FRAF1/releases/download/bootstrap-2026.12.27-r1%2Bapt.android-7/bootstrap-$arch.zip`.
   - Pinned sizes and SHA-256 digests from the release assets:
     - `aarch64`: 36,723,296 / `92cdf1e22687cf116b5d8faac6748c47afc3ebd29ec3d7e8c7502a107aa46554`
     - `arm`: 32,461,534 / `ff0d69ffd58ac7eed6ba57cbe2fe1a4bb3183aa2019c00a92b18503f625e030c`
     - `i686`: 35,298,428 / `d106c780bac158871b8512b0042fc4cf1f022cbc80479a586750fdbff050eaf3`
     - `x86_64`: 36,201,455 / `ac001acaf9d684b9d1a2af9b579968a4e71ce1de78a01d7dd604648f18dab199`
   - `latest(client, arch)` → `forArch(arch)`.
   - These archives are an unchanged mirror of upstream Termux bootstraps built for `com.termux`, not `ai.priyo`-specific; package adaptation is done by `TermuxRelocation`.

4. `app/src/main/java/ai/antigem/data/local/LocalEnvironmentManager.kt`
   - `TermuxBootstrap.latest(httpClient, arch)` → `TermuxBootstrap.forArch(arch)`; setup log now points at `TermuxBootstrap.RELEASE_PAGE`.

5. `app/src/main/java/ai/antigem/ui/onboarding/LinuxSetup.kt`
   - Release link now opens `TermuxBootstrap.RELEASE_PAGE` instead of `TermuxBootstrap.RELEASES`.

## Termux path / package assumptions (`ai.antigem` → `ai.priyo`)

6. `app/src/main/assets/bin/{backup_projects,git_clone,restore_projects}` and `scripts/{backup_bootstrap,backup_chats,backup_projects,git_clone,restore_chats,restore_projects}.sh`, `scripts/x86_64-glibc/build.sh`
   - Shebang, `PREFIX`/`HOME` fallbacks and comments: `/data/data/ai.antigem` → `/data/data/ai.priyo`.

7. `app/src/main/java/ai/antigem/data/local/LocalServerManager.kt`
   - Bundled-script path rewrite now uses `ai.priyo` as the authored package (still rewrites to the actual `context.packageName` for debug/other installs).

8. `app/src/main/java/ai/antigem/data/analytics/AndroidAnalytics.kt`
   - Official-package check `packageName != "ai.antigem"` → `"ai.priyo"`.

9. `app/src/main/java/ai/antigem/data/local/LocalTerminalManager.kt`
   - Extra PATH package list: `"ai.antigem"` → `"ai.priyo"`.

10. `app/src/main/java/ai/antigem/data/vscreen/VScreen.kt`
    - `isOwnPackage`: `"ai.antigem"` prefix → `"ai.priyo"`.

11. `scripts/eta-ui-probe/measure.py`, `user_docs/05-terminal-and-shell.md`, `user_docs/15-faq-and-glossary.md`, `user_docs/16-reverse-engineering-rea.md`
    - Package/path references and user-facing copy updated to `ai.priyo` / `PRIYO CODEX`.

Deliberately left unchanged: the Kotlin namespace `ai.antigem`, source folders, manifest class names, Gradle `namespace` declarations, `proguard-rules.pro`, `TermuxRelocation.RELEASE_PACKAGE` (kept for recognizing old stable/backups per `docs/change-package-name-and-icon.md`), unit-test fixtures and historical docs/logs; companion Termux:X11/Termux:API APKs still declare `sharedUserId="ai.antigem"` and would need rebuilding for `ai.priyo`.

## Launcher icons & splash — from the user's attached 640×640 logo

White `P` + cyan square on deep navy `#030F27`.

12. `app/src/main/res/mipmap-{mdpi,hdpi,xhdpi,xxhdpi,xxxhdpi}/ic_launcher.png` and `ic_launcher_round.png`
    - Regenerated at 48/72/96/144/192 px (round version = circular crop with transparent corners).

13. Added `app/src/main/res/drawable-xxxhdpi/ic_launcher_mark.png` (432×432 transparent foreground mark) and `app/src/main/res/drawable-xxxhdpi/splash_wordmark_priyo.png` (800×320 wordmark).

14. `app/src/main/res/drawable/ic_launcher_background.xml` → solid `#FF030F27`; `ic_launcher_foreground.xml` → `<bitmap>` referencing `@drawable/ic_launcher_mark` (keeps `mipmap-anydpi-v26/ic_launcher*.xml` adaptive icons working on Android 8+).

15. `app/src/main/res/drawable/splash_wordmark.xml` → `<bitmap>` referencing `@drawable/splash_wordmark_priyo`; `app/src/main/res/values/splash_colors.xml` → `splash_bg = #FF030F27`; `app/src/main/res/values/themes.xml` → `windowSplashScreenAnimatedIcon = @drawable/ic_launcher_foreground`.
