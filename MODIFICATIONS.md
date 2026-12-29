# Modifications — PRIYO CODEX rebrand

Pushed directly to `priyocodex/Ai.PRIYO` (`main`). No builds, tests, or workflows were run.

## Attribution & license (preserved)

- `LICENSE` is **byte-for-byte unchanged** (GPL-3.0). All original copyright and license notices/headers (including `Copyright (C) 2026 Santosh Kurmi` in `README.md` and third-party license files) are preserved.
- Added the required notice to `README.md` (header + License section), `app/src/main/res/values/strings.xml` (`license_attribution`), `app/src/main/java/ai/antigem/ui/settings/system/AboutHelp.kt` (About screen) and `docs/index.html`:
  `এটি AntiGem-এর একটি পরিবর্তিত সংস্করণ, GPL-3.0 লাইসেন্সে।`
- `docs/index.html` license line corrected from Apache-2.0 to the above GPL-3.0 notice to match `LICENSE`.

## Links (developer links removed / replaced)

Replacement targets:
- Telegram: `https://t.me/PRIYO_CODEX`
- GitHub: `https://github.com/priyocodex/Ai.PRIYO`
- Releases: `https://github.com/priyocodex/Ai.PRIYO/releases`

Removed completely: Discord (`discord.gg/pJvvTDTc6G`), WhatsApp (`chat.whatsapp.com/...`), Donate (`buymemomo.com/antigem`), developer website (`antigem.github.io`, `santoshkurmi.github.io`), analytics (`antigem-analytics.xantosh121.workers.dev`), developer PC/marketplace/languages/plugin links.

- `README.md`: header badges/nav, related projects table, contributing, privacy and support sections rewritten; Discord/WhatsApp/Donate/analytics/star-history removed; icon now points to `app/src/main/res/mipmap-xxxhdpi/ic_launcher.png`.
- `.github/FUNDING.yml`: emptied (sponsor badge removed).
- `.github/ISSUE_TEMPLATE/*` (7 files), `CONTRIBUTING.md`, `ISSUE_GUIDE.md`, `SECURITY.md`, `docs/index.html`, `scripts/changelog_history.py`: all developer links → user links; Discord/WhatsApp contact rows removed.
- `app/src/main/res/values/strings.xml`: `discord_invite_url` → `telegram_url` = Telegram; `AboutHelp.kt`, `CrashActivity.kt` use it; `en.json`: `Join Discord` → `Join Telegram`, `Discord Community` → `Telegram Community`, `settings.dialog.donate*` → Telegram labels.
- `app/src/main/java/ai/antigem/ui/donate/Donate.kt`: `enabled = false`, `links = emptyList()`, `CONTRIBUTORS_URL` → Telegram (no Donate row, page or ask in any build).
- `app/src/main/java/ai/antigem/data/analytics/AndroidAnalytics.kt`: developer analytics `ORIGIN` removed (`""`), `SOURCE` → user repo.
- `app/src/main/java/ai/antigem/data/updater/PublishedUpdates.kt` (+ test): feed, tag API and APK URL now use `priyocodex/Ai.PRIYO`, asset prefix `PRIYO-CODEX-v<version>`; `published.json` asset keys normalized accordingly.
- `.github/workflows/website.yml`: disabled (`if: false`) and developer website repo reference removed.
- `.github/workflows/release.yml`: user-facing text and mapping artifact prefixes → PRIYO CODEX.

## Application identity, branding & icons

1. `buildSrc/src/main/kotlin/ai/antigem/build/ReleaseConfig.kt`: `STABLE_APP_ID = "ai.priyo"`; `appName()` → `"PRIYO CODEX"` (all uppercase, all variants).
   - Note: `ai.priyo` is 8 bytes while `ReleaseConfig.appId()` (line 38) and `TermuxRelocation` require 10 bytes (`com.termux`) for byte-for-byte Termux path relocation. The user chose to keep `ai.priyo`; a 10-byte ID is needed before builds/Termux setup succeed.
2. `app/src/main/assets/i18n/en.json`: ~397 user-facing display strings with `AntiGem` → `PRIYO CODEX`; `Call me Santosh` → `Call me PRIYO`; share text → user GitHub URL; lowercase functional paths/config keys (`.antigem/run.json`, `/opt/antigem/...`, `window.AntiGem` mini-app SDK) left intact.
3. ~410 source/resource/doc files: standalone display occurrences of `AntiGem` → `PRIYO CODEX` (comments, UI strings, `app-guide/`, `user_docs/`, `published.json`, `AGENTS.md`, `docs/index.html`). Kotlin/Java class names, `package ai.antigem.*`, Android `namespace`, resource identifiers (`Theme.PRIYO_CODEX`, `window.AntiGem` SDK API, `CpuLock("AntiGem:...")`, `X-PRIYO-CODEX-Key`) preserved as valid identifiers.
4. Launcher icons & splash from the user's attached 640×640 logo (white `P` + cyan square on navy `#030F27`):
   - `mipmap-{mdpi,hdpi,xhdpi,xxhdpi,xxxhdpi}/ic_launcher.png` & `ic_launcher_round.png` (48/72/96/144/192 px).
   - `drawable-xxxhdpi/ic_launcher_mark.png`, `drawable-xxxhdpi/splash_wordmark_priyo.png` (new).
   - `drawable/ic_launcher_background.xml`, `drawable/ic_launcher_foreground.xml`, `drawable/splash_wordmark.xml`, `values/splash_colors.xml`, `values/themes.xml` updated.
