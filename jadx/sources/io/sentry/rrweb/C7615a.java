package io.sentry.rrweb;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7680c;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.rrweb.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7615a extends AbstractC7616b implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: c */
    private String f29681c;

    /* JADX INFO: renamed from: d */
    private double f29682d;

    /* JADX INFO: renamed from: e */
    private String f29683e;

    /* JADX INFO: renamed from: f */
    private String f29684f;

    /* JADX INFO: renamed from: i */
    private String f29685i;

    /* JADX INFO: renamed from: n */
    private EnumC7422f3 f29686n;

    /* JADX INFO: renamed from: o */
    private Map f29687o;

    /* JADX INFO: renamed from: p */
    private Map f29688p;

    /* JADX INFO: renamed from: q */
    private Map f29689q;

    /* JADX INFO: renamed from: r */
    private Map f29690r;

    /* JADX INFO: renamed from: io.sentry.rrweb.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        /* JADX INFO: renamed from: c */
        private void m33132c(C7615a c7615a, InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals("payload")) {
                    m33133d(c7615a, interfaceC7478j1, iLogger);
                } else if (strMo32320z0.equals("tag")) {
                    String strMo32309f0 = interfaceC7478j1.mo32309f0();
                    if (strMo32309f0 == null) {
                        strMo32309f0 = "";
                    }
                    c7615a.f29681c = strMo32309f0;
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                }
            }
            c7615a.m33127v(concurrentHashMap);
            interfaceC7478j1.mo32314q();
        }

        /* JADX INFO: renamed from: d */
        private void m33133d(C7615a c7615a, InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "data":
                        Map mapM33363b = AbstractC7680c.m33363b((Map) interfaceC7478j1.mo32312n1());
                        if (mapM33363b == null) {
                            break;
                        } else {
                            c7615a.f29687o = mapM33363b;
                            break;
                        }
                        break;
                    case "type":
                        c7615a.f29683e = interfaceC7478j1.mo32309f0();
                        break;
                    case "category":
                        c7615a.f29684f = interfaceC7478j1.mo32309f0();
                        break;
                    case "timestamp":
                        c7615a.f29682d = interfaceC7478j1.nextDouble();
                        break;
                    case "level":
                        try {
                            c7615a.f29686n = new EnumC7422f3.a().mo30240a(interfaceC7478j1, iLogger);
                            break;
                        } catch (Exception e10) {
                            iLogger.mo30528a(EnumC7422f3.DEBUG, e10, "Error when deserializing SentryLevel", new Object[0]);
                            break;
                        }
                        break;
                    case "message":
                        c7615a.f29685i = interfaceC7478j1.mo32309f0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            c7615a.m33130y(concurrentHashMap);
            interfaceC7478j1.mo32314q();
        }

        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7615a mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7615a c7615a = new C7615a();
            AbstractC7616b.a aVar = new AbstractC7616b.a();
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) {
                    m33132c(c7615a, interfaceC7478j1, iLogger);
                } else if (!aVar.m33141a(c7615a, strMo32320z0, interfaceC7478j1, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                }
            }
            c7615a.m33131z(map);
            interfaceC7478j1.mo32314q();
            return c7615a;
        }
    }

    public C7615a() {
        super(EnumC7617c.Custom);
        this.f29681c = "breadcrumb";
    }

    /* JADX INFO: renamed from: p */
    private void m33119p(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("tag").mo32388c(this.f29681c);
        interfaceC7484k1.mo32397l("payload");
        m33120q(interfaceC7484k1, iLogger);
        Map map = this.f29690r;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29690r.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: q */
    private void m33120q(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29683e != null) {
            interfaceC7484k1.mo32397l("type").mo32388c(this.f29683e);
        }
        interfaceC7484k1.mo32397l("timestamp").mo32394i(iLogger, BigDecimal.valueOf(this.f29682d));
        if (this.f29684f != null) {
            interfaceC7484k1.mo32397l("category").mo32388c(this.f29684f);
        }
        if (this.f29685i != null) {
            interfaceC7484k1.mo32397l("message").mo32388c(this.f29685i);
        }
        if (this.f29686n != null) {
            interfaceC7484k1.mo32397l(FirebaseAnalytics.Param.LEVEL).mo32394i(iLogger, this.f29686n);
        }
        if (this.f29687o != null) {
            interfaceC7484k1.mo32397l(Constants.ScionAnalytics.MessageType.DATA_MESSAGE).mo32394i(iLogger, this.f29687o);
        }
        Map map = this.f29689q;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29689q.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: n */
    public String m33121n() {
        return this.f29684f;
    }

    /* JADX INFO: renamed from: o */
    public Map m33122o() {
        return this.f29687o;
    }

    /* JADX INFO: renamed from: r */
    public void m33123r(double d10) {
        this.f29682d = d10;
    }

    /* JADX INFO: renamed from: s */
    public void m33124s(String str) {
        this.f29683e = str;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        new AbstractC7616b.b().m33142a(this, interfaceC7484k1, iLogger);
        interfaceC7484k1.mo32397l(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
        m33119p(interfaceC7484k1, iLogger);
        Map map = this.f29688p;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29688p.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: t */
    public void m33125t(String str) {
        this.f29684f = str;
    }

    /* JADX INFO: renamed from: u */
    public void m33126u(Map map) {
        this.f29687o = map == null ? null : new ConcurrentHashMap(map);
    }

    /* JADX INFO: renamed from: v */
    public void m33127v(Map map) {
        this.f29690r = map;
    }

    /* JADX INFO: renamed from: w */
    public void m33128w(EnumC7422f3 enumC7422f3) {
        this.f29686n = enumC7422f3;
    }

    /* JADX INFO: renamed from: x */
    public void m33129x(String str) {
        this.f29685i = str;
    }

    /* JADX INFO: renamed from: y */
    public void m33130y(Map map) {
        this.f29689q = map;
    }

    /* JADX INFO: renamed from: z */
    public void m33131z(Map map) {
        this.f29688p = map;
    }
}
