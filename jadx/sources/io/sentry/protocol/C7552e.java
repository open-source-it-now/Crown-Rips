package io.sentry.protocol;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7680c;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7552e implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: A */
    private Integer f29430A;

    /* JADX INFO: renamed from: B */
    private Integer f29431B;

    /* JADX INFO: renamed from: C */
    private Float f29432C;

    /* JADX INFO: renamed from: D */
    private Integer f29433D;

    /* JADX INFO: renamed from: E */
    private Date f29434E;

    /* JADX INFO: renamed from: F */
    private TimeZone f29435F;

    /* JADX INFO: renamed from: G */
    private String f29436G;

    /* JADX INFO: renamed from: H */
    private String f29437H;

    /* JADX INFO: renamed from: I */
    private String f29438I;

    /* JADX INFO: renamed from: J */
    private Float f29439J;

    /* JADX INFO: renamed from: K */
    private Integer f29440K;

    /* JADX INFO: renamed from: L */
    private Double f29441L;

    /* JADX INFO: renamed from: M */
    private String f29442M;

    /* JADX INFO: renamed from: N */
    private String f29443N;

    /* JADX INFO: renamed from: O */
    private Map f29444O;

    /* JADX INFO: renamed from: a */
    private String f29445a;

    /* JADX INFO: renamed from: b */
    private String f29446b;

    /* JADX INFO: renamed from: c */
    private String f29447c;

    /* JADX INFO: renamed from: d */
    private String f29448d;

    /* JADX INFO: renamed from: e */
    private String f29449e;

    /* JADX INFO: renamed from: f */
    private String f29450f;

    /* JADX INFO: renamed from: i */
    private String[] f29451i;

    /* JADX INFO: renamed from: n */
    private Float f29452n;

    /* JADX INFO: renamed from: o */
    private Boolean f29453o;

    /* JADX INFO: renamed from: p */
    private Boolean f29454p;

    /* JADX INFO: renamed from: q */
    private b f29455q;

    /* JADX INFO: renamed from: r */
    private Boolean f29456r;

    /* JADX INFO: renamed from: s */
    private Long f29457s;

    /* JADX INFO: renamed from: t */
    private Long f29458t;

    /* JADX INFO: renamed from: u */
    private Long f29459u;

    /* JADX INFO: renamed from: v */
    private Boolean f29460v;

    /* JADX INFO: renamed from: w */
    private Long f29461w;

    /* JADX INFO: renamed from: x */
    private Long f29462x;

    /* JADX INFO: renamed from: y */
    private Long f29463y;

    /* JADX INFO: renamed from: z */
    private Long f29464z;

    /* JADX INFO: renamed from: io.sentry.protocol.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7552e mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7552e c7552e = new C7552e();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "timezone":
                        c7552e.f29435F = interfaceC7478j1.mo32307d0(iLogger);
                        break;
                    case "boot_time":
                        if (interfaceC7478j1.peek() != EnumC7718b.STRING) {
                            break;
                        } else {
                            c7552e.f29434E = interfaceC7478j1.mo32301I0(iLogger);
                            break;
                        }
                        break;
                    case "simulator":
                        c7552e.f29456r = interfaceC7478j1.mo32302M0();
                        break;
                    case "manufacturer":
                        c7552e.f29446b = interfaceC7478j1.mo32309f0();
                        break;
                    case "processor_count":
                        c7552e.f29440K = interfaceC7478j1.mo32304Q();
                        break;
                    case "orientation":
                        c7552e.f29455q = (b) interfaceC7478j1.mo32308d1(iLogger, new b.a());
                        break;
                    case "battery_temperature":
                        c7552e.f29439J = interfaceC7478j1.mo32306a1();
                        break;
                    case "family":
                        c7552e.f29448d = interfaceC7478j1.mo32309f0();
                        break;
                    case "locale":
                        c7552e.f29437H = interfaceC7478j1.mo32309f0();
                        break;
                    case "online":
                        c7552e.f29454p = interfaceC7478j1.mo32302M0();
                        break;
                    case "battery_level":
                        c7552e.f29452n = interfaceC7478j1.mo32306a1();
                        break;
                    case "model_id":
                        c7552e.f29450f = interfaceC7478j1.mo32309f0();
                        break;
                    case "screen_density":
                        c7552e.f29432C = interfaceC7478j1.mo32306a1();
                        break;
                    case "screen_dpi":
                        c7552e.f29433D = interfaceC7478j1.mo32304Q();
                        break;
                    case "free_memory":
                        c7552e.f29458t = interfaceC7478j1.mo32305V();
                        break;
                    case "id":
                        c7552e.f29436G = interfaceC7478j1.mo32309f0();
                        break;
                    case "name":
                        c7552e.f29445a = interfaceC7478j1.mo32309f0();
                        break;
                    case "low_memory":
                        c7552e.f29460v = interfaceC7478j1.mo32302M0();
                        break;
                    case "archs":
                        List list = (List) interfaceC7478j1.mo32312n1();
                        if (list == null) {
                            break;
                        } else {
                            String[] strArr = new String[list.size()];
                            list.toArray(strArr);
                            c7552e.f29451i = strArr;
                            break;
                        }
                        break;
                    case "brand":
                        c7552e.f29447c = interfaceC7478j1.mo32309f0();
                        break;
                    case "model":
                        c7552e.f29449e = interfaceC7478j1.mo32309f0();
                        break;
                    case "cpu_description":
                        c7552e.f29442M = interfaceC7478j1.mo32309f0();
                        break;
                    case "processor_frequency":
                        c7552e.f29441L = interfaceC7478j1.mo32317v0();
                        break;
                    case "connection_type":
                        c7552e.f29438I = interfaceC7478j1.mo32309f0();
                        break;
                    case "chipset":
                        c7552e.f29443N = interfaceC7478j1.mo32309f0();
                        break;
                    case "screen_width_pixels":
                        c7552e.f29430A = interfaceC7478j1.mo32304Q();
                        break;
                    case "external_storage_size":
                        c7552e.f29463y = interfaceC7478j1.mo32305V();
                        break;
                    case "storage_size":
                        c7552e.f29461w = interfaceC7478j1.mo32305V();
                        break;
                    case "usable_memory":
                        c7552e.f29459u = interfaceC7478j1.mo32305V();
                        break;
                    case "memory_size":
                        c7552e.f29457s = interfaceC7478j1.mo32305V();
                        break;
                    case "charging":
                        c7552e.f29453o = interfaceC7478j1.mo32302M0();
                        break;
                    case "external_free_storage":
                        c7552e.f29464z = interfaceC7478j1.mo32305V();
                        break;
                    case "free_storage":
                        c7552e.f29462x = interfaceC7478j1.mo32305V();
                        break;
                    case "screen_height_pixels":
                        c7552e.f29431B = interfaceC7478j1.mo32304Q();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            c7552e.m32791q0(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7552e;
        }
    }

    /* JADX INFO: renamed from: io.sentry.protocol.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b implements InterfaceC6921B0 {
        PORTRAIT,
        LANDSCAPE;

        /* JADX INFO: renamed from: io.sentry.protocol.e$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements InterfaceC7583r0 {
            @Override // io.sentry.InterfaceC7583r0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
                return b.valueOf(interfaceC7478j1.mo32300I().toUpperCase(Locale.ROOT));
            }
        }

        @Override // io.sentry.InterfaceC6921B0
        public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
            interfaceC7484k1.mo32388c(toString().toLowerCase(Locale.ROOT));
        }
    }

    public C7552e() {
    }

    /* JADX INFO: renamed from: I */
    public String m32757I() {
        return this.f29438I;
    }

    /* JADX INFO: renamed from: J */
    public String m32758J() {
        return this.f29436G;
    }

    /* JADX INFO: renamed from: K */
    public String m32759K() {
        return this.f29437H;
    }

    /* JADX INFO: renamed from: L */
    public void m32760L(String[] strArr) {
        this.f29451i = strArr;
    }

    /* JADX INFO: renamed from: M */
    public void m32761M(Float f10) {
        this.f29452n = f10;
    }

    /* JADX INFO: renamed from: N */
    public void m32762N(Float f10) {
        this.f29439J = f10;
    }

    /* JADX INFO: renamed from: O */
    public void m32763O(Date date) {
        this.f29434E = date;
    }

    /* JADX INFO: renamed from: P */
    public void m32764P(String str) {
        this.f29447c = str;
    }

    /* JADX INFO: renamed from: Q */
    public void m32765Q(Boolean bool) {
        this.f29453o = bool;
    }

    /* JADX INFO: renamed from: R */
    public void m32766R(String str) {
        this.f29443N = str;
    }

    /* JADX INFO: renamed from: S */
    public void m32767S(String str) {
        this.f29438I = str;
    }

    /* JADX INFO: renamed from: T */
    public void m32768T(Long l10) {
        this.f29464z = l10;
    }

    /* JADX INFO: renamed from: U */
    public void m32769U(Long l10) {
        this.f29463y = l10;
    }

    /* JADX INFO: renamed from: V */
    public void m32770V(String str) {
        this.f29448d = str;
    }

    /* JADX INFO: renamed from: W */
    public void m32771W(Long l10) {
        this.f29458t = l10;
    }

    /* JADX INFO: renamed from: X */
    public void m32772X(Long l10) {
        this.f29462x = l10;
    }

    /* JADX INFO: renamed from: Y */
    public void m32773Y(String str) {
        this.f29436G = str;
    }

    /* JADX INFO: renamed from: Z */
    public void m32774Z(String str) {
        this.f29437H = str;
    }

    /* JADX INFO: renamed from: a0 */
    public void m32775a0(Boolean bool) {
        this.f29460v = bool;
    }

    /* JADX INFO: renamed from: b0 */
    public void m32776b0(String str) {
        this.f29446b = str;
    }

    /* JADX INFO: renamed from: c0 */
    public void m32777c0(Long l10) {
        this.f29457s = l10;
    }

    /* JADX INFO: renamed from: d0 */
    public void m32778d0(String str) {
        this.f29449e = str;
    }

    /* JADX INFO: renamed from: e0 */
    public void m32779e0(String str) {
        this.f29450f = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7552e.class == obj.getClass()) {
            C7552e c7552e = (C7552e) obj;
            if (AbstractC7706w.m33456a(this.f29445a, c7552e.f29445a) && AbstractC7706w.m33456a(this.f29446b, c7552e.f29446b) && AbstractC7706w.m33456a(this.f29447c, c7552e.f29447c) && AbstractC7706w.m33456a(this.f29448d, c7552e.f29448d) && AbstractC7706w.m33456a(this.f29449e, c7552e.f29449e) && AbstractC7706w.m33456a(this.f29450f, c7552e.f29450f) && Arrays.equals(this.f29451i, c7552e.f29451i) && AbstractC7706w.m33456a(this.f29452n, c7552e.f29452n) && AbstractC7706w.m33456a(this.f29453o, c7552e.f29453o) && AbstractC7706w.m33456a(this.f29454p, c7552e.f29454p) && this.f29455q == c7552e.f29455q && AbstractC7706w.m33456a(this.f29456r, c7552e.f29456r) && AbstractC7706w.m33456a(this.f29457s, c7552e.f29457s) && AbstractC7706w.m33456a(this.f29458t, c7552e.f29458t) && AbstractC7706w.m33456a(this.f29459u, c7552e.f29459u) && AbstractC7706w.m33456a(this.f29460v, c7552e.f29460v) && AbstractC7706w.m33456a(this.f29461w, c7552e.f29461w) && AbstractC7706w.m33456a(this.f29462x, c7552e.f29462x) && AbstractC7706w.m33456a(this.f29463y, c7552e.f29463y) && AbstractC7706w.m33456a(this.f29464z, c7552e.f29464z) && AbstractC7706w.m33456a(this.f29430A, c7552e.f29430A) && AbstractC7706w.m33456a(this.f29431B, c7552e.f29431B) && AbstractC7706w.m33456a(this.f29432C, c7552e.f29432C) && AbstractC7706w.m33456a(this.f29433D, c7552e.f29433D) && AbstractC7706w.m33456a(this.f29434E, c7552e.f29434E) && AbstractC7706w.m33456a(this.f29436G, c7552e.f29436G) && AbstractC7706w.m33456a(this.f29437H, c7552e.f29437H) && AbstractC7706w.m33456a(this.f29438I, c7552e.f29438I) && AbstractC7706w.m33456a(this.f29439J, c7552e.f29439J) && AbstractC7706w.m33456a(this.f29440K, c7552e.f29440K) && AbstractC7706w.m33456a(this.f29441L, c7552e.f29441L) && AbstractC7706w.m33456a(this.f29442M, c7552e.f29442M) && AbstractC7706w.m33456a(this.f29443N, c7552e.f29443N)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f0 */
    public void m32780f0(Boolean bool) {
        this.f29454p = bool;
    }

    /* JADX INFO: renamed from: g0 */
    public void m32781g0(b bVar) {
        this.f29455q = bVar;
    }

    /* JADX INFO: renamed from: h0 */
    public void m32782h0(Integer num) {
        this.f29440K = num;
    }

    public int hashCode() {
        return (AbstractC7706w.m33457b(this.f29445a, this.f29446b, this.f29447c, this.f29448d, this.f29449e, this.f29450f, this.f29452n, this.f29453o, this.f29454p, this.f29455q, this.f29456r, this.f29457s, this.f29458t, this.f29459u, this.f29460v, this.f29461w, this.f29462x, this.f29463y, this.f29464z, this.f29430A, this.f29431B, this.f29432C, this.f29433D, this.f29434E, this.f29435F, this.f29436G, this.f29437H, this.f29438I, this.f29439J, this.f29440K, this.f29441L, this.f29442M, this.f29443N) * 31) + Arrays.hashCode(this.f29451i);
    }

    /* JADX INFO: renamed from: i0 */
    public void m32783i0(Double d10) {
        this.f29441L = d10;
    }

    /* JADX INFO: renamed from: j0 */
    public void m32784j0(Float f10) {
        this.f29432C = f10;
    }

    /* JADX INFO: renamed from: k0 */
    public void m32785k0(Integer num) {
        this.f29433D = num;
    }

    /* JADX INFO: renamed from: l0 */
    public void m32786l0(Integer num) {
        this.f29431B = num;
    }

    /* JADX INFO: renamed from: m0 */
    public void m32787m0(Integer num) {
        this.f29430A = num;
    }

    /* JADX INFO: renamed from: n0 */
    public void m32788n0(Boolean bool) {
        this.f29456r = bool;
    }

    /* JADX INFO: renamed from: o0 */
    public void m32789o0(Long l10) {
        this.f29461w = l10;
    }

    /* JADX INFO: renamed from: p0 */
    public void m32790p0(TimeZone timeZone) {
        this.f29435F = timeZone;
    }

    /* JADX INFO: renamed from: q0 */
    public void m32791q0(Map map) {
        this.f29444O = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29445a != null) {
            interfaceC7484k1.mo32397l(AppMeasurementSdk.ConditionalUserProperty.NAME).mo32388c(this.f29445a);
        }
        if (this.f29446b != null) {
            interfaceC7484k1.mo32397l("manufacturer").mo32388c(this.f29446b);
        }
        if (this.f29447c != null) {
            interfaceC7484k1.mo32397l("brand").mo32388c(this.f29447c);
        }
        if (this.f29448d != null) {
            interfaceC7484k1.mo32397l("family").mo32388c(this.f29448d);
        }
        if (this.f29449e != null) {
            interfaceC7484k1.mo32397l("model").mo32388c(this.f29449e);
        }
        if (this.f29450f != null) {
            interfaceC7484k1.mo32397l("model_id").mo32388c(this.f29450f);
        }
        if (this.f29451i != null) {
            interfaceC7484k1.mo32397l("archs").mo32394i(iLogger, this.f29451i);
        }
        if (this.f29452n != null) {
            interfaceC7484k1.mo32397l("battery_level").mo32393h(this.f29452n);
        }
        if (this.f29453o != null) {
            interfaceC7484k1.mo32397l("charging").mo32395j(this.f29453o);
        }
        if (this.f29454p != null) {
            interfaceC7484k1.mo32397l("online").mo32395j(this.f29454p);
        }
        if (this.f29455q != null) {
            interfaceC7484k1.mo32397l("orientation").mo32394i(iLogger, this.f29455q);
        }
        if (this.f29456r != null) {
            interfaceC7484k1.mo32397l("simulator").mo32395j(this.f29456r);
        }
        if (this.f29457s != null) {
            interfaceC7484k1.mo32397l("memory_size").mo32393h(this.f29457s);
        }
        if (this.f29458t != null) {
            interfaceC7484k1.mo32397l("free_memory").mo32393h(this.f29458t);
        }
        if (this.f29459u != null) {
            interfaceC7484k1.mo32397l("usable_memory").mo32393h(this.f29459u);
        }
        if (this.f29460v != null) {
            interfaceC7484k1.mo32397l("low_memory").mo32395j(this.f29460v);
        }
        if (this.f29461w != null) {
            interfaceC7484k1.mo32397l("storage_size").mo32393h(this.f29461w);
        }
        if (this.f29462x != null) {
            interfaceC7484k1.mo32397l("free_storage").mo32393h(this.f29462x);
        }
        if (this.f29463y != null) {
            interfaceC7484k1.mo32397l("external_storage_size").mo32393h(this.f29463y);
        }
        if (this.f29464z != null) {
            interfaceC7484k1.mo32397l("external_free_storage").mo32393h(this.f29464z);
        }
        if (this.f29430A != null) {
            interfaceC7484k1.mo32397l("screen_width_pixels").mo32393h(this.f29430A);
        }
        if (this.f29431B != null) {
            interfaceC7484k1.mo32397l("screen_height_pixels").mo32393h(this.f29431B);
        }
        if (this.f29432C != null) {
            interfaceC7484k1.mo32397l("screen_density").mo32393h(this.f29432C);
        }
        if (this.f29433D != null) {
            interfaceC7484k1.mo32397l("screen_dpi").mo32393h(this.f29433D);
        }
        if (this.f29434E != null) {
            interfaceC7484k1.mo32397l("boot_time").mo32394i(iLogger, this.f29434E);
        }
        if (this.f29435F != null) {
            interfaceC7484k1.mo32397l("timezone").mo32394i(iLogger, this.f29435F);
        }
        if (this.f29436G != null) {
            interfaceC7484k1.mo32397l("id").mo32388c(this.f29436G);
        }
        if (this.f29438I != null) {
            interfaceC7484k1.mo32397l("connection_type").mo32388c(this.f29438I);
        }
        if (this.f29439J != null) {
            interfaceC7484k1.mo32397l("battery_temperature").mo32393h(this.f29439J);
        }
        if (this.f29437H != null) {
            interfaceC7484k1.mo32397l("locale").mo32388c(this.f29437H);
        }
        if (this.f29440K != null) {
            interfaceC7484k1.mo32397l("processor_count").mo32393h(this.f29440K);
        }
        if (this.f29441L != null) {
            interfaceC7484k1.mo32397l("processor_frequency").mo32393h(this.f29441L);
        }
        if (this.f29442M != null) {
            interfaceC7484k1.mo32397l("cpu_description").mo32388c(this.f29442M);
        }
        if (this.f29443N != null) {
            interfaceC7484k1.mo32397l("chipset").mo32388c(this.f29443N);
        }
        Map map = this.f29444O;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29444O.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }

    C7552e(C7552e c7552e) {
        this.f29445a = c7552e.f29445a;
        this.f29446b = c7552e.f29446b;
        this.f29447c = c7552e.f29447c;
        this.f29448d = c7552e.f29448d;
        this.f29449e = c7552e.f29449e;
        this.f29450f = c7552e.f29450f;
        this.f29453o = c7552e.f29453o;
        this.f29454p = c7552e.f29454p;
        this.f29455q = c7552e.f29455q;
        this.f29456r = c7552e.f29456r;
        this.f29457s = c7552e.f29457s;
        this.f29458t = c7552e.f29458t;
        this.f29459u = c7552e.f29459u;
        this.f29460v = c7552e.f29460v;
        this.f29461w = c7552e.f29461w;
        this.f29462x = c7552e.f29462x;
        this.f29463y = c7552e.f29463y;
        this.f29464z = c7552e.f29464z;
        this.f29430A = c7552e.f29430A;
        this.f29431B = c7552e.f29431B;
        this.f29432C = c7552e.f29432C;
        this.f29433D = c7552e.f29433D;
        this.f29434E = c7552e.f29434E;
        this.f29436G = c7552e.f29436G;
        this.f29438I = c7552e.f29438I;
        this.f29439J = c7552e.f29439J;
        this.f29452n = c7552e.f29452n;
        String[] strArr = c7552e.f29451i;
        this.f29451i = strArr != null ? (String[]) strArr.clone() : null;
        this.f29437H = c7552e.f29437H;
        TimeZone timeZone = c7552e.f29435F;
        this.f29435F = timeZone != null ? (TimeZone) timeZone.clone() : null;
        this.f29440K = c7552e.f29440K;
        this.f29441L = c7552e.f29441L;
        this.f29442M = c7552e.f29442M;
        this.f29443N = c7552e.f29443N;
        this.f29444O = AbstractC7680c.m33363b(c7552e.f29444O);
    }
}
