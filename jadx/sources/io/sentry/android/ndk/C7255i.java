package io.sentry.android.ndk;

import io.sentry.AbstractC6952H1;
import io.sentry.AbstractC7487l;
import io.sentry.C6999Q3;
import io.sentry.C7410e;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC7035Y;
import io.sentry.ndk.InterfaceC7518a;
import io.sentry.ndk.NativeScope;
import io.sentry.protocol.C7545I;
import io.sentry.util.AbstractC7706w;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.android.ndk.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7255i extends AbstractC6952H1 {

    /* JADX INFO: renamed from: a */
    private final C7725w3 f28510a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7518a f28511b;

    public C7255i(C7725w3 c7725w3) {
        this(c7725w3, new NativeScope());
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m31493n(C7255i c7255i, C7545I c7545i) {
        if (c7545i == null) {
            c7255i.f28511b.mo32492g();
        } else {
            c7255i.f28511b.mo32488c(c7545i.m32647i(), c7545i.m32646h(), c7545i.m32648j(), c7545i.m32649k());
        }
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m31496q(C7255i c7255i, C7410e c7410e) {
        c7255i.getClass();
        String strMo30268f = null;
        String lowerCase = c7410e.m32109o() != null ? c7410e.m32109o().name().toLowerCase(Locale.ROOT) : null;
        String strM32411h = AbstractC7487l.m32411h(c7410e.m32112r());
        try {
            Map mapM32108n = c7410e.m32108n();
            if (!mapM32108n.isEmpty()) {
                strMo30268f = c7255i.f28510a.getSerializer().mo30268f(mapM32108n);
            }
        } catch (Throwable th) {
            c7255i.f28510a.getLogger().mo30528a(EnumC7422f3.ERROR, th, "Breadcrumb data is not serializable.", new Object[0]);
        }
        c7255i.f28511b.mo32490e(lowerCase, c7410e.m32110p(), c7410e.m32106l(), c7410e.m32113s(), strM32411h, strMo30268f);
    }

    @Override // io.sentry.AbstractC6952H1, io.sentry.InterfaceC7040Z
    /* JADX INFO: renamed from: a */
    public void mo30459a(final String str, final String str2) {
        try {
            this.f28510a.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28498a.f28511b.mo32486a(str, str2);
                }
            });
        } catch (Throwable th) {
            this.f28510a.getLogger().mo30528a(EnumC7422f3.ERROR, th, "Scope sync setExtra(%s) has an error.", str);
        }
    }

    @Override // io.sentry.AbstractC6952H1, io.sentry.InterfaceC7040Z
    /* JADX INFO: renamed from: b */
    public void mo30460b(final String str) {
        try {
            this.f28510a.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28506a.f28511b.mo32487b(str);
                }
            });
        } catch (Throwable th) {
            this.f28510a.getLogger().mo30528a(EnumC7422f3.ERROR, th, "Scope sync removeExtra(%s) has an error.", str);
        }
    }

    @Override // io.sentry.InterfaceC7040Z
    /* JADX INFO: renamed from: c */
    public void mo30818c(final C7410e c7410e) {
        try {
            this.f28510a.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.c
                @Override // java.lang.Runnable
                public final void run() {
                    C7255i.m31496q(this.f28496a, c7410e);
                }
            });
        } catch (Throwable th) {
            this.f28510a.getLogger().mo30528a(EnumC7422f3.ERROR, th, "Scope sync addBreadcrumb has an error.", new Object[0]);
        }
    }

    @Override // io.sentry.AbstractC6952H1, io.sentry.InterfaceC7040Z
    /* JADX INFO: renamed from: d */
    public void mo30461d(final String str, final String str2) {
        try {
            this.f28510a.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28503a.f28511b.mo32489d(str, str2);
                }
            });
        } catch (Throwable th) {
            this.f28510a.getLogger().mo30528a(EnumC7422f3.ERROR, th, "Scope sync setTag(%s) has an error.", str);
        }
    }

    @Override // io.sentry.AbstractC6952H1, io.sentry.InterfaceC7040Z
    /* JADX INFO: renamed from: f */
    public void mo30463f(final String str) {
        try {
            this.f28510a.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28501a.f28511b.mo32491f(str);
                }
            });
        } catch (Throwable th) {
            this.f28510a.getLogger().mo30528a(EnumC7422f3.ERROR, th, "Scope sync removeTag(%s) has an error.", str);
        }
    }

    @Override // io.sentry.InterfaceC7040Z
    /* JADX INFO: renamed from: j */
    public void mo30819j(final C6999Q3 c6999q3, InterfaceC7035Y interfaceC7035Y) {
        if (c6999q3 == null) {
            return;
        }
        try {
            this.f28510a.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.h
                @Override // java.lang.Runnable
                public final void run() {
                    C7255i c7255i = this.f28508a;
                    C6999Q3 c6999q4 = c6999q3;
                    c7255i.f28511b.mo32493h(c6999q4.m30652p().toString(), c6999q4.m30649m().toString());
                }
            });
        } catch (Throwable th) {
            this.f28510a.getLogger().mo30528a(EnumC7422f3.ERROR, th, "Scope sync setTrace failed.", new Object[0]);
        }
    }

    @Override // io.sentry.InterfaceC7040Z
    /* JADX INFO: renamed from: k */
    public void mo30820k(final C7545I c7545i) {
        try {
            this.f28510a.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.b
                @Override // java.lang.Runnable
                public final void run() {
                    C7255i.m31493n(this.f28494a, c7545i);
                }
            });
        } catch (Throwable th) {
            this.f28510a.getLogger().mo30528a(EnumC7422f3.ERROR, th, "Scope sync setUser has an error.", new Object[0]);
        }
    }

    C7255i(C7725w3 c7725w3, InterfaceC7518a interfaceC7518a) {
        this.f28510a = (C7725w3) AbstractC7706w.m33458c(c7725w3, "The SentryOptions object is required.");
        this.f28511b = (InterfaceC7518a) AbstractC7706w.m33458c(interfaceC7518a, "The NativeScope object is required.");
    }
}
