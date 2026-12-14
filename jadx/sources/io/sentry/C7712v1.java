package io.sentry;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.profilemeasurements.C7531a;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.v1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7712v1 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: A */
    private String f29866A;

    /* JADX INFO: renamed from: B */
    private String f29867B;

    /* JADX INFO: renamed from: C */
    private String f29868C;

    /* JADX INFO: renamed from: D */
    private String f29869D;

    /* JADX INFO: renamed from: E */
    private String f29870E;

    /* JADX INFO: renamed from: F */
    private Date f29871F;

    /* JADX INFO: renamed from: G */
    private final Map f29872G;

    /* JADX INFO: renamed from: H */
    private String f29873H;

    /* JADX INFO: renamed from: I */
    private Map f29874I;

    /* JADX INFO: renamed from: a */
    private final File f29875a;

    /* JADX INFO: renamed from: b */
    private final Callable f29876b;

    /* JADX INFO: renamed from: c */
    private int f29877c;

    /* JADX INFO: renamed from: d */
    private String f29878d;

    /* JADX INFO: renamed from: e */
    private String f29879e;

    /* JADX INFO: renamed from: f */
    private String f29880f;

    /* JADX INFO: renamed from: i */
    private String f29881i;

    /* JADX INFO: renamed from: n */
    private String f29882n;

    /* JADX INFO: renamed from: o */
    private String f29883o;

    /* JADX INFO: renamed from: p */
    private boolean f29884p;

    /* JADX INFO: renamed from: q */
    private String f29885q;

    /* JADX INFO: renamed from: r */
    private List f29886r;

    /* JADX INFO: renamed from: s */
    private String f29887s;

    /* JADX INFO: renamed from: t */
    private String f29888t;

    /* JADX INFO: renamed from: u */
    private String f29889u;

    /* JADX INFO: renamed from: v */
    private List f29890v;

    /* JADX INFO: renamed from: w */
    private String f29891w;

    /* JADX INFO: renamed from: x */
    private String f29892x;

    /* JADX INFO: renamed from: y */
    private String f29893y;

    /* JADX INFO: renamed from: z */
    private String f29894z;

    /* JADX INFO: renamed from: io.sentry.v1$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements InterfaceC7583r0 {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7712v1 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            ConcurrentHashMap concurrentHashMap = null;
            C7712v1 c7712v1 = new C7712v1();
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "device_manufacturer":
                        String strMo32309f0 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f0 == null) {
                            break;
                        } else {
                            c7712v1.f29879e = strMo32309f0;
                            break;
                        }
                        break;
                    case "android_api_level":
                        Integer numMo32304Q = interfaceC7478j1.mo32304Q();
                        if (numMo32304Q == null) {
                            break;
                        } else {
                            c7712v1.f29877c = numMo32304Q.intValue();
                            break;
                        }
                        break;
                    case "build_id":
                        String strMo32309f1 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f1 == null) {
                            break;
                        } else {
                            c7712v1.f29889u = strMo32309f1;
                            break;
                        }
                        break;
                    case "device_locale":
                        String strMo32309f2 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f2 == null) {
                            break;
                        } else {
                            c7712v1.f29878d = strMo32309f2;
                            break;
                        }
                        break;
                    case "profile_id":
                        String strMo32309f3 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f3 == null) {
                            break;
                        } else {
                            c7712v1.f29868C = strMo32309f3;
                            break;
                        }
                        break;
                    case "device_os_build_number":
                        String strMo32309f4 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f4 == null) {
                            break;
                        } else {
                            c7712v1.f29881i = strMo32309f4;
                            break;
                        }
                        break;
                    case "device_model":
                        String strMo32309f5 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f5 == null) {
                            break;
                        } else {
                            c7712v1.f29880f = strMo32309f5;
                            break;
                        }
                        break;
                    case "device_is_emulator":
                        Boolean boolMo32302M0 = interfaceC7478j1.mo32302M0();
                        if (boolMo32302M0 == null) {
                            break;
                        } else {
                            c7712v1.f29884p = boolMo32302M0.booleanValue();
                            break;
                        }
                        break;
                    case "duration_ns":
                        String strMo32309f6 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f6 == null) {
                            break;
                        } else {
                            c7712v1.f29892x = strMo32309f6;
                            break;
                        }
                        break;
                    case "measurements":
                        Map mapMo32311n0 = interfaceC7478j1.mo32311n0(iLogger, new C7531a.a());
                        if (mapMo32311n0 == null) {
                            break;
                        } else {
                            c7712v1.f29872G.putAll(mapMo32311n0);
                            break;
                        }
                        break;
                    case "device_physical_memory_bytes":
                        String strMo32309f7 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f7 == null) {
                            break;
                        } else {
                            c7712v1.f29887s = strMo32309f7;
                            break;
                        }
                        break;
                    case "device_cpu_frequencies":
                        List list = (List) interfaceC7478j1.mo32312n1();
                        if (list == null) {
                            break;
                        } else {
                            c7712v1.f29886r = list;
                            break;
                        }
                        break;
                    case "version_code":
                        String strMo32309f8 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f8 == null) {
                            break;
                        } else {
                            c7712v1.f29893y = strMo32309f8;
                            break;
                        }
                        break;
                    case "version_name":
                        String strMo32309f9 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f9 == null) {
                            break;
                        } else {
                            c7712v1.f29894z = strMo32309f9;
                            break;
                        }
                        break;
                    case "environment":
                        String strMo32309f10 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f10 == null) {
                            break;
                        } else {
                            c7712v1.f29869D = strMo32309f10;
                            break;
                        }
                        break;
                    case "timestamp":
                        Date dateMo32301I0 = interfaceC7478j1.mo32301I0(iLogger);
                        if (dateMo32301I0 == null) {
                            break;
                        } else {
                            c7712v1.f29871F = dateMo32301I0;
                            break;
                        }
                        break;
                    case "transaction_name":
                        String strMo32309f11 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f11 == null) {
                            break;
                        } else {
                            c7712v1.f29891w = strMo32309f11;
                            break;
                        }
                        break;
                    case "device_os_name":
                        String strMo32309f12 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f12 == null) {
                            break;
                        } else {
                            c7712v1.f29882n = strMo32309f12;
                            break;
                        }
                        break;
                    case "architecture":
                        String strMo32309f13 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f13 == null) {
                            break;
                        } else {
                            c7712v1.f29885q = strMo32309f13;
                            break;
                        }
                        break;
                    case "transaction_id":
                        String strMo32309f14 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f14 == null) {
                            break;
                        } else {
                            c7712v1.f29866A = strMo32309f14;
                            break;
                        }
                        break;
                    case "device_os_version":
                        String strMo32309f15 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f15 == null) {
                            break;
                        } else {
                            c7712v1.f29883o = strMo32309f15;
                            break;
                        }
                        break;
                    case "truncation_reason":
                        String strMo32309f16 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f16 == null) {
                            break;
                        } else {
                            c7712v1.f29870E = strMo32309f16;
                            break;
                        }
                        break;
                    case "trace_id":
                        String strMo32309f17 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f17 == null) {
                            break;
                        } else {
                            c7712v1.f29867B = strMo32309f17;
                            break;
                        }
                        break;
                    case "platform":
                        String strMo32309f18 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f18 == null) {
                            break;
                        } else {
                            c7712v1.f29888t = strMo32309f18;
                            break;
                        }
                        break;
                    case "sampled_profile":
                        String strMo32309f19 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f19 == null) {
                            break;
                        } else {
                            c7712v1.f29873H = strMo32309f19;
                            break;
                        }
                        break;
                    case "transactions":
                        List listMo32316u1 = interfaceC7478j1.mo32316u1(iLogger, new C7723w1.a());
                        if (listMo32316u1 == null) {
                            break;
                        } else {
                            c7712v1.f29890v.addAll(listMo32316u1);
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
            c7712v1.m33503G(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7712v1;
        }
    }

    /* JADX INFO: renamed from: D */
    private boolean m33472D() {
        return this.f29870E.equals("normal") || this.f29870E.equals("timeout") || this.f29870E.equals("backgrounded");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ List m33473a() {
        return new ArrayList();
    }

    /* JADX INFO: renamed from: B */
    public String m33499B() {
        return this.f29868C;
    }

    /* JADX INFO: renamed from: C */
    public File m33500C() {
        return this.f29875a;
    }

    /* JADX INFO: renamed from: E */
    public void m33501E() {
        try {
            this.f29886r = (List) this.f29876b.call();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: F */
    public void m33502F(String str) {
        this.f29873H = str;
    }

    /* JADX INFO: renamed from: G */
    public void m33503G(Map map) {
        this.f29874I = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("android_api_level").mo32394i(iLogger, Integer.valueOf(this.f29877c));
        interfaceC7484k1.mo32397l("device_locale").mo32394i(iLogger, this.f29878d);
        interfaceC7484k1.mo32397l("device_manufacturer").mo32388c(this.f29879e);
        interfaceC7484k1.mo32397l("device_model").mo32388c(this.f29880f);
        interfaceC7484k1.mo32397l("device_os_build_number").mo32388c(this.f29881i);
        interfaceC7484k1.mo32397l("device_os_name").mo32388c(this.f29882n);
        interfaceC7484k1.mo32397l("device_os_version").mo32388c(this.f29883o);
        interfaceC7484k1.mo32397l("device_is_emulator").mo32390e(this.f29884p);
        interfaceC7484k1.mo32397l("architecture").mo32394i(iLogger, this.f29885q);
        interfaceC7484k1.mo32397l("device_cpu_frequencies").mo32394i(iLogger, this.f29886r);
        interfaceC7484k1.mo32397l("device_physical_memory_bytes").mo32388c(this.f29887s);
        interfaceC7484k1.mo32397l("platform").mo32388c(this.f29888t);
        interfaceC7484k1.mo32397l("build_id").mo32388c(this.f29889u);
        interfaceC7484k1.mo32397l("transaction_name").mo32388c(this.f29891w);
        interfaceC7484k1.mo32397l("duration_ns").mo32388c(this.f29892x);
        interfaceC7484k1.mo32397l("version_name").mo32388c(this.f29894z);
        interfaceC7484k1.mo32397l("version_code").mo32388c(this.f29893y);
        if (!this.f29890v.isEmpty()) {
            interfaceC7484k1.mo32397l("transactions").mo32394i(iLogger, this.f29890v);
        }
        interfaceC7484k1.mo32397l(FirebaseAnalytics.Param.TRANSACTION_ID).mo32388c(this.f29866A);
        interfaceC7484k1.mo32397l("trace_id").mo32388c(this.f29867B);
        interfaceC7484k1.mo32397l("profile_id").mo32388c(this.f29868C);
        interfaceC7484k1.mo32397l("environment").mo32388c(this.f29869D);
        interfaceC7484k1.mo32397l("truncation_reason").mo32388c(this.f29870E);
        if (this.f29873H != null) {
            interfaceC7484k1.mo32397l("sampled_profile").mo32388c(this.f29873H);
        }
        String strMo32389d = interfaceC7484k1.mo32389d();
        interfaceC7484k1.mo32392g("");
        interfaceC7484k1.mo32397l("measurements").mo32394i(iLogger, this.f29872G);
        interfaceC7484k1.mo32392g(strMo32389d);
        interfaceC7484k1.mo32397l("timestamp").mo32394i(iLogger, this.f29871F);
        Map map = this.f29874I;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29874I.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    private C7712v1() {
        this(new File("dummy"), C7420f1.m32144u());
    }

    public C7712v1(File file, InterfaceC7477j0 interfaceC7477j0) {
        this(file, AbstractC7487l.m32407d(), new ArrayList(), interfaceC7477j0.getName(), interfaceC7477j0.mo30517n().toString(), interfaceC7477j0.mo30519p().m30652p().toString(), "0", 0, "", new Callable() { // from class: io.sentry.u1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C7712v1.m33473a();
            }
        }, null, null, null, null, null, null, null, null, "normal", new HashMap());
    }

    public C7712v1(File file, Date date, List list, String str, String str2, String str3, String str4, int i10, String str5, Callable callable, String str6, String str7, String str8, Boolean bool, String str9, String str10, String str11, String str12, String str13, Map map) {
        this.f29886r = new ArrayList();
        this.f29873H = null;
        this.f29875a = file;
        this.f29871F = date;
        this.f29885q = str5;
        this.f29876b = callable;
        this.f29877c = i10;
        this.f29878d = Locale.getDefault().toString();
        this.f29879e = str6 == null ? "" : str6;
        this.f29880f = str7 == null ? "" : str7;
        this.f29883o = str8 == null ? "" : str8;
        this.f29884p = bool != null ? bool.booleanValue() : false;
        this.f29887s = str9 != null ? str9 : "0";
        this.f29881i = "";
        this.f29882n = "android";
        this.f29888t = "android";
        this.f29889u = str10 != null ? str10 : "";
        this.f29890v = list;
        this.f29891w = str.isEmpty() ? "unknown" : str;
        this.f29892x = str4;
        this.f29893y = "";
        this.f29894z = str11 != null ? str11 : "";
        this.f29866A = str2;
        this.f29867B = str3;
        this.f29868C = AbstractC6964J3.m30539a();
        this.f29869D = str12 != null ? str12 : "production";
        this.f29870E = str13;
        if (!m33472D()) {
            this.f29870E = "normal";
        }
        this.f29872G = map;
    }
}
