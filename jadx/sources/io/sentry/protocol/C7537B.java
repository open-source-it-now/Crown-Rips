package io.sentry.protocol;

import io.sentry.C7432g3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7537B implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: A */
    private Map f29334A;

    /* JADX INFO: renamed from: B */
    private String f29335B;

    /* JADX INFO: renamed from: C */
    private C7432g3 f29336C;

    /* JADX INFO: renamed from: a */
    private List f29337a;

    /* JADX INFO: renamed from: b */
    private List f29338b;

    /* JADX INFO: renamed from: c */
    private Map f29339c;

    /* JADX INFO: renamed from: d */
    private List f29340d;

    /* JADX INFO: renamed from: e */
    private String f29341e;

    /* JADX INFO: renamed from: f */
    private String f29342f;

    /* JADX INFO: renamed from: i */
    private String f29343i;

    /* JADX INFO: renamed from: n */
    private Integer f29344n;

    /* JADX INFO: renamed from: o */
    private Integer f29345o;

    /* JADX INFO: renamed from: p */
    private String f29346p;

    /* JADX INFO: renamed from: q */
    private String f29347q;

    /* JADX INFO: renamed from: r */
    private Boolean f29348r;

    /* JADX INFO: renamed from: s */
    private String f29349s;

    /* JADX INFO: renamed from: t */
    private Boolean f29350t;

    /* JADX INFO: renamed from: u */
    private String f29351u;

    /* JADX INFO: renamed from: v */
    private String f29352v;

    /* JADX INFO: renamed from: w */
    private String f29353w;

    /* JADX INFO: renamed from: x */
    private String f29354x;

    /* JADX INFO: renamed from: y */
    private String f29355y;

    /* JADX INFO: renamed from: z */
    private String f29356z;

    /* JADX INFO: renamed from: io.sentry.protocol.B$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7537B mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            C7537B c7537b = new C7537B();
            interfaceC7478j1.mo32315u();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "post_context":
                        c7537b.f29338b = (List) interfaceC7478j1.mo32312n1();
                        break;
                    case "image_addr":
                        c7537b.f29352v = interfaceC7478j1.mo32309f0();
                        break;
                    case "in_app":
                        c7537b.f29348r = interfaceC7478j1.mo32302M0();
                        break;
                    case "raw_function":
                        c7537b.f29335B = interfaceC7478j1.mo32309f0();
                        break;
                    case "lineno":
                        c7537b.f29344n = interfaceC7478j1.mo32304Q();
                        break;
                    case "module":
                        c7537b.f29343i = interfaceC7478j1.mo32309f0();
                        break;
                    case "native":
                        c7537b.f29350t = interfaceC7478j1.mo32302M0();
                        break;
                    case "symbol":
                        c7537b.f29356z = interfaceC7478j1.mo32309f0();
                        break;
                    case "package":
                        c7537b.f29349s = interfaceC7478j1.mo32309f0();
                        break;
                    case "filename":
                        c7537b.f29341e = interfaceC7478j1.mo32309f0();
                        break;
                    case "symbol_addr":
                        c7537b.f29353w = interfaceC7478j1.mo32309f0();
                        break;
                    case "lock":
                        c7537b.f29336C = (C7432g3) interfaceC7478j1.mo32308d1(iLogger, new C7432g3.a());
                        break;
                    case "vars":
                        c7537b.f29339c = (Map) interfaceC7478j1.mo32312n1();
                        break;
                    case "colno":
                        c7537b.f29345o = interfaceC7478j1.mo32304Q();
                        break;
                    case "instruction_addr":
                        c7537b.f29354x = interfaceC7478j1.mo32309f0();
                        break;
                    case "pre_context":
                        c7537b.f29337a = (List) interfaceC7478j1.mo32312n1();
                        break;
                    case "addr_mode":
                        c7537b.f29355y = interfaceC7478j1.mo32309f0();
                        break;
                    case "context_line":
                        c7537b.f29347q = interfaceC7478j1.mo32309f0();
                        break;
                    case "function":
                        c7537b.f29342f = interfaceC7478j1.mo32309f0();
                        break;
                    case "abs_path":
                        c7537b.f29346p = interfaceC7478j1.mo32309f0();
                        break;
                    case "platform":
                        c7537b.f29351u = interfaceC7478j1.mo32309f0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            c7537b.m32572H(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7537b;
        }
    }

    /* JADX INFO: renamed from: A */
    public void m32565A(String str) {
        this.f29354x = str;
    }

    /* JADX INFO: renamed from: B */
    public void m32566B(Integer num) {
        this.f29344n = num;
    }

    /* JADX INFO: renamed from: C */
    public void m32567C(C7432g3 c7432g3) {
        this.f29336C = c7432g3;
    }

    /* JADX INFO: renamed from: D */
    public void m32568D(String str) {
        this.f29343i = str;
    }

    /* JADX INFO: renamed from: E */
    public void m32569E(Boolean bool) {
        this.f29350t = bool;
    }

    /* JADX INFO: renamed from: F */
    public void m32570F(String str) {
        this.f29349s = str;
    }

    /* JADX INFO: renamed from: G */
    public void m32571G(String str) {
        this.f29351u = str;
    }

    /* JADX INFO: renamed from: H */
    public void m32572H(Map map) {
        this.f29334A = map;
    }

    public boolean equals(Object obj) {
        if (obj != null && C7537B.class == obj.getClass()) {
            C7537B c7537b = (C7537B) obj;
            if (Objects.equals(this.f29337a, c7537b.f29337a) && Objects.equals(this.f29338b, c7537b.f29338b) && Objects.equals(this.f29339c, c7537b.f29339c) && Objects.equals(this.f29340d, c7537b.f29340d) && Objects.equals(this.f29341e, c7537b.f29341e) && Objects.equals(this.f29342f, c7537b.f29342f) && Objects.equals(this.f29343i, c7537b.f29343i) && Objects.equals(this.f29344n, c7537b.f29344n) && Objects.equals(this.f29345o, c7537b.f29345o) && Objects.equals(this.f29346p, c7537b.f29346p) && Objects.equals(this.f29347q, c7537b.f29347q) && Objects.equals(this.f29348r, c7537b.f29348r) && Objects.equals(this.f29349s, c7537b.f29349s) && Objects.equals(this.f29350t, c7537b.f29350t) && Objects.equals(this.f29351u, c7537b.f29351u) && Objects.equals(this.f29352v, c7537b.f29352v) && Objects.equals(this.f29353w, c7537b.f29353w) && Objects.equals(this.f29354x, c7537b.f29354x) && Objects.equals(this.f29355y, c7537b.f29355y) && Objects.equals(this.f29356z, c7537b.f29356z) && Objects.equals(this.f29334A, c7537b.f29334A) && Objects.equals(this.f29335B, c7537b.f29335B) && Objects.equals(this.f29336C, c7537b.f29336C)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f29337a, this.f29338b, this.f29339c, this.f29340d, this.f29341e, this.f29342f, this.f29343i, this.f29344n, this.f29345o, this.f29346p, this.f29347q, this.f29348r, this.f29349s, this.f29350t, this.f29351u, this.f29352v, this.f29353w, this.f29354x, this.f29355y, this.f29356z, this.f29334A, this.f29335B, this.f29336C);
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29341e != null) {
            interfaceC7484k1.mo32397l("filename").mo32388c(this.f29341e);
        }
        if (this.f29342f != null) {
            interfaceC7484k1.mo32397l("function").mo32388c(this.f29342f);
        }
        if (this.f29343i != null) {
            interfaceC7484k1.mo32397l("module").mo32388c(this.f29343i);
        }
        if (this.f29344n != null) {
            interfaceC7484k1.mo32397l("lineno").mo32393h(this.f29344n);
        }
        if (this.f29345o != null) {
            interfaceC7484k1.mo32397l("colno").mo32393h(this.f29345o);
        }
        if (this.f29346p != null) {
            interfaceC7484k1.mo32397l("abs_path").mo32388c(this.f29346p);
        }
        if (this.f29347q != null) {
            interfaceC7484k1.mo32397l("context_line").mo32388c(this.f29347q);
        }
        if (this.f29348r != null) {
            interfaceC7484k1.mo32397l("in_app").mo32395j(this.f29348r);
        }
        if (this.f29349s != null) {
            interfaceC7484k1.mo32397l("package").mo32388c(this.f29349s);
        }
        if (this.f29350t != null) {
            interfaceC7484k1.mo32397l("native").mo32395j(this.f29350t);
        }
        if (this.f29351u != null) {
            interfaceC7484k1.mo32397l("platform").mo32388c(this.f29351u);
        }
        if (this.f29352v != null) {
            interfaceC7484k1.mo32397l("image_addr").mo32388c(this.f29352v);
        }
        if (this.f29353w != null) {
            interfaceC7484k1.mo32397l("symbol_addr").mo32388c(this.f29353w);
        }
        if (this.f29354x != null) {
            interfaceC7484k1.mo32397l("instruction_addr").mo32388c(this.f29354x);
        }
        if (this.f29355y != null) {
            interfaceC7484k1.mo32397l("addr_mode").mo32388c(this.f29355y);
        }
        if (this.f29335B != null) {
            interfaceC7484k1.mo32397l("raw_function").mo32388c(this.f29335B);
        }
        if (this.f29356z != null) {
            interfaceC7484k1.mo32397l("symbol").mo32388c(this.f29356z);
        }
        if (this.f29336C != null) {
            interfaceC7484k1.mo32397l("lock").mo32394i(iLogger, this.f29336C);
        }
        List list = this.f29337a;
        if (list != null && !list.isEmpty()) {
            interfaceC7484k1.mo32397l("pre_context").mo32394i(iLogger, this.f29337a);
        }
        List list2 = this.f29338b;
        if (list2 != null && !list2.isEmpty()) {
            interfaceC7484k1.mo32397l("post_context").mo32394i(iLogger, this.f29338b);
        }
        Map map = this.f29339c;
        if (map != null && !map.isEmpty()) {
            interfaceC7484k1.mo32397l("vars").mo32394i(iLogger, this.f29339c);
        }
        Map map2 = this.f29334A;
        if (map2 != null) {
            for (String str : map2.keySet()) {
                Object obj = this.f29334A.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: v */
    public String m32573v() {
        return this.f29343i;
    }

    /* JADX INFO: renamed from: w */
    public void m32574w(String str) {
        this.f29355y = str;
    }

    /* JADX INFO: renamed from: x */
    public void m32575x(String str) {
        this.f29341e = str;
    }

    /* JADX INFO: renamed from: y */
    public void m32576y(String str) {
        this.f29342f = str;
    }

    /* JADX INFO: renamed from: z */
    public void m32577z(Boolean bool) {
        this.f29348r = bool;
    }
}
