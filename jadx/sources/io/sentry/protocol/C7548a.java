package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7680c;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7548a implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29408a;

    /* JADX INFO: renamed from: b */
    private Date f29409b;

    /* JADX INFO: renamed from: c */
    private String f29410c;

    /* JADX INFO: renamed from: d */
    private String f29411d;

    /* JADX INFO: renamed from: e */
    private String f29412e;

    /* JADX INFO: renamed from: f */
    private String f29413f;

    /* JADX INFO: renamed from: i */
    private String f29414i;

    /* JADX INFO: renamed from: n */
    private Map f29415n;

    /* JADX INFO: renamed from: o */
    private List f29416o;

    /* JADX INFO: renamed from: p */
    private String f29417p;

    /* JADX INFO: renamed from: q */
    private Boolean f29418q;

    /* JADX INFO: renamed from: r */
    private Boolean f29419r;

    /* JADX INFO: renamed from: s */
    private List f29420s;

    /* JADX INFO: renamed from: t */
    private Map f29421t;

    /* JADX INFO: renamed from: io.sentry.protocol.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7548a mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7548a c7548a = new C7548a();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "split_names":
                        List list = (List) interfaceC7478j1.mo32312n1();
                        if (list == null) {
                            break;
                        } else {
                            c7548a.m32702u(list);
                            break;
                        }
                        break;
                    case "device_app_hash":
                        c7548a.f29410c = interfaceC7478j1.mo32309f0();
                        break;
                    case "start_type":
                        c7548a.f29417p = interfaceC7478j1.mo32309f0();
                        break;
                    case "view_names":
                        List list2 = (List) interfaceC7478j1.mo32312n1();
                        if (list2 == null) {
                            break;
                        } else {
                            c7548a.m32705x(list2);
                            break;
                        }
                        break;
                    case "app_version":
                        c7548a.f29413f = interfaceC7478j1.mo32309f0();
                        break;
                    case "in_foreground":
                        c7548a.f29418q = interfaceC7478j1.mo32302M0();
                        break;
                    case "build_type":
                        c7548a.f29411d = interfaceC7478j1.mo32309f0();
                        break;
                    case "app_identifier":
                        c7548a.f29408a = interfaceC7478j1.mo32309f0();
                        break;
                    case "app_start_time":
                        c7548a.f29409b = interfaceC7478j1.mo32301I0(iLogger);
                        break;
                    case "permissions":
                        c7548a.f29415n = AbstractC7680c.m33363b((Map) interfaceC7478j1.mo32312n1());
                        break;
                    case "app_name":
                        c7548a.f29412e = interfaceC7478j1.mo32309f0();
                        break;
                    case "app_build":
                        c7548a.f29414i = interfaceC7478j1.mo32309f0();
                        break;
                    case "is_split_apks":
                        c7548a.f29419r = interfaceC7478j1.mo32302M0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            c7548a.m32704w(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7548a;
        }
    }

    public C7548a() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7548a.class == obj.getClass()) {
            C7548a c7548a = (C7548a) obj;
            if (AbstractC7706w.m33456a(this.f29408a, c7548a.f29408a) && AbstractC7706w.m33456a(this.f29409b, c7548a.f29409b) && AbstractC7706w.m33456a(this.f29410c, c7548a.f29410c) && AbstractC7706w.m33456a(this.f29411d, c7548a.f29411d) && AbstractC7706w.m33456a(this.f29412e, c7548a.f29412e) && AbstractC7706w.m33456a(this.f29413f, c7548a.f29413f) && AbstractC7706w.m33456a(this.f29414i, c7548a.f29414i) && AbstractC7706w.m33456a(this.f29415n, c7548a.f29415n) && AbstractC7706w.m33456a(this.f29418q, c7548a.f29418q) && AbstractC7706w.m33456a(this.f29416o, c7548a.f29416o) && AbstractC7706w.m33456a(this.f29417p, c7548a.f29417p) && AbstractC7706w.m33456a(this.f29419r, c7548a.f29419r) && AbstractC7706w.m33456a(this.f29420s, c7548a.f29420s)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f29408a, this.f29409b, this.f29410c, this.f29411d, this.f29412e, this.f29413f, this.f29414i, this.f29415n, this.f29418q, this.f29416o, this.f29417p, this.f29419r, this.f29420s);
    }

    /* JADX INFO: renamed from: l */
    public Boolean m32693l() {
        return this.f29418q;
    }

    /* JADX INFO: renamed from: m */
    public void m32694m(String str) {
        this.f29414i = str;
    }

    /* JADX INFO: renamed from: n */
    public void m32695n(String str) {
        this.f29408a = str;
    }

    /* JADX INFO: renamed from: o */
    public void m32696o(String str) {
        this.f29412e = str;
    }

    /* JADX INFO: renamed from: p */
    public void m32697p(Date date) {
        this.f29409b = date;
    }

    /* JADX INFO: renamed from: q */
    public void m32698q(String str) {
        this.f29413f = str;
    }

    /* JADX INFO: renamed from: r */
    public void m32699r(Boolean bool) {
        this.f29418q = bool;
    }

    /* JADX INFO: renamed from: s */
    public void m32700s(Map map) {
        this.f29415n = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29408a != null) {
            interfaceC7484k1.mo32397l("app_identifier").mo32388c(this.f29408a);
        }
        if (this.f29409b != null) {
            interfaceC7484k1.mo32397l("app_start_time").mo32394i(iLogger, this.f29409b);
        }
        if (this.f29410c != null) {
            interfaceC7484k1.mo32397l("device_app_hash").mo32388c(this.f29410c);
        }
        if (this.f29411d != null) {
            interfaceC7484k1.mo32397l("build_type").mo32388c(this.f29411d);
        }
        if (this.f29412e != null) {
            interfaceC7484k1.mo32397l("app_name").mo32388c(this.f29412e);
        }
        if (this.f29413f != null) {
            interfaceC7484k1.mo32397l("app_version").mo32388c(this.f29413f);
        }
        if (this.f29414i != null) {
            interfaceC7484k1.mo32397l("app_build").mo32388c(this.f29414i);
        }
        Map map = this.f29415n;
        if (map != null && !map.isEmpty()) {
            interfaceC7484k1.mo32397l("permissions").mo32394i(iLogger, this.f29415n);
        }
        if (this.f29418q != null) {
            interfaceC7484k1.mo32397l("in_foreground").mo32395j(this.f29418q);
        }
        if (this.f29416o != null) {
            interfaceC7484k1.mo32397l("view_names").mo32394i(iLogger, this.f29416o);
        }
        if (this.f29417p != null) {
            interfaceC7484k1.mo32397l("start_type").mo32388c(this.f29417p);
        }
        if (this.f29419r != null) {
            interfaceC7484k1.mo32397l("is_split_apks").mo32395j(this.f29419r);
        }
        List list = this.f29420s;
        if (list != null && !list.isEmpty()) {
            interfaceC7484k1.mo32397l("split_names").mo32394i(iLogger, this.f29420s);
        }
        Map map2 = this.f29421t;
        if (map2 != null) {
            for (String str : map2.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29421t.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: t */
    public void m32701t(Boolean bool) {
        this.f29419r = bool;
    }

    /* JADX INFO: renamed from: u */
    public void m32702u(List list) {
        this.f29420s = list;
    }

    /* JADX INFO: renamed from: v */
    public void m32703v(String str) {
        this.f29417p = str;
    }

    /* JADX INFO: renamed from: w */
    public void m32704w(Map map) {
        this.f29421t = map;
    }

    /* JADX INFO: renamed from: x */
    public void m32705x(List list) {
        this.f29416o = list;
    }

    C7548a(C7548a c7548a) {
        this.f29414i = c7548a.f29414i;
        this.f29408a = c7548a.f29408a;
        this.f29412e = c7548a.f29412e;
        this.f29409b = c7548a.f29409b;
        this.f29413f = c7548a.f29413f;
        this.f29411d = c7548a.f29411d;
        this.f29410c = c7548a.f29410c;
        this.f29415n = AbstractC7680c.m33363b(c7548a.f29415n);
        this.f29418q = c7548a.f29418q;
        this.f29416o = AbstractC7680c.m33362a(c7548a.f29416o);
        this.f29417p = c7548a.f29417p;
        this.f29419r = c7548a.f29419r;
        this.f29420s = c7548a.f29420s;
        this.f29421t = AbstractC7680c.m33363b(c7548a.f29421t);
    }
}
