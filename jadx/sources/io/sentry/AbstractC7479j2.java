package io.sentry;

import io.sentry.exception.C7416a;
import io.sentry.protocol.C7545I;
import io.sentry.protocol.C7550c;
import io.sentry.protocol.C7551d;
import io.sentry.protocol.C7562o;
import io.sentry.protocol.C7568r;
import io.sentry.protocol.C7574x;
import io.sentry.util.AbstractC7680c;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.j2 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7479j2 {

    /* JADX INFO: renamed from: a */
    private C7574x f29207a;

    /* JADX INFO: renamed from: b */
    private final C7550c f29208b;

    /* JADX INFO: renamed from: c */
    private C7568r f29209c;

    /* JADX INFO: renamed from: d */
    private C7562o f29210d;

    /* JADX INFO: renamed from: e */
    private Map f29211e;

    /* JADX INFO: renamed from: f */
    private String f29212f;

    /* JADX INFO: renamed from: i */
    private String f29213i;

    /* JADX INFO: renamed from: n */
    private String f29214n;

    /* JADX INFO: renamed from: o */
    private C7545I f29215o;

    /* JADX INFO: renamed from: p */
    protected transient Throwable f29216p;

    /* JADX INFO: renamed from: q */
    private String f29217q;

    /* JADX INFO: renamed from: r */
    private String f29218r;

    /* JADX INFO: renamed from: s */
    private List f29219s;

    /* JADX INFO: renamed from: t */
    private C7551d f29220t;

    /* JADX INFO: renamed from: u */
    private Map f29221u;

    /* JADX INFO: renamed from: io.sentry.j2$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public boolean m32379a(AbstractC7479j2 abstractC7479j2, String str, InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            str.getClass();
            switch (str) {
                case "debug_meta":
                    abstractC7479j2.f29220t = (C7551d) interfaceC7478j1.mo32308d1(iLogger, new C7551d.a());
                    return true;
                case "server_name":
                    abstractC7479j2.f29217q = interfaceC7478j1.mo32309f0();
                    return true;
                case "contexts":
                    abstractC7479j2.f29208b.mo32170m(new C7550c.a().mo30240a(interfaceC7478j1, iLogger));
                    return true;
                case "environment":
                    abstractC7479j2.f29213i = interfaceC7478j1.mo32309f0();
                    return true;
                case "breadcrumbs":
                    abstractC7479j2.f29219s = interfaceC7478j1.mo32316u1(iLogger, new C7410e.a());
                    return true;
                case "sdk":
                    abstractC7479j2.f29209c = (C7568r) interfaceC7478j1.mo32308d1(iLogger, new C7568r.a());
                    return true;
                case "dist":
                    abstractC7479j2.f29218r = interfaceC7478j1.mo32309f0();
                    return true;
                case "tags":
                    abstractC7479j2.f29211e = AbstractC7680c.m33363b((Map) interfaceC7478j1.mo32312n1());
                    return true;
                case "user":
                    abstractC7479j2.f29215o = (C7545I) interfaceC7478j1.mo32308d1(iLogger, new C7545I.a());
                    return true;
                case "extra":
                    abstractC7479j2.f29221u = AbstractC7680c.m33363b((Map) interfaceC7478j1.mo32312n1());
                    return true;
                case "event_id":
                    abstractC7479j2.f29207a = (C7574x) interfaceC7478j1.mo32308d1(iLogger, new C7574x.a());
                    return true;
                case "release":
                    abstractC7479j2.f29212f = interfaceC7478j1.mo32309f0();
                    return true;
                case "request":
                    abstractC7479j2.f29210d = (C7562o) interfaceC7478j1.mo32308d1(iLogger, new C7562o.a());
                    return true;
                case "platform":
                    abstractC7479j2.f29214n = interfaceC7478j1.mo32309f0();
                    return true;
                default:
                    return false;
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.j2$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public void m32380a(AbstractC7479j2 abstractC7479j2, InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
            if (abstractC7479j2.f29207a != null) {
                interfaceC7484k1.mo32397l("event_id").mo32394i(iLogger, abstractC7479j2.f29207a);
            }
            interfaceC7484k1.mo32397l("contexts").mo32394i(iLogger, abstractC7479j2.f29208b);
            if (abstractC7479j2.f29209c != null) {
                interfaceC7484k1.mo32397l("sdk").mo32394i(iLogger, abstractC7479j2.f29209c);
            }
            if (abstractC7479j2.f29210d != null) {
                interfaceC7484k1.mo32397l("request").mo32394i(iLogger, abstractC7479j2.f29210d);
            }
            if (abstractC7479j2.f29211e != null && !abstractC7479j2.f29211e.isEmpty()) {
                interfaceC7484k1.mo32397l("tags").mo32394i(iLogger, abstractC7479j2.f29211e);
            }
            if (abstractC7479j2.f29212f != null) {
                interfaceC7484k1.mo32397l("release").mo32388c(abstractC7479j2.f29212f);
            }
            if (abstractC7479j2.f29213i != null) {
                interfaceC7484k1.mo32397l("environment").mo32388c(abstractC7479j2.f29213i);
            }
            if (abstractC7479j2.f29214n != null) {
                interfaceC7484k1.mo32397l("platform").mo32388c(abstractC7479j2.f29214n);
            }
            if (abstractC7479j2.f29215o != null) {
                interfaceC7484k1.mo32397l("user").mo32394i(iLogger, abstractC7479j2.f29215o);
            }
            if (abstractC7479j2.f29217q != null) {
                interfaceC7484k1.mo32397l("server_name").mo32388c(abstractC7479j2.f29217q);
            }
            if (abstractC7479j2.f29218r != null) {
                interfaceC7484k1.mo32397l("dist").mo32388c(abstractC7479j2.f29218r);
            }
            if (abstractC7479j2.f29219s != null && !abstractC7479j2.f29219s.isEmpty()) {
                interfaceC7484k1.mo32397l("breadcrumbs").mo32394i(iLogger, abstractC7479j2.f29219s);
            }
            if (abstractC7479j2.f29220t != null) {
                interfaceC7484k1.mo32397l("debug_meta").mo32394i(iLogger, abstractC7479j2.f29220t);
            }
            if (abstractC7479j2.f29221u == null || abstractC7479j2.f29221u.isEmpty()) {
                return;
            }
            interfaceC7484k1.mo32397l("extra").mo32394i(iLogger, abstractC7479j2.f29221u);
        }
    }

    protected AbstractC7479j2(C7574x c7574x) {
        this.f29208b = new C7550c();
        this.f29207a = c7574x;
    }

    /* JADX INFO: renamed from: B */
    public List m32348B() {
        return this.f29219s;
    }

    /* JADX INFO: renamed from: C */
    public C7550c m32349C() {
        return this.f29208b;
    }

    /* JADX INFO: renamed from: D */
    public C7551d m32350D() {
        return this.f29220t;
    }

    /* JADX INFO: renamed from: E */
    public String m32351E() {
        return this.f29218r;
    }

    /* JADX INFO: renamed from: F */
    public String m32352F() {
        return this.f29213i;
    }

    /* JADX INFO: renamed from: G */
    public C7574x m32353G() {
        return this.f29207a;
    }

    /* JADX INFO: renamed from: H */
    public Map m32354H() {
        return this.f29221u;
    }

    /* JADX INFO: renamed from: I */
    public String m32355I() {
        return this.f29214n;
    }

    /* JADX INFO: renamed from: J */
    public String m32356J() {
        return this.f29212f;
    }

    /* JADX INFO: renamed from: K */
    public C7562o m32357K() {
        return this.f29210d;
    }

    /* JADX INFO: renamed from: L */
    public C7568r m32358L() {
        return this.f29209c;
    }

    /* JADX INFO: renamed from: M */
    public String m32359M() {
        return this.f29217q;
    }

    /* JADX INFO: renamed from: N */
    public Map m32360N() {
        return this.f29211e;
    }

    /* JADX INFO: renamed from: O */
    public Throwable m32361O() {
        Throwable th = this.f29216p;
        return th instanceof C7416a ? ((C7416a) th).m32130c() : th;
    }

    /* JADX INFO: renamed from: P */
    public Throwable m32362P() {
        return this.f29216p;
    }

    /* JADX INFO: renamed from: Q */
    public C7545I m32363Q() {
        return this.f29215o;
    }

    /* JADX INFO: renamed from: R */
    public void m32364R(String str) {
        Map map = this.f29211e;
        if (map == null || str == null) {
            return;
        }
        map.remove(str);
    }

    /* JADX INFO: renamed from: S */
    public void m32365S(List list) {
        this.f29219s = AbstractC7680c.m33362a(list);
    }

    /* JADX INFO: renamed from: T */
    public void m32366T(C7551d c7551d) {
        this.f29220t = c7551d;
    }

    /* JADX INFO: renamed from: U */
    public void m32367U(String str) {
        this.f29218r = str;
    }

    /* JADX INFO: renamed from: V */
    public void m32368V(String str) {
        this.f29213i = str;
    }

    /* JADX INFO: renamed from: W */
    public void m32369W(C7574x c7574x) {
        this.f29207a = c7574x;
    }

    /* JADX INFO: renamed from: X */
    public void m32370X(Map map) {
        this.f29221u = AbstractC7680c.m33364c(map);
    }

    /* JADX INFO: renamed from: Y */
    public void m32371Y(String str) {
        this.f29214n = str;
    }

    /* JADX INFO: renamed from: Z */
    public void m32372Z(String str) {
        this.f29212f = str;
    }

    /* JADX INFO: renamed from: a0 */
    public void m32373a0(C7562o c7562o) {
        this.f29210d = c7562o;
    }

    /* JADX INFO: renamed from: b0 */
    public void m32374b0(C7568r c7568r) {
        this.f29209c = c7568r;
    }

    /* JADX INFO: renamed from: c0 */
    public void m32375c0(String str) {
        this.f29217q = str;
    }

    /* JADX INFO: renamed from: d0 */
    public void m32376d0(String str, String str2) {
        if (this.f29211e == null) {
            this.f29211e = new HashMap();
        }
        if (str == null) {
            return;
        }
        if (str2 == null) {
            m32364R(str);
        } else {
            this.f29211e.put(str, str2);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public void m32377e0(Map map) {
        this.f29211e = AbstractC7680c.m33364c(map);
    }

    /* JADX INFO: renamed from: f0 */
    public void m32378f0(C7545I c7545i) {
        this.f29215o = c7545i;
    }

    protected AbstractC7479j2() {
        this(new C7574x());
    }
}
