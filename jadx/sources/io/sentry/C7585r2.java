package io.sentry;

import io.sentry.protocol.C7568r;
import io.sentry.protocol.C7574x;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.r2 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7585r2 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private final C7574x f29607a;

    /* JADX INFO: renamed from: b */
    private final C7568r f29608b;

    /* JADX INFO: renamed from: c */
    private final C7360c4 f29609c;

    /* JADX INFO: renamed from: d */
    private Date f29610d;

    /* JADX INFO: renamed from: e */
    private Map f29611e;

    /* JADX INFO: renamed from: io.sentry.r2$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7585r2 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7574x c7574x = null;
            C7568r c7568r = null;
            C7360c4 c7360c4 = null;
            Date dateMo32301I0 = null;
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "sdk":
                        c7568r = (C7568r) interfaceC7478j1.mo32308d1(iLogger, new C7568r.a());
                        break;
                    case "trace":
                        c7360c4 = (C7360c4) interfaceC7478j1.mo32308d1(iLogger, new C7360c4.a());
                        break;
                    case "event_id":
                        c7574x = (C7574x) interfaceC7478j1.mo32308d1(iLogger, new C7574x.a());
                        break;
                    case "sent_at":
                        dateMo32301I0 = interfaceC7478j1.mo32301I0(iLogger);
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                        break;
                }
            }
            C7585r2 c7585r2 = new C7585r2(c7574x, c7568r, c7360c4);
            c7585r2.m32996d(dateMo32301I0);
            c7585r2.m32997e(map);
            interfaceC7478j1.mo32314q();
            return c7585r2;
        }
    }

    public C7585r2(C7574x c7574x, C7568r c7568r) {
        this(c7574x, c7568r, null);
    }

    /* JADX INFO: renamed from: a */
    public C7574x m32993a() {
        return this.f29607a;
    }

    /* JADX INFO: renamed from: b */
    public C7568r m32994b() {
        return this.f29608b;
    }

    /* JADX INFO: renamed from: c */
    public C7360c4 m32995c() {
        return this.f29609c;
    }

    /* JADX INFO: renamed from: d */
    public void m32996d(Date date) {
        this.f29610d = date;
    }

    /* JADX INFO: renamed from: e */
    public void m32997e(Map map) {
        this.f29611e = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29607a != null) {
            interfaceC7484k1.mo32397l("event_id").mo32394i(iLogger, this.f29607a);
        }
        if (this.f29608b != null) {
            interfaceC7484k1.mo32397l("sdk").mo32394i(iLogger, this.f29608b);
        }
        if (this.f29609c != null) {
            interfaceC7484k1.mo32397l("trace").mo32394i(iLogger, this.f29609c);
        }
        if (this.f29610d != null) {
            interfaceC7484k1.mo32397l("sent_at").mo32394i(iLogger, AbstractC7487l.m32411h(this.f29610d));
        }
        Map map = this.f29611e;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29611e.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public C7585r2(C7574x c7574x, C7568r c7568r, C7360c4 c7360c4) {
        this.f29607a = c7574x;
        this.f29608b = c7568r;
        this.f29609c = c7360c4;
    }
}
