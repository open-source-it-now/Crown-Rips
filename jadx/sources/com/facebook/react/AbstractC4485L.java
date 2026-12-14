package com.facebook.react;

import android.app.Application;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.InterfaceC4591b0;
import java.util.Iterator;
import java.util.List;
import p016B3.InterfaceC0143d;
import p016B3.InterfaceC0148i;
import p016B3.InterfaceC0149j;
import p112J3.InterfaceC1036b;
import p353d3.AbstractC6007a;
import p555t3.InterfaceC9041g;
import p555t3.InterfaceC9042h;
import p580v3.C9228b;
import p580v3.EnumC9227a;

/* JADX INFO: renamed from: com.facebook.react.L */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4485L {

    /* JADX INFO: renamed from: a */
    private final Application f18248a;

    /* JADX INFO: renamed from: b */
    private C4480G f18249b;

    /* JADX INFO: renamed from: com.facebook.react.L$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC9042h {
        a() {
        }

        @Override // p555t3.InterfaceC9042h
        /* JADX INFO: renamed from: d */
        public InterfaceC9041g mo20078d(String str) {
            return null;
        }
    }

    static {
        C9228b.m39638a("ReactNativeHost", EnumC9227a.ERROR);
    }

    protected AbstractC4485L(Application application) {
        this.f18248a = application;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ UIManager m20071a(ReactApplicationContext reactApplicationContext) {
        return null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m20072b() {
        return false;
    }

    /* JADX INFO: renamed from: c */
    public synchronized C4480G m20073c() {
        try {
            if (this.f18249b == null) {
                ReactMarker.logMarker(ReactMarkerConstants.INIT_REACT_RUNTIME_START);
                ReactMarker.logMarker(ReactMarkerConstants.GET_REACT_INSTANCE_MANAGER_START);
                this.f18249b = createReactInstanceManager();
                ReactMarker.logMarker(ReactMarkerConstants.GET_REACT_INSTANCE_MANAGER_END);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f18249b;
    }

    protected C4480G createReactInstanceManager() {
        ReactMarker.logMarker(ReactMarkerConstants.BUILD_REACT_INSTANCE_MANAGER_START);
        C4482I baseReactInstanceManagerBuilder = getBaseReactInstanceManagerBuilder();
        ReactMarker.logMarker(ReactMarkerConstants.BUILD_REACT_INSTANCE_MANAGER_END);
        return baseReactInstanceManagerBuilder.m20050b();
    }

    /* JADX INFO: renamed from: d */
    public boolean m20074d() {
        return true;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC9042h m20075e() {
        return new a();
    }

    /* JADX INFO: renamed from: f */
    public abstract boolean m20076f();

    /* JADX INFO: renamed from: g */
    public synchronized boolean m20077g() {
        return this.f18249b != null;
    }

    protected final Application getApplication() {
        return this.f18248a;
    }

    protected C4482I getBaseReactInstanceManagerBuilder() {
        C4482I c4482iM20062o = C4480G.m20017s().m20051d(this.f18248a).m20060m(getJSMainModuleName()).m20069v(m20076f()).m20055h(getDevSupportManagerFactory()).m20054g(getDevLoadingViewManager()).m20066s(m20074d()).m20067t(m20075e()).m20059l(getJSExceptionHandler()).m20062o(m20072b());
        getRedBoxHandler();
        C4482I c4482iM20063p = c4482iM20062o.m20065r(null).m20061n(getJavaScriptExecutorFactory()).m20068u(getUIManagerProvider()).m20056i(LifecycleState.BEFORE_CREATE).m20064q(getReactPackageTurboModuleManagerDelegateBuilder()).m20053f(getChoreographerProvider()).m20063p(getPausedInDebuggerOverlayManager());
        Iterator<InterfaceC4486M> it = getPackages().iterator();
        while (it.hasNext()) {
            c4482iM20063p.m20049a(it.next());
        }
        String jSBundleFile = getJSBundleFile();
        if (jSBundleFile != null) {
            c4482iM20063p.m20057j(jSBundleFile);
            return c4482iM20063p;
        }
        c4482iM20063p.m20052e((String) AbstractC6007a.m25537c(getBundleAssetName()));
        return c4482iM20063p;
    }

    protected String getBundleAssetName() {
        return "index.android.bundle";
    }

    protected InterfaceC1036b getChoreographerProvider() {
        return null;
    }

    protected InterfaceC0143d getDevLoadingViewManager() {
        return null;
    }

    protected InterfaceC4591b0 getDevSupportManagerFactory() {
        return null;
    }

    protected String getJSBundleFile() {
        return null;
    }

    protected JSExceptionHandler getJSExceptionHandler() {
        return null;
    }

    protected String getJSMainModuleName() {
        return "index.android";
    }

    protected JavaScriptExecutorFactory getJavaScriptExecutorFactory() {
        return null;
    }

    protected abstract List<InterfaceC4486M> getPackages();

    protected InterfaceC0148i getPausedInDebuggerOverlayManager() {
        return null;
    }

    protected AbstractC4489P.a getReactPackageTurboModuleManagerDelegateBuilder() {
        return null;
    }

    protected InterfaceC0149j getRedBoxHandler() {
        return null;
    }

    protected UIManagerProvider getUIManagerProvider() {
        return new UIManagerProvider() { // from class: com.facebook.react.K
            @Override // com.facebook.react.bridge.UIManagerProvider
            public final UIManager createUIManager(ReactApplicationContext reactApplicationContext) {
                return AbstractC4485L.m20071a(reactApplicationContext);
            }
        };
    }
}