5. `app/src/main/java/ai/antigem/data/local/TermuxBootstrap.kt`: pinned mirror `FRAF39/FRAF1` tag `bootstrap-2026.12.27-r1+apt.android-7`, `RELEASE_PAGE`, `forArch(arch)` and SHA-256/size for aarch64, arm, i686, x86_64; `LocalEnvironmentManager.kt` and `LinuxSetup.kt` updated to call it.
6. Termux path/package assumptions (`ai.antigem` → `ai.priyo`) in `app/src/main/assets/bin/*`, `scripts/*.sh`, `LocalServerManager.kt`, `AndroidAnalytics.kt`, `LocalTerminalManager.kt`, `VScreen.kt`, `user_docs/*`, `scripts/eta-ui-probe/measure.py`.

### Deliberately kept (functional upstream / historical)
- `LICENSE`, all license/copyright notices, `CHANGELOG.md`, `docs/telemetry/*`, `docs/eta_ui_guide/*`, `docs/multiplatform_guide/*`, test fixtures and historical logs.
- Kotlin namespace `ai.antigem`, source folders, manifest class names, `proguard-rules.pro`, `TermuxRelocation.RELEASE_PACKAGE` (for old backup recognition), mini-app SDK `window.AntiGem` API, migration keys for upstream plugin/pet repos, companion Termux:X11/Termux:API repo references.
- Binary asset download URLs (netcap, render bundle, X11/API forks) now point to `priyocodex/Ai.PRIYO` releases per the user's instruction; those assets must be uploaded there when used.

## Upstream developer update (3.0.0-beta.9) merged — 2026-12-29

- Merged `antigem-main (2).zip` (developer's update: beta `3.0.0-beta.9`, code 180, plus chat tables, pet Talk-to-Jarvis, Codex MCP settings/timeouts, REA fixes, etc.) using a 3-way merge against the previous `antigem-main.zip`.
- Re-applied the full PRIYO CODEX branding layer: `PRIYO CODEX` name, `ai.priyo`, Telegram/GitHub/Releases links, removed Donate/Discord/WhatsApp/analytics, GPL-3.0 attribution + original copyright notices, PRIYO CODEX logo/splash, pinned bootstrap mirror.
- Fixed build issues exposed by the release workflow:
  - `termux-terminal-emulator-build/build.gradle.kts`: added `androidx.annotation:annotation:1.9.1`.
  - `app/src/main/res/values/themes.xml`, `miniapp_theme.xml`: valid `Theme.PRIYO_CODEX` / `Widget.PRIYO_CODEX` resource names.
  - `termux-terminal-emulator` submodule pinned to `bf10c726` (API-compatible `TerminalSession`/`TerminalSessionClient`); `LocalTerminalManager.kt` updated `onPasteTextFromClipboard` to nullable parameter.
  - `ReleaseConfig.kt`: accepts 8- or 10-byte package IDs (user chose to keep `ai.priyo`).
  - `app/build.gradle.kts`, `scripts/build_all_apks.sh`, `scripts/publish_updates.py`, `scripts/test_publish_updates.py`, `published.json`: `PRIYO-CODEX-v<version>` APK asset naming.
  - `RELEASE_KEYSTORE_BASE64` GitHub Actions secret generated and configured (keystore copy: `/data/user/0/ai.pskcodx/files/home/priyo-codex-release.jks`).
- `version.json` set to stable `0.0.1` (`version_code: 181`). `.github/workflows/release.yml` succeeded (run `52435427729`), publishing release [`v0.0.1`](https://github.com/priyocodex/Ai.PRIYO/releases/tag/v0.0.1) with 3 APKs and 3 R8 mapping zips; existing releases untouched.

## Merge policy for future developer updates

When the user supplies an upstream/developer update:
1. Merge it into this repository **without overwriting** this branding layer: `PRIYO CODEX` name, `ai.priyo` package ID, Telegram/GitHub/Releases links, removed Donate/Discord/WhatsApp/analytics, GPL-3.0 attribution + original copyright notices, and the PRIYO CODEX logo.
2. Re-apply any lost branding/link/file after the merge.
3. Provide a file-by-file list of what the merge changed.
4. **Never run GitHub Actions workflows or builds/tests without explicit permission.**
