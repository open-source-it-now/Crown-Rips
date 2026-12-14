package p124K3;

import p353d3.AbstractC6007a;
import p605x3.C9327a;

/* JADX INFO: renamed from: K3.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1219i {

    /* JADX INFO: renamed from: a */
    public static final C1219i f3995a = new C1219i();

    private C1219i() {
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m4569a() {
        if (!C9327a.f34966f) {
            return C1212b.m4550i();
        }
        AbstractC6007a.m25536b(C1212b.m4550i(), "ReactNativeFeatureFlags.enableBridgelessArchitecture() should be set to TRUE when Strict Mode is enabled");
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m4570b() {
        if (!C9327a.f34966f) {
            return C1212b.m4555n();
        }
        AbstractC6007a.m25536b(C1212b.m4555n(), "ReactNativeFeatureFlags.enableFabricRenderer() should be set to TRUE when Strict Mode is enabled");
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m4571c() {
        if (!C9327a.f34966f) {
            return C1212b.m4534I();
        }
        AbstractC6007a.m25536b(!C1212b.m4534I(), "ReactNativeFeatureFlags.useFabricInterop() should be set to FALSE when Strict Mode is enabled");
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m4572d() {
        if (!C9327a.f34966f) {
            return C1212b.m4539N();
        }
        AbstractC6007a.m25536b(!C1212b.m4539N(), "ReactNativeFeatureFlags.useTurboModuleInterop() should be set to FALSE when Strict Mode is enabled");
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m4573e() {
        if (!C9327a.f34966f) {
            return C1212b.m4540O();
        }
        AbstractC6007a.m25536b(C1212b.m4540O(), "ReactNativeFeatureFlags.useTurboModules() should be set to TRUE when Strict Mode is enabled");
        return true;
    }
}
