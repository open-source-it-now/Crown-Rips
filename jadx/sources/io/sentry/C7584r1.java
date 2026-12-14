package io.sentry;

import com.google.android.gms.common.Scopes;
import io.sentry.profilemeasurements.C7531a;
import io.sentry.protocol.C7551d;
import io.sentry.protocol.C7568r;
import io.sentry.protocol.C7574x;
import io.sentry.protocol.profiling.C7564a;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.r1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7584r1 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private C7551d f29587a;

    /* JADX INFO: renamed from: b */
    private C7574x f29588b;

    /* JADX INFO: renamed from: c */
    private C7574x f29589c;

    /* JADX INFO: renamed from: d */
    private C7568r f29590d;

    /* JADX INFO: renamed from: e */
    private final Map f29591e;

    /* JADX INFO: renamed from: f */
    private String f29592f;

    /* JADX INFO: renamed from: i */
    private String f29593i;

    /* JADX INFO: renamed from: n */
    private String f29594n;

    /* JADX INFO: renamed from: o */
    private String f29595o;

    /* JADX INFO: renamed from: p */
    private double f29596p;

    /* JADX INFO: renamed from: q */
    private final File f29597q;

    /* JADX INFO: renamed from: r */
    private String f29598r;

    /* JADX INFO: renamed from: s */
    private C7564a f29599s;

    /* JADX INFO: renamed from: t */
    private Map f29600t;

    /* JADX INFO: renamed from: io.sentry.r1$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final C7574x f29601a;

        /* JADX INFO: renamed from: b */
        private final C7574x f29602b;

        /* JADX INFO: renamed from: c */
        private final Map f29603c;

        /* JADX INFO: renamed from: d */
        private final File f29604d;

        /* JADX INFO: renamed from: e */
        private final double f29605e;

        /* JADX INFO: renamed from: f */
        private final String f29606f;

        public a(C7574x c7574x, C7574x c7574x2, Map map, File file, AbstractC7523o2 abstractC7523o2, String str) {
            this.f29601a = c7574x;
            this.f29602b = c7574x2;
            this.f29603c = new ConcurrentHashMap(map);
            this.f29604d = file;
            this.f29605e = AbstractC7487l.m32416m(abstractC7523o2.mo31898f());
            this.f29606f = str;
        }

        /* JADX INFO: renamed from: a */
        public C7584r1 m32991a(C7725w3 c7725w3) {
            return new C7584r1(this.f29601a, this.f29602b, this.f29604d, this.f29603c, Double.valueOf(this.f29605e), this.f29606f, c7725w3);
        }
    }

    /* JADX INFO: renamed from: io.sentry.r1$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7584r1 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7584r1 c7584r1 = new C7584r1();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "debug_meta":
                        C7551d c7551d = (C7551d) interfaceC7478j1.mo32308d1(iLogger, new C7551d.a());
                        if (c7551d == null) {
                            break;
                        } else {
                            c7584r1.f29587a = c7551d;
                            break;
                        }
                        break;
                    case "measurements":
                        Map mapMo32311n0 = interfaceC7478j1.mo32311n0(iLogger, new C7531a.a());
                        if (mapMo32311n0 == null) {
                            break;
                        } else {
                            c7584r1.f29591e.putAll(mapMo32311n0);
                            break;
                        }
                        break;
                    case "profile":
                        C7564a c7564a = (C7564a) interfaceC7478j1.mo32308d1(iLogger, new C7564a.b());
                        if (c7564a == null) {
                            break;
                        } else {
                            c7584r1.f29599s = c7564a;
                            break;
                        }
                        break;
                    case "environment":
                        String strMo32309f0 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f0 == null) {
                            break;
                        } else {
                            c7584r1.f29594n = strMo32309f0;
                            break;
                        }
                        break;
                    case "timestamp":
                        Double dMo32317v0 = interfaceC7478j1.mo32317v0();
                        if (dMo32317v0 == null) {
                            break;
                        } else {
                            c7584r1.f29596p = dMo32317v0.doubleValue();
                            break;
                        }
                        break;
                    case "profiler_id":
                        C7574x c7574x = (C7574x) interfaceC7478j1.mo32308d1(iLogger, new C7574x.a());
                        if (c7574x == null) {
                            break;
                        } else {
                            c7584r1.f29588b = c7574x;
                            break;
                        }
                        break;
                    case "version":
                        String strMo32309f1 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f1 == null) {
                            break;
                        } else {
                            c7584r1.f29595o = strMo32309f1;
                            break;
                        }
                        break;
                    case "release":
                        String strMo32309f2 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f2 == null) {
                            break;
                        } else {
                            c7584r1.f29593i = strMo32309f2;
                            break;
                        }
                        break;
                    case "client_sdk":
                        C7568r c7568r = (C7568r) interfaceC7478j1.mo32308d1(iLogger, new C7568r.a());
                        if (c7568r == null) {
                            break;
                        } else {
                            c7584r1.f29590d = c7568r;
                            break;
                        }
                        break;
                    case "platform":
                        String strMo32309f3 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f3 == null) {
                            break;
                        } else {
                            c7584r1.f29592f = strMo32309f3;
                            break;
                        }
                        break;
                    case "sampled_profile":
                        String strMo32309f4 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f4 == null) {
                            break;
                        } else {
                            c7584r1.f29598r = strMo32309f4;
                            break;
                        }
                        break;
                    case "chunk_id":
                        C7574x c7574x2 = (C7574x) interfaceC7478j1.mo32308d1(iLogger, new C7574x.a());
                        if (c7574x2 == null) {
                            break;
                        } else {
                            c7584r1.f29589c = c7574x2;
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
            c7584r1.m32990u(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7584r1;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C7584r1() {
        C7574x c7574x = C7574x.f29569b;
        this(c7574x, c7574x, new File("dummy"), new HashMap(), Double.valueOf(0.0d), "android", C7725w3.empty());
    }

    /* JADX INFO: renamed from: m */
    private BigDecimal m32982m(Double d10) {
        return BigDecimal.valueOf(d10.doubleValue()).setScale(6, RoundingMode.DOWN);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7584r1)) {
            return false;
        }
        C7584r1 c7584r1 = (C7584r1) obj;
        return Objects.equals(this.f29587a, c7584r1.f29587a) && Objects.equals(this.f29588b, c7584r1.f29588b) && Objects.equals(this.f29589c, c7584r1.f29589c) && Objects.equals(this.f29590d, c7584r1.f29590d) && Objects.equals(this.f29591e, c7584r1.f29591e) && Objects.equals(this.f29592f, c7584r1.f29592f) && Objects.equals(this.f29593i, c7584r1.f29593i) && Objects.equals(this.f29594n, c7584r1.f29594n) && Objects.equals(this.f29595o, c7584r1.f29595o) && Objects.equals(this.f29598r, c7584r1.f29598r) && Objects.equals(this.f29600t, c7584r1.f29600t) && Objects.equals(this.f29599s, c7584r1.f29599s);
    }

    public int hashCode() {
        return Objects.hash(this.f29587a, this.f29588b, this.f29589c, this.f29590d, this.f29591e, this.f29592f, this.f29593i, this.f29594n, this.f29595o, this.f29598r, this.f29599s, this.f29600t);
    }

    /* JADX INFO: renamed from: n */
    public C7574x m32983n() {
        return this.f29589c;
    }

    /* JADX INFO: renamed from: o */
    public C7551d m32984o() {
        return this.f29587a;
    }

    /* JADX INFO: renamed from: p */
    public String m32985p() {
        return this.f29592f;
    }

    /* JADX INFO: renamed from: q */
    public File m32986q() {
        return this.f29597q;
    }

    /* JADX INFO: renamed from: r */
    public void m32987r(C7551d c7551d) {
        this.f29587a = c7551d;
    }

    /* JADX INFO: renamed from: s */
    public void m32988s(String str) {
        this.f29598r = str;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29587a != null) {
            interfaceC7484k1.mo32397l("debug_meta").mo32394i(iLogger, this.f29587a);
        }
        interfaceC7484k1.mo32397l("profiler_id").mo32394i(iLogger, this.f29588b);
        interfaceC7484k1.mo32397l("chunk_id").mo32394i(iLogger, this.f29589c);
        if (this.f29590d != null) {
            interfaceC7484k1.mo32397l("client_sdk").mo32394i(iLogger, this.f29590d);
        }
        if (!this.f29591e.isEmpty()) {
            String strMo32389d = interfaceC7484k1.mo32389d();
            interfaceC7484k1.mo32392g("");
            interfaceC7484k1.mo32397l("measurements").mo32394i(iLogger, this.f29591e);
            interfaceC7484k1.mo32392g(strMo32389d);
        }
        interfaceC7484k1.mo32397l("platform").mo32394i(iLogger, this.f29592f);
        interfaceC7484k1.mo32397l("release").mo32394i(iLogger, this.f29593i);
        if (this.f29594n != null) {
            interfaceC7484k1.mo32397l("environment").mo32394i(iLogger, this.f29594n);
        }
        interfaceC7484k1.mo32397l("version").mo32394i(iLogger, this.f29595o);
        if (this.f29598r != null) {
            interfaceC7484k1.mo32397l("sampled_profile").mo32394i(iLogger, this.f29598r);
        }
        interfaceC7484k1.mo32397l("timestamp").mo32394i(iLogger, m32982m(Double.valueOf(this.f29596p)));
        if (this.f29599s != null) {
            interfaceC7484k1.mo32397l(Scopes.PROFILE).mo32394i(iLogger, this.f29599s);
        }
        Map map = this.f29600t;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29600t.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: t */
    public void m32989t(C7564a c7564a) {
        this.f29599s = c7564a;
    }

    /* JADX INFO: renamed from: u */
    public void m32990u(Map map) {
        this.f29600t = map;
    }

    public C7584r1(C7574x c7574x, C7574x c7574x2, File file, Map map, Double d10, String str, C7725w3 c7725w3) {
        this.f29598r = null;
        this.f29588b = c7574x;
        this.f29589c = c7574x2;
        this.f29597q = file;
        this.f29591e = map;
        this.f29587a = null;
        this.f29590d = c7725w3.getSdkVersion();
        this.f29593i = c7725w3.getRelease() != null ? c7725w3.getRelease() : "";
        this.f29594n = c7725w3.getEnvironment();
        this.f29592f = str;
        this.f29595o = "2";
        this.f29596p = d10.doubleValue();
    }
}
