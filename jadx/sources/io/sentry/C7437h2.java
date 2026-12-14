package io.sentry;

import io.sentry.util.AbstractC7669B;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.h2 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7437h2 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    boolean f29144a;

    /* JADX INFO: renamed from: b */
    Double f29145b;

    /* JADX INFO: renamed from: c */
    boolean f29146c;

    /* JADX INFO: renamed from: d */
    Double f29147d;

    /* JADX INFO: renamed from: e */
    String f29148e;

    /* JADX INFO: renamed from: f */
    boolean f29149f;

    /* JADX INFO: renamed from: i */
    boolean f29150i;

    /* JADX INFO: renamed from: n */
    int f29151n;

    /* JADX INFO: renamed from: o */
    boolean f29152o;

    /* JADX INFO: renamed from: p */
    boolean f29153p;

    /* JADX INFO: renamed from: q */
    boolean f29154q;

    /* JADX INFO: renamed from: r */
    EnumC7632t1 f29155r;

    /* JADX INFO: renamed from: s */
    private Map f29156s;

    /* JADX INFO: renamed from: io.sentry.h2$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7437h2 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7437h2 c7437h2 = new C7437h2();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "is_enable_app_start_profiling":
                        Boolean boolMo32302M0 = interfaceC7478j1.mo32302M0();
                        if (boolMo32302M0 != null) {
                            c7437h2.f29153p = boolMo32302M0.booleanValue();
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "trace_sampled":
                        Boolean boolMo32302M1 = interfaceC7478j1.mo32302M0();
                        if (boolMo32302M1 != null) {
                            c7437h2.f29146c = boolMo32302M1.booleanValue();
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "profiling_traces_dir_path":
                        String strMo32309f0 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f0 != null) {
                            c7437h2.f29148e = strMo32309f0;
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "is_continuous_profiling_enabled":
                        Boolean boolMo32302M2 = interfaceC7478j1.mo32302M0();
                        if (boolMo32302M2 != null) {
                            c7437h2.f29150i = boolMo32302M2.booleanValue();
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "is_profiling_enabled":
                        Boolean boolMo32302M3 = interfaceC7478j1.mo32302M0();
                        if (boolMo32302M3 != null) {
                            c7437h2.f29149f = boolMo32302M3.booleanValue();
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "is_start_profiler_on_app_start":
                        Boolean boolMo32302M4 = interfaceC7478j1.mo32302M0();
                        if (boolMo32302M4 != null) {
                            c7437h2.f29154q = boolMo32302M4.booleanValue();
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "profile_sampled":
                        Boolean boolMo32302M5 = interfaceC7478j1.mo32302M0();
                        if (boolMo32302M5 != null) {
                            c7437h2.f29144a = boolMo32302M5.booleanValue();
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "profile_lifecycle":
                        String strMo32309f1 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f1 != null) {
                            try {
                                c7437h2.f29155r = EnumC7632t1.valueOf(strMo32309f1);
                            } catch (IllegalArgumentException unused) {
                                iLogger.mo30530c(EnumC7422f3.ERROR, "Error when deserializing ProfileLifecycle: " + strMo32309f1, new Object[0]);
                            }
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "continuous_profile_sampled":
                        Boolean boolMo32302M6 = interfaceC7478j1.mo32302M0();
                        if (boolMo32302M6 != null) {
                            c7437h2.f29152o = boolMo32302M6.booleanValue();
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "profiling_traces_hz":
                        Integer numMo32304Q = interfaceC7478j1.mo32304Q();
                        if (numMo32304Q != null) {
                            c7437h2.f29151n = numMo32304Q.intValue();
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "trace_sample_rate":
                        Double dMo32317v0 = interfaceC7478j1.mo32317v0();
                        if (dMo32317v0 != null) {
                            c7437h2.f29147d = dMo32317v0;
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "profile_sample_rate":
                        Double dMo32317v1 = interfaceC7478j1.mo32317v0();
                        if (dMo32317v1 != null) {
                            c7437h2.f29145b = dMo32317v1;
                            break;
                        } else {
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
            c7437h2.m32251m(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7437h2;
        }
    }

    public C7437h2() {
        this.f29146c = false;
        this.f29147d = null;
        this.f29144a = false;
        this.f29145b = null;
        this.f29152o = false;
        this.f29148e = null;
        this.f29149f = false;
        this.f29150i = false;
        this.f29155r = EnumC7632t1.MANUAL;
        this.f29151n = 0;
        this.f29153p = true;
        this.f29154q = false;
    }

    /* JADX INFO: renamed from: a */
    public EnumC7632t1 m32239a() {
        return this.f29155r;
    }

    /* JADX INFO: renamed from: b */
    public Double m32240b() {
        return this.f29145b;
    }

    /* JADX INFO: renamed from: c */
    public String m32241c() {
        return this.f29148e;
    }

    /* JADX INFO: renamed from: d */
    public int m32242d() {
        return this.f29151n;
    }

    /* JADX INFO: renamed from: e */
    public Double m32243e() {
        return this.f29147d;
    }

    /* JADX INFO: renamed from: f */
    public boolean m32244f() {
        return this.f29152o;
    }

    /* JADX INFO: renamed from: g */
    public boolean m32245g() {
        return this.f29150i;
    }

    /* JADX INFO: renamed from: h */
    public boolean m32246h() {
        return this.f29153p;
    }

    /* JADX INFO: renamed from: i */
    public boolean m32247i() {
        return this.f29144a;
    }

    /* JADX INFO: renamed from: j */
    public boolean m32248j() {
        return this.f29149f;
    }

    /* JADX INFO: renamed from: k */
    public boolean m32249k() {
        return this.f29154q;
    }

    /* JADX INFO: renamed from: l */
    public boolean m32250l() {
        return this.f29146c;
    }

    /* JADX INFO: renamed from: m */
    public void m32251m(Map map) {
        this.f29156s = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("profile_sampled").mo32394i(iLogger, Boolean.valueOf(this.f29144a));
        interfaceC7484k1.mo32397l("profile_sample_rate").mo32394i(iLogger, this.f29145b);
        interfaceC7484k1.mo32397l("continuous_profile_sampled").mo32394i(iLogger, Boolean.valueOf(this.f29152o));
        interfaceC7484k1.mo32397l("trace_sampled").mo32394i(iLogger, Boolean.valueOf(this.f29146c));
        interfaceC7484k1.mo32397l("trace_sample_rate").mo32394i(iLogger, this.f29147d);
        interfaceC7484k1.mo32397l("profiling_traces_dir_path").mo32394i(iLogger, this.f29148e);
        interfaceC7484k1.mo32397l("is_profiling_enabled").mo32394i(iLogger, Boolean.valueOf(this.f29149f));
        interfaceC7484k1.mo32397l("is_continuous_profiling_enabled").mo32394i(iLogger, Boolean.valueOf(this.f29150i));
        interfaceC7484k1.mo32397l("profile_lifecycle").mo32394i(iLogger, this.f29155r.name());
        interfaceC7484k1.mo32397l("profiling_traces_hz").mo32394i(iLogger, Integer.valueOf(this.f29151n));
        interfaceC7484k1.mo32397l("is_enable_app_start_profiling").mo32394i(iLogger, Boolean.valueOf(this.f29153p));
        interfaceC7484k1.mo32397l("is_start_profiler_on_app_start").mo32394i(iLogger, Boolean.valueOf(this.f29154q));
        Map map = this.f29156s;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29156s.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    C7437h2(C7725w3 c7725w3, C7415e4 c7415e4) {
        this.f29146c = c7415e4.m32127e().booleanValue();
        this.f29147d = c7415e4.m32126d();
        this.f29144a = c7415e4.m32124b().booleanValue();
        this.f29145b = c7415e4.m32123a();
        this.f29152o = c7725w3.getInternalTracesSampler().m32090c(AbstractC7669B.m33335a().m33466c());
        this.f29148e = c7725w3.getProfilingTracesDirPath();
        this.f29149f = c7725w3.isProfilingEnabled();
        this.f29150i = c7725w3.isContinuousProfilingEnabled();
        this.f29155r = c7725w3.getProfileLifecycle();
        this.f29151n = c7725w3.getProfilingTracesHz();
        this.f29153p = c7725w3.isEnableAppStartProfiling();
        this.f29154q = c7725w3.isStartProfilerOnAppStart();
    }
}
