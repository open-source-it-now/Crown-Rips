package io.sentry.rrweb;

import com.google.firebase.messaging.Constants;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.rrweb.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7621g extends AbstractC7616b implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: c */
    private String f29711c;

    /* JADX INFO: renamed from: d */
    private int f29712d;

    /* JADX INFO: renamed from: e */
    private int f29713e;

    /* JADX INFO: renamed from: f */
    private Map f29714f;

    /* JADX INFO: renamed from: i */
    private Map f29715i;

    /* JADX INFO: renamed from: io.sentry.rrweb.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        /* JADX INFO: renamed from: c */
        private void m33194c(C7621g c7621g, InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "height":
                        Integer numMo32304Q = interfaceC7478j1.mo32304Q();
                        c7621g.f29712d = numMo32304Q != null ? numMo32304Q.intValue() : 0;
                        break;
                    case "href":
                        String strMo32309f0 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f0 == null) {
                            strMo32309f0 = "";
                        }
                        c7621g.f29711c = strMo32309f0;
                        break;
                    case "width":
                        Integer numMo32304Q2 = interfaceC7478j1.mo32304Q();
                        c7621g.f29713e = numMo32304Q2 != null ? numMo32304Q2.intValue() : 0;
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            c7621g.m33190k(concurrentHashMap);
            interfaceC7478j1.mo32314q();
        }

        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7621g mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7621g c7621g = new C7621g();
            AbstractC7616b.a aVar = new AbstractC7616b.a();
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) {
                    m33194c(c7621g, interfaceC7478j1, iLogger);
                } else if (!aVar.m33141a(c7621g, strMo32320z0, interfaceC7478j1, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                }
            }
            c7621g.m33192m(map);
            interfaceC7478j1.mo32314q();
            return c7621g;
        }
    }

    public C7621g() {
        super(EnumC7617c.Meta);
        this.f29711c = "";
    }

    /* JADX INFO: renamed from: j */
    private void m33189j(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("href").mo32388c(this.f29711c);
        interfaceC7484k1.mo32397l("height").mo32386a(this.f29712d);
        interfaceC7484k1.mo32397l("width").mo32386a(this.f29713e);
        Map map = this.f29714f;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29714f.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    @Override // io.sentry.rrweb.AbstractC7616b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7621g.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        C7621g c7621g = (C7621g) obj;
        return this.f29712d == c7621g.f29712d && this.f29713e == c7621g.f29713e && AbstractC7706w.m33456a(this.f29711c, c7621g.f29711c);
    }

    @Override // io.sentry.rrweb.AbstractC7616b
    public int hashCode() {
        return AbstractC7706w.m33457b(Integer.valueOf(super.hashCode()), this.f29711c, Integer.valueOf(this.f29712d), Integer.valueOf(this.f29713e));
    }

    /* JADX INFO: renamed from: k */
    public void m33190k(Map map) {
        this.f29715i = map;
    }

    /* JADX INFO: renamed from: l */
    public void m33191l(int i10) {
        this.f29712d = i10;
    }

    /* JADX INFO: renamed from: m */
    public void m33192m(Map map) {
        this.f29714f = map;
    }

    /* JADX INFO: renamed from: n */
    public void m33193n(int i10) {
        this.f29713e = i10;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        new AbstractC7616b.b().m33142a(this, interfaceC7484k1, iLogger);
        interfaceC7484k1.mo32397l(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
        m33189j(interfaceC7484k1, iLogger);
        interfaceC7484k1.mo32399q();
    }
}
