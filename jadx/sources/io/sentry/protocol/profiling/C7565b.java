package io.sentry.protocol.profiling;

import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.protocol.profiling.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7565b implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private double f29540a;

    /* JADX INFO: renamed from: b */
    private int f29541b;

    /* JADX INFO: renamed from: c */
    private String f29542c;

    /* JADX INFO: renamed from: d */
    private Map f29543d;

    /* JADX INFO: renamed from: io.sentry.protocol.profiling.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7565b mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7565b c7565b = new C7565b();
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "thread_id":
                        c7565b.f29542c = interfaceC7478j1.mo32309f0();
                        break;
                    case "timestamp":
                        c7565b.f29540a = interfaceC7478j1.nextDouble();
                        break;
                    case "stack_id":
                        c7565b.f29541b = interfaceC7478j1.nextInt();
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                        break;
                }
            }
            c7565b.m32904e(map);
            interfaceC7478j1.mo32314q();
            return c7565b;
        }
    }

    /* JADX INFO: renamed from: d */
    private BigDecimal m32903d(Double d10) {
        return BigDecimal.valueOf(d10.doubleValue()).setScale(6, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: e */
    public void m32904e(Map map) {
        this.f29543d = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("timestamp").mo32394i(iLogger, m32903d(Double.valueOf(this.f29540a)));
        interfaceC7484k1.mo32397l("stack_id").mo32394i(iLogger, Integer.valueOf(this.f29541b));
        if (this.f29542c != null) {
            interfaceC7484k1.mo32397l("thread_id").mo32394i(iLogger, this.f29542c);
        }
        Map map = this.f29543d;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29543d.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
