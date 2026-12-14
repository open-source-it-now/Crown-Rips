package p542s1;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C8009E;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6149s;
import p430j3.C7754a;
import p553t1.C9028e;

/* JADX INFO: renamed from: s1.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8914h {

    /* JADX INFO: renamed from: a */
    public static final C8914h f33333a = new C8914h();

    /* JADX INFO: renamed from: b */
    private static final AtomicBoolean f33334b = new AtomicBoolean(false);

    private C8914h() {
    }

    /* JADX INFO: renamed from: d */
    private final void m38079d(C8927u.a aVar, String str) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            boolean zM38174e = C8924r.m38174e();
            if (zM38174e) {
                C8924r.m38176g();
            }
            if (aVar == C8927u.a.V2_V4) {
                C8918l.b bVar = C8918l.f33342q;
                C8924r.m38173d(bVar.m38107c(), bVar.m38109e(), false, str, aVar, zM38174e);
                C8924r.m38173d(bVar.m38110f(), bVar.m38109e(), true, str, aVar, zM38174e);
                bVar.m38107c().clear();
                bVar.m38110f().clear();
            } else {
                C8921o.a aVar2 = C8921o.f33378N;
                C8924r.m38173d(aVar2.m38143c(), aVar2.m38145e(), false, str, aVar, zM38174e);
                C8924r.m38173d(aVar2.m38146f(), aVar2.m38145e(), true, str, aVar, zM38174e);
                aVar2.m38143c().clear();
                aVar2.m38146f().clear();
            }
            if (zM38174e) {
                C8924r.m38177h();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final synchronized void m38080e(final Context context, final C8927u.a billingClientVersion) {
        if (C7754a.m33777c(C8914h.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(billingClientVersion, "billingClientVersion");
            AtomicBoolean atomicBoolean = f33334b;
            if (atomicBoolean.get()) {
                return;
            }
            final C8009E c8009e = new C8009E();
            C8927u.a aVar = C8927u.a.V2_V4;
            if (billingClientVersion == aVar) {
                c8009e.f30725a = C8918l.f33342q.m38108d(context);
            } else if (billingClientVersion == C8927u.a.V5_V7) {
                c8009e.f30725a = C8921o.f33378N.m38144d(context);
            }
            if (c8009e.f30725a == null) {
                atomicBoolean.set(true);
                return;
            }
            if (!C6149s.m26313g(C6149s.b.AndroidIAPSubscriptionAutoLogging) || (C9028e.m38693d() && billingClientVersion != aVar)) {
                ((InterfaceC8915i) c8009e.f30725a).mo38084a(C8927u.b.INAPP, new Runnable() { // from class: s1.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        C8914h.m38083h(billingClientVersion, context);
                    }
                });
            } else {
                ((InterfaceC8915i) c8009e.f30725a).mo38084a(C8927u.b.INAPP, new Runnable() { // from class: s1.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        C8914h.m38081f(c8009e, billingClientVersion, context);
                    }
                });
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8914h.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m38081f(C8009E billingClientWrapper, final C8927u.a billingClientVersion, final Context context) {
        if (C7754a.m33777c(C8914h.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(billingClientWrapper, "$billingClientWrapper");
            Intrinsics.checkNotNullParameter(billingClientVersion, "$billingClientVersion");
            Intrinsics.checkNotNullParameter(context, "$context");
            ((InterfaceC8915i) billingClientWrapper.f30725a).mo38084a(C8927u.b.SUBS, new Runnable() { // from class: s1.g
                @Override // java.lang.Runnable
                public final void run() {
                    C8914h.m38082g(billingClientVersion, context);
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, C8914h.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m38082g(C8927u.a billingClientVersion, Context context) {
        if (C7754a.m33777c(C8914h.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(billingClientVersion, "$billingClientVersion");
            Intrinsics.checkNotNullParameter(context, "$context");
            C8914h c8914h = f33333a;
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
            c8914h.m38079d(billingClientVersion, packageName);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8914h.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m38083h(C8927u.a billingClientVersion, Context context) {
        if (C7754a.m33777c(C8914h.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(billingClientVersion, "$billingClientVersion");
            Intrinsics.checkNotNullParameter(context, "$context");
            C8914h c8914h = f33333a;
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
            c8914h.m38079d(billingClientVersion, packageName);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8914h.class);
        }
    }
}
