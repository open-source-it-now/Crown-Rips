package io.sentry.protocol;

import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7558k implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private final Number f29491a;

    /* JADX INFO: renamed from: b */
    private final String f29492b;

    /* JADX INFO: renamed from: c */
    private Map f29493c;

    /* JADX INFO: renamed from: io.sentry.protocol.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7558k mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            Number number = null;
            String strMo32309f0 = null;
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals("unit")) {
                    strMo32309f0 = interfaceC7478j1.mo32309f0();
                } else if (strMo32320z0.equals("value")) {
                    number = (Number) interfaceC7478j1.mo32312n1();
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                }
            }
            interfaceC7478j1.mo32314q();
            if (number != null) {
                C7558k c7558k = new C7558k(number, strMo32309f0);
                c7558k.m32828a(concurrentHashMap);
                return c7558k;
            }
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"value\"");
            iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"value\"", illegalStateException);
            throw illegalStateException;
        }
    }

    public C7558k(Number number, String str) {
        this.f29491a = number;
        this.f29492b = str;
    }

    /* JADX INFO: renamed from: a */
    public void m32828a(Map map) {
        this.f29493c = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("value").mo32393h(this.f29491a);
        if (this.f29492b != null) {
            interfaceC7484k1.mo32397l("unit").mo32388c(this.f29492b);
        }
        Map map = this.f29493c;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29493c.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
