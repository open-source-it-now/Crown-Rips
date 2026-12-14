package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.util.DisplayMetrics;
import io.sentry.AbstractC7479j2;
import io.sentry.C6919A3;
import io.sentry.C6950H;
import io.sentry.C6999Q3;
import io.sentry.C7023V2;
import io.sentry.C7028W2;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC7355c;
import io.sentry.android.core.internal.util.C7188m;
import io.sentry.cache.C7368h;
import io.sentry.cache.C7380t;
import io.sentry.hints.InterfaceC7440a;
import io.sentry.hints.InterfaceC7442c;
import io.sentry.protocol.C7538C;
import io.sentry.protocol.C7539D;
import io.sentry.protocol.C7541E;
import io.sentry.protocol.C7545I;
import io.sentry.protocol.C7548a;
import io.sentry.protocol.C7550c;
import io.sentry.protocol.C7551d;
import io.sentry.protocol.C7552e;
import io.sentry.protocol.C7559l;
import io.sentry.protocol.C7561n;
import io.sentry.protocol.C7562o;
import io.sentry.protocol.C7568r;
import io.sentry.protocol.DebugImage;
import io.sentry.util.AbstractC7669B;
import io.sentry.util.AbstractC7689l;
import io.sentry.util.runtime.InterfaceC7697a;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.android.core.c0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7123c0 implements InterfaceC7355c {

    /* JADX INFO: renamed from: a */
    private final Context f28115a;

    /* JADX INFO: renamed from: b */
    private final SentryAndroidOptions f28116b;

    /* JADX INFO: renamed from: c */
    private final C7133e0 f28117c;

    /* JADX INFO: renamed from: d */
    private final C7028W2 f28118d;

    /* JADX INFO: renamed from: e */
    private final C7380t f28119e;

    /* JADX INFO: renamed from: f */
    private final List f28120f = Collections.singletonList(new b());

    /* JADX INFO: renamed from: io.sentry.android.core.c0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class b implements c {
        private b() {
        }

        /* JADX INFO: renamed from: d */
        private C7539D m31107d(List list) {
            if (list == null) {
                return null;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C7539D c7539d = (C7539D) it.next();
                String strM32604m = c7539d.m32604m();
                if (strM32604m != null && strM32604m.equals("main")) {
                    return c7539d;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: e */
        private boolean m31108e(Object obj) {
            if (obj instanceof InterfaceC7440a) {
                return "anr_background".equals(((InterfaceC7440a) obj).mo30896g());
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        private void m31109f(C7023V2 c7023v2, InterfaceC7442c interfaceC7442c, boolean z10) {
            if (c7023v2.m30767p0() != null) {
                return;
            }
            C7559l c7559l = new C7559l();
            if (interfaceC7442c.mo30897b()) {
                c7559l.m32847r("AppExitInfo");
            } else {
                c7559l.m32847r("HistoricalAppExitInfo");
            }
            String str = "ANR";
            if (z10) {
                str = "Background ANR";
            }
            ApplicationNotResponding applicationNotResponding = new ApplicationNotResponding(str, Thread.currentThread());
            C7539D c7539dM31107d = m31107d(c7023v2.m30772u0());
            if (c7539dM31107d == null) {
                c7539dM31107d = new C7539D();
                c7539dM31107d.m32616y(new C7538C());
            }
            c7023v2.m30758A0(C7123c0.this.f28118d.m30795f(c7539dM31107d, c7559l, applicationNotResponding));
        }

        /* JADX INFO: renamed from: g */
        private void m31110g(AbstractC7479j2 abstractC7479j2, boolean z10) {
            C7548a c7548aMo32162d = abstractC7479j2.m32349C().mo32162d();
            if (c7548aMo32162d == null) {
                c7548aMo32162d = new C7548a();
                abstractC7479j2.m32349C().mo32172o(c7548aMo32162d);
            }
            if (c7548aMo32162d.m32693l() == null) {
                c7548aMo32162d.m32699r(Boolean.valueOf(z10));
            }
        }

        /* JADX INFO: renamed from: h */
        private void m31111h(C7023V2 c7023v2, boolean z10) {
            if (c7023v2.m30768q0() == null) {
                c7023v2.m30759B0(Arrays.asList("{{ default }}", z10 ? "background-anr" : "foreground-anr"));
            }
        }

        @Override // io.sentry.android.core.C7123c0.c
        /* JADX INFO: renamed from: a */
        public void mo31112a(C7023V2 c7023v2, InterfaceC7442c interfaceC7442c, Object obj) {
            boolean zM31108e = m31108e(obj);
            C7123c0.this.m31101u(c7023v2);
            m31109f(c7023v2, interfaceC7442c, zM31108e);
        }

        @Override // io.sentry.android.core.C7123c0.c
        /* JADX INFO: renamed from: b */
        public boolean mo31113b(Object obj) {
            return obj instanceof InterfaceC7440a;
        }

        @Override // io.sentry.android.core.C7123c0.c
        /* JADX INFO: renamed from: c */
        public void mo31114c(C7023V2 c7023v2, InterfaceC7442c interfaceC7442c, Object obj) {
            boolean zM31108e = m31108e(obj);
            m31110g(c7023v2, !zM31108e);
            m31111h(c7023v2, zM31108e);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.c0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface c {
        /* JADX INFO: renamed from: a */
        void mo31112a(C7023V2 c7023v2, InterfaceC7442c interfaceC7442c, Object obj);

        /* JADX INFO: renamed from: b */
        boolean mo31113b(Object obj);

        /* JADX INFO: renamed from: c */
        void mo31114c(C7023V2 c7023v2, InterfaceC7442c interfaceC7442c, Object obj);
    }

    public C7123c0(Context context, SentryAndroidOptions sentryAndroidOptions, C7133e0 c7133e0) {
        this.f28115a = AbstractC7205k0.m31348g(context);
        this.f28116b = sentryAndroidOptions;
        this.f28117c = c7133e0;
        this.f28119e = sentryAndroidOptions.findPersistingScopeObserver();
        this.f28118d = new C7028W2(new C6919A3(sentryAndroidOptions));
    }

    /* JADX INFO: renamed from: A */
    private void m31072A(C7023V2 c7023v2) {
        EnumC7422f3 enumC7422f3 = (EnumC7422f3) m31095o(this.f28116b, "level.json", EnumC7422f3.class);
        if (c7023v2.m30769r0() == null) {
            c7023v2.m30760C0(enumC7422f3);
        }
    }

    /* JADX INFO: renamed from: B */
    private void m31073B(AbstractC7479j2 abstractC7479j2) {
        Map map = (Map) C7368h.m31947b(this.f28116b, "tags.json", Map.class);
        if (map == null) {
            return;
        }
        if (abstractC7479j2.m32360N() == null) {
            abstractC7479j2.m32377e0(new HashMap(map));
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!abstractC7479j2.m32360N().containsKey(entry.getKey())) {
                abstractC7479j2.m32376d0((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: C */
    private void m31074C(AbstractC7479j2 abstractC7479j2) {
        if (abstractC7479j2.m32356J() == null) {
            abstractC7479j2.m32372Z((String) C7368h.m31947b(this.f28116b, "release.json", String.class));
        }
    }

    /* JADX INFO: renamed from: D */
    private void m31075D(C7023V2 c7023v2) {
        String str = (String) m31095o(this.f28116b, "replay.json", String.class);
        String cacheDirPath = this.f28116b.getCacheDirPath();
        if (cacheDirPath == null) {
            return;
        }
        if (!new File(cacheDirPath, "replay_" + str).exists()) {
            if (!m31096p(c7023v2)) {
                return;
            }
            File[] fileArrListFiles = new File(cacheDirPath).listFiles();
            String strSubstring = null;
            if (fileArrListFiles != null) {
                long jLastModified = Long.MIN_VALUE;
                for (File file : fileArrListFiles) {
                    if (file.isDirectory() && file.getName().startsWith("replay_") && file.lastModified() > jLastModified && file.lastModified() <= c7023v2.m30773v0().getTime()) {
                        jLastModified = file.lastModified();
                        strSubstring = file.getName().substring(7);
                    }
                }
            }
            str = strSubstring;
        }
        if (str == null) {
            return;
        }
        C7380t.m31952E(this.f28116b, str, "replay.json");
        c7023v2.m32349C().mo32169l("replay_id", str);
    }

    /* JADX INFO: renamed from: E */
    private void m31076E(AbstractC7479j2 abstractC7479j2) {
        if (abstractC7479j2.m32357K() == null) {
            abstractC7479j2.m32373a0((C7562o) m31095o(this.f28116b, "request.json", C7562o.class));
        }
    }

    /* JADX INFO: renamed from: F */
    private void m31077F(AbstractC7479j2 abstractC7479j2) {
        Map map = (Map) m31095o(this.f28116b, "tags.json", Map.class);
        if (map == null) {
            return;
        }
        if (abstractC7479j2.m32360N() == null) {
            abstractC7479j2.m32377e0(new HashMap(map));
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!abstractC7479j2.m32360N().containsKey(entry.getKey())) {
                abstractC7479j2.m32376d0((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: G */
    private void m31078G(AbstractC7479j2 abstractC7479j2) {
        if (abstractC7479j2.m32358L() == null) {
            abstractC7479j2.m32374b0((C7568r) C7368h.m31947b(this.f28116b, "sdk-version.json", C7568r.class));
        }
    }

    /* JADX INFO: renamed from: H */
    private void m31079H(AbstractC7479j2 abstractC7479j2) {
        try {
            AbstractC7205k0.a aVarM31468n = C7235u0.m31456k(this.f28115a, this.f28116b).m31468n();
            if (aVarM31468n != null) {
                for (Map.Entry entry : aVarM31468n.m31366a().entrySet()) {
                    abstractC7479j2.m32376d0((String) entry.getKey(), (String) entry.getValue());
                }
            }
        } catch (Throwable th) {
            this.f28116b.getLogger().mo30529b(EnumC7422f3.ERROR, "Error getting side loaded info.", th);
        }
    }

    /* JADX INFO: renamed from: I */
    private void m31080I(C7023V2 c7023v2) {
        m31094n(c7023v2);
        m31079H(c7023v2);
    }

    /* JADX INFO: renamed from: J */
    private void m31081J(C7023V2 c7023v2) {
        C6999Q3 c6999q3 = (C6999Q3) m31095o(this.f28116b, "trace.json", C6999Q3.class);
        if (c7023v2.m32349C().mo32167j() != null || c6999q3 == null) {
            return;
        }
        c7023v2.m32349C().mo32181z(c6999q3);
    }

    /* JADX INFO: renamed from: K */
    private void m31082K(C7023V2 c7023v2) {
        String str = (String) m31095o(this.f28116b, "transaction.json", String.class);
        if (c7023v2.m30774w0() == null) {
            c7023v2.m30765H0(str);
        }
    }

    /* JADX INFO: renamed from: L */
    private void m31083L(AbstractC7479j2 abstractC7479j2) {
        if (abstractC7479j2.m32363Q() == null) {
            abstractC7479j2.m32378f0((C7545I) m31095o(this.f28116b, "user.json", C7545I.class));
        }
    }

    /* JADX INFO: renamed from: e */
    private void m31087e(C7023V2 c7023v2) {
        m31074C(c7023v2);
        m31104x(c7023v2);
        m31103w(c7023v2);
        m31100t(c7023v2);
        m31078G(c7023v2);
        m31097q(c7023v2);
        m31073B(c7023v2);
    }

    /* JADX INFO: renamed from: f */
    private void m31088f(C7023V2 c7023v2) {
        m31076E(c7023v2);
        m31083L(c7023v2);
        m31077F(c7023v2);
        m31098r(c7023v2);
        m31105y(c7023v2);
        m31099s(c7023v2);
        m31082K(c7023v2);
        m31106z(c7023v2);
        m31072A(c7023v2);
        m31081J(c7023v2);
        m31075D(c7023v2);
    }

    /* JADX INFO: renamed from: i */
    private c m31089i(Object obj) {
        for (c cVar : this.f28120f) {
            if (cVar.mo31113b(obj)) {
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private C7552e m31090j() {
        C7552e c7552e = new C7552e();
        c7552e.m32776b0(Build.MANUFACTURER);
        c7552e.m32764P(Build.BRAND);
        c7552e.m32770V(AbstractC7205k0.m31353l(this.f28116b.getLogger()));
        c7552e.m32778d0(Build.MODEL);
        c7552e.m32779e0(Build.ID);
        c7552e.m32760L(AbstractC7205k0.m31351j());
        ActivityManager.MemoryInfo memoryInfoM31355n = AbstractC7205k0.m31355n(this.f28115a, this.f28116b.getLogger());
        if (memoryInfoM31355n != null) {
            c7552e.m32777c0(m31092l(memoryInfoM31355n));
        }
        c7552e.m32788n0(this.f28117c.m31142f());
        DisplayMetrics displayMetricsM31352k = AbstractC7205k0.m31352k(this.f28115a, this.f28116b.getLogger());
        if (displayMetricsM31352k != null) {
            c7552e.m32787m0(Integer.valueOf(displayMetricsM31352k.widthPixels));
            c7552e.m32786l0(Integer.valueOf(displayMetricsM31352k.heightPixels));
            c7552e.m32784j0(Float.valueOf(displayMetricsM31352k.density));
            c7552e.m32785k0(Integer.valueOf(displayMetricsM31352k.densityDpi));
        }
        if (c7552e.m32758J() == null) {
            c7552e.m32773Y(m31091k());
        }
        List listM31319c = C7188m.m31317a().m31319c();
        if (!listM31319c.isEmpty()) {
            c7552e.m32783i0(Double.valueOf(((Integer) Collections.max(listM31319c)).doubleValue()));
            c7552e.m32782h0(Integer.valueOf(listM31319c.size()));
        }
        return c7552e;
    }

    /* JADX INFO: renamed from: k */
    private String m31091k() {
        try {
            return (String) this.f28116b.getRuntimeManager().mo31306b(new InterfaceC7697a.a() { // from class: io.sentry.android.core.b0
                @Override // io.sentry.util.runtime.InterfaceC7697a.a
                public final Object run() {
                    return AbstractC7246z0.m31489a(this.f28103a.f28115a);
                }
            });
        } catch (Throwable th) {
            this.f28116b.getLogger().mo30529b(EnumC7422f3.ERROR, "Error getting installationId.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    private Long m31092l(ActivityManager.MemoryInfo memoryInfo) {
        return Long.valueOf(memoryInfo.totalMem);
    }

    /* JADX INFO: renamed from: m */
    private void m31093m(AbstractC7479j2 abstractC7479j2) {
        String str;
        C7561n c7561nMo32165h = abstractC7479j2.m32349C().mo32165h();
        abstractC7479j2.m32349C().mo32177u(C7235u0.m31456k(this.f28115a, this.f28116b).m31467l());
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

    /* JADX INFO: renamed from: n */
    private void m31094n(AbstractC7479j2 abstractC7479j2) {
        C7545I c7545iM32363Q = abstractC7479j2.m32363Q();
        if (c7545iM32363Q == null) {
            c7545iM32363Q = new C7545I();
            abstractC7479j2.m32378f0(c7545iM32363Q);
        }
        if (c7545iM32363Q.m32647i() == null) {
            c7545iM32363Q.m32653o(m31091k());
        }
        if (c7545iM32363Q.m32648j() == null && this.f28116b.isSendDefaultPii()) {
            c7545iM32363Q.m32654p("{{auto}}");
        }
    }

    /* JADX INFO: renamed from: o */
    private Object m31095o(C7725w3 c7725w3, String str, Class cls) {
        C7380t c7380t = this.f28119e;
        if (c7380t == null) {
            return null;
        }
        return c7380t.m31967B(c7725w3, str, cls);
    }

    /* JADX INFO: renamed from: p */
    private boolean m31096p(C7023V2 c7023v2) {
        String str = (String) C7368h.m31947b(this.f28116b, "replay-error-sample-rate.json", String.class);
        if (str == null) {
            return false;
        }
        try {
            if (Double.parseDouble(str) >= AbstractC7669B.m33335a().m33466c()) {
                return true;
            }
            this.f28116b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Not capturing replay for ANR %s due to not being sampled.", c7023v2.m32353G());
            return false;
        } catch (Throwable th) {
            this.f28116b.getLogger().mo30529b(EnumC7422f3.ERROR, "Error parsing replay sample rate.", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: q */
    private void m31097q(AbstractC7479j2 abstractC7479j2) {
        C7548a c7548aMo32162d = abstractC7479j2.m32349C().mo32162d();
        if (c7548aMo32162d == null) {
            c7548aMo32162d = new C7548a();
        }
        c7548aMo32162d.m32696o(AbstractC7205k0.m31350i(this.f28115a));
        PackageInfo packageInfoM31357p = AbstractC7205k0.m31357p(this.f28115a, this.f28117c);
        if (packageInfoM31357p != null) {
            c7548aMo32162d.m32695n(packageInfoM31357p.packageName);
        }
        String strM32356J = abstractC7479j2.m32356J() != null ? abstractC7479j2.m32356J() : (String) C7368h.m31947b(this.f28116b, "release.json", String.class);
        if (strM32356J != null) {
            try {
                String strSubstring = strM32356J.substring(strM32356J.indexOf(64) + 1, strM32356J.indexOf(43));
                String strSubstring2 = strM32356J.substring(strM32356J.indexOf(43) + 1);
                c7548aMo32162d.m32698q(strSubstring);
                c7548aMo32162d.m32694m(strSubstring2);
            } catch (Throwable unused) {
                this.f28116b.getLogger().mo30530c(EnumC7422f3.WARNING, "Failed to parse release from scope cache: %s", strM32356J);
            }
        }
        try {
            AbstractC7205k0.b bVarM31469o = C7235u0.m31456k(this.f28115a, this.f28116b).m31469o();
            if (bVarM31469o != null) {
                c7548aMo32162d.m32701t(Boolean.valueOf(bVarM31469o.m31368b()));
                if (bVarM31469o.m31367a() != null) {
                    c7548aMo32162d.m32702u(Arrays.asList(bVarM31469o.m31367a()));
                }
            }
        } catch (Throwable th) {
            this.f28116b.getLogger().mo30529b(EnumC7422f3.ERROR, "Error getting split apks info.", th);
        }
        abstractC7479j2.m32349C().mo32172o(c7548aMo32162d);
    }

    /* JADX INFO: renamed from: r */
    private void m31098r(AbstractC7479j2 abstractC7479j2) {
        List list = (List) m31095o(this.f28116b, "breadcrumbs.json", List.class);
        if (list == null) {
            return;
        }
        if (abstractC7479j2.m32348B() == null) {
            abstractC7479j2.m32365S(list);
        } else {
            abstractC7479j2.m32348B().addAll(list);
        }
    }

    /* JADX INFO: renamed from: s */
    private void m31099s(AbstractC7479j2 abstractC7479j2) {
        C7550c c7550c = (C7550c) m31095o(this.f28116b, "contexts.json", C7550c.class);
        if (c7550c == null) {
            return;
        }
        C7550c c7550cM32349C = abstractC7479j2.m32349C();
        for (Map.Entry entry : new C7550c(c7550c).mo32160b()) {
            Object value = entry.getValue();
            if (!"trace".equals(entry.getKey()) || !(value instanceof C6999Q3)) {
                if (!c7550cM32349C.mo32159a(entry.getKey())) {
                    c7550cM32349C.mo32169l((String) entry.getKey(), value);
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m31100t(AbstractC7479j2 abstractC7479j2) {
        C7551d c7551dM32350D = abstractC7479j2.m32350D();
        if (c7551dM32350D == null) {
            c7551dM32350D = new C7551d();
        }
        if (c7551dM32350D.m32719d() == null) {
            c7551dM32350D.m32720e(new ArrayList());
        }
        List listM32719d = c7551dM32350D.m32719d();
        if (listM32719d != null) {
            String str = (String) C7368h.m31947b(this.f28116b, "proguard-uuid.json", String.class);
            if (str != null) {
                DebugImage debugImage = new DebugImage();
                debugImage.setType(DebugImage.PROGUARD);
                debugImage.setUuid(str);
                listM32719d.add(debugImage);
            }
            abstractC7479j2.m32366T(c7551dM32350D);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public void m31101u(AbstractC7479j2 abstractC7479j2) {
        if (abstractC7479j2.m32355I() == null) {
            abstractC7479j2.m32371Y("java");
        }
    }

    /* JADX INFO: renamed from: v */
    private void m31102v(AbstractC7479j2 abstractC7479j2) {
        if (abstractC7479j2.m32349C().mo32163e() == null) {
            abstractC7479j2.m32349C().mo32174q(m31090j());
        }
    }

    /* JADX INFO: renamed from: w */
    private void m31103w(AbstractC7479j2 abstractC7479j2) {
        String str;
        if (abstractC7479j2.m32351E() == null) {
            abstractC7479j2.m32367U((String) C7368h.m31947b(this.f28116b, "dist.json", String.class));
        }
        if (abstractC7479j2.m32351E() != null || (str = (String) C7368h.m31947b(this.f28116b, "release.json", String.class)) == null) {
            return;
        }
        try {
            abstractC7479j2.m32367U(str.substring(str.indexOf(43) + 1));
        } catch (Throwable unused) {
            this.f28116b.getLogger().mo30530c(EnumC7422f3.WARNING, "Failed to parse release from scope cache: %s", str);
        }
    }

    /* JADX INFO: renamed from: x */
    private void m31104x(AbstractC7479j2 abstractC7479j2) {
        if (abstractC7479j2.m32352F() == null) {
            String environment = (String) C7368h.m31947b(this.f28116b, "environment.json", String.class);
            if (environment == null) {
                environment = this.f28116b.getEnvironment();
            }
            abstractC7479j2.m32368V(environment);
        }
    }

    /* JADX INFO: renamed from: y */
    private void m31105y(AbstractC7479j2 abstractC7479j2) {
        Map map = (Map) m31095o(this.f28116b, "extras.json", Map.class);
        if (map == null) {
            return;
        }
        if (abstractC7479j2.m32354H() == null) {
            abstractC7479j2.m32370X(new HashMap(map));
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!abstractC7479j2.m32354H().containsKey(entry.getKey())) {
                abstractC7479j2.m32354H().put((String) entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: z */
    private void m31106z(C7023V2 c7023v2) {
        List list = (List) m31095o(this.f28116b, "fingerprint.json", List.class);
        if (c7023v2.m30768q0() == null) {
            c7023v2.m30759B0(list);
        }
    }

    @Override // io.sentry.InterfaceC6925C
    /* JADX INFO: renamed from: g */
    public C7023V2 mo30259g(C7023V2 c7023v2, C6950H c6950h) {
        Object objM33396e = AbstractC7689l.m33396e(c6950h);
        if (!(objM33396e instanceof InterfaceC7442c)) {
            this.f28116b.getLogger().mo30530c(EnumC7422f3.WARNING, "The event is not Backfillable, but has been passed to BackfillingEventProcessor, skipping.", new Object[0]);
            return c7023v2;
        }
        InterfaceC7442c interfaceC7442c = (InterfaceC7442c) objM33396e;
        c cVarM31089i = m31089i(objM33396e);
        if (cVarM31089i != null) {
            cVarM31089i.mo31112a(c7023v2, interfaceC7442c, objM33396e);
        }
        m31093m(c7023v2);
        m31102v(c7023v2);
        if (!interfaceC7442c.mo30897b()) {
            this.f28116b.getLogger().mo30530c(EnumC7422f3.DEBUG, "The event is Backfillable, but should not be enriched, skipping.", new Object[0]);
            return c7023v2;
        }
        m31088f(c7023v2);
        m31087e(c7023v2);
        m31080I(c7023v2);
        if (cVarM31089i != null) {
            cVarM31089i.mo31114c(c7023v2, interfaceC7442c, objM33396e);
        }
        return c7023v2;
    }

    @Override // io.sentry.InterfaceC6925C
    /* JADX INFO: renamed from: h */
    public C7541E mo30260h(C7541E c7541e, C6950H c6950h) {
        return c7541e;
    }
}
