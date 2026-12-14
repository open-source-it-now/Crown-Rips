package io.sentry;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.protocol.C7574x;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.h3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7438h3 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private C7574x f29157a;

    /* JADX INFO: renamed from: b */
    private C7024V3 f29158b;

    /* JADX INFO: renamed from: c */
    private Double f29159c;

    /* JADX INFO: renamed from: d */
    private String f29160d;

    /* JADX INFO: renamed from: e */
    private EnumC7486k3 f29161e;

    /* JADX INFO: renamed from: f */
    private Integer f29162f;

    /* JADX INFO: renamed from: i */
    private Map f29163i;

    /* JADX INFO: renamed from: n */
    private Map f29164n;

    /* JADX INFO: renamed from: io.sentry.h3$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7438h3 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7574x c7574x = null;
            Double dMo32317v0 = null;
            String strMo32309f0 = null;
            HashMap map = null;
            EnumC7486k3 enumC7486k3 = null;
            Map mapMo32311n0 = null;
            Integer numMo32304Q = null;
            C7024V3 c7024v3 = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "span_id":
                        c7024v3 = (C7024V3) interfaceC7478j1.mo32308d1(iLogger, new C7024V3.a());
                        break;
                    case "severity_number":
                        numMo32304Q = interfaceC7478j1.mo32304Q();
                        break;
                    case "body":
                        strMo32309f0 = interfaceC7478j1.mo32309f0();
                        break;
                    case "timestamp":
                        dMo32317v0 = interfaceC7478j1.mo32317v0();
                        break;
                    case "level":
                        enumC7486k3 = (EnumC7486k3) interfaceC7478j1.mo32308d1(iLogger, new EnumC7486k3.a());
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
            if (strMo32309f0 == null) {
                IllegalStateException illegalStateException3 = new IllegalStateException("Missing required field \"body\"");
                iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"body\"", illegalStateException3);
                throw illegalStateException3;
            }
            if (enumC7486k3 == null) {
                IllegalStateException illegalStateException4 = new IllegalStateException("Missing required field \"level\"");
                iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"level\"", illegalStateException4);
                throw illegalStateException4;
            }
            C7438h3 c7438h3 = new C7438h3(c7574x, dMo32317v0, strMo32309f0, enumC7486k3);
            c7438h3.m32253a(mapMo32311n0);
            c7438h3.m32254b(numMo32304Q);
            c7438h3.m32255c(c7024v3);
            c7438h3.m32256d(map);
            return c7438h3;
        }
    }

    public C7438h3(C7574x c7574x, Double d10, String str, EnumC7486k3 enumC7486k3) {
        this.f29157a = c7574x;
        this.f29159c = d10;
        this.f29160d = str;
        this.f29161e = enumC7486k3;
    }

    /* JADX INFO: renamed from: a */
    public void m32253a(Map map) {
        this.f29163i = map;
    }

    /* JADX INFO: renamed from: b */
    public void m32254b(Integer num) {
        this.f29162f = num;
    }

    /* JADX INFO: renamed from: c */
    public void m32255c(C7024V3 c7024v3) {
        this.f29158b = c7024v3;
    }

    /* JADX INFO: renamed from: d */
    public void m32256d(Map map) {
        this.f29164n = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("timestamp").mo32394i(iLogger, AbstractC7487l.m32406c(this.f29159c));
        interfaceC7484k1.mo32397l("trace_id").mo32394i(iLogger, this.f29157a);
        if (this.f29158b != null) {
            interfaceC7484k1.mo32397l("span_id").mo32394i(iLogger, this.f29158b);
        }
        interfaceC7484k1.mo32397l("body").mo32388c(this.f29160d);
        interfaceC7484k1.mo32397l(FirebaseAnalytics.Param.LEVEL).mo32394i(iLogger, this.f29161e);
        if (this.f29162f != null) {
            interfaceC7484k1.mo32397l("severity_number").mo32394i(iLogger, this.f29162f);
        }
        if (this.f29163i != null) {
            interfaceC7484k1.mo32397l("attributes").mo32394i(iLogger, this.f29163i);
        }
        Map map = this.f29164n;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29164n.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
