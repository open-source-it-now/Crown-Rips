package io.sentry.rrweb;

import com.google.firebase.messaging.Constants;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.rrweb.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7620f extends AbstractC7618d implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: d */
    private int f29702d;

    /* JADX INFO: renamed from: e */
    private List f29703e;

    /* JADX INFO: renamed from: f */
    private Map f29704f;

    /* JADX INFO: renamed from: i */
    private Map f29705i;

    /* JADX INFO: renamed from: io.sentry.rrweb.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        /* JADX INFO: renamed from: c */
        private void m33173c(C7620f c7620f, InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            AbstractC7618d.a aVar = new AbstractC7618d.a();
            interfaceC7478j1.mo32315u();
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals("pointerId")) {
                    c7620f.f29702d = interfaceC7478j1.nextInt();
                } else if (strMo32320z0.equals("positions")) {
                    c7620f.f29703e = interfaceC7478j1.mo32316u1(iLogger, new b.a());
                } else if (!aVar.m33146a(c7620f, strMo32320z0, interfaceC7478j1, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                }
            }
            c7620f.m33169l(map);
            interfaceC7478j1.mo32314q();
        }

        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7620f mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7620f c7620f = new C7620f();
            AbstractC7616b.a aVar = new AbstractC7616b.a();
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) {
                    m33173c(c7620f, interfaceC7478j1, iLogger);
                } else if (!aVar.m33141a(c7620f, strMo32320z0, interfaceC7478j1, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                }
            }
            c7620f.m33172o(map);
            interfaceC7478j1.mo32314q();
            return c7620f;
        }
    }

    /* JADX INFO: renamed from: io.sentry.rrweb.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements InterfaceC6921B0 {

        /* JADX INFO: renamed from: a */
        private int f29706a;

        /* JADX INFO: renamed from: b */
        private float f29707b;

        /* JADX INFO: renamed from: c */
        private float f29708c;

        /* JADX INFO: renamed from: d */
        private long f29709d;

        /* JADX INFO: renamed from: e */
        private Map f29710e;

        /* JADX INFO: renamed from: io.sentry.rrweb.f$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements InterfaceC7583r0 {
            @Override // io.sentry.InterfaceC7583r0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
                interfaceC7478j1.mo32315u();
                b bVar = new b();
                HashMap map = null;
                while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                    String strMo32320z0 = interfaceC7478j1.mo32320z0();
                    strMo32320z0.getClass();
                    switch (strMo32320z0) {
                        case "x":
                            bVar.f29707b = interfaceC7478j1.nextFloat();
                            break;
                        case "y":
                            bVar.f29708c = interfaceC7478j1.nextFloat();
                            break;
                        case "id":
                            bVar.f29706a = interfaceC7478j1.nextInt();
                            break;
                        case "timeOffset":
                            bVar.f29709d = interfaceC7478j1.nextLong();
                            break;
                        default:
                            if (map == null) {
                                map = new HashMap();
                            }
                            interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                            break;
                    }
                }
                bVar.m33182h(map);
                interfaceC7478j1.mo32314q();
                return bVar;
            }
        }

        /* JADX INFO: renamed from: e */
        public long m33179e() {
            return this.f29709d;
        }

        /* JADX INFO: renamed from: f */
        public void m33180f(int i10) {
            this.f29706a = i10;
        }

        /* JADX INFO: renamed from: g */
        public void m33181g(long j10) {
            this.f29709d = j10;
        }

        /* JADX INFO: renamed from: h */
        public void m33182h(Map map) {
            this.f29710e = map;
        }

        /* JADX INFO: renamed from: i */
        public void m33183i(float f10) {
            this.f29707b = f10;
        }

        /* JADX INFO: renamed from: j */
        public void m33184j(float f10) {
            this.f29708c = f10;
        }

        @Override // io.sentry.InterfaceC6921B0
        public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
            interfaceC7484k1.mo32400u();
            interfaceC7484k1.mo32397l("id").mo32386a(this.f29706a);
            interfaceC7484k1.mo32397l("x").mo32387b(this.f29707b);
            interfaceC7484k1.mo32397l("y").mo32387b(this.f29708c);
            interfaceC7484k1.mo32397l("timeOffset").mo32386a(this.f29709d);
            Map map = this.f29710e;
            if (map != null) {
                for (String str : map.keySet()) {
                    Object obj = this.f29710e.get(str);
                    interfaceC7484k1.mo32397l(str);
                    interfaceC7484k1.mo32394i(iLogger, obj);
                }
            }
            interfaceC7484k1.mo32399q();
        }
    }

    public C7620f() {
        super(AbstractC7618d.b.TouchMove);
    }

    /* JADX INFO: renamed from: k */
    private void m33168k(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        new AbstractC7618d.c().m33148a(this, interfaceC7484k1, iLogger);
        List list = this.f29703e;
        if (list != null && !list.isEmpty()) {
            interfaceC7484k1.mo32397l("positions").mo32394i(iLogger, this.f29703e);
        }
        interfaceC7484k1.mo32397l("pointerId").mo32386a(this.f29702d);
        Map map = this.f29705i;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29705i.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: l */
    public void m33169l(Map map) {
        this.f29705i = map;
    }

    /* JADX INFO: renamed from: m */
    public void m33170m(int i10) {
        this.f29702d = i10;
    }

    /* JADX INFO: renamed from: n */
    public void m33171n(List list) {
        this.f29703e = list;
    }

    /* JADX INFO: renamed from: o */
    public void m33172o(Map map) {
        this.f29704f = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        new AbstractC7616b.b().m33142a(this, interfaceC7484k1, iLogger);
        interfaceC7484k1.mo32397l(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
        m33168k(interfaceC7484k1, iLogger);
        Map map = this.f29704f;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29704f.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
