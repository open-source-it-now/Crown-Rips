package com.facebook.react;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.facebook.hermes.reactexecutor.HermesExecutor;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.C4632t;
import com.facebook.react.devsupport.InterfaceC4591b0;
import com.facebook.react.modules.systeminfo.C4764a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p016B3.InterfaceC0142c;
import p016B3.InterfaceC0143d;
import p016B3.InterfaceC0148i;
import p016B3.InterfaceC0149j;
import p027C2.C0283a;
import p110J1.AbstractC1026a;
import p112J3.InterfaceC1036b;
import p208R3.InterfaceC2147a;
import p555t3.InterfaceC9042h;
import p580v3.C9228b;
import p580v3.EnumC9227a;

/* JADX INFO: renamed from: com.facebook.react.I */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4482I {

    /* JADX INFO: renamed from: A */
    private static final String f18221A;

    /* JADX INFO: renamed from: z */
    private static final a f18222z = new a(null);

    /* JADX INFO: renamed from: b */
    private String f18224b;

    /* JADX INFO: renamed from: c */
    private JSBundleLoader f18225c;

    /* JADX INFO: renamed from: d */
    private String f18226d;

    /* JADX INFO: renamed from: e */
    private Application f18227e;

    /* JADX INFO: renamed from: f */
    private boolean f18228f;

    /* JADX INFO: renamed from: g */
    private InterfaceC4591b0 f18229g;

    /* JADX INFO: renamed from: h */
    private boolean f18230h;

    /* JADX INFO: renamed from: i */
    private boolean f18231i;

    /* JADX INFO: renamed from: j */
    private LifecycleState f18232j;

    /* JADX INFO: renamed from: k */
    private JSExceptionHandler f18233k;

    /* JADX INFO: renamed from: l */
    private Activity f18234l;

    /* JADX INFO: renamed from: m */
    private InterfaceC2147a f18235m;

    /* JADX INFO: renamed from: n */
    private boolean f18236n;

    /* JADX INFO: renamed from: o */
    private InterfaceC0142c f18237o;

    /* JADX INFO: renamed from: p */
    private JavaScriptExecutorFactory f18238p;

    /* JADX INFO: renamed from: s */
    private UIManagerProvider f18241s;

    /* JADX INFO: renamed from: t */
    private Map f18242t;

    /* JADX INFO: renamed from: u */
    private AbstractC4489P.a f18243u;

    /* JADX INFO: renamed from: v */
    private InterfaceC9042h f18244v;

    /* JADX INFO: renamed from: w */
    private InterfaceC0143d f18245w;

    /* JADX INFO: renamed from: x */
    private InterfaceC1036b f18246x;

    /* JADX INFO: renamed from: y */
    private InterfaceC0148i f18247y;

    /* JADX INFO: renamed from: a */
    private final List f18223a = new ArrayList();

    /* JADX INFO: renamed from: q */
    private int f18239q = 1;

    /* JADX INFO: renamed from: r */
    private int f18240r = -1;

    /* JADX INFO: renamed from: com.facebook.react.I$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        String simpleName = C4482I.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        f18221A = simpleName;
        C9228b.m39638a("ReactInstanceManagerBuilder", EnumC9227a.ERROR);
    }

    /* JADX INFO: renamed from: c */
    private final JavaScriptExecutorFactory m20048c(String str, String str2, Context context) {
        C4480G.m19983D(context);
        try {
            HermesExecutor.INSTANCE.m19395b();
            return new C0283a();
        } catch (UnsatisfiedLinkError unused) {
            AbstractC1026a.m3959j(f18221A, "Unable to load Hermes. Your application is not built correctly and will fail to execute");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C4482I m20049a(InterfaceC4486M reactPackage) {
        Intrinsics.checkNotNullParameter(reactPackage, "reactPackage");
        this.f18223a.add(reactPackage);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final C4480G m20050b() {
        Application application = this.f18227e;
        if (application == null) {
            throw new IllegalStateException("Application property has not been set with this builder");
        }
        if (this.f18232j == LifecycleState.RESUMED && this.f18234l == null) {
            throw new IllegalStateException("Activity needs to be set if initial lifecycle state is resumed");
        }
        if (!this.f18228f && this.f18224b == null && this.f18225c == null) {
            throw new IllegalStateException("JS Bundle File or Asset URL has to be provided when dev support is disabled");
        }
        if (this.f18226d == null && this.f18224b == null && this.f18225c == null) {
            throw new IllegalStateException("Either MainModulePath or JS Bundle File needs to be provided");
        }
        String packageName = application.getPackageName();
        String strM20708e = C4764a.m20708e();
        String str = this.f18224b;
        Activity activity = this.f18234l;
        InterfaceC2147a interfaceC2147a = this.f18235m;
        JavaScriptExecutorFactory javaScriptExecutorFactoryM20048c = this.f18238p;
        if (javaScriptExecutorFactoryM20048c == null) {
            Intrinsics.m34619d(packageName);
            Context applicationContext = application.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            javaScriptExecutorFactoryM20048c = m20048c(packageName, strM20708e, applicationContext);
        }
        JSBundleLoader jSBundleLoaderCreateAssetLoader = this.f18225c;
        if (jSBundleLoaderCreateAssetLoader == null && str != null) {
            jSBundleLoaderCreateAssetLoader = JSBundleLoader.INSTANCE.createAssetLoader(application, str, false);
        }
        String str2 = this.f18226d;
        JavaScriptExecutorFactory javaScriptExecutorFactory = javaScriptExecutorFactoryM20048c;
        List list = this.f18223a;
        boolean z10 = this.f18228f;
        InterfaceC4591b0 c4632t = this.f18229g;
        if (c4632t == null) {
            c4632t = new C4632t();
        }
        boolean z11 = this.f18230h;
        boolean z12 = this.f18231i;
        LifecycleState lifecycleState = this.f18232j;
        if (lifecycleState == null) {
            throw new IllegalStateException("Initial lifecycle state was not set");
        }
        return new C4480G(application, activity, interfaceC2147a, javaScriptExecutorFactory, jSBundleLoaderCreateAssetLoader, str2, list, z10, c4632t, z11, z12, lifecycleState, this.f18233k, null, this.f18236n, this.f18237o, this.f18239q, this.f18240r, this.f18241s, this.f18242t, this.f18243u, this.f18244v, this.f18245w, this.f18246x, this.f18247y);
    }

    /* JADX INFO: renamed from: d */
    public final C4482I m20051d(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.f18227e = application;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final C4482I m20052e(String str) {
        String str2;
        if (str == null) {
            str2 = null;
        } else {
            str2 = "assets://" + str;
        }
        this.f18224b = str2;
        this.f18225c = null;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final C4482I m20053f(InterfaceC1036b interfaceC1036b) {
        this.f18246x = interfaceC1036b;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final C4482I m20054g(InterfaceC0143d interfaceC0143d) {
        this.f18245w = interfaceC0143d;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final C4482I m20055h(InterfaceC4591b0 interfaceC4591b0) {
        this.f18229g = interfaceC4591b0;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final C4482I m20056i(LifecycleState initialLifecycleState) {
        Intrinsics.checkNotNullParameter(initialLifecycleState, "initialLifecycleState");
        this.f18232j = initialLifecycleState;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public final C4482I m20057j(String jsBundleFile) {
        Intrinsics.checkNotNullParameter(jsBundleFile, "jsBundleFile");
        if (!StringsKt.m35015K(jsBundleFile, "assets://", false, 2, null)) {
            return m20058k(JSBundleLoader.INSTANCE.createFileLoader(jsBundleFile));
        }
        this.f18224b = jsBundleFile;
        this.f18225c = null;
        return this;
    }

    /* JADX INFO: renamed from: k */
    public final C4482I m20058k(JSBundleLoader jsBundleLoader) {
        Intrinsics.checkNotNullParameter(jsBundleLoader, "jsBundleLoader");
        this.f18225c = jsBundleLoader;
        this.f18224b = null;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public final C4482I m20059l(JSExceptionHandler jSExceptionHandler) {
        this.f18233k = jSExceptionHandler;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public final C4482I m20060m(String jsMainModulePath) {
        Intrinsics.checkNotNullParameter(jsMainModulePath, "jsMainModulePath");
        this.f18226d = jsMainModulePath;
        return this;
    }

    /* JADX INFO: renamed from: n */
    public final C4482I m20061n(JavaScriptExecutorFactory javaScriptExecutorFactory) {
        this.f18238p = javaScriptExecutorFactory;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public final C4482I m20062o(boolean z10) {
        this.f18236n = z10;
        return this;
    }

    /* JADX INFO: renamed from: p */
    public final C4482I m20063p(InterfaceC0148i interfaceC0148i) {
        this.f18247y = interfaceC0148i;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public final C4482I m20064q(AbstractC4489P.a aVar) {
        this.f18243u = aVar;
        return this;
    }

    /* JADX INFO: renamed from: s */
    public final C4482I m20066s(boolean z10) {
        this.f18230h = z10;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public final C4482I m20067t(InterfaceC9042h interfaceC9042h) {
        this.f18244v = interfaceC9042h;
        return this;
    }

    /* JADX INFO: renamed from: u */
    public final C4482I m20068u(UIManagerProvider uIManagerProvider) {
        this.f18241s = uIManagerProvider;
        return this;
    }

    /* JADX INFO: renamed from: v */
    public final C4482I m20069v(boolean z10) {
        this.f18228f = z10;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public final C4482I m20065r(InterfaceC0149j interfaceC0149j) {
        return this;
    }
}
