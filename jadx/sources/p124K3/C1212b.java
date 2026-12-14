package p124K3;

import com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: K3.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1212b {

    /* JADX INFO: renamed from: a */
    public static final C1212b f3900a = new C1212b();

    /* JADX INFO: renamed from: b */
    private static Function0 f3901b;

    /* JADX INFO: renamed from: c */
    private static InterfaceC1213c f3902c;

    static {
        Function0 function0 = new Function0() { // from class: K3.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1212b.m4543b();
            }
        };
        f3901b = function0;
        f3902c = (InterfaceC1213c) function0.invoke();
    }

    private C1212b() {
    }

    /* JADX INFO: renamed from: A */
    public static final boolean m4526A() {
        return f3902c.enableVirtualViewContainerStateExperimental();
    }

    /* JADX INFO: renamed from: B */
    public static final boolean m4527B() {
        return f3902c.enableVirtualViewDebugFeatures();
    }

    /* JADX INFO: renamed from: C */
    public static final void m4528C(ReactNativeFeatureFlagsProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        f3902c.mo4568a(provider);
    }

    /* JADX INFO: renamed from: D */
    public static final boolean m4529D() {
        return f3902c.overrideBySynchronousMountPropsAtMountingAndroid();
    }

    /* JADX INFO: renamed from: E */
    public static final boolean m4530E() {
        return f3902c.perfMonitorV2Enabled();
    }

    /* JADX INFO: renamed from: F */
    public static final boolean m4531F() {
        return f3902c.shouldTriggerResponderTransferOnScrollAndroid();
    }

    /* JADX INFO: renamed from: G */
    public static final boolean m4532G() {
        return f3902c.skipActivityIdentityAssertionOnHostPause();
    }

    /* JADX INFO: renamed from: H */
    public static final boolean m4533H() {
        return f3902c.syncAndroidClipBoundsWithOverflow();
    }

    /* JADX INFO: renamed from: I */
    public static final boolean m4534I() {
        return f3902c.useFabricInterop();
    }

    /* JADX INFO: renamed from: J */
    public static final boolean m4535J() {
        return f3902c.useNativeViewConfigsInBridgelessMode();
    }

    /* JADX INFO: renamed from: K */
    public static final boolean m4536K() {
        return f3902c.useNestedScrollViewAndroid();
    }

    /* JADX INFO: renamed from: L */
    public static final boolean m4537L() {
        return f3902c.useOptimizedViewRegistryOnAndroid();
    }

    /* JADX INFO: renamed from: M */
    public static final boolean m4538M() {
        return f3902c.useTraitHiddenOnAndroid();
    }

    /* JADX INFO: renamed from: N */
    public static final boolean m4539N() {
        return f3902c.useTurboModuleInterop();
    }

    /* JADX INFO: renamed from: O */
    public static final boolean m4540O() {
        return f3902c.useTurboModules();
    }

    /* JADX INFO: renamed from: P */
    public static final double m4541P() {
        return f3902c.virtualViewPrerenderRatio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final C1214d m4543b() {
        return new C1214d();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m4544c() {
        return f3902c.cxxNativeAnimatedEnabled();
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m4545d() {
        return f3902c.disableEarlyViewCommandExecution();
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m4546e() {
        return f3902c.disableSubviewClippingAndroid();
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m4547f() {
        return f3902c.disableViewPreallocationAndroid();
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m4548g() {
        return f3902c.enableAccessibilityOrder();
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m4549h() {
        return f3902c.enableAndroidTextMeasurementOptimizations();
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m4550i() {
        return f3902c.enableBridgelessArchitecture();
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m4551j() {
        return f3902c.enableCustomFocusSearchOnClippedElementsAndroid();
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m4552k() {
        return f3902c.enableEagerRootViewAttachment();
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m4553l() {
        return f3902c.enableFabricCommitBranching();
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m4554m() {
        return f3902c.enableFabricLogs();
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m4555n() {
        return f3902c.enableFabricRenderer();
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m4556o() {
        return f3902c.enableFontScaleChangesUpdatingLayout();
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m4557p() {
        return f3902c.enableImagePrefetchingAndroid();
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m4558q() {
        return f3902c.enableImperativeFocus();
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m4559r() {
        return f3902c.enableKeyEvents();
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m4560s() {
        return f3902c.enableNetworkEventReporting();
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m4561t() {
        return f3902c.enablePreparedTextLayout();
    }

    /* JADX INFO: renamed from: u */
    public static final boolean m4562u() {
        return f3902c.enablePropsUpdateReconciliationAndroid();
    }

    /* JADX INFO: renamed from: v */
    public static final boolean m4563v() {
        return f3902c.enableViewCulling();
    }

    /* JADX INFO: renamed from: w */
    public static final boolean m4564w() {
        return f3902c.enableViewRecycling();
    }

    /* JADX INFO: renamed from: x */
    public static final boolean m4565x() {
        return f3902c.enableViewRecyclingForScrollView();
    }

    /* JADX INFO: renamed from: y */
    public static final boolean m4566y() {
        return f3902c.enableViewRecyclingForText();
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m4567z() {
        return f3902c.enableViewRecyclingForView();
    }
}
