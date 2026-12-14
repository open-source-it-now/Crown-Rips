package p428j1;

import android.app.Activity;
import com.facebook.C4322M;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6105A;
import p366e3.C6124U;
import p366e3.C6132b;
import p366e3.C6153w;
import p430j3.C7754a;

/* JADX INFO: renamed from: j1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C7744b {

    /* JADX INFO: renamed from: a */
    public static final C7744b f30035a = new C7744b();

    /* JADX INFO: renamed from: b */
    private static final String f30036b = C7744b.class.getCanonicalName();

    /* JADX INFO: renamed from: c */
    private static boolean f30037c;

    private C7744b() {
    }

    /* JADX INFO: renamed from: b */
    public static final void m33719b() {
        try {
            if (C7754a.m33777c(C7744b.class)) {
                return;
            }
            try {
                C4322M.m19022u().execute(new Runnable() { // from class: j1.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        C7744b.m33720c();
                    }
                });
            } catch (Exception e10) {
                C6124U.m26103k0(f30036b, e10);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C7744b.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m33720c() {
        if (C7754a.m33777c(C7744b.class)) {
            return;
        }
        try {
            if (C6132b.f23234f.m26230h(C4322M.m19014m())) {
                return;
            }
            f30035a.m33722e();
            f30037c = true;
        } catch (Throwable th) {
            C7754a.m33776b(th, C7744b.class);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m33721d(Activity activity) {
        if (C7754a.m33777c(C7744b.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                if (f30037c && !C7746d.f30039d.m33735c().isEmpty()) {
                    ViewTreeObserverOnGlobalFocusChangeListenerC7748f.f30046e.m33749e(activity);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C7744b.class);
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m33722e() {
        String strM26353q;
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C6153w c6153wM25914v = C6105A.m25914v(C4322M.m19015n(), false);
            if (c6153wM25914v == null || (strM26353q = c6153wM25914v.m26353q()) == null) {
                return;
            }
            C7746d.f30039d.m33736d(strM26353q);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }
}
