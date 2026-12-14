package io.sentry.android.core;

import android.content.Context;
import android.content.pm.PackageInfo;
import io.sentry.AbstractC7479j2;
import io.sentry.AbstractC7487l;
import io.sentry.C6950H;
import io.sentry.C6981N0;
import io.sentry.C7023V2;
import io.sentry.C7730x3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC6925C;
import io.sentry.android.core.internal.util.C7185j;
import io.sentry.android.core.performance.C7223h;
import io.sentry.android.core.performance.C7224i;
import io.sentry.protocol.C7537B;
import io.sentry.protocol.C7538C;
import io.sentry.protocol.C7539D;
import io.sentry.protocol.C7541E;
import io.sentry.protocol.C7545I;
import io.sentry.protocol.C7548a;
import io.sentry.protocol.C7561n;
import io.sentry.protocol.C7569s;
import io.sentry.util.AbstractC7689l;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7694p;
import io.sentry.util.runtime.InterfaceC7697a;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: io.sentry.android.core.p0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7215p0 implements InterfaceC6925C {

    /* JADX INFO: renamed from: a */
    final Context f28369a;

    /* JADX INFO: renamed from: b */
    private final C7133e0 f28370b;

    /* JADX INFO: renamed from: c */
    private final SentryAndroidOptions f28371c;

    /* JADX INFO: renamed from: d */
    private final Future f28372d;

    /* JADX INFO: renamed from: e */
    private final C7694p f28373e = new C7694p(new C7694p.a() { // from class: io.sentry.android.core.m0
        @Override // io.sentry.util.C7694p.a
        /* JADX INFO: renamed from: a */
        public final Object mo30661a() {
            return AbstractC7205k0.m31353l(C6981N0.m30595e());
        }
    });

    public C7215p0(Context context, C7133e0 c7133e0, final SentryAndroidOptions sentryAndroidOptions) {
        Future futureSubmit;
        this.f28369a = (Context) AbstractC7706w.m33458c(AbstractC7205k0.m31348g(context), "The application context is required.");
        this.f28370b = (C7133e0) AbstractC7706w.m33458c(c7133e0, "The BuildInfoProvider is required.");
        this.f28371c = (SentryAndroidOptions) AbstractC7706w.m33458c(sentryAndroidOptions, "The options object is required.");
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        try {
            futureSubmit = executorServiceNewSingleThreadExecutor.submit(new Callable() { // from class: io.sentry.android.core.n0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return C7235u0.m31456k(this.f28361a.f28369a, sentryAndroidOptions);
                }
            });
        } catch (RejectedExecutionException e10) {
            sentryAndroidOptions.getLogger().mo30529b(EnumC7422f3.WARNING, "Device info caching task rejected.", e10);
            futureSubmit = null;
        }
        this.f28372d = futureSubmit;
        executorServiceNewSingleThreadExecutor.shutdown();
    }

    /* JADX INFO: renamed from: e */
    private static void m31377e(C7023V2 c7023v2) {
        C7538C c7538cM32937i;
        List listM32583e;
        List listM30767p0 = c7023v2.m30767p0();
        if (listM30767p0 == null || listM30767p0.size() <= 1) {
            return;
        }
        C7569s c7569s = (C7569s) listM30767p0.get(listM30767p0.size() - 1);
        if (!"java.lang".equals(c7569s.m32936h()) || (c7538cM32937i = c7569s.m32937i()) == null || (listM32583e = c7538cM32937i.m32583e()) == null) {
            return;
        }
        Iterator it = listM32583e.iterator();
        while (it.hasNext()) {
            if ("com.android.internal.os.RuntimeInit$MethodAndArgsCaller".equals(((C7537B) it.next()).m32573v())) {
                Collections.reverse(listM30767p0);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m31378f(AbstractC7479j2 abstractC7479j2) {
        String str;
        C7561n c7561nMo32165h = abstractC7479j2.m32349C().mo32165h();
        Future future = this.f28372d;
        if (future != null) {
            try {
                abstractC7479j2.m32349C().mo32177u(((C7235u0) future.get()).m31467l());
            } catch (Throwable th) {
                this.f28371c.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to retrieve os system", th);
            }
        } else {
            this.f28371c.getLogger().mo30530c(EnumC7422f3.ERROR, "Failed to retrieve device info", new Object[0]);
        }
        if (c7561nMo32165h != null) {
            String strM32864g = c7561nMo32165h.m32864g();
            if (strM32864g == null || strM32864g.isEmpty()) {
                str = "os_1";
            } else {
                str = "os_" + strM32864g.trim().toLowerCase(Locale.ROOT);
            }
            abstractC7479j2.m32349C().mo32169l(str, c7561nMo32165h);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m31379i(AbstractC7479j2 abstractC7479j2) {
        C7545I c7545iM32363Q = abstractC7479j2.m32363Q();
        if (c7545iM32363Q == null) {
            c7545iM32363Q = new C7545I();
            abstractC7479j2.m32378f0(c7545iM32363Q);
        }
        if (c7545iM32363Q.m32647i() == null) {
            c7545iM32363Q.m32653o((String) this.f28371c.getRuntimeManager().mo31306b(new InterfaceC7697a.a() { // from class: io.sentry.android.core.o0
                @Override // io.sentry.util.runtime.InterfaceC7697a.a
                public final Object run() {
                    return AbstractC7246z0.m31489a(this.f28365a.f28369a);
                }
            }));
        }
        if (c7545iM32363Q.m32648j() == null && this.f28371c.isSendDefaultPii()) {
            c7545iM32363Q.m32654p("{{auto}}");
        }
    }

    /* JADX INFO: renamed from: j */
    private void m31380j(AbstractC7479j2 abstractC7479j2, C6950H c6950h) {
        C7548a c7548aMo32162d = abstractC7479j2.m32349C().mo32162d();
        if (c7548aMo32162d == null) {
            c7548aMo32162d = new C7548a();
        }
        m31381k(c7548aMo32162d, c6950h);
        m31385o(abstractC7479j2, c7548aMo32162d);
        abstractC7479j2.m32349C().mo32172o(c7548aMo32162d);
    }

    /* JADX INFO: renamed from: k */
    private void m31381k(C7548a c7548a, C6950H c6950h) {
        Boolean boolM30922v;
        c7548a.m32696o(AbstractC7205k0.m31350i(this.f28369a));
        C7224i c7224iM31413m = C7223h.m31405q().m31413m(this.f28371c);
        if (c7224iM31413m.m31438o()) {
            c7548a.m32697p(AbstractC7487l.m32418o(c7224iM31413m.m31432h()));
        }
        if (AbstractC7689l.m33398g(c6950h) || c7548a.m32693l() != null || (boolM30922v = AppState.m30917p().m30922v()) == null) {
            return;
        }
        c7548a.m32699r(Boolean.valueOf(!boolM30922v.booleanValue()));
    }

    /* JADX INFO: renamed from: l */
    private void m31382l(AbstractC7479j2 abstractC7479j2, boolean z10, boolean z11) {
        m31379i(abstractC7479j2);
        m31383m(abstractC7479j2, z10, z11);
        m31386p(abstractC7479j2);
    }

    /* JADX INFO: renamed from: m */
    private void m31383m(AbstractC7479j2 abstractC7479j2, boolean z10, boolean z11) {
        if (abstractC7479j2.m32349C().mo32163e() == null) {
            if (this.f28372d != null) {
                try {
                    abstractC7479j2.m32349C().mo32174q(((C7235u0) this.f28372d.get()).m31466c(z10, z11));
                } catch (Throwable th) {
                    this.f28371c.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to retrieve device info", th);
                }
            } else {
                this.f28371c.getLogger().mo30530c(EnumC7422f3.ERROR, "Failed to retrieve device info", new Object[0]);
            }
            m31378f(abstractC7479j2);
        }
    }

    /* JADX INFO: renamed from: n */
    private void m31384n(AbstractC7479j2 abstractC7479j2, String str) {
        if (abstractC7479j2.m32351E() == null) {
            abstractC7479j2.m32367U(str);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m31385o(AbstractC7479j2 abstractC7479j2, C7548a c7548a) {
        C7235u0 c7235u0;
        PackageInfo packageInfoM31356o = AbstractC7205k0.m31356o(this.f28369a, 4096, this.f28371c.getLogger(), this.f28370b);
        if (packageInfoM31356o != null) {
            m31384n(abstractC7479j2, AbstractC7205k0.m31358q(packageInfoM31356o, this.f28370b));
            Future future = this.f28372d;
            if (future != null) {
                try {
                    c7235u0 = (C7235u0) future.get();
                } catch (Throwable th) {
                    this.f28371c.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to retrieve device info", th);
                    c7235u0 = null;
                }
                AbstractC7205k0.m31365x(packageInfoM31356o, this.f28370b, c7235u0, c7548a);
            }
            this.f28371c.getLogger().mo30530c(EnumC7422f3.ERROR, "Failed to retrieve device info", new Object[0]);
            c7235u0 = null;
            AbstractC7205k0.m31365x(packageInfoM31356o, this.f28370b, c7235u0, c7548a);
        }
    }

    /* JADX INFO: renamed from: p */
    private void m31386p(AbstractC7479j2 abstractC7479j2) {
        Future future = this.f28372d;
        if (future == null) {
            this.f28371c.getLogger().mo30530c(EnumC7422f3.ERROR, "Failed to retrieve device info", new Object[0]);
            return;
        }
        try {
            AbstractC7205k0.a aVarM31468n = ((C7235u0) future.get()).m31468n();
            if (aVarM31468n != null) {
                for (Map.Entry entry : aVarM31468n.m31366a().entrySet()) {
                    abstractC7479j2.m32376d0((String) entry.getKey(), (String) entry.getValue());
                }
            }
        } catch (Throwable th) {
            this.f28371c.getLogger().mo30529b(EnumC7422f3.ERROR, "Error getting side loaded info.", th);
        }
    }

    /* JADX INFO: renamed from: q */
    private void m31387q(C7023V2 c7023v2, C6950H c6950h) {
        if (c7023v2.m30772u0() != null) {
            boolean zM33398g = AbstractC7689l.m33398g(c6950h);
            for (C7539D c7539d : c7023v2.m30772u0()) {
                boolean zM31313g = C7185j.m31308e().m31313g(c7539d);
                if (c7539d.m32606o() == null) {
                    c7539d.m32609r(Boolean.valueOf(zM31313g));
                }
                if (!zM33398g && c7539d.m32607p() == null) {
                    c7539d.m32613v(Boolean.valueOf(zM31313g));
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    private boolean m31388r(AbstractC7479j2 abstractC7479j2, C6950H c6950h) {
        if (AbstractC7689l.m33405n(c6950h)) {
            return true;
        }
        this.f28371c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", abstractC7479j2.m32353G());
        return false;
    }

    @Override // io.sentry.InterfaceC6925C
    /* JADX INFO: renamed from: c */
    public C7730x3 mo30258c(C7730x3 c7730x3, C6950H c6950h) {
        boolean zM31388r = m31388r(c7730x3, c6950h);
        if (zM31388r) {
            m31380j(c7730x3, c6950h);
        }
        m31382l(c7730x3, false, zM31388r);
        return c7730x3;
    }

    @Override // io.sentry.InterfaceC6925C
    /* JADX INFO: renamed from: g */
    public C7023V2 mo30259g(C7023V2 c7023v2, C6950H c6950h) {
        boolean zM31388r = m31388r(c7023v2, c6950h);
        if (zM31388r) {
            m31380j(c7023v2, c6950h);
            m31387q(c7023v2, c6950h);
        }
        m31382l(c7023v2, true, zM31388r);
        m31377e(c7023v2);
        return c7023v2;
    }

    @Override // io.sentry.InterfaceC6925C
    /* JADX INFO: renamed from: h */
    public C7541E mo30260h(C7541E c7541e, C6950H c6950h) {
        boolean zM31388r = m31388r(c7541e, c6950h);
        if (zM31388r) {
            m31380j(c7541e, c6950h);
        }
        m31382l(c7541e, false, zM31388r);
        return c7541e;
    }
}
