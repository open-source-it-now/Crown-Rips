package io.sentry.rrweb;

import com.google.firebase.messaging.Constants;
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

/* JADX INFO: renamed from: io.sentry.rrweb.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7623i extends AbstractC7616b implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: c */
    private String f29720c;

    /* JADX INFO: renamed from: d */
    private String f29721d;

    /* JADX INFO: renamed from: e */
    private String f29722e;

    /* JADX INFO: renamed from: f */
    private double f29723f;

    /* JADX INFO: renamed from: i */
    private double f29724i;

    /* JADX INFO: renamed from: n */
    private Map f29725n;

    /* JADX INFO: renamed from: o */
    private Map f29726o;

    /* JADX INFO: renamed from: p */
    private Map f29727p;

    /* JADX INFO: renamed from: q */
    private Map f29728q;

    /* JADX INFO: renamed from: io.sentry.rrweb.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        /* JADX INFO: renamed from: c */
        private void m33214c(C7623i c7623i, InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals("payload")) {
                    m33215d(c7623i, interfaceC7478j1, iLogger);
                } else if (strMo32320z0.equals("tag")) {
                    String strMo32309f0 = interfaceC7478j1.mo32309f0();
                    if (strMo32309f0 == null) {
                        strMo32309f0 = "";
                    }
                    c7623i.f29720c = strMo32309f0;
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                }
            }
            c7623i.m33207p(concurrentHashMap);
            interfaceC7478j1.mo32314q();
        }

        /* JADX INFO: renamed from: d */
        private void m33215d(C7623i c7623i, InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "description":
                        c7623i.f29722e = interfaceC7478j1.mo32309f0();
                        break;
                    case "endTimestamp":
                        c7623i.f29724i = interfaceC7478j1.nextDouble();
                        break;
                    case "startTimestamp":
                        c7623i.f29723f = interfaceC7478j1.nextDouble();
                        break;
                    case "op":
                        c7623i.f29721d = interfaceC7478j1.mo32309f0();
                        break;
                    case "data":
                        Map mapM33363b = AbstractC7680c.m33363b((Map) interfaceC7478j1.mo32312n1());
                        if (mapM33363b == null) {
                            break;
                        } else {
                            c7623i.f29725n = mapM33363b;
                            break;
                        }
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            c7623i.m33211t(concurrentHashMap);
            interfaceC7478j1.mo32314q();
        }

        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7623i mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7623i c7623i = new C7623i();
            AbstractC7616b.a aVar = new AbstractC7616b.a();
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) {
                    m33214c(c7623i, interfaceC7478j1, iLogger);
                } else if (!aVar.m33141a(c7623i, strMo32320z0, interfaceC7478j1, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                }
            }
            c7623i.m33213v(map);
            interfaceC7478j1.mo32314q();
            return c7623i;
        }
    }

    public C7623i() {
        super(EnumC7617c.Custom);
        this.f29720c = "performanceSpan";
    }

    /* JADX INFO: renamed from: m */
    private void m33204m(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("tag").mo32388c(this.f29720c);
        interfaceC7484k1.mo32397l("payload");
        m33205n(interfaceC7484k1, iLogger);
        Map map = this.f29728q;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29728q.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: n */
    private void m33205n(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29721d != null) {
            interfaceC7484k1.mo32397l("op").mo32388c(this.f29721d);
        }
        if (this.f29722e != null) {
            interfaceC7484k1.mo32397l("description").mo32388c(this.f29722e);
        }
        interfaceC7484k1.mo32397l("startTimestamp").mo32394i(iLogger, BigDecimal.valueOf(this.f29723f));
        interfaceC7484k1.mo32397l("endTimestamp").mo32394i(iLogger, BigDecimal.valueOf(this.f29724i));
        if (this.f29725n != null) {
            interfaceC7484k1.mo32397l(Constants.ScionAnalytics.MessageType.DATA_MESSAGE).mo32394i(iLogger, this.f29725n);
        }
        Map map = this.f29727p;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29727p.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: o */
    public void m33206o(Map map) {
        this.f29725n = map == null ? null : new ConcurrentHashMap(map);
    }

    /* JADX INFO: renamed from: p */
    public void m33207p(Map map) {
        this.f29728q = map;
    }

    /* JADX INFO: renamed from: q */
    public void m33208q(String str) {
        this.f29722e = str;
    }

    /* JADX INFO: renamed from: r */
    public void m33209r(double d10) {
        this.f29724i = d10;
    }

    /* JADX INFO: renamed from: s */
    public void m33210s(String str) {
        this.f29721d = str;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        new AbstractC7616b.b().m33142a(this, interfaceC7484k1, iLogger);
        interfaceC7484k1.mo32397l(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
        m33204m(interfaceC7484k1, iLogger);
        Map map = this.f29726o;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29726o.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: t */
    public void m33211t(Map map) {
        this.f29727p = map;
    }

    /* JADX INFO: renamed from: u */
    public void m33212u(double d10) {
        this.f29723f = d10;
    }

    /* JADX INFO: renamed from: v */
    public void m33213v(Map map) {
        this.f29726o = map;
    }
}
