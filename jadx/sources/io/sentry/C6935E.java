package io.sentry;

import io.sentry.config.InterfaceC7400f;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: io.sentry.E */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6935E {

    /* JADX INFO: renamed from: A */
    private Boolean f27515A;

    /* JADX INFO: renamed from: B */
    private Boolean f27516B;

    /* JADX INFO: renamed from: C */
    private Boolean f27517C;

    /* JADX INFO: renamed from: D */
    private String f27518D;

    /* JADX INFO: renamed from: E */
    private List f27519E;

    /* JADX INFO: renamed from: F */
    private List f27520F;

    /* JADX INFO: renamed from: G */
    private Boolean f27521G;

    /* JADX INFO: renamed from: H */
    private Boolean f27522H;

    /* JADX INFO: renamed from: I */
    private Boolean f27523I;

    /* JADX INFO: renamed from: J */
    private Boolean f27524J;

    /* JADX INFO: renamed from: K */
    private Boolean f27525K;

    /* JADX INFO: renamed from: L */
    private Boolean f27526L;

    /* JADX INFO: renamed from: M */
    private Double f27527M;

    /* JADX INFO: renamed from: N */
    private String f27528N;

    /* JADX INFO: renamed from: O */
    private EnumC7632t1 f27529O;

    /* JADX INFO: renamed from: P */
    private C7725w3.f f27530P;

    /* JADX INFO: renamed from: a */
    private String f27531a;

    /* JADX INFO: renamed from: b */
    private String f27532b;

    /* JADX INFO: renamed from: c */
    private String f27533c;

    /* JADX INFO: renamed from: d */
    private String f27534d;

    /* JADX INFO: renamed from: e */
    private String f27535e;

    /* JADX INFO: renamed from: f */
    private Boolean f27536f;

    /* JADX INFO: renamed from: g */
    private Boolean f27537g;

    /* JADX INFO: renamed from: h */
    private Boolean f27538h;

    /* JADX INFO: renamed from: i */
    private Double f27539i;

    /* JADX INFO: renamed from: j */
    private Double f27540j;

    /* JADX INFO: renamed from: k */
    private C7725w3.n f27541k;

    /* JADX INFO: renamed from: m */
    private C7725w3.m f27543m;

    /* JADX INFO: renamed from: r */
    private String f27548r;

    /* JADX INFO: renamed from: s */
    private Long f27549s;

    /* JADX INFO: renamed from: u */
    private List f27551u;

    /* JADX INFO: renamed from: v */
    private Boolean f27552v;

    /* JADX INFO: renamed from: w */
    private Boolean f27553w;

    /* JADX INFO: renamed from: y */
    private Boolean f27555y;

    /* JADX INFO: renamed from: z */
    private Boolean f27556z;

    /* JADX INFO: renamed from: l */
    private final Map f27542l = new ConcurrentHashMap();

    /* JADX INFO: renamed from: n */
    private final List f27544n = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: o */
    private final List f27545o = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: p */
    private List f27546p = null;

    /* JADX INFO: renamed from: q */
    private final List f27547q = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: t */
    private final Set f27550t = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: x */
    private Set f27554x = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: g */
    public static C6935E m30291g(InterfaceC7400f interfaceC7400f, ILogger iLogger) {
        C6935E c6935e = new C6935E();
        c6935e.m30328b0(interfaceC7400f.getProperty("dsn"));
        c6935e.m30345k0(interfaceC7400f.getProperty("environment"));
        c6935e.m30375z0(interfaceC7400f.getProperty("release"));
        c6935e.m30326a0(interfaceC7400f.getProperty("dist"));
        c6935e.m30299D0(interfaceC7400f.getProperty("servername"));
        c6935e.m30341i0(interfaceC7400f.m32037a("uncaught.handler.enabled"));
        c6935e.m30361s0(interfaceC7400f.m32037a("uncaught.handler.print-stacktrace"));
        c6935e.m30305G0(interfaceC7400f.m32040d("traces-sample-rate"));
        c6935e.m30367v0(interfaceC7400f.m32040d("profiles-sample-rate"));
        c6935e.m30324Z(interfaceC7400f.m32037a("debug"));
        c6935e.m30332d0(interfaceC7400f.m32037a("enable-deduplication"));
        c6935e.m30293A0(interfaceC7400f.m32037a("send-client-reports"));
        c6935e.m30347l0(interfaceC7400f.m32037a("force-init"));
        String property = interfaceC7400f.getProperty("max-request-body-size");
        if (property != null) {
            c6935e.m30359r0(C7725w3.n.valueOf(property.toUpperCase(Locale.ROOT)));
        }
        for (Map.Entry entry : interfaceC7400f.getMap("tags").entrySet()) {
            c6935e.m30303F0((String) entry.getKey(), (String) entry.getValue());
        }
        String property2 = interfaceC7400f.getProperty("proxy.host");
        String property3 = interfaceC7400f.getProperty("proxy.user");
        String property4 = interfaceC7400f.getProperty("proxy.pass");
        String strM32041e = interfaceC7400f.m32041e("proxy.port", "80");
        if (property2 != null) {
            c6935e.m30373y0(new C7725w3.m(property2, strM32041e, property3, property4));
        }
        Iterator it = interfaceC7400f.m32042f("in-app-includes").iterator();
        while (it.hasNext()) {
            c6935e.m30333e((String) it.next());
        }
        Iterator it2 = interfaceC7400f.m32042f("in-app-excludes").iterator();
        while (it2.hasNext()) {
            c6935e.m30331d((String) it2.next());
        }
        List listM32042f = interfaceC7400f.getProperty("trace-propagation-targets") != null ? interfaceC7400f.m32042f("trace-propagation-targets") : null;
        if (listM32042f == null && interfaceC7400f.getProperty("tracing-origins") != null) {
            listM32042f = interfaceC7400f.m32042f("tracing-origins");
        }
        if (listM32042f != null) {
            Iterator it3 = listM32042f.iterator();
            while (it3.hasNext()) {
                c6935e.m30335f((String) it3.next());
            }
        }
        Iterator it4 = interfaceC7400f.m32042f("context-tags").iterator();
        while (it4.hasNext()) {
            c6935e.m30327b((String) it4.next());
        }
        c6935e.m30371x0(interfaceC7400f.getProperty("proguard-uuid"));
        Iterator it5 = interfaceC7400f.m32042f("bundle-ids").iterator();
        while (it5.hasNext()) {
            c6935e.m30325a((String) it5.next());
        }
        c6935e.m30351n0(interfaceC7400f.m32039c("idle-timeout"));
        c6935e.m30355p0(interfaceC7400f.m32038b("ignored-errors"));
        c6935e.m30343j0(interfaceC7400f.m32037a("enabled"));
        c6935e.m30337g0(interfaceC7400f.m32037a("enable-pretty-serialization-output"));
        c6935e.m30297C0(interfaceC7400f.m32037a("send-modules"));
        c6935e.m30295B0(interfaceC7400f.m32037a("send-default-pii"));
        c6935e.m30353o0(interfaceC7400f.m32038b("ignored-checkins"));
        c6935e.m30357q0(interfaceC7400f.m32038b("ignored-transactions"));
        c6935e.m30330c0(interfaceC7400f.m32037a("enable-backpressure-handling"));
        c6935e.m30349m0(interfaceC7400f.m32037a("global-hub-mode"));
        c6935e.m30322X(interfaceC7400f.m32037a("capture-open-telemetry-events"));
        c6935e.m30334e0(interfaceC7400f.m32037a("logs.enabled"));
        c6935e.m30336f0(interfaceC7400f.m32037a("metrics.enabled"));
        for (String str : interfaceC7400f.m32042f("ignored-exceptions-for-type")) {
            try {
                Class<?> cls = Class.forName(str);
                if (Throwable.class.isAssignableFrom(cls)) {
                    c6935e.m30329c(cls);
                } else {
                    iLogger.mo30530c(EnumC7422f3.WARNING, "Skipping setting %s as ignored-exception-for-type. Reason: %s does not extend Throwable", str, str);
                }
            } catch (ClassNotFoundException unused) {
                iLogger.mo30530c(EnumC7422f3.WARNING, "Skipping setting %s as ignored-exception-for-type. Reason: %s class is not found", str, str);
            }
        }
        Long lM32039c = interfaceC7400f.m32039c("cron.default-checkin-margin");
        Long lM32039c2 = interfaceC7400f.m32039c("cron.default-max-runtime");
        String property5 = interfaceC7400f.getProperty("cron.default-timezone");
        Long lM32039c3 = interfaceC7400f.m32039c("cron.default-failure-issue-threshold");
        Long lM32039c4 = interfaceC7400f.m32039c("cron.default-recovery-threshold");
        if (lM32039c != null || lM32039c2 != null || property5 != null || lM32039c3 != null || lM32039c4 != null) {
            C7725w3.f fVar = new C7725w3.f();
            fVar.m33613f(lM32039c);
            fVar.m33615h(lM32039c2);
            fVar.m33617j(property5);
            fVar.m33614g(lM32039c3);
            fVar.m33616i(lM32039c4);
            c6935e.m30323Y(fVar);
        }
        c6935e.m30339h0(interfaceC7400f.m32037a("enable-spotlight"));
        c6935e.m30301E0(interfaceC7400f.getProperty("spotlight-connection-url"));
        c6935e.m30365u0(interfaceC7400f.m32040d("profile-session-sample-rate"));
        c6935e.m30369w0(interfaceC7400f.getProperty("profiling-traces-dir-path"));
        String property6 = interfaceC7400f.getProperty("profile-lifecycle");
        if (property6 != null && !property6.isEmpty()) {
            c6935e.m30363t0(EnumC7632t1.valueOf(property6.toUpperCase()));
        }
        return c6935e;
    }

    /* JADX INFO: renamed from: A */
    public Double m30292A() {
        return this.f27527M;
    }

    /* JADX INFO: renamed from: A0 */
    public void m30293A0(Boolean bool) {
        this.f27553w = bool;
    }

    /* JADX INFO: renamed from: B */
    public Double m30294B() {
        return this.f27540j;
    }

    /* JADX INFO: renamed from: B0 */
    public void m30295B0(Boolean bool) {
        this.f27522H = bool;
    }

    /* JADX INFO: renamed from: C */
    public String m30296C() {
        return this.f27528N;
    }

    /* JADX INFO: renamed from: C0 */
    public void m30297C0(Boolean bool) {
        this.f27521G = bool;
    }

    /* JADX INFO: renamed from: D */
    public String m30298D() {
        return this.f27548r;
    }

    /* JADX INFO: renamed from: D0 */
    public void m30299D0(String str) {
        this.f27535e = str;
    }

    /* JADX INFO: renamed from: E */
    public C7725w3.m m30300E() {
        return this.f27543m;
    }

    /* JADX INFO: renamed from: E0 */
    public void m30301E0(String str) {
        this.f27518D = str;
    }

    /* JADX INFO: renamed from: F */
    public String m30302F() {
        return this.f27533c;
    }

    /* JADX INFO: renamed from: F0 */
    public void m30303F0(String str, String str2) {
        this.f27542l.put(str, str2);
    }

    /* JADX INFO: renamed from: G */
    public Boolean m30304G() {
        return this.f27553w;
    }

    /* JADX INFO: renamed from: G0 */
    public void m30305G0(Double d10) {
        this.f27539i = d10;
    }

    /* JADX INFO: renamed from: H */
    public String m30306H() {
        return this.f27535e;
    }

    /* JADX INFO: renamed from: I */
    public String m30307I() {
        return this.f27518D;
    }

    /* JADX INFO: renamed from: J */
    public Map m30308J() {
        return this.f27542l;
    }

    /* JADX INFO: renamed from: K */
    public List m30309K() {
        return this.f27546p;
    }

    /* JADX INFO: renamed from: L */
    public Double m30310L() {
        return this.f27539i;
    }

    /* JADX INFO: renamed from: M */
    public Boolean m30311M() {
        return this.f27526L;
    }

    /* JADX INFO: renamed from: N */
    public Boolean m30312N() {
        return this.f27523I;
    }

    /* JADX INFO: renamed from: O */
    public Boolean m30313O() {
        return this.f27516B;
    }

    /* JADX INFO: renamed from: P */
    public Boolean m30314P() {
        return this.f27517C;
    }

    /* JADX INFO: renamed from: Q */
    public Boolean m30315Q() {
        return this.f27556z;
    }

    /* JADX INFO: renamed from: R */
    public Boolean m30316R() {
        return this.f27515A;
    }

    /* JADX INFO: renamed from: S */
    public Boolean m30317S() {
        return this.f27555y;
    }

    /* JADX INFO: renamed from: T */
    public Boolean m30318T() {
        return this.f27525K;
    }

    /* JADX INFO: renamed from: U */
    public Boolean m30319U() {
        return this.f27524J;
    }

    /* JADX INFO: renamed from: V */
    public Boolean m30320V() {
        return this.f27522H;
    }

    /* JADX INFO: renamed from: W */
    public Boolean m30321W() {
        return this.f27521G;
    }

    /* JADX INFO: renamed from: X */
    public void m30322X(Boolean bool) {
        this.f27526L = bool;
    }

    /* JADX INFO: renamed from: Y */
    public void m30323Y(C7725w3.f fVar) {
        this.f27530P = fVar;
    }

    /* JADX INFO: renamed from: Z */
    public void m30324Z(Boolean bool) {
        this.f27537g = bool;
    }

    /* JADX INFO: renamed from: a */
    public void m30325a(String str) {
        this.f27554x.add(str);
    }

    /* JADX INFO: renamed from: a0 */
    public void m30326a0(String str) {
        this.f27534d = str;
    }

    /* JADX INFO: renamed from: b */
    public void m30327b(String str) {
        this.f27547q.add(str);
    }

    /* JADX INFO: renamed from: b0 */
    public void m30328b0(String str) {
        this.f27531a = str;
    }

    /* JADX INFO: renamed from: c */
    public void m30329c(Class cls) {
        this.f27550t.add(cls);
    }

    /* JADX INFO: renamed from: c0 */
    public void m30330c0(Boolean bool) {
        this.f27523I = bool;
    }

    /* JADX INFO: renamed from: d */
    public void m30331d(String str) {
        this.f27544n.add(str);
    }

    /* JADX INFO: renamed from: d0 */
    public void m30332d0(Boolean bool) {
        this.f27538h = bool;
    }

    /* JADX INFO: renamed from: e */
    public void m30333e(String str) {
        this.f27545o.add(str);
    }

    /* JADX INFO: renamed from: e0 */
    public void m30334e0(Boolean bool) {
        this.f27516B = bool;
    }

    /* JADX INFO: renamed from: f */
    public void m30335f(String str) {
        if (this.f27546p == null) {
            this.f27546p = new CopyOnWriteArrayList();
        }
        if (str.isEmpty()) {
            return;
        }
        this.f27546p.add(str);
    }

    /* JADX INFO: renamed from: f0 */
    public void m30336f0(Boolean bool) {
        this.f27517C = bool;
    }

    /* JADX INFO: renamed from: g0 */
    public void m30337g0(Boolean bool) {
        this.f27556z = bool;
    }

    /* JADX INFO: renamed from: h */
    public Set m30338h() {
        return this.f27554x;
    }

    /* JADX INFO: renamed from: h0 */
    public void m30339h0(Boolean bool) {
        this.f27515A = bool;
    }

    /* JADX INFO: renamed from: i */
    public List m30340i() {
        return this.f27547q;
    }

    /* JADX INFO: renamed from: i0 */
    public void m30341i0(Boolean bool) {
        this.f27536f = bool;
    }

    /* JADX INFO: renamed from: j */
    public C7725w3.f m30342j() {
        return this.f27530P;
    }

    /* JADX INFO: renamed from: j0 */
    public void m30343j0(Boolean bool) {
        this.f27555y = bool;
    }

    /* JADX INFO: renamed from: k */
    public Boolean m30344k() {
        return this.f27537g;
    }

    /* JADX INFO: renamed from: k0 */
    public void m30345k0(String str) {
        this.f27532b = str;
    }

    /* JADX INFO: renamed from: l */
    public String m30346l() {
        return this.f27534d;
    }

    /* JADX INFO: renamed from: l0 */
    public void m30347l0(Boolean bool) {
        this.f27525K = bool;
    }

    /* JADX INFO: renamed from: m */
    public String m30348m() {
        return this.f27531a;
    }

    /* JADX INFO: renamed from: m0 */
    public void m30349m0(Boolean bool) {
        this.f27524J = bool;
    }

    /* JADX INFO: renamed from: n */
    public Boolean m30350n() {
        return this.f27538h;
    }

    /* JADX INFO: renamed from: n0 */
    public void m30351n0(Long l10) {
        this.f27549s = l10;
    }

    /* JADX INFO: renamed from: o */
    public Boolean m30352o() {
        return this.f27536f;
    }

    /* JADX INFO: renamed from: o0 */
    public void m30353o0(List list) {
        this.f27519E = list;
    }

    /* JADX INFO: renamed from: p */
    public String m30354p() {
        return this.f27532b;
    }

    /* JADX INFO: renamed from: p0 */
    public void m30355p0(List list) {
        this.f27551u = list;
    }

    /* JADX INFO: renamed from: q */
    public Long m30356q() {
        return this.f27549s;
    }

    /* JADX INFO: renamed from: q0 */
    public void m30357q0(List list) {
        this.f27520F = list;
    }

    /* JADX INFO: renamed from: r */
    public List m30358r() {
        return this.f27519E;
    }

    /* JADX INFO: renamed from: r0 */
    public void m30359r0(C7725w3.n nVar) {
        this.f27541k = nVar;
    }

    /* JADX INFO: renamed from: s */
    public List m30360s() {
        return this.f27551u;
    }

    /* JADX INFO: renamed from: s0 */
    public void m30361s0(Boolean bool) {
        this.f27552v = bool;
    }

    /* JADX INFO: renamed from: t */
    public Set m30362t() {
        return this.f27550t;
    }

    /* JADX INFO: renamed from: t0 */
    public void m30363t0(EnumC7632t1 enumC7632t1) {
        this.f27529O = enumC7632t1;
    }

    /* JADX INFO: renamed from: u */
    public List m30364u() {
        return this.f27520F;
    }

    /* JADX INFO: renamed from: u0 */
    public void m30365u0(Double d10) {
        this.f27527M = d10;
    }

    /* JADX INFO: renamed from: v */
    public List m30366v() {
        return this.f27544n;
    }

    /* JADX INFO: renamed from: v0 */
    public void m30367v0(Double d10) {
        this.f27540j = d10;
    }

    /* JADX INFO: renamed from: w */
    public List m30368w() {
        return this.f27545o;
    }

    /* JADX INFO: renamed from: w0 */
    public void m30369w0(String str) {
        this.f27528N = str;
    }

    /* JADX INFO: renamed from: x */
    public C7725w3.n m30370x() {
        return this.f27541k;
    }

    /* JADX INFO: renamed from: x0 */
    public void m30371x0(String str) {
        this.f27548r = str;
    }

    /* JADX INFO: renamed from: y */
    public Boolean m30372y() {
        return this.f27552v;
    }

    /* JADX INFO: renamed from: y0 */
    public void m30373y0(C7725w3.m mVar) {
        this.f27543m = mVar;
    }

    /* JADX INFO: renamed from: z */
    public EnumC7632t1 m30374z() {
        return this.f27529O;
    }

    /* JADX INFO: renamed from: z0 */
    public void m30375z0(String str) {
        this.f27533c = str;
    }
}
