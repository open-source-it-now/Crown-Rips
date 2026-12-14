package io.sentry.android.core;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.AbstractC7487l;
import io.sentry.C6974L3;
import io.sentry.C6997Q1;
import io.sentry.C7012T2;
import io.sentry.C7023V2;
import io.sentry.C7580q2;
import io.sentry.C7725w3;
import io.sentry.EnumC6957I1;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6947G1;
import io.sentry.InterfaceC7035Y;
import io.sentry.InterfaceC7046a0;
import io.sentry.InterfaceC7419f0;
import io.sentry.android.core.performance.C7218c;
import io.sentry.android.core.performance.C7223h;
import io.sentry.android.core.performance.C7224i;
import io.sentry.cache.C7366f;
import io.sentry.protocol.C7545I;
import io.sentry.protocol.C7548a;
import io.sentry.protocol.C7574x;
import io.sentry.util.C7705v;
import io.sentry.util.runtime.InterfaceC7697a;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.sentry.android.core.E0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7066E0 {
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m30931c(C6974L3.b bVar, boolean z10, AtomicReference atomicReference, C7725w3 c7725w3, InterfaceC7035Y interfaceC7035Y) {
        C6974L3 c6974l3Mo30422u = interfaceC7035Y.mo30422u();
        if (c6974l3Mo30422u == null) {
            c7725w3.getLogger().mo30530c(EnumC7422f3.INFO, "Session is null on updateSession", new Object[0]);
        } else if (c6974l3Mo30422u.m30589q(bVar, null, z10, null)) {
            if (c6974l3Mo30422u.m30584l() == C6974L3.b.Crashed) {
                c6974l3Mo30422u.m30576c();
                interfaceC7035Y.mo30388J();
            }
            atomicReference.set(c6974l3Mo30422u);
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m30933e(C7224i c7224i, List list) {
        if (c7224i.m31436m()) {
            C6997Q1.m30636z().mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Can not convert not-started TimeSpan to Map for Hybrid SDKs.", new Object[0]);
            return;
        }
        if (c7224i.m31437n()) {
            C6997Q1.m30636z().mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Can not convert not-stopped TimeSpan to Map for Hybrid SDKs.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        map.put("description", c7224i.m31427b());
        map.put("start_timestamp_ms", Long.valueOf(c7224i.m31433j()));
        map.put("end_timestamp_ms", Long.valueOf(c7224i.m31430e()));
        list.add(map);
    }

    /* JADX INFO: renamed from: f */
    public static C7574x m30934f(byte[] bArr, boolean z10) {
        C6997Q1 c6997q1M30636z = C6997Q1.m30636z();
        C7725w3 c7725w3Mo30559j = c6997q1M30636z.mo30559j();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                InterfaceC7419f0 serializer = c7725w3Mo30559j.getSerializer();
                C7580q2 c7580q2Mo30572a = c7725w3Mo30559j.getEnvelopeReader().mo30572a(byteArrayInputStream);
                if (c7580q2Mo30572a == null) {
                    byteArrayInputStream.close();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                C6974L3.b bVar = null;
                boolean z11 = false;
                for (C7012T2 c7012t2 : c7580q2Mo30572a.m32969c()) {
                    arrayList.add(c7012t2);
                    C7023V2 c7023v2M30726N = c7012t2.m30726N(serializer);
                    if (c7023v2M30726N != null) {
                        if (c7023v2M30726N.m30776y0()) {
                            bVar = C6974L3.b.Crashed;
                        }
                        if (c7023v2M30726N.m30776y0() || c7023v2M30726N.m30777z0()) {
                            z11 = true;
                        }
                    }
                }
                C6974L3 c6974l3M30940l = m30940l(c6997q1M30636z, c7725w3Mo30559j, bVar, z11);
                if (c6974l3M30940l != null) {
                    arrayList.add(C7012T2.m30696K(serializer, c6974l3M30940l));
                    m30936h(c7725w3Mo30559j, (z10 && c6997q1M30636z.mo30559j().getThreadChecker().mo31311c()) ? false : true);
                    if (z10) {
                        c6997q1M30636z.mo30562n();
                    }
                }
                C7574x c7574xM30831w = c6997q1M30636z.m30831w(new C7580q2(c7580q2Mo30572a.m32968b(), arrayList));
                byteArrayInputStream.close();
                return c7574xM30831w;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            c7725w3Mo30559j.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to capture envelope", th3);
            return null;
        }
        c7725w3Mo30559j.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to capture envelope", th3);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static void m30935g(C7725w3 c7725w3) {
        String cacheDirPath = c7725w3.getCacheDirPath();
        if (cacheDirPath == null) {
            c7725w3.getLogger().mo30530c(EnumC7422f3.INFO, "Cache dir is not set, not deleting the current session.", new Object[0]);
        } else if (!c7725w3.isEnableAutoSessionTracking()) {
            c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "Session tracking is disabled, bailing from deleting current session file.", new Object[0]);
        } else {
            if (C7366f.m31940y(cacheDirPath).delete()) {
                return;
            }
            c7725w3.getLogger().mo30530c(EnumC7422f3.WARNING, "Failed to delete the current session file.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m30936h(final C7725w3 c7725w3, boolean z10) {
        if (z10) {
            m30935g(c7725w3);
            return;
        }
        try {
            c7725w3.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.D0
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC7066E0.m30935g(c7725w3);
                }
            });
        } catch (Throwable th) {
            c7725w3.getLogger().mo30529b(EnumC7422f3.WARNING, "Submission of deletion of the current session file rejected.", th);
        }
    }

    /* JADX INFO: renamed from: i */
    public static Map m30937i() {
        C7223h c7223hM31405q = C7223h.m31405q();
        ArrayList arrayList = new ArrayList();
        m30933e(c7223hM31405q.m31407g(), arrayList);
        m30933e(c7223hM31405q.m31415o(), arrayList);
        Iterator it = c7223hM31405q.m31416p().iterator();
        while (it.hasNext()) {
            m30933e((C7224i) it.next(), arrayList);
        }
        for (C7218c c7218c : c7223hM31405q.m31408h()) {
            m30933e(c7218c.m31398b(), arrayList);
            m30933e(c7218c.m31399c(), arrayList);
        }
        HashMap map = new HashMap();
        map.put("spans", arrayList);
        map.put("type", c7223hM31405q.m31414n().toString().toLowerCase(Locale.ROOT));
        if (c7223hM31405q.m31412l().m31438o()) {
            map.put("app_start_timestamp_ms", Long.valueOf(c7223hM31405q.m31412l().m31433j()));
        }
        return map;
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceC7035Y m30938j() {
        final AtomicReference atomicReference = new AtomicReference();
        C6997Q1.m30636z().mo30564r(EnumC6957I1.COMBINED, new InterfaceC6947G1() { // from class: io.sentry.android.core.B0
            @Override // io.sentry.InterfaceC6947G1
            /* JADX INFO: renamed from: a */
            public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                atomicReference.set(interfaceC7035Y.m40413clone());
            }
        });
        return (InterfaceC7035Y) atomicReference.get();
    }

    /* JADX INFO: renamed from: k */
    public static Map m30939k(final Context context, SentryAndroidOptions sentryAndroidOptions, InterfaceC7035Y interfaceC7035Y) {
        HashMap map = new HashMap();
        if (interfaceC7035Y != null) {
            try {
                ILogger logger = sentryAndroidOptions.getLogger();
                C7705v c7705v = new C7705v(map);
                C7235u0 c7235u0M31456k = C7235u0.m31456k(context, sentryAndroidOptions);
                interfaceC7035Y.mo30386H().mo32174q(c7235u0M31456k.m31466c(true, true));
                interfaceC7035Y.mo30386H().mo32177u(c7235u0M31456k.m31467l());
                C7545I c7545iMo30395Q = interfaceC7035Y.mo30395Q();
                if (c7545iMo30395Q == null) {
                    c7545iMo30395Q = new C7545I();
                    interfaceC7035Y.mo30412k(c7545iMo30395Q);
                }
                if (c7545iMo30395Q.m32647i() == null) {
                    try {
                        c7545iMo30395Q.m32653o((String) sentryAndroidOptions.getRuntimeManager().mo31306b(new InterfaceC7697a.a() { // from class: io.sentry.android.core.A0
                            @Override // io.sentry.util.runtime.InterfaceC7697a.a
                            public final Object run() {
                                return AbstractC7246z0.m31489a(context);
                            }
                        }));
                    } catch (RuntimeException e10) {
                        logger.mo30529b(EnumC7422f3.ERROR, "Could not retrieve installation ID", e10);
                    }
                }
                C7548a c7548aMo32162d = interfaceC7035Y.mo30386H().mo32162d();
                if (c7548aMo32162d == null) {
                    c7548aMo32162d = new C7548a();
                }
                c7548aMo32162d.m32696o(AbstractC7205k0.m31350i(context));
                C7224i c7224iM31413m = C7223h.m31405q().m31413m(sentryAndroidOptions);
                if (c7224iM31413m.m31438o()) {
                    c7548aMo32162d.m32697p(AbstractC7487l.m32418o(c7224iM31413m.m31432h()));
                }
                C7133e0 c7133e0 = new C7133e0(sentryAndroidOptions.getLogger());
                PackageInfo packageInfoM31356o = AbstractC7205k0.m31356o(context, 4096, sentryAndroidOptions.getLogger(), c7133e0);
                if (packageInfoM31356o != null) {
                    AbstractC7205k0.m31365x(packageInfoM31356o, c7133e0, c7235u0M31456k, c7548aMo32162d);
                }
                interfaceC7035Y.mo30386H().mo32172o(c7548aMo32162d);
                c7705v.mo32397l("user").mo32394i(logger, interfaceC7035Y.mo30395Q());
                c7705v.mo32397l("contexts").mo32394i(logger, interfaceC7035Y.mo30386H());
                c7705v.mo32397l("tags").mo32394i(logger, interfaceC7035Y.mo30381C());
                c7705v.mo32397l("extras").mo32394i(logger, interfaceC7035Y.getExtras());
                c7705v.mo32397l("fingerprint").mo32394i(logger, interfaceC7035Y.mo30394P());
                c7705v.mo32397l(FirebaseAnalytics.Param.LEVEL).mo32394i(logger, interfaceC7035Y.mo30424w());
                c7705v.mo32397l("breadcrumbs").mo32394i(logger, interfaceC7035Y.mo30423v());
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().mo30529b(EnumC7422f3.ERROR, "Could not serialize scope.", th);
                return new HashMap();
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: l */
    private static C6974L3 m30940l(InterfaceC7046a0 interfaceC7046a0, final C7725w3 c7725w3, final C6974L3.b bVar, final boolean z10) {
        final AtomicReference atomicReference = new AtomicReference();
        interfaceC7046a0.m30830o(new InterfaceC6947G1() { // from class: io.sentry.android.core.C0
            @Override // io.sentry.InterfaceC6947G1
            /* JADX INFO: renamed from: a */
            public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                AbstractC7066E0.m30931c(bVar, z10, atomicReference, c7725w3, interfaceC7035Y);
            }
        });
        return (C6974L3) atomicReference.get();
    }
}
