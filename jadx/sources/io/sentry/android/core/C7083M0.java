package io.sentry.android.core;

import io.sentry.C6950H;
import io.sentry.C6999Q3;
import io.sentry.C7023V2;
import io.sentry.C7024V3;
import io.sentry.EnumC7034X3;
import io.sentry.InterfaceC6925C;
import io.sentry.InterfaceC6941F0;
import io.sentry.InterfaceC7411e0;
import io.sentry.android.core.internal.util.C7185j;
import io.sentry.android.core.performance.C7223h;
import io.sentry.android.core.performance.C7224i;
import io.sentry.protocol.C7536A;
import io.sentry.protocol.C7541E;
import io.sentry.protocol.C7548a;
import io.sentry.protocol.C7558k;
import io.sentry.protocol.C7574x;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7678a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.android.core.M0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7083M0 implements InterfaceC6925C {

    /* JADX INFO: renamed from: b */
    private final C7140i f27951b;

    /* JADX INFO: renamed from: c */
    private final SentryAndroidOptions f27952c;

    /* JADX INFO: renamed from: a */
    private boolean f27950a = false;

    /* JADX INFO: renamed from: d */
    private final C7678a f27953d = new C7678a();

    C7083M0(SentryAndroidOptions sentryAndroidOptions, C7140i c7140i) {
        this.f27952c = (SentryAndroidOptions) AbstractC7706w.m33458c(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f27951b = (C7140i) AbstractC7706w.m33458c(c7140i, "ActivityFramesTracker is required");
    }

    /* JADX INFO: renamed from: a */
    private void m30988a(C7223h c7223h, C7541E c7541e) {
        C6999Q3 c6999q3Mo32167j;
        C7024V3 c7024v3M32537e;
        if (c7223h.m31414n() == C7223h.a.COLD && (c6999q3Mo32167j = c7541e.m32349C().mo32167j()) != null) {
            C7574x c7574xM30652p = c6999q3Mo32167j.m30652p();
            Iterator it = c7541e.m32628o0().iterator();
            while (true) {
                if (!it.hasNext()) {
                    c7024v3M32537e = null;
                    break;
                }
                C7536A c7536a = (C7536A) it.next();
                if (c7536a.m32536d().contentEquals("app.start.cold")) {
                    c7024v3M32537e = c7536a.m32537e();
                    break;
                }
            }
            C7224i c7224iM31407g = c7223h.m31407g();
            if (c7224iM31407g.m31438o() && Math.abs(c7224iM31407g.m31428c()) <= 10000) {
                c7541e.m32628o0().add(m30992f(c7224iM31407g, c7024v3M32537e, c7574xM30652p, "process.load"));
            }
            List listM31416p = c7223h.m31416p();
            if (!listM31416p.isEmpty()) {
                Iterator it2 = listM31416p.iterator();
                while (it2.hasNext()) {
                    c7541e.m32628o0().add(m30992f((C7224i) it2.next(), c7024v3M32537e, c7574xM30652p, "contentprovider.load"));
                }
            }
            C7224i c7224iM31415o = c7223h.m31415o();
            if (c7224iM31415o.m31439p()) {
                c7541e.m32628o0().add(m30992f(c7224iM31415o, c7024v3M32537e, c7574xM30652p, "application.load"));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m30989b(C7541E c7541e) {
        for (C7536A c7536a : c7541e.m32628o0()) {
            if (c7536a.m32536d().contentEquals("app.start.cold") || c7536a.m32536d().contentEquals("app.start.warm")) {
                return true;
            }
        }
        C6999Q3 c6999q3Mo32167j = c7541e.m32349C().mo32167j();
        if (c6999q3Mo32167j != null) {
            return c6999q3Mo32167j.m30642f().equals("app.start.cold") || c6999q3Mo32167j.m30642f().equals("app.start.warm");
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m30990d(double d10, C7536A c7536a) {
        if (d10 >= c7536a.m32538f().doubleValue()) {
            return c7536a.m32539g() == null || d10 <= c7536a.m32539g().doubleValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private void m30991e(C7541E c7541e) {
        Object obj;
        C7536A c7536a = null;
        C7536A c7536a2 = null;
        for (C7536A c7536a3 : c7541e.m32628o0()) {
            if ("ui.load.initial_display".equals(c7536a3.m32536d())) {
                c7536a = c7536a3;
            } else if ("ui.load.full_display".equals(c7536a3.m32536d())) {
                c7536a2 = c7536a3;
            }
            if (c7536a != null && c7536a2 != null) {
                break;
            }
        }
        if (c7536a == null && c7536a2 == null) {
            return;
        }
        for (C7536A c7536a4 : c7541e.m32628o0()) {
            if (c7536a4 != c7536a && c7536a4 != c7536a2) {
                Map mapM32534b = c7536a4.m32534b();
                boolean z10 = false;
                boolean z11 = c7536a != null && m30990d(c7536a4.m32538f().doubleValue(), c7536a) && (mapM32534b == null || (obj = mapM32534b.get("thread.name")) == null || "main".equals(obj));
                if (c7536a2 != null && m30990d(c7536a4.m32538f().doubleValue(), c7536a2)) {
                    z10 = true;
                }
                if (z11 || z10) {
                    Map mapM32534b2 = c7536a4.m32534b();
                    if (mapM32534b2 == null) {
                        mapM32534b2 = new ConcurrentHashMap();
                        c7536a4.m32540h(mapM32534b2);
                    }
                    if (z11) {
                        mapM32534b2.put("ui.contributes_to_ttid", Boolean.TRUE);
                    }
                    if (z10) {
                        mapM32534b2.put("ui.contributes_to_ttfd", Boolean.TRUE);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private static C7536A m30992f(C7224i c7224i, C7024V3 c7024v3, C7574x c7574x, String str) {
        HashMap map = new HashMap(2);
        map.put("thread.id", Long.valueOf(C7185j.f28303b));
        map.put("thread.name", "main");
        Boolean bool = Boolean.TRUE;
        map.put("ui.contributes_to_ttid", bool);
        map.put("ui.contributes_to_ttfd", bool);
        return new C7536A(Double.valueOf(c7224i.m31434k()), Double.valueOf(c7224i.m31431f()), c7574x, new C7024V3(), c7024v3, str, c7224i.m31427b(), EnumC7034X3.OK, "auto.ui", new ConcurrentHashMap(), new ConcurrentHashMap(), map);
    }

    @Override // io.sentry.InterfaceC6925C
    /* JADX INFO: renamed from: h */
    public C7541E mo30260h(C7541E c7541e, C6950H c6950h) {
        Map mapM31157n;
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27953d.m33360a();
        try {
            if (!this.f27952c.isTracingEnabled()) {
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
                return c7541e;
            }
            C7223h c7223hM31405q = C7223h.m31405q();
            if (m30989b(c7541e)) {
                if (c7223hM31405q.m31425z()) {
                    long jM31428c = c7223hM31405q.m31413m(this.f27952c).m31428c();
                    if (jM31428c != 0) {
                        c7541e.m32626m0().put(c7223hM31405q.m31414n() == C7223h.a.COLD ? "app_start_cold" : "app_start_warm", new C7558k(Float.valueOf(jM31428c), InterfaceC6941F0.a.MILLISECOND.apiName()));
                        m30988a(c7223hM31405q, c7541e);
                        c7223hM31405q.m31419t();
                    }
                }
                C7548a c7548aMo32162d = c7541e.m32349C().mo32162d();
                if (c7548aMo32162d == null) {
                    c7548aMo32162d = new C7548a();
                    c7541e.m32349C().mo32172o(c7548aMo32162d);
                }
                c7548aMo32162d.m32703v(c7223hM31405q.m31414n() == C7223h.a.COLD ? "cold" : "warm");
            }
            m30991e(c7541e);
            C7574x c7574xM32353G = c7541e.m32353G();
            C6999Q3 c6999q3Mo32167j = c7541e.m32349C().mo32167j();
            if (c7574xM32353G != null && c6999q3Mo32167j != null && c6999q3Mo32167j.m30642f().contentEquals("ui.load") && (mapM31157n = this.f27951b.m31157n(c7574xM32353G)) != null) {
                c7541e.m32626m0().putAll(mapM31157n);
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return c7541e;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC6925C
    /* JADX INFO: renamed from: g */
    public C7023V2 mo30259g(C7023V2 c7023v2, C6950H c6950h) {
        return c7023v2;
    }
}
