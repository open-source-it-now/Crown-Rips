package io.sentry;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.protocol.C7574x;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.m3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7504m3 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private C7574x f29257a;

    /* JADX INFO: renamed from: b */
    private C7024V3 f29258b;

    /* JADX INFO: renamed from: c */
    private Double f29259c;

    /* JADX INFO: renamed from: d */
    private String f29260d;

    /* JADX INFO: renamed from: e */
    private String f29261e;

    /* JADX INFO: renamed from: f */
    private String f29262f;

    /* JADX INFO: renamed from: i */
    private Double f29263i;

    /* JADX INFO: renamed from: n */
    private Map f29264n;

    /* JADX INFO: renamed from: o */
    private Map f29265o;

    /* JADX INFO: renamed from: io.sentry.m3$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7504m3 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            HashMap map = null;
            C7574x c7574x = null;
            Double dMo32317v0 = null;
            String strMo32309f0 = null;
            String strMo32309f1 = null;
            Double dMo32317v1 = null;
            Map mapMo32311n0 = null;
            C7024V3 c7024v3 = null;
            String strMo32309f2 = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "span_id":
                        c7024v3 = (C7024V3) interfaceC7478j1.mo32308d1(iLogger, new C7024V3.a());
                        break;
                    case "name":
                        strMo32309f0 = interfaceC7478j1.mo32309f0();
                        break;
                    case "type":
                        strMo32309f1 = interfaceC7478j1.mo32309f0();
                        break;
                    case "unit":
                        strMo32309f2 = interfaceC7478j1.mo32309f0();
                        break;
                    case "timestamp":
                        dMo32317v0 = interfaceC7478j1.mo32317v0();
                        break;
                    case "value":
                        dMo32317v1 = interfaceC7478j1.mo32317v0();
                        break;
                    case "attributes":
                        mapMo32311n0 = interfaceC7478j1.mo32311n0(iLogger, new C7462i3.a());
                        break;
                    case "trace_id":
                        c7574x = (C7574x) interfaceC7478j1.mo32308d1(iLogger, new C7574x.a());
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                        break;
                }
            }
            interfaceC7478j1.mo32314q();
            if (c7574x == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"trace_id\"");
                iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"trace_id\"", illegalStateException);
                throw illegalStateException;
            }
            if (dMo32317v0 == null) {
                IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"timestamp\"");
                iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"timestamp\"", illegalStateException2);
                throw illegalStateException2;
            }
            if (strMo32309f1 == null) {
                IllegalStateException illegalStateException3 = new IllegalStateException("Missing required field \"type\"");
                iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"type\"", illegalStateException3);
                throw illegalStateException3;
            }
            if (strMo32309f0 == null) {
                IllegalStateException illegalStateException4 = new IllegalStateException("Missing required field \"name\"");
                iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"name\"", illegalStateException4);
                throw illegalStateException4;
            }
            if (dMo32317v1 == null) {
                IllegalStateException illegalStateException5 = new IllegalStateException("Missing required field \"value\"");
                iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"value\"", illegalStateException5);
                throw illegalStateException5;
            }
            C7504m3 c7504m3 = new C7504m3(c7574x, dMo32317v0, strMo32309f0, strMo32309f1, dMo32317v1);
            c7504m3.m32458a(mapMo32311n0);
            c7504m3.m32459b(c7024v3);
            c7504m3.m32460c(strMo32309f2);
            c7504m3.m32461d(map);
            return c7504m3;
        }
    }

    public C7504m3(C7574x c7574x, Double d10, String str, String str2, Double d11) {
        this.f29257a = c7574x;
        this.f29259c = d10;
        this.f29260d = str;
        this.f29262f = str2;
        this.f29263i = d11;
    }

    /* JADX INFO: renamed from: a */
    public void m32458a(Map map) {
        this.f29264n = map;
    }

    /* JADX INFO: renamed from: b */
    public void m32459b(C7024V3 c7024v3) {
        this.f29258b = c7024v3;
    }

    /* JADX INFO: renamed from: c */
    public void m32460c(String str) {
        this.f29261e = str;
    }

    /* JADX INFO: renamed from: d */
    public void m32461d(Map map) {
        this.f29265o = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("timestamp").mo32394i(iLogger, AbstractC7487l.m32406c(this.f29259c));
        interfaceC7484k1.mo32397l("type").mo32388c(this.f29262f);
        interfaceC7484k1.mo32397l(AppMeasurementSdk.ConditionalUserProperty.NAME).mo32388c(this.f29260d);
        interfaceC7484k1.mo32397l("value").mo32393h(this.f29263i);
        interfaceC7484k1.mo32397l("trace_id").mo32394i(iLogger, this.f29257a);
        if (this.f29258b != null) {
            interfaceC7484k1.mo32397l("span_id").mo32394i(iLogger, this.f29258b);
        }
        if (this.f29261e != null) {
            interfaceC7484k1.mo32397l("unit").mo32394i(iLogger, this.f29261e);
        }
        if (this.f29264n != null) {
            interfaceC7484k1.mo32397l("attributes").mo32394i(iLogger, this.f29264n);
        }
        Map map = this.f29265o;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29265o.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
