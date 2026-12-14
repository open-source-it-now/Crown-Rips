package io.sentry.protocol;

import com.google.firebase.messaging.Constants;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7680c;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7563p implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29529a;

    /* JADX INFO: renamed from: b */
    private Map f29530b;

    /* JADX INFO: renamed from: c */
    private Integer f29531c;

    /* JADX INFO: renamed from: d */
    private Long f29532d;

    /* JADX INFO: renamed from: e */
    private Object f29533e;

    /* JADX INFO: renamed from: f */
    private Map f29534f;

    /* JADX INFO: renamed from: io.sentry.protocol.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7563p mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7563p c7563p = new C7563p();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "status_code":
                        c7563p.f29531c = interfaceC7478j1.mo32304Q();
                        break;
                    case "data":
                        c7563p.f29533e = interfaceC7478j1.mo32312n1();
                        break;
                    case "headers":
                        Map map = (Map) interfaceC7478j1.mo32312n1();
                        if (map == null) {
                            break;
                        } else {
                            c7563p.f29530b = AbstractC7680c.m33363b(map);
                            break;
                        }
                        break;
                    case "cookies":
                        c7563p.f29529a = interfaceC7478j1.mo32309f0();
                        break;
                    case "body_size":
                        c7563p.f29532d = interfaceC7478j1.mo32305V();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            c7563p.m32891f(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7563p;
        }
    }

    public C7563p() {
    }

    /* JADX INFO: renamed from: f */
    public void m32891f(Map map) {
        this.f29534f = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29529a != null) {
            interfaceC7484k1.mo32397l("cookies").mo32388c(this.f29529a);
        }
        if (this.f29530b != null) {
            interfaceC7484k1.mo32397l("headers").mo32394i(iLogger, this.f29530b);
        }
        if (this.f29531c != null) {
            interfaceC7484k1.mo32397l("status_code").mo32394i(iLogger, this.f29531c);
        }
        if (this.f29532d != null) {
            interfaceC7484k1.mo32397l("body_size").mo32394i(iLogger, this.f29532d);
        }
        if (this.f29533e != null) {
            interfaceC7484k1.mo32397l(Constants.ScionAnalytics.MessageType.DATA_MESSAGE).mo32394i(iLogger, this.f29533e);
        }
        Map map = this.f29534f;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29534f.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public C7563p(C7563p c7563p) {
        this.f29529a = c7563p.f29529a;
        this.f29530b = AbstractC7680c.m33363b(c7563p.f29530b);
        this.f29534f = AbstractC7680c.m33363b(c7563p.f29534f);
        this.f29531c = c7563p.f29531c;
        this.f29532d = c7563p.f29532d;
        this.f29533e = c7563p.f29533e;
    }
}
