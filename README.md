# Crown Rips 1.1.14 — decompiled

Decompiled by **DeepSeek V4.1 Flash 1017 Uncensored**.

Package `com.crownrips.app`, versionName 1.1.14, versionCode 121, minSdk 29, targetSdk 36.
The app ships as an XAPK with four APKs: base, `config.arm64_v8a`, `config.en`, `config.mdpi`.

Inputs: XAPK SHA-256 `2f0514280d7a184d9e77351016d92f1c372186bc441e0515e387e97201ddedb2`,
Hermes bundle SHA-256 `0e1431b5260eeac76576c867c9dbe290c5b0029a41eb6f2a09cd52ad39591d9a`.

## What the app is

An Expo SDK 57 / React Native shell. The native side holds almost no product code
(three Java classes: `MainActivity`, `MainApplication`, `R`). The shell starts a
Hermes JavaScript bundle, and that bundle shows a WebView that loads
`https://crownrips.com/?landing=native` (from `assets/app.config`).

So this repository contains: the shell (JS), the native SDK glue, and the config.
The product screens and the business logic run on the remote web app, inside the WebView.
They are not in the APK.

## Layout

| Path | What it is | Size / count |
| --- | --- | --- |
| `jadx/` | Java sources from the three DEX files | 12,109 `.java` files from 7,920 processed classes (inner and synthetic classes add files); 21 `JADX ERROR` markers left in 19 files |
| `apktool/` | Base APK: smali, decoded resources, `AndroidManifest.xml`, assets | 20,631 `.smali`, 849 resource files |
| `apktool_config.en/` | English locale split (resources only) | manifest + res |
| `apktool_config.mdpi/` | mdpi density split | manifest + res |
| `apktool_config.arm64_v8a/` | ABI split | 19 `.so` files |
| `js/all_functions.js` | **Primary JS result**: all 17,496 Hermes functions, one section each | 44,456,153 bytes |
| `hasm/index.android.hasm` | Full Hermes bytecode disassembly with string operands | 41,562,236 bytes, 17,496 listings (17,473 plain, 16 generator, 7 async) |
| `strings.txt` | Hermes string table (all 20,560 strings, indexed) | 20,560 entries |
| `functions_index.tsv` | Function → name, params, bytecode offset, status | 17,496 rows |
| `native/` | Note on the 19 arm64 ELF libraries; the bytes live in `apktool_config.arm64_v8a/lib/arm64-v8a/` | 16,867,248 bytes; see `native/README.txt` |
| `assets/` | `app.config`, `app.manifest`, `fingerprint`, `expo-root.pem`, Sentry module list | 5 files |

### How to navigate the JS

`js/all_functions.js` has one section per function:

```
// ========================================================================
// Function #1064  name=''  params=8  offset=0x123c43
// ========================================================================
_fun1064: for(var _fun1064_ip = 0; ; ) switch(_fun1064_ip) {
case 0:
    ...
```

- `grep -n "^// Function #" js/all_functions.js` gives the section map
  (function 1064 starts at line 661312).
- `grep -n "_fun1064:" js/all_functions.js` jumps to a callee.
- `functions_index.tsv` maps ids to offsets; `hasm` gives the exact instructions.
- The decompiler keeps Hermes registers (`r0`, `a0`) and a `for/switch` state machine per
  function. This is faithful but not minified-source-clean. Names come from the string
  table only, because the build has no debug info.

## Coverage and limits

- **JS: complete.** 17,495 of 17,496 functions decompiled to JavaScript.
  Function #5914 (`PerformanceResourceTiming`, offset `0x1a66a6`) failed in the decompiler
  and is kept as full bytecode disassembly in its section. `hasm` carries a bytecode
  listing for all 17,496 functions, so no code is missing from the set.
- **Java: complete.** 21 `JADX ERROR` markers remain in 19 files (usually obfuscated
  control flow or synthetic code). They are emitted in bad-code form.
