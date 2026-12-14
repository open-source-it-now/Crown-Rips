package io.sentry;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.w1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7723w1 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29951a;

    /* JADX INFO: renamed from: b */
    private String f29952b;

    /* JADX INFO: renamed from: c */
    private String f29953c;

    /* JADX INFO: renamed from: d */
    private Long f29954d;

    /* JADX INFO: renamed from: e */
    private Long f29955e;

    /* JADX INFO: renamed from: f */
    private Long f29956f;

    /* JADX INFO: renamed from: i */
    private Long f29957i;

    /* JADX INFO: renamed from: n */
    private Map f29958n;

    /* JADX INFO: renamed from: io.sentry.w1$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7723w1 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7723w1 c7723w1 = new C7723w1();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "relative_start_ns":
                        Long lMo32305V = interfaceC7478j1.mo32305V();
                        if (lMo32305V == null) {
                            break;
                        } else {
                            c7723w1.f29954d = lMo32305V;
                            break;
                        }
                        break;
                    case "relative_end_ns":
                        Long lMo32305V2 = interfaceC7478j1.mo32305V();
                        if (lMo32305V2 == null) {
                            break;
                        } else {
                            c7723w1.f29955e = lMo32305V2;
                            break;
                        }
                        break;
                    case "id":
                        String strMo32309f0 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f0 == null) {
                            break;
                        } else {
                            c7723w1.f29951a = strMo32309f0;
                            break;
                        }
                        break;
                    case "name":
                        String strMo32309f1 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f1 == null) {
                            break;
                        } else {
                            c7723w1.f29953c = strMo32309f1;
                            break;
                        }
                        break;
                    case "trace_id":
                        String strMo32309f2 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f2 == null) {
                            break;
                        } else {
                            c7723w1.f29952b = strMo32309f2;
                            break;
                        }
                        break;
                    case "relative_cpu_end_ms":
                        Long lMo32305V3 = interfaceC7478j1.mo32305V();
                        if (lMo32305V3 == null) {
                            break;
                        } else {
                            c7723w1.f29957i = lMo32305V3;
                            break;
                        }
                        break;
                    case "relative_cpu_start_ms":
                        Long lMo32305V4 = interfaceC7478j1.mo32305V();
                        if (lMo32305V4 == null) {
                            break;
                        } else {
                            c7723w1.f29956f = lMo32305V4;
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
            c7723w1.m33601l(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7723w1;
        }
    }

    public C7723w1() {
        this(C7420f1.m32144u(), 0L, 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7723w1.class == obj.getClass()) {
            C7723w1 c7723w1 = (C7723w1) obj;
            if (this.f29951a.equals(c7723w1.f29951a) && this.f29952b.equals(c7723w1.f29952b) && this.f29953c.equals(c7723w1.f29953c) && this.f29954d.equals(c7723w1.f29954d) && this.f29956f.equals(c7723w1.f29956f) && AbstractC7706w.m33456a(this.f29957i, c7723w1.f29957i) && AbstractC7706w.m33456a(this.f29955e, c7723w1.f29955e) && AbstractC7706w.m33456a(this.f29958n, c7723w1.f29958n)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public String m33597h() {
        return this.f29951a;
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f29951a, this.f29952b, this.f29953c, this.f29954d, this.f29955e, this.f29956f, this.f29957i, this.f29958n);
    }

    /* JADX INFO: renamed from: i */
    public String m33598i() {
        return this.f29953c;
    }

    /* JADX INFO: renamed from: j */
    public String m33599j() {
        return this.f29952b;
    }

    /* JADX INFO: renamed from: k */
    public void m33600k(Long l10, Long l11, Long l12, Long l13) {
        if (this.f29955e == null) {
            this.f29955e = Long.valueOf(l10.longValue() - l11.longValue());
            this.f29954d = Long.valueOf(this.f29954d.longValue() - l11.longValue());
            this.f29957i = Long.valueOf(l12.longValue() - l13.longValue());
            this.f29956f = Long.valueOf(this.f29956f.longValue() - l13.longValue());
        }
    }

    /* JADX INFO: renamed from: l */
    public void m33601l(Map map) {
        this.f29958n = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("id").mo32394i(iLogger, this.f29951a);
        interfaceC7484k1.mo32397l("trace_id").mo32394i(iLogger, this.f29952b);
        interfaceC7484k1.mo32397l(AppMeasurementSdk.ConditionalUserProperty.NAME).mo32394i(iLogger, this.f29953c);
        interfaceC7484k1.mo32397l("relative_start_ns").mo32394i(iLogger, this.f29954d);
        interfaceC7484k1.mo32397l("relative_end_ns").mo32394i(iLogger, this.f29955e);
        interfaceC7484k1.mo32397l("relative_cpu_start_ms").mo32394i(iLogger, this.f29956f);
        interfaceC7484k1.mo32397l("relative_cpu_end_ms").mo32394i(iLogger, this.f29957i);
        Map map = this.f29958n;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29958n.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public C7723w1(InterfaceC7477j0 interfaceC7477j0, Long l10, Long l11) {
        this.f29951a = interfaceC7477j0.mo30517n().toString();
        this.f29952b = interfaceC7477j0.mo30519p().m30652p().toString();
        this.f29953c = interfaceC7477j0.getName().isEmpty() ? "unknown" : interfaceC7477j0.getName();
        this.f29954d = l10;
        this.f29956f = l11;
    }
}
