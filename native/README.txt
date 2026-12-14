Native libraries — Crown Rips 1.1.14 (arm64-v8a split)
=====================================================

The 19 ELF64 shared objects of this build are stored once, in
apktool_config.arm64_v8a/lib/arm64-v8a/ (16,867,248 bytes total).
They are not duplicated here.

Libraries
---------
libreactnative.so            6,985,168
libhermesvm.so               2,477,320
libexpo-modules-core.so      1,457,224
libc++_shared.so             1,292,904
libappmodules.so               744,160
libzstd-kmp.so                 731,872
libsentry.so                   723,712
libnative-imagetranscoder.so   585,376
libstatic-webp.so              501,856
libjsi.so                      412,696
libgifimage.so                 318,992
libfbjni.so                    177,000
libreact_codegen_safeareacontext.so 159,208
libhermestooling.so            141,432
libexpo-updates.so             101,912
libnative-filters.so            23,712
libsentry-android.so            16,832
libimagepipeline.so              8,760
libdatastore_shared_counter.so   7,112

Tool results
------------
Detect It Easy, deep + heuristics, on the base APK:
  file types: APK
  detection:  "Package: com.crownrips.app (1.1.14)"
  no packer, protector, or dropper signature.

String extraction (static strings only; the full scan exceeded the 110 s
tool limit, and the list was capped, so this covers an examined subset and
not every string) on libappmodules.so:
  1,829 static strings, 0 stack strings, 0 decoded strings.
  The strings examined are C++ mangled symbols for React Native TurboModule glue:
    _ZN8facebook5react34OptimoveReactNative_ModuleProvider...
    _ZN8facebook5react23NativeRNCNetInfoSpecJSI...
    _ZN8facebook5react31NativeRNFBTurboAnalyticsSpecJSI...
    _ZN8facebook5react15JavaTurboModule...
  This matches the libraries' role: codegen registration for the
  Optimove, RNCNetInfo and Firebase Analytics modules.

Conclusion
----------
No product logic in native code. There is no Unity, IL2CPP, Unreal,
Flutter, or custom game engine. Every library name belongs to the
React Native / Expo / Sentry / Fresco toolchain, and the only
app-linked surface is the generated TurboModule table in
libappmodules.so.
