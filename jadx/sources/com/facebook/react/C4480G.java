package com.facebook.react;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.JavaScriptExecutor;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.InterfaceC4591b0;
import com.facebook.react.devsupport.InterfaceC4637v0;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.core.C4713b;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.C4842e;
import com.facebook.react.uimanager.InterfaceC4811J;
import com.facebook.soloader.SoLoader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p016B3.InterfaceC0142c;
import p016B3.InterfaceC0143d;
import p016B3.InterfaceC0145f;
import p016B3.InterfaceC0147h;
import p016B3.InterfaceC0148i;
import p016B3.InterfaceC0149j;
import p110J1.AbstractC1026a;
import p112J3.C1035a;
import p112J3.InterfaceC1036b;
import p124K3.C1219i;
import p156N.AbstractC1618W;
import p208R3.InterfaceC2147a;
import p242U1.C2469c;
import p254V1.C2637a;
import p353d3.AbstractC6007a;
import p555t3.InterfaceC9042h;
import p580v3.C9228b;
import p580v3.EnumC9227a;
import p593w4.C9295a;

/* JADX INFO: renamed from: com.facebook.react.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4480G {

    /* JADX INFO: renamed from: B */
    private static final String f18185B;

    /* JADX INFO: renamed from: b */
    private volatile LifecycleState f18188b;

    /* JADX INFO: renamed from: c */
    private d f18189c;

    /* JADX INFO: renamed from: d */
    private volatile Thread f18190d;

    /* JADX INFO: renamed from: e */
    private final JavaScriptExecutorFactory f18191e;

    /* JADX INFO: renamed from: g */
    private final String f18193g;

    /* JADX INFO: renamed from: h */
    private final List f18194h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC0145f f18195i;

    /* JADX INFO: renamed from: j */
    private final boolean f18196j;

    /* JADX INFO: renamed from: k */
    private final boolean f18197k;

    /* JADX INFO: renamed from: l */
    private final boolean f18198l;
    private final JSBundleLoader mBundleLoader;

    /* JADX INFO: renamed from: n */
    private volatile ReactContext f18200n;

    /* JADX INFO: renamed from: o */
    private final Context f18201o;

    /* JADX INFO: renamed from: p */
    private InterfaceC2147a f18202p;

    /* JADX INFO: renamed from: q */
    private Activity f18203q;

    /* JADX INFO: renamed from: v */
    private final ComponentCallbacks2C4676h f18208v;

    /* JADX INFO: renamed from: w */
    private final JSExceptionHandler f18209w;

    /* JADX INFO: renamed from: x */
    private final UIManagerProvider f18210x;

    /* JADX INFO: renamed from: y */
    private final AbstractC4489P.a f18211y;

    /* JADX INFO: renamed from: a */
    private final Set f18187a = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: f */
    private Collection f18192f = null;

    /* JADX INFO: renamed from: m */
    private final Object f18199m = new Object();

    /* JADX INFO: renamed from: r */
    private final Collection f18204r = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: s */
    private volatile boolean f18205s = false;

    /* JADX INFO: renamed from: t */
    private volatile Boolean f18206t = Boolean.FALSE;

    /* JADX INFO: renamed from: u */
    private final Object f18207u = new Object();

    /* JADX INFO: renamed from: z */
    private boolean f18212z = true;

    /* JADX INFO: renamed from: A */
    private volatile boolean f18186A = false;

    /* JADX INFO: renamed from: com.facebook.react.G$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements InterfaceC0147h {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void m20045c(boolean z10) {
            if (C4480G.this.f18186A) {
                return;
            }
            if (z10) {
                C4480G.this.f18195i.mo603r();
            } else if (!C4480G.this.f18195i.mo582C() || C4480G.this.f18212z) {
                C4480G.this.m19998c0();
            } else {
                C4480G.this.m19993W();
            }
        }

        @Override // p016B3.InterfaceC0147h
        /* JADX INFO: renamed from: a */
        public void mo613a(final boolean z10) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.H
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18219a.m20045c(z10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.facebook.react.G$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class d {

        /* JADX INFO: renamed from: a */
        private final JavaScriptExecutorFactory f18217a;

        /* JADX INFO: renamed from: b */
        private final JSBundleLoader f18218b;

        public d(JavaScriptExecutorFactory javaScriptExecutorFactory, JSBundleLoader jSBundleLoader) {
            this.f18217a = (JavaScriptExecutorFactory) AbstractC6007a.m25537c(javaScriptExecutorFactory);
            this.f18218b = (JSBundleLoader) AbstractC6007a.m25537c(jSBundleLoader);
        }

        /* JADX INFO: renamed from: a */
        public JSBundleLoader m20046a() {
            return this.f18218b;
        }

        /* JADX INFO: renamed from: b */
        public JavaScriptExecutorFactory m20047b() {
            return this.f18217a;
        }
    }

    static {
        C9228b.m39638a("ReactInstanceManager", EnumC9227a.WARNING);
        f18185B = C4480G.class.getSimpleName();
    }

    C4480G(Context context, Activity activity, InterfaceC2147a interfaceC2147a, JavaScriptExecutorFactory javaScriptExecutorFactory, JSBundleLoader jSBundleLoader, String str, List list, boolean z10, InterfaceC4591b0 interfaceC4591b0, boolean z11, boolean z12, LifecycleState lifecycleState, JSExceptionHandler jSExceptionHandler, InterfaceC0149j interfaceC0149j, boolean z13, InterfaceC0142c interfaceC0142c, int i10, int i11, UIManagerProvider uIManagerProvider, Map map, AbstractC4489P.a aVar, InterfaceC9042h interfaceC9042h, InterfaceC0143d interfaceC0143d, InterfaceC1036b interfaceC1036b, InterfaceC0148i interfaceC0148i) {
        AbstractC1026a.m3951b(f18185B, "ReactInstanceManager.ctor()");
        m19983D(context);
        C4842e.m21125g(context);
        this.f18201o = context;
        this.f18203q = activity;
        this.f18202p = interfaceC2147a;
        this.f18191e = javaScriptExecutorFactory;
        this.mBundleLoader = jSBundleLoader;
        this.f18193g = str;
        ArrayList arrayList = new ArrayList();
        this.f18194h = arrayList;
        this.f18196j = z10;
        this.f18197k = z11;
        this.f18198l = z12;
        C9295a.m39818b(0L, "ReactInstanceManager.initDevSupportManager");
        InterfaceC0145f interfaceC0145fMo20348a = interfaceC4591b0.mo20348a(context, m20019u(), str, z10, interfaceC0149j, interfaceC0142c, i10, map, interfaceC9042h, interfaceC0143d, interfaceC0148i);
        this.f18195i = interfaceC0145fMo20348a;
        C9295a.m39822f(0L);
        this.f18188b = lifecycleState;
        this.f18208v = new ComponentCallbacks2C4676h(context);
        this.f18209w = jSExceptionHandler;
        this.f18211y = aVar;
        synchronized (arrayList) {
            try {
                C2469c.m9522a().mo9521c(C2637a.f9345d, "RNCore: Use Split Packages");
                if (z10) {
                    arrayList.add(new C4646e());
                }
                arrayList.addAll(list);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f18210x = uIManagerProvider;
        C4713b.m20630i(interfaceC1036b != null ? interfaceC1036b : C1035a.m4005b());
        if (z10) {
            interfaceC0145fMo20348a.mo581B();
        }
        throw new UnsupportedOperationException("ReactInstanceManager.createReactContext is unsupported.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public JavaScriptExecutorFactory m19982B() {
        return this.f18191e;
    }

    /* JADX INFO: renamed from: D */
    static void m19983D(Context context) {
        SoLoader.m22120m(context, false);
    }

    /* JADX INFO: renamed from: E */
    private void m19984E() {
        UiThreadUtil.assertOnUiThread();
        InterfaceC2147a interfaceC2147a = this.f18202p;
        if (interfaceC2147a != null) {
            interfaceC2147a.mo8222a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public /* synthetic */ void m19985F() {
        d dVar = this.f18189c;
        if (dVar != null) {
            m20003f0(dVar);
            this.f18189c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public /* synthetic */ void m19986G(ReactApplicationContext reactApplicationContext) {
        try {
            m20005g0(reactApplicationContext);
        } catch (Exception e10) {
            this.f18195i.handleException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public /* synthetic */ void m19987H(d dVar) {
        ReactMarker.logMarker(ReactMarkerConstants.REACT_CONTEXT_THREAD_END);
        synchronized (this.f18207u) {
            while (this.f18206t.booleanValue()) {
                try {
                    this.f18207u.wait();
                } catch (InterruptedException unused) {
                }
            }
        }
        this.f18205s = true;
        try {
            Process.setThreadPriority(-4);
            ReactMarker.logMarker(ReactMarkerConstants.VM_INIT);
            final ReactApplicationContext reactApplicationContextM20020v = m20020v(dVar.m20047b().create(), dVar.m20046a());
            try {
                this.f18190d = null;
                ReactMarker.logMarker(ReactMarkerConstants.PRE_SETUP_REACT_CONTEXT_START);
                Runnable runnable = new Runnable() { // from class: com.facebook.react.B
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18179a.m19985F();
                    }
                };
                reactApplicationContextM20020v.runOnNativeModulesQueueThread(new Runnable() { // from class: com.facebook.react.C
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18180a.m19986G(reactApplicationContextM20020v);
                    }
                });
                UiThreadUtil.runOnUiThread(runnable);
            } catch (Exception e10) {
                this.f18195i.handleException(e10);
            }
        } catch (Exception e11) {
            this.f18205s = false;
            this.f18190d = null;
            this.f18195i.handleException(e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public /* synthetic */ void m19988I(InterfaceC5017y[] interfaceC5017yArr, ReactApplicationContext reactApplicationContext) {
        m19989J();
        for (InterfaceC5017y interfaceC5017y : interfaceC5017yArr) {
            if (interfaceC5017y != null) {
                interfaceC5017y.mo20554a(reactApplicationContext);
            }
        }
    }

    /* JADX INFO: renamed from: J */
    private synchronized void m19989J() {
        if (this.f18188b == LifecycleState.RESUMED) {
            m19992M(true);
        }
    }

    /* JADX INFO: renamed from: K */
    private synchronized void m19990K() {
        try {
            ReactContext reactContextM20043z = m20043z();
            if (reactContextM20043z != null) {
                if (this.f18188b == LifecycleState.RESUMED) {
                    reactContextM20043z.onHostPause();
                    this.f18188b = LifecycleState.BEFORE_RESUME;
                }
                if (this.f18188b == LifecycleState.BEFORE_RESUME) {
                    reactContextM20043z.onHostDestroy(this.f18198l);
                }
            }
            this.f18188b = LifecycleState.BEFORE_CREATE;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: L */
    private synchronized void m19991L() {
        try {
            ReactContext reactContextM20043z = m20043z();
            if (reactContextM20043z != null) {
                if (this.f18188b == LifecycleState.BEFORE_CREATE) {
                    reactContextM20043z.onHostResume(this.f18203q);
                    reactContextM20043z.onHostPause();
                } else if (this.f18188b == LifecycleState.RESUMED) {
                    reactContextM20043z.onHostPause();
                }
            }
            this.f18188b = LifecycleState.BEFORE_RESUME;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: M */
    private synchronized void m19992M(boolean z10) {
        try {
            ReactContext reactContextM20043z = m20043z();
            if (reactContextM20043z != null && (z10 || this.f18188b == LifecycleState.BEFORE_RESUME || this.f18188b == LifecycleState.BEFORE_CREATE)) {
                reactContextM20043z.onHostResume(this.f18203q);
            }
            this.f18188b = LifecycleState.RESUMED;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public void m19993W() {
        AbstractC1026a.m3951b("ReactNative", "ReactInstanceManager.onJSBundleLoadedFromServer()");
        m19996b0(this.f18191e, JSBundleLoader.createCachedBundleFromNetworkLoader(this.f18195i.mo608w(), this.f18195i.mo596k()));
    }

    /* JADX INFO: renamed from: b0 */
    private void m19996b0(JavaScriptExecutorFactory javaScriptExecutorFactory, JSBundleLoader jSBundleLoader) {
        AbstractC1026a.m3951b("ReactNative", "ReactInstanceManager.recreateReactContextInBackground()");
        UiThreadUtil.assertOnUiThread();
        d dVar = new d(javaScriptExecutorFactory, jSBundleLoader);
        if (this.f18190d == null) {
            m20003f0(dVar);
        } else {
            this.f18189c = dVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public void m19998c0() {
        AbstractC1026a.m3951b(f18185B, "ReactInstanceManager.recreateReactContextInBackgroundFromBundleLoader()");
        C2469c.m9522a().mo9521c(C2637a.f9345d, "RNCore: load from BundleLoader");
        m19996b0(this.f18191e, this.mBundleLoader);
    }

    /* JADX INFO: renamed from: d0 */
    private void m20000d0() {
        AbstractC1026a.m3951b(f18185B, "ReactInstanceManager.recreateReactContextInBackgroundInner()");
        C2469c.m9522a().mo9521c(C2637a.f9345d, "RNCore: recreateReactContextInBackground");
        UiThreadUtil.assertOnUiThread();
        if (!this.f18196j || this.f18193g == null || C9295a.m39823g(0L)) {
            m19998c0();
        } else if (this.mBundleLoader == null) {
            this.f18195i.mo603r();
        } else {
            this.f18195i.mo609x(new b());
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m20001e(int i10, InterfaceC4811J interfaceC4811J) {
        C9295a.m39821e(0L, "pre_rootView.onAttachedToReactInstance", i10);
        interfaceC4811J.mo20097b(101);
    }

    /* JADX INFO: renamed from: f0 */
    private void m20003f0(final d dVar) {
        AbstractC1026a.m3951b("ReactNative", "ReactInstanceManager.runCreateReactContextOnNewThread()");
        UiThreadUtil.assertOnUiThread();
        AbstractC6007a.m25536b(!this.f18186A, "Cannot create a new React context on an invalidated ReactInstanceManager");
        ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGE_LOADING_START);
        synchronized (this.f18187a) {
            synchronized (this.f18199m) {
                try {
                    if (this.f18200n != null) {
                        m20008i0(this.f18200n);
                        this.f18200n = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f18190d = new Thread(null, new Runnable() { // from class: com.facebook.react.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f20031a.m19987H(dVar);
            }
        }, "create_react_context");
        ReactMarker.logMarker(ReactMarkerConstants.REACT_CONTEXT_THREAD_START);
        this.f18190d.start();
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m20004g() {
        Process.setThreadPriority(0);
        ReactMarker.logMarker(ReactMarkerConstants.CHANGE_THREAD_PRIORITY, "js_default");
    }

    /* JADX INFO: renamed from: g0 */
    private void m20005g0(final ReactApplicationContext reactApplicationContext) {
        AbstractC1026a.m3951b("ReactNative", "ReactInstanceManager.setupReactContext()");
        ReactMarker.logMarker(ReactMarkerConstants.PRE_SETUP_REACT_CONTEXT_END);
        ReactMarker.logMarker(ReactMarkerConstants.SETUP_REACT_CONTEXT_START);
        C9295a.m39818b(0L, "setupReactContext");
        synchronized (this.f18187a) {
            try {
                synchronized (this.f18199m) {
                    this.f18200n = (ReactContext) AbstractC6007a.m25537c(reactApplicationContext);
                }
                CatalystInstance catalystInstance = (CatalystInstance) AbstractC6007a.m25537c(reactApplicationContext.getCatalystInstance());
                catalystInstance.initialize();
                this.f18195i.mo602q(reactApplicationContext);
                this.f18208v.m20556a(catalystInstance);
                ReactMarker.logMarker(ReactMarkerConstants.ATTACH_MEASURED_ROOT_VIEWS_START);
                Iterator it = this.f18187a.iterator();
                while (it.hasNext()) {
                    m20016r((InterfaceC4811J) it.next());
                }
                ReactMarker.logMarker(ReactMarkerConstants.ATTACH_MEASURED_ROOT_VIEWS_END);
            } catch (Throwable th) {
                throw th;
            }
        }
        final InterfaceC5017y[] interfaceC5017yArr = (InterfaceC5017y[]) this.f18204r.toArray(new InterfaceC5017y[this.f18204r.size()]);
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.D
            @Override // java.lang.Runnable
            public final void run() {
                this.f18182a.m19988I(interfaceC5017yArr, reactApplicationContext);
            }
        });
        reactApplicationContext.runOnJSQueueThread(new Runnable() { // from class: com.facebook.react.E
            @Override // java.lang.Runnable
            public final void run() {
                C4480G.m20004g();
            }
        });
        reactApplicationContext.runOnNativeModulesQueueThread(new Runnable() { // from class: com.facebook.react.F
            @Override // java.lang.Runnable
            public final void run() {
                Process.setThreadPriority(0);
            }
        });
        C9295a.m39822f(0L);
        ReactMarker.logMarker(ReactMarkerConstants.SETUP_REACT_CONTEXT_END);
        ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGE_LOADING_END);
    }

    /* JADX INFO: renamed from: i0 */
    private void m20008i0(ReactContext reactContext) {
        AbstractC1026a.m3951b("ReactNative", "ReactInstanceManager.tearDownReactContext()");
        UiThreadUtil.assertOnUiThread();
        if (this.f18188b == LifecycleState.RESUMED) {
            reactContext.onHostPause();
        }
        synchronized (this.f18187a) {
            try {
                Iterator it = this.f18187a.iterator();
                while (it.hasNext()) {
                    m20021y((InterfaceC4811J) it.next(), reactContext);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f18208v.m20558d(reactContext.getCatalystInstance());
        reactContext.destroy();
        this.f18195i.mo585F(reactContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public void m20010j0() {
        ReactContext reactContextM20043z = m20043z();
        if (reactContextM20043z == null || !reactContextM20043z.hasActiveReactInstance()) {
            ReactSoftExceptionLogger.logSoftException(f18185B, new ReactNoCrashSoftException("Cannot toggleElementInspector, CatalystInstance not available"));
        } else {
            reactContextM20043z.emitDeviceEvent("toggleElementInspector");
        }
    }

    /* JADX INFO: renamed from: r */
    private void m20016r(final InterfaceC4811J interfaceC4811J) {
        AbstractC1026a.m3951b("ReactNative", "ReactInstanceManager.attachRootViewToInstance()");
        if (interfaceC4811J.getState().compareAndSet(0, 1)) {
            C9295a.m39818b(0L, "attachRootViewToInstance");
            UIManager uIManagerM21114g = C4837b0.m21114g(this.f18200n, 2);
            if (uIManagerM21114g == null) {
                throw new IllegalStateException("Unable to attach a rootView to ReactInstance when UIManager is not properly initialized.");
            }
            Bundle appProperties = interfaceC4811J.getAppProperties();
            final int iStartSurface = uIManagerM21114g.startSurface(interfaceC4811J.getRootViewGroup(), interfaceC4811J.getJSModuleName(), appProperties == null ? new WritableNativeMap() : Arguments.fromBundle(appProperties), interfaceC4811J.getWidthMeasureSpec(), interfaceC4811J.getHeightMeasureSpec());
            interfaceC4811J.setShouldLogContentAppeared(true);
            C9295a.m39817a(0L, "pre_rootView.onAttachedToReactInstance", iStartSurface);
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.A
                @Override // java.lang.Runnable
                public final void run() {
                    C4480G.m20001e(iStartSurface, interfaceC4811J);
                }
            });
            C9295a.m39822f(0L);
        }
    }

    /* JADX INFO: renamed from: s */
    public static C4482I m20017s() {
        return new C4482I();
    }

    /* JADX INFO: renamed from: t */
    private void m20018t(InterfaceC4811J interfaceC4811J) {
        UiThreadUtil.assertOnUiThread();
        interfaceC4811J.getState().compareAndSet(1, 0);
        ViewGroup rootViewGroup = interfaceC4811J.getRootViewGroup();
        rootViewGroup.removeAllViews();
        rootViewGroup.setId(-1);
    }

    /* JADX INFO: renamed from: u */
    private InterfaceC4637v0 m20019u() {
        return new a();
    }

    /* JADX INFO: renamed from: v */
    private ReactApplicationContext m20020v(JavaScriptExecutor javaScriptExecutor, JSBundleLoader jSBundleLoader) {
        throw new UnsupportedOperationException("ReactInstanceManager.createReactContext is unsupported. CatalystInstanceImpl has been removed.");
    }

    /* JADX INFO: renamed from: y */
    private void m20021y(InterfaceC4811J interfaceC4811J, ReactContext reactContext) {
        AbstractC1026a.m3951b("ReactNative", "ReactInstanceManager.detachRootViewFromInstance()");
        UiThreadUtil.assertOnUiThread();
        if (interfaceC4811J.getState().compareAndSet(1, 0)) {
            int rootViewTag = interfaceC4811J.getRootViewTag();
            if (rootViewTag != -1) {
                UIManager uIManagerM21114g = C4837b0.m21114g(reactContext, 2);
                if (uIManagerM21114g != null) {
                    uIManagerM21114g.stopSurface(rootViewTag);
                } else {
                    AbstractC1026a.m3944F("ReactNative", "Failed to stop surface, UIManager has already gone away");
                }
            } else {
                ReactSoftExceptionLogger.logSoftException(f18185B, new RuntimeException("detachRootViewFromInstance called with ReactRootView with invalid id"));
            }
            m20018t(interfaceC4811J);
        }
    }

    /* JADX INFO: renamed from: A */
    public InterfaceC0145f m20022A() {
        return this.f18195i;
    }

    /* JADX INFO: renamed from: C */
    public LifecycleState m20023C() {
        return this.f18188b;
    }

    /* JADX INFO: renamed from: N */
    public void m20024N(Activity activity, int i10, int i11, Intent intent) {
        ReactContext reactContextM20043z = m20043z();
        if (reactContextM20043z != null) {
            reactContextM20043z.onActivityResult(activity, i10, i11, intent);
        }
    }

    /* JADX INFO: renamed from: O */
    public void m20025O() {
        UiThreadUtil.assertOnUiThread();
        ReactContext reactContext = this.f18200n;
        if (reactContext == null) {
            AbstractC1026a.m3944F(f18185B, "Instance detached from instance manager");
            m19984E();
        } else {
            DeviceEventManagerModule deviceEventManagerModule = (DeviceEventManagerModule) reactContext.getNativeModule(DeviceEventManagerModule.class);
            if (deviceEventManagerModule != null) {
                deviceEventManagerModule.emitHardwareBackPressed();
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public void m20026P(Context context, Configuration configuration) {
        AppearanceModule appearanceModule;
        UiThreadUtil.assertOnUiThread();
        ReactContext reactContextM20043z = m20043z();
        if (reactContextM20043z == null || (appearanceModule = (AppearanceModule) reactContextM20043z.getNativeModule(AppearanceModule.class)) == null) {
            return;
        }
        appearanceModule.onConfigurationChanged(context);
    }

    /* JADX INFO: renamed from: Q */
    public void m20027Q() {
        UiThreadUtil.assertOnUiThread();
        if (this.f18196j) {
            this.f18195i.mo605t(false);
        }
        m19990K();
        if (this.f18198l) {
            return;
        }
        this.f18203q = null;
    }

    /* JADX INFO: renamed from: R */
    public void m20028R(Activity activity) {
        if (activity == this.f18203q) {
            m20027Q();
        }
    }

    /* JADX INFO: renamed from: S */
    public void m20029S() {
        UiThreadUtil.assertOnUiThread();
        this.f18202p = null;
        if (this.f18196j) {
            this.f18195i.mo605t(false);
        }
        m19991L();
    }

    /* JADX INFO: renamed from: T */
    public void m20030T(Activity activity) {
        if (this.f18197k) {
            if (this.f18203q == null) {
                AbstractC1026a.m3959j(f18185B, "ReactInstanceManager.onHostPause called with null activity");
                for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                    AbstractC1026a.m3959j(f18185B, stackTraceElement.toString());
                }
            }
            AbstractC6007a.m25535a(this.f18203q != null);
        }
        Activity activity2 = this.f18203q;
        if (activity2 != null && activity != activity2) {
            String str = f18185B;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Pausing an activity that is not the current activity, this is incorrect! Current activity: ");
            sb2.append(this.f18203q.getClass().getSimpleName());
            sb2.append(" Paused activity: ");
            sb2.append(activity == null ? "null" : activity.getClass().getSimpleName());
            AbstractC1026a.m3944F(str, sb2.toString());
        }
        m20029S();
    }

    /* JADX INFO: renamed from: U */
    public void m20031U(Activity activity) {
        UiThreadUtil.assertOnUiThread();
        this.f18203q = activity;
        if (this.f18196j) {
            if (activity != null) {
                View decorView = activity.getWindow().getDecorView();
                if (AbstractC1618W.m6074N(decorView)) {
                    this.f18195i.mo605t(true);
                } else {
                    decorView.addOnAttachStateChangeListener(new c(decorView));
                }
            } else if (!this.f18197k) {
                this.f18195i.mo605t(true);
            }
        }
        m19992M(false);
    }

    /* JADX INFO: renamed from: V */
    public void m20032V(Activity activity, InterfaceC2147a interfaceC2147a) {
        UiThreadUtil.assertOnUiThread();
        this.f18202p = interfaceC2147a;
        m20031U(activity);
    }

    /* JADX INFO: renamed from: X */
    public void m20033X(Intent intent) {
        DeviceEventManagerModule deviceEventManagerModule;
        UiThreadUtil.assertOnUiThread();
        ReactContext reactContextM20043z = m20043z();
        if (reactContextM20043z == null) {
            AbstractC1026a.m3944F(f18185B, "Instance detached from instance manager");
            return;
        }
        String action = intent.getAction();
        Uri data = intent.getData();
        if (data != null && (("android.intent.action.VIEW".equals(action) || "android.nfc.action.NDEF_DISCOVERED".equals(action)) && (deviceEventManagerModule = (DeviceEventManagerModule) reactContextM20043z.getNativeModule(DeviceEventManagerModule.class)) != null)) {
            deviceEventManagerModule.emitNewIntentReceived(data);
        }
        reactContextM20043z.onNewIntent(this.f18203q, intent);
    }

    /* JADX INFO: renamed from: Y */
    public void m20034Y(Activity activity) {
        Activity activity2 = this.f18203q;
        if (activity2 == null || activity != activity2) {
            return;
        }
        UiThreadUtil.assertOnUiThread();
        ReactContext reactContextM20043z = m20043z();
        if (reactContextM20043z != null) {
            reactContextM20043z.onUserLeaveHint(activity);
        }
    }

    /* JADX INFO: renamed from: Z */
    public void m20035Z(boolean z10) {
        UiThreadUtil.assertOnUiThread();
        ReactContext reactContextM20043z = m20043z();
        if (reactContextM20043z != null) {
            reactContextM20043z.onWindowFocusChange(z10);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public void m20036a0() {
        AbstractC6007a.m25536b(this.f18205s, "recreateReactContextInBackground should only be called after the initial createReactContextInBackground call.");
        m20000d0();
    }

    /* JADX INFO: renamed from: e0 */
    public void m20037e0(InterfaceC5017y interfaceC5017y) {
        this.f18204r.remove(interfaceC5017y);
    }

    /* JADX INFO: renamed from: h0 */
    public void m20038h0() {
        UiThreadUtil.assertOnUiThread();
        this.f18195i.mo584E();
    }

    /* JADX INFO: renamed from: p */
    public void m20039p(InterfaceC5017y interfaceC5017y) {
        this.f18204r.add(interfaceC5017y);
    }

    /* JADX INFO: renamed from: q */
    public void m20040q(InterfaceC4811J interfaceC4811J) {
        UiThreadUtil.assertOnUiThread();
        synchronized (this.f18187a) {
            try {
                if (this.f18187a.add(interfaceC4811J)) {
                    m20018t(interfaceC4811J);
                } else {
                    AbstractC1026a.m3959j("ReactNative", "ReactRoot was attached multiple times");
                }
                ReactContext reactContextM20043z = m20043z();
                if (this.f18190d == null && reactContextM20043z != null) {
                    m20016r(interfaceC4811J);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public void m20041w() {
        AbstractC1026a.m3951b(f18185B, "ReactInstanceManager.createReactContextInBackground()");
        UiThreadUtil.assertOnUiThread();
        if (this.f18205s) {
            return;
        }
        this.f18205s = true;
        m20000d0();
    }

    /* JADX INFO: renamed from: x */
    public void m20042x(InterfaceC4811J interfaceC4811J) {
        ReactContext reactContext;
        UiThreadUtil.assertOnUiThread();
        if (this.f18187a.remove(interfaceC4811J) && (reactContext = this.f18200n) != null && reactContext.hasActiveReactInstance()) {
            m20021y(interfaceC4811J, reactContext);
        }
    }

    /* JADX INFO: renamed from: z */
    public ReactContext m20043z() {
        ReactContext reactContext;
        synchronized (this.f18199m) {
            reactContext = this.f18200n;
        }
        return reactContext;
    }

    /* JADX INFO: renamed from: com.facebook.react.G$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC4637v0 {
        a() {
        }

        @Override // com.facebook.react.devsupport.InterfaceC4637v0, p028C3.InterfaceC0284a
        /* JADX INFO: renamed from: a */
        public Activity mo1099a() {
            return C4480G.this.f18203q;
        }

        @Override // com.facebook.react.devsupport.InterfaceC4637v0
        /* JADX INFO: renamed from: b */
        public View mo11444b(String str) {
            Activity activityMo1099a = mo1099a();
            if (activityMo1099a == null) {
                return null;
            }
            C4490Q c4490q = new C4490Q(activityMo1099a);
            c4490q.setIsFabric(C1219i.m4570b());
            c4490q.m20102v(C4480G.this, str, new Bundle());
            return c4490q;
        }

        @Override // com.facebook.react.devsupport.InterfaceC4637v0
        /* JADX INFO: renamed from: e */
        public JavaScriptExecutorFactory mo11446e() {
            return C4480G.this.m19982B();
        }

        @Override // com.facebook.react.devsupport.InterfaceC4637v0
        /* JADX INFO: renamed from: f */
        public void mo11447f(View view) {
            if (view instanceof C4490Q) {
                ((C4490Q) view).m20103w();
            }
        }

        @Override // com.facebook.react.devsupport.InterfaceC4637v0
        /* JADX INFO: renamed from: i */
        public void mo11448i() {
            C4480G.this.m20010j0();
        }

        @Override // com.facebook.react.devsupport.InterfaceC4637v0
        /* JADX INFO: renamed from: c */
        public void mo11445c(String str) {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.G$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f18215a;

        c(View view) {
            this.f18215a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f18215a.removeOnAttachStateChangeListener(this);
            C4480G.this.f18195i.mo605t(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
