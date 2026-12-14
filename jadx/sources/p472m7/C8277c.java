package p472m7;

import expo.modules.kotlin.jni.JNIDeallocator;
import expo.modules.kotlin.jni.JSIContext;
import expo.modules.kotlin.jni.WorkletRuntimeInstaller;
import expo.modules.kotlin.jni.worklets.WorkletNativeRuntime;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p067F6.C0621d;
import p259V6.AbstractC2678f;
import p259V6.AbstractC2697y;
import p259V6.C2676d;
import p496o7.C8477b;
import p496o7.C8480e;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: m7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8277c extends AbstractC8276b {

    /* JADX INFO: renamed from: a */
    private final WeakReference f31309a;

    /* JADX INFO: renamed from: b */
    public JSIContext f31310b;

    /* JADX INFO: renamed from: c */
    private WorkletNativeRuntime f31311c;

    /* JADX INFO: renamed from: d */
    private final WeakReference f31312d;

    /* JADX INFO: renamed from: e */
    private final C8480e f31313e;

    /* JADX INFO: renamed from: f */
    private final C8477b f31314f;

    /* JADX INFO: renamed from: g */
    private final JNIDeallocator f31315g;

    public C8277c(C2676d appContext, WeakReference reactContextHolder) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(reactContextHolder, "reactContextHolder");
        this.f31309a = reactContextHolder;
        this.f31312d = AbstractC2697y.m10453a(appContext);
        this.f31313e = new C8480e(this);
        this.f31314f = new C8477b();
        this.f31315g = new JNIDeallocator(false, 1, null);
    }

    /* JADX INFO: renamed from: i */
    private final boolean m35380i() {
        return this.f31310b != null;
    }

    @Override // p472m7.AbstractC8276b
    /* JADX INFO: renamed from: a */
    public C2676d mo35367a() {
        return (C2676d) this.f31312d.get();
    }

    @Override // p472m7.AbstractC8276b
    /* JADX INFO: renamed from: b */
    public C8477b mo35368b() {
        return this.f31314f;
    }

    @Override // p472m7.AbstractC8276b
    /* JADX INFO: renamed from: d */
    public JSIContext mo35370d() {
        JSIContext jSIContext = this.f31310b;
        if (jSIContext != null) {
            return jSIContext;
        }
        Intrinsics.m34635t("jsiContext");
        return null;
    }

    @Override // p472m7.AbstractC8276b
    /* JADX INFO: renamed from: e */
    public C8480e mo35371e() {
        return this.f31313e;
    }

    /* JADX INFO: renamed from: f */
    public void m35381f() {
        mo35369c().m26865g();
    }

    @Override // p472m7.AbstractC8276b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public JNIDeallocator mo35369c() {
        return this.f31315g;
    }

    /* JADX INFO: renamed from: h */
    public final void m35383h(long j10) {
        synchronized (this) {
            if (m35380i()) {
                C0621d.m2547i(AbstractC2678f.m10379a(), "⚠️ JSI interop was already installed", null, 2, null);
                return;
            }
            AbstractC9476a.m40298b("[ExpoModulesCore] " + (this + ".install on runtime " + j10));
            try {
                m35385k(new WorkletNativeRuntime(j10));
                m35384j(new WorkletRuntimeInstaller(this).m26906a(j10));
                mo35370d().installModuleClasses();
                AbstractC2678f.m10379a().m2550d("✅ JSI interop was installed");
                Unit unit = Unit.f30640a;
                AbstractC9476a.m40300d();
            } catch (Throwable th) {
                AbstractC9476a.m40300d();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m35384j(JSIContext jSIContext) {
        Intrinsics.checkNotNullParameter(jSIContext, "<set-?>");
        this.f31310b = jSIContext;
    }

    /* JADX INFO: renamed from: k */
    public final void m35385k(WorkletNativeRuntime workletNativeRuntime) {
        this.f31311c = workletNativeRuntime;
    }
}
