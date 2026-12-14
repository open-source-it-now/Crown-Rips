package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7560m implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29506a;

    /* JADX INFO: renamed from: b */
    private String f29507b;

    /* JADX INFO: renamed from: c */
    private List f29508c;

    /* JADX INFO: renamed from: d */
    private Map f29509d;

    /* JADX INFO: renamed from: io.sentry.protocol.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7560m mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7560m c7560m = new C7560m();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "params":
                        List list = (List) interfaceC7478j1.mo32312n1();
                        if (list == null) {
                            break;
                        } else {
                            c7560m.f29508c = list;
                            break;
                        }
                        break;
                    case "message":
                        c7560m.f29507b = interfaceC7478j1.mo32309f0();
                        break;
                    case "formatted":
                        c7560m.f29506a = interfaceC7478j1.mo32309f0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            c7560m.m32856g(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7560m;
        }
    }

    /* JADX INFO: renamed from: d */
    public String m32853d() {
        return this.f29506a;
    }

    /* JADX INFO: renamed from: e */
    public String m32854e() {
        return this.f29507b;
    }

    /* JADX INFO: renamed from: f */
    public void m32855f(String str) {
        this.f29506a = str;
    }

    /* JADX INFO: renamed from: g */
    public void m32856g(Map map) {
        this.f29509d = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29506a != null) {
            interfaceC7484k1.mo32397l("formatted").mo32388c(this.f29506a);
        }
        if (this.f29507b != null) {
            interfaceC7484k1.mo32397l("message").mo32388c(this.f29507b);
        }
        List list = this.f29508c;
        if (list != null && !list.isEmpty()) {
            interfaceC7484k1.mo32397l("params").mo32394i(iLogger, this.f29508c);
        }
        Map map = this.f29509d;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29509d.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