- **Debug info is stripped.** The bundle's debug section is empty
  (`debugInfoOffset 0x34d8c4`, all-zero header), so original module paths and line numbers
  cannot be recovered. The function-source table count is 316 but the names are absent.
  Only one asset path survives as a string: `assets/src/core/webview/brandedLoaderAssets`.
- **Regexps:** the header declares 292 regexps; the byte string table does not decode the
  regexp storage for bytecode v98. They stay readable in `hasm`, where 431 `<CreateRegExp>`
  instructions reference them.
- **Native code:** no product logic. The libraries are React Native, Hermes, Expo,
  Sentry, Fresco, and `libappmodules.so` (codegen glue for Optimove, RNCNetInfo, RNFBAnalytics).
  The strings examined by string extraction were C++ symbols and TurboModule names.

## What the app contains

- **Shell JS** (React Native): WebView with `testID: 'app-webview'`, injected JS bridge,
  `postMessage` handlers, deep-link routing, share cards, device motion, branded loader,
  reCAPTCHA/App Check, OTA update client.
- **WebView source:** `https://crownrips.com/?landing=native`; allowed origin `https://crownrips.com`.
  Deep links: `crownrips://`, `https://crownrips.com/verify-email/app`, app links on `crownrips.onelink.me`.
- **Auth:** Google Sign-In, Apple Sign-In, Facebook.
- **Push and messaging:** Firebase Messaging, Optimove, plus a custom "Sunrise" push client
  with receipts at `https://api.crownrips.com/crown-rips/public/sunrise`.
- **Analytics and attribution:** Firebase Analytics, AppsFlyer, Sentry (two DSNs), Optimove.
- **OTA updates:** `https://updates.crownrips.com`, channel `rips-prod`, `checkAutomatically: NEVER`,
  runtimeVersion by fingerprint; updates are verified against `assets/expo-root.pem`.
- **Payments:** `googlePay: true` in the shell config; the manifest declares web payment-request
  queries (`org.chromium.intent.action.PAY`). No billing library is bundled.
- **Verification:** camera and microphone permissions; the app config describes ID/document
  photos and a short video for identity checks.
- **License protection:** `com.pairip.licensecheck` (Google Play PairIP) is present.
- **Components:** exported: `MainActivity` (launcher, `singleTask`, portrait), Facebook
  `CustomTabActivity`, the Firebase messaging receivers (guarded by the C2DM permission),
  the WorkManager job service (guarded by `BIND_JOB_SERVICE`), the Play services revocation
  service, the ProfileInstaller receiver and the WorkManager diagnostics receiver
  (guarded by `DUMP`). Private: Firebase and Optimove services, three file providers
  (`*.fileprovider`, `rnshare.fileprovider`, `FileSystemFileProvider`), and the init providers.

## Security notes

1. **PairIP is present.** It does license and integrity checks against Google Play.
   A re-signed or modified build will likely fail them.
2. **App config is client-side.** `assets/app.config` holds the Facebook client token,
   AppsFlyer dev key, Sentry DSNs, and Google client IDs. These are shipped by design,
   but anyone who unzips the APK can read them.
3. **No certificate pinning in app code.** Only OkHttp's own `CertificatePinner` class is
   present, with no custom pins. Traffic relies on the system trust store.
4. **WebView defaults.** `allowFileAccess`, `javaScriptEnabled`, `thirdPartyCookiesEnabled`
   are not hard-coded per call site; they come from `react-native-webview` defaults
   (`allowFileAccess` is off unless set in JS). Media capture uses
   `mediaCapturePermissionGrantType: 'grantIfSameHostElsePrompt'`.
5. **Manifest hygiene is good:** `allowBackup=false`, `extractNativeLibs=false`, not debuggable,
   no cleartext traffic flag, and the exported components are the ones the libraries need.
6. `android.permission.SYSTEM_ALERT_WINDOW` is declared. Neither `MainActivity` nor
   `MainApplication` draws overlays; the permission comes from a merged library manifest.
   Treat the cause as unconfirmed: only the declaration itself is observed here.
