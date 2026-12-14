package io.sentry.profilemeasurements;

import io.sentry.AbstractC7487l;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.profilemeasurements.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7532b implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private Map f29317a;

    /* JADX INFO: renamed from: b */
    private double f29318b;

    /* JADX INFO: renamed from: c */
    private String f29319c;

    /* JADX INFO: renamed from: d */
    private double f29320d;

    /* JADX INFO: renamed from: io.sentry.profilemeasurements.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7532b mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            Double dValueOf;
            interfaceC7478j1.mo32315u();
            C7532b c7532b = new C7532b();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "elapsed_since_start_ns":
                        String strMo32309f0 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f0 == null) {
                            break;
                        } else {
                            c7532b.f29319c = strMo32309f0;
                            break;
                        }
                        break;
                    case "timestamp":
                        try {
                            dValueOf = interfaceC7478j1.mo32317v0();
                            break;
                        } catch (NumberFormatException unused) {
                            Date dateMo32301I0 = interfaceC7478j1.mo32301I0(iLogger);
                            dValueOf = dateMo32301I0 != null ? Double.valueOf(AbstractC7487l.m32405b(dateMo32301I0)) : null;
                        }
                        if (dValueOf == null) {
                            break;
                        } else {
                            c7532b.f29318b = dValueOf.doubleValue();
                            break;
                        }
                        break;
                    case "value":
                        Double dMo32317v0 = interfaceC7478j1.mo32317v0();
                        if (dMo32317v0 == null) {
                            break;
                        } else {
                            c7532b.f29320d = dMo32317v0.doubleValue();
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
            c7532b.m32528e(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7532b;
        }
    }

    public C7532b() {
        this(0L, 0, 0L);
    }

    /* JADX INFO: renamed from: d */
    private BigDecimal m32527d(Double d10) {
        return BigDecimal.valueOf(d10.doubleValue()).setScale(6, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: e */
    public void m32528e(Map map) {
        this.f29317a = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7532b.class == obj.getClass()) {
            C7532b c7532b = (C7532b) obj;
            if (AbstractC7706w.m33456a(this.f29317a, c7532b.f29317a) && this.f29319c.equals(c7532b.f29319c) && this.f29320d == c7532b.f29320d && this.f29318b == c7532b.f29318b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f29317a, this.f29319c, Double.valueOf(this.f29320d));
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("value").mo32394i(iLogger, Double.valueOf(this.f29320d));
        interfaceC7484k1.mo32397l("elapsed_since_start_ns").mo32394i(iLogger, this.f29319c);
        interfaceC7484k1.mo32397l("timestamp").mo32394i(iLogger, m32527d(Double.valueOf(this.f29318b)));
        Map map = this.f29317a;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29317a.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public C7532b(Long l10, Number number, long j10) {
        this.f29319c = l10.toString();
        this.f29320d = number.doubleValue();
        this.f29318b = AbstractC7487l.m32416m(j10);
    }
}
