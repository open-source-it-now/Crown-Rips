package p472m7;

import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.RuntimeExecutor;
import expo.modules.kotlin.jni.JNIDeallocator;
import expo.modules.kotlin.jni.JSIContext;
import expo.modules.kotlin.jni.JavaScriptValue;
import expo.modules.kotlin.jni.MainRuntimeInstaller;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p067F6.C0621d;
import p259V6.AbstractC2678f;
import p259V6.AbstractC2697y;
import p259V6.C2676d;
import p259V6.C2688p;
import p320a7.C3226a;
import p496o7.C8477b;
import p496o7.C8480e;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: m7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8275a extends AbstractC8276b {

    /* JADX INFO: renamed from: a */
    private final WeakReference f31302a;

    /* JADX INFO: renamed from: b */
    private final WeakReference f31303b;

    /* JADX INFO: renamed from: c */
    public JSIContext f31304c;

    /* JADX INFO: renamed from: d */
    private final C2688p f31305d;

    /* JADX INFO: renamed from: e */
    private final JNIDeallocator f31306e;

    /* JADX INFO: renamed from: f */
    private final C8480e f31307f;

    /* JADX INFO: renamed from: g */
    private final C8477b f31308g;

    public C8275a(C2676d appContext, WeakReference reactContextHolder) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(reactContextHolder, "reactContextHolder");
        this.f31302a = reactContextHolder;
        WeakReference weakReferenceM10453a = AbstractC2697y.m10453a(appContext);
        this.f31303b = weakReferenceM10453a;
        C3226a c3226a = new C3226a();
        c3226a.m29578l(weakReferenceM10453a);
        this.f31305d = new C2688p(c3226a, null);
        this.f31306e = new JNIDeallocator(false, 1, null);
        this.f31307f = new C8480e(this);
        this.f31308g = new C8477b();
    }

    /* JADX INFO: renamed from: m */
    private final boolean m35366m() {
        return this.f31304c != null;
    }

    @Override // p472m7.AbstractC8276b
    /* JADX INFO: renamed from: a */
    public C2676d mo35367a() {
        return (C2676d) this.f31303b.get();
    }

    @Override // p472m7.AbstractC8276b
    /* JADX INFO: renamed from: b */
    public C8477b mo35368b() {
        return this.f31308g;
    }

    @Override // p472m7.AbstractC8276b
    /* JADX INFO: renamed from: d */
    public JSIContext mo35370d() {
        JSIContext jSIContext = this.f31304c;
        if (jSIContext != null) {
            return jSIContext;
        }
        Intrinsics.m34635t("jsiContext");
        return null;
    }

    @Override // p472m7.AbstractC8276b
    /* JADX INFO: renamed from: e */
    public C8480e mo35371e() {
        return this.f31307f;
    }

    /* JADX INFO: renamed from: f */
    public void m35372f() {
        mo35369c().m26865g();
    }

    /* JADX INFO: renamed from: g */
    public JavaScriptValue m35373g(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return mo35370d().evaluateScript(source);
    }

    /* JADX INFO: renamed from: h */
    public final C2688p m35374h() {
        return this.f31305d;
    }

    @Override // p472m7.AbstractC8276b
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public JNIDeallocator mo35369c() {
        return this.f31306e;
    }

    /* JADX INFO: renamed from: j */
    public ReactApplicationContext m35376j() {
        return (ReactApplicationContext) this.f31302a.get();
    }

    /* JADX INFO: renamed from: k */
    public final WeakReference m35377k() {
        return this.f31302a;
    }

    /* JADX INFO: renamed from: l */
    public final void m35378l() {
        JavaScriptContextHolder javaScriptContextHolder;
        synchronized (this) {
            if (m35366m()) {
                C0621d.m2547i(AbstractC2678f.m10379a(), "⚠️ JSI interop was already installed", null, 2, null);
                return;
            }
            AbstractC9476a.m40298b("[ExpoModulesCore] " + (this + ".install"));
            try {
                ReactApplicationContext reactApplicationContext = (ReactApplicationContext) m35377k().get();
                if (reactApplicationContext != null && (javaScriptContextHolder = reactApplicationContext.getJavaScriptContextHolder()) != null) {
                    Long lValueOf = Long.valueOf(javaScriptContextHolder.getContext());
                    if (lValueOf.longValue() == 0) {
                        lValueOf = null;
                    }
                    if (lValueOf == null) {
                        C0621d.m2544c(AbstractC2678f.m10379a(), "❌ Cannot install JSI interop - JS runtime pointer is null", null, 2, null);
                    } else {
                        long jLongValue = lValueOf.longValue();
                        MainRuntimeInstaller mainRuntimeInstaller = new MainRuntimeInstaller(this);
                        RuntimeExecutor runtimeExecutor = reactApplicationContext.getCatalystInstance().getRuntimeExecutor();
                        Intrinsics.m34619d(runtimeExecutor);
                        m35379n(mainRuntimeInstaller.m26900a(jLongValue, runtimeExecutor));
                        AbstractC2678f.m10379a().m2550d("✅ JSI interop was installed");
                    }
                }
            } catch (Throwable th) {
                try {
                    AbstractC2678f.m10379a().m2549b("❌ Cannot install JSI interop: " + th, th);
                } catch (Throwable th2) {
                    AbstractC9476a.m40300d();
                    throw th2;
                }
            }
            Unit unit = Unit.f30640a;
            AbstractC9476a.m40300d();
        }
    }

    /* JADX INFO: renamed from: n */
    public void m35379n(JSIContext jSIContext) {
        Intrinsics.checkNotNullParameter(jSIContext, "<set-?>");
        this.f31304c = jSIContext;
    }
}
