package io.sentry.protocol;

import com.google.firebase.messaging.Constants;
import io.sentry.AbstractC7487l;
import io.sentry.C6994P3;
import io.sentry.C7024V3;
import io.sentry.EnumC7034X3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7680c;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7536A implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private final Double f29321a;

    /* JADX INFO: renamed from: b */
    private final Double f29322b;

    /* JADX INFO: renamed from: c */
    private final C7574x f29323c;

    /* JADX INFO: renamed from: d */
    private final C7024V3 f29324d;

    /* JADX INFO: renamed from: e */
    private final C7024V3 f29325e;

    /* JADX INFO: renamed from: f */
    private final String f29326f;

    /* JADX INFO: renamed from: i */
    private final String f29327i;

    /* JADX INFO: renamed from: n */
    private final EnumC7034X3 f29328n;

    /* JADX INFO: renamed from: o */
    private final String f29329o;

    /* JADX INFO: renamed from: p */
    private final Map f29330p;

    /* JADX INFO: renamed from: q */
    private Map f29331q;

    /* JADX INFO: renamed from: r */
    private final Map f29332r;

    /* JADX INFO: renamed from: s */
    private Map f29333s;

    /* JADX INFO: renamed from: io.sentry.protocol.A$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        /* JADX INFO: renamed from: c */
        private Exception m32542c(String str, ILogger iLogger) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            iLogger.mo30529b(EnumC7422f3.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7536A mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) throws Exception {
            interfaceC7478j1.mo32315u();
            ConcurrentHashMap concurrentHashMap = null;
            Double dValueOf = null;
            Map map = null;
            C7574x c7574xMo30240a = null;
            C7024V3 c7024v3Mo30240a = null;
            Map map2 = null;
            String strMo32309f0 = null;
            Double dValueOf2 = null;
            C7024V3 c7024v3 = null;
            String strMo32309f1 = null;
            EnumC7034X3 enumC7034X3 = null;
            String strMo32309f2 = null;
            Map map3 = null;
            while (true) {
                ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
                Double d10 = dValueOf;
                Map map4 = map;
                C7574x c7574x = c7574xMo30240a;
                C7024V3 c7024v4 = c7024v3Mo30240a;
                if (interfaceC7478j1.peek() != EnumC7718b.NAME) {
                    if (d10 == null) {
                        throw m32542c("start_timestamp", iLogger);
                    }
                    if (c7574x == null) {
                        throw m32542c("trace_id", iLogger);
                    }
                    if (c7024v4 == null) {
                        throw m32542c("span_id", iLogger);
                    }
                    if (strMo32309f0 == null) {
                        throw m32542c("op", iLogger);
                    }
                    Map map5 = map4 == null ? new HashMap() : map4;
                    if (map2 == null) {
                        map2 = new HashMap();
                    }
                    C7536A c7536a = new C7536A(d10, dValueOf2, c7574x, c7024v4, c7024v3, strMo32309f0, strMo32309f1, enumC7034X3, strMo32309f2, map5, map2, map3);
                    c7536a.m32541i(concurrentHashMap2);
                    interfaceC7478j1.mo32314q();
                    return c7536a;
                }
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "span_id":
                        c7024v3Mo30240a = new C7024V3.a().mo30240a(interfaceC7478j1, iLogger);
                        concurrentHashMap = concurrentHashMap2;
                        dValueOf = d10;
                        map = map4;
                        c7574xMo30240a = c7574x;
                        break;
                    case "parent_span_id":
                        c7024v3 = (C7024V3) interfaceC7478j1.mo32308d1(iLogger, new C7024V3.a());
                        concurrentHashMap = concurrentHashMap2;
                        dValueOf = d10;
                        map = map4;
                        c7574xMo30240a = c7574x;
                        c7024v3Mo30240a = c7024v4;
                        break;
                    case "description":
                        strMo32309f1 = interfaceC7478j1.mo32309f0();
                        concurrentHashMap = concurrentHashMap2;
                        dValueOf = d10;
                        map = map4;
                        c7574xMo30240a = c7574x;
                        c7024v3Mo30240a = c7024v4;
                        break;
                    case "start_timestamp":
                        try {
                            dValueOf = interfaceC7478j1.mo32317v0();
                            break;
                        } catch (NumberFormatException unused) {
                            Date dateMo32301I0 = interfaceC7478j1.mo32301I0(iLogger);
                            dValueOf = dateMo32301I0 != null ? Double.valueOf(AbstractC7487l.m32405b(dateMo32301I0)) : null;
                        }
                        concurrentHashMap = concurrentHashMap2;
                        map = map4;
                        c7574xMo30240a = c7574x;
                        c7024v3Mo30240a = c7024v4;
                        break;
                    case "origin":
                        strMo32309f2 = interfaceC7478j1.mo32309f0();
                        concurrentHashMap = concurrentHashMap2;
                        dValueOf = d10;
                        map = map4;
                        c7574xMo30240a = c7574x;
                        c7024v3Mo30240a = c7024v4;
                        break;
                    case "status":
                        enumC7034X3 = (EnumC7034X3) interfaceC7478j1.mo32308d1(iLogger, new EnumC7034X3.a());
                        concurrentHashMap = concurrentHashMap2;
                        dValueOf = d10;
                        map = map4;
                        c7574xMo30240a = c7574x;
                        c7024v3Mo30240a = c7024v4;
                        break;
                    case "measurements":
                        map2 = interfaceC7478j1.mo32311n0(iLogger, new C7558k.a());
                        concurrentHashMap = concurrentHashMap2;
                        dValueOf = d10;
                        map = map4;
                        c7574xMo30240a = c7574x;
                        c7024v3Mo30240a = c7024v4;
                        break;
                    case "op":
                        strMo32309f0 = interfaceC7478j1.mo32309f0();
                        concurrentHashMap = concurrentHashMap2;
                        dValueOf = d10;
                        map = map4;
                        c7574xMo30240a = c7574x;
                        c7024v3Mo30240a = c7024v4;
                        break;
                    case "data":
                        map3 = (Map) interfaceC7478j1.mo32312n1();
                        concurrentHashMap = concurrentHashMap2;
                        dValueOf = d10;
                        map = map4;
                        c7574xMo30240a = c7574x;
                        c7024v3Mo30240a = c7024v4;
                        break;
                    case "tags":
                        map = (Map) interfaceC7478j1.mo32312n1();
                        concurrentHashMap = concurrentHashMap2;
                        dValueOf = d10;
                        c7574xMo30240a = c7574x;
                        c7024v3Mo30240a = c7024v4;
                        break;
                    case "timestamp":
                        try {
                            dValueOf2 = interfaceC7478j1.mo32317v0();
                            break;
                        } catch (NumberFormatException unused2) {
                            Date dateMo32301I1 = interfaceC7478j1.mo32301I0(iLogger);
                            dValueOf2 = dateMo32301I1 != null ? Double.valueOf(AbstractC7487l.m32405b(dateMo32301I1)) : null;
                        }
                        concurrentHashMap = concurrentHashMap2;
                        dValueOf = d10;
                        map = map4;
                        c7574xMo30240a = c7574x;
                        c7024v3Mo30240a = c7024v4;
                        break;
                    case "trace_id":
                        c7574xMo30240a = new C7574x.a().mo30240a(interfaceC7478j1, iLogger);
                        concurrentHashMap = concurrentHashMap2;
                        dValueOf = d10;
                        map = map4;
                        c7024v3Mo30240a = c7024v4;
                        break;
                    default:
                        concurrentHashMap = concurrentHashMap2 == null ? new ConcurrentHashMap() : concurrentHashMap2;
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        dValueOf = d10;
                        map = map4;
                        c7574xMo30240a = c7574x;
                        c7024v3Mo30240a = c7024v4;
                        break;
                }
            }
        }
    }

    public C7536A(C6994P3 c6994p3) {
        this(c6994p3, c6994p3.m30626u());
    }

    /* JADX INFO: renamed from: a */
    private BigDecimal m32533a(Double d10) {
        return BigDecimal.valueOf(d10.doubleValue()).setScale(6, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: b */
    public Map m32534b() {
        return this.f29331q;
    }

    /* JADX INFO: renamed from: c */
    public Map m32535c() {
        return this.f29332r;
    }

    /* JADX INFO: renamed from: d */
    public String m32536d() {
        return this.f29326f;
    }

    /* JADX INFO: renamed from: e */
    public C7024V3 m32537e() {
        return this.f29324d;
    }

    /* JADX INFO: renamed from: f */
    public Double m32538f() {
        return this.f29321a;
    }

    /* JADX INFO: renamed from: g */
    public Double m32539g() {
        return this.f29322b;
    }

    /* JADX INFO: renamed from: h */
    public void m32540h(Map map) {
        this.f29331q = map;
    }

    /* JADX INFO: renamed from: i */
    public void m32541i(Map map) {
        this.f29333s = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("start_timestamp").mo32394i(iLogger, m32533a(this.f29321a));
        if (this.f29322b != null) {
            interfaceC7484k1.mo32397l("timestamp").mo32394i(iLogger, m32533a(this.f29322b));
        }
        interfaceC7484k1.mo32397l("trace_id").mo32394i(iLogger, this.f29323c);
        interfaceC7484k1.mo32397l("span_id").mo32394i(iLogger, this.f29324d);
        if (this.f29325e != null) {
            interfaceC7484k1.mo32397l("parent_span_id").mo32394i(iLogger, this.f29325e);
        }
        interfaceC7484k1.mo32397l("op").mo32388c(this.f29326f);
        if (this.f29327i != null) {
            interfaceC7484k1.mo32397l("description").mo32388c(this.f29327i);
        }
        if (this.f29328n != null) {
            interfaceC7484k1.mo32397l("status").mo32394i(iLogger, this.f29328n);
        }
        if (this.f29329o != null) {
            interfaceC7484k1.mo32397l("origin").mo32394i(iLogger, this.f29329o);
        }
        if (!this.f29330p.isEmpty()) {
            interfaceC7484k1.mo32397l("tags").mo32394i(iLogger, this.f29330p);
        }
        if (this.f29331q != null) {
            interfaceC7484k1.mo32397l(Constants.ScionAnalytics.MessageType.DATA_MESSAGE).mo32394i(iLogger, this.f29331q);
        }
        if (!this.f29332r.isEmpty()) {
            interfaceC7484k1.mo32397l("measurements").mo32394i(iLogger, this.f29332r);
        }
        Map map = this.f29333s;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29333s.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public C7536A(C6994P3 c6994p3, Map map) {
        AbstractC7706w.m33458c(c6994p3, "span is required");
        this.f29327i = c6994p3.getDescription();
        this.f29326f = c6994p3.m30628x();
        this.f29324d = c6994p3.m30620C();
        this.f29325e = c6994p3.m30630z();
        this.f29323c = c6994p3.m30622E();
        this.f29328n = c6994p3.getStatus();
        this.f29329o = c6994p3.mo30519p().m30643g();
        Map mapM33363b = AbstractC7680c.m33363b(c6994p3.m30621D());
        this.f29330p = mapM33363b == null ? new ConcurrentHashMap() : mapM33363b;
        Map mapM33363b2 = AbstractC7680c.m33363b(c6994p3.m30627w());
        this.f29332r = mapM33363b2 == null ? new ConcurrentHashMap() : mapM33363b2;
        this.f29322b = c6994p3.mo30520q() == null ? null : Double.valueOf(AbstractC7487l.m32416m(c6994p3.mo30523t().mo32508e(c6994p3.mo30520q())));
        this.f29321a = Double.valueOf(AbstractC7487l.m32416m(c6994p3.mo30523t().mo31898f()));
        this.f29331q = map;
        C7554g c7554gMo32154g = c6994p3.mo30519p().m30640d().mo32154g();
        if (c7554gMo32154g != null) {
            if (this.f29331q == null) {
                this.f29331q = new HashMap();
            }
            for (C7553f c7553f : c7554gMo32154g.m32798a()) {
                this.f29331q.put("flag.evaluation." + c7553f.m32794a(), c7553f.m32795b());
            }
        }
    }

    public C7536A(Double d10, Double d11, C7574x c7574x, C7024V3 c7024v3, C7024V3 c7024v4, String str, String str2, EnumC7034X3 enumC7034X3, String str3, Map map, Map map2, Map map3) {
        this.f29321a = d10;
        this.f29322b = d11;
        this.f29323c = c7574x;
        this.f29324d = c7024v3;
        this.f29325e = c7024v4;
        this.f29326f = str;
        this.f29327i = str2;
        this.f29328n = enumC7034X3;
        this.f29329o = str3;
        this.f29330p = map;
        this.f29332r = map2;
        this.f29331q = map3;
    }
}
