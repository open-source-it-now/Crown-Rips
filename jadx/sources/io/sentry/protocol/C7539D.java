package io.sentry.protocol;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.C7432g3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7539D implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private Long f29362a;

    /* JADX INFO: renamed from: b */
    private Integer f29363b;

    /* JADX INFO: renamed from: c */
    private String f29364c;

    /* JADX INFO: renamed from: d */
    private String f29365d;

    /* JADX INFO: renamed from: e */
    private Boolean f29366e;

    /* JADX INFO: renamed from: f */
    private Boolean f29367f;

    /* JADX INFO: renamed from: i */
    private Boolean f29368i;

    /* JADX INFO: renamed from: n */
    private Boolean f29369n;

    /* JADX INFO: renamed from: o */
    private C7538C f29370o;

    /* JADX INFO: renamed from: p */
    private Map f29371p;

    /* JADX INFO: renamed from: q */
    private Map f29372q;

    /* JADX INFO: renamed from: io.sentry.protocol.D$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7539D mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            C7539D c7539d = new C7539D();
            interfaceC7478j1.mo32315u();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "daemon":
                        c7539d.f29368i = interfaceC7478j1.mo32302M0();
                        break;
                    case "priority":
                        c7539d.f29363b = interfaceC7478j1.mo32304Q();
                        break;
                    case "held_locks":
                        Map mapMo32311n0 = interfaceC7478j1.mo32311n0(iLogger, new C7432g3.a());
                        if (mapMo32311n0 == null) {
                            break;
                        } else {
                            c7539d.f29371p = new HashMap(mapMo32311n0);
                            break;
                        }
                        break;
                    case "id":
                        c7539d.f29362a = interfaceC7478j1.mo32305V();
                        break;
                    case "main":
                        c7539d.f29369n = interfaceC7478j1.mo32302M0();
                        break;
                    case "name":
                        c7539d.f29364c = interfaceC7478j1.mo32309f0();
                        break;
                    case "state":
                        c7539d.f29365d = interfaceC7478j1.mo32309f0();
                        break;
                    case "crashed":
                        c7539d.f29366e = interfaceC7478j1.mo32302M0();
                        break;
                    case "current":
                        c7539d.f29367f = interfaceC7478j1.mo32302M0();
                        break;
                    case "stacktrace":
                        c7539d.f29370o = (C7538C) interfaceC7478j1.mo32308d1(iLogger, new C7538C.a());
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            c7539d.m32601A(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7539d;
        }
    }

    /* JADX INFO: renamed from: A */
    public void m32601A(Map map) {
        this.f29372q = map;
    }

    /* JADX INFO: renamed from: k */
    public Map m32602k() {
        return this.f29371p;
    }

    /* JADX INFO: renamed from: l */
    public Long m32603l() {
        return this.f29362a;
    }

    /* JADX INFO: renamed from: m */
    public String m32604m() {
        return this.f29364c;
    }

    /* JADX INFO: renamed from: n */
    public C7538C m32605n() {
        return this.f29370o;
    }

    /* JADX INFO: renamed from: o */
    public Boolean m32606o() {
        return this.f29367f;
    }

    /* JADX INFO: renamed from: p */
    public Boolean m32607p() {
        return this.f29369n;
    }

    /* JADX INFO: renamed from: q */
    public void m32608q(Boolean bool) {
        this.f29366e = bool;
    }

    /* JADX INFO: renamed from: r */
    public void m32609r(Boolean bool) {
        this.f29367f = bool;
    }

    /* JADX INFO: renamed from: s */
    public void m32610s(Boolean bool) {
        this.f29368i = bool;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29362a != null) {
            interfaceC7484k1.mo32397l("id").mo32393h(this.f29362a);
        }
        if (this.f29363b != null) {
            interfaceC7484k1.mo32397l("priority").mo32393h(this.f29363b);
        }
        if (this.f29364c != null) {
            interfaceC7484k1.mo32397l(AppMeasurementSdk.ConditionalUserProperty.NAME).mo32388c(this.f29364c);
        }
        if (this.f29365d != null) {
            interfaceC7484k1.mo32397l("state").mo32388c(this.f29365d);
        }
        if (this.f29366e != null) {
            interfaceC7484k1.mo32397l("crashed").mo32395j(this.f29366e);
        }
        if (this.f29367f != null) {
            interfaceC7484k1.mo32397l("current").mo32395j(this.f29367f);
        }
        if (this.f29368i != null) {
            interfaceC7484k1.mo32397l("daemon").mo32395j(this.f29368i);
        }
        if (this.f29369n != null) {
            interfaceC7484k1.mo32397l("main").mo32395j(this.f29369n);
        }
        if (this.f29370o != null) {
            interfaceC7484k1.mo32397l("stacktrace").mo32394i(iLogger, this.f29370o);
        }
        if (this.f29371p != null) {
            interfaceC7484k1.mo32397l("held_locks").mo32394i(iLogger, this.f29371p);
        }
        Map map = this.f29372q;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29372q.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: t */
    public void m32611t(Map map) {
        this.f29371p = map;
    }

    /* JADX INFO: renamed from: u */
    public void m32612u(Long l10) {
        this.f29362a = l10;
    }

    /* JADX INFO: renamed from: v */
    public void m32613v(Boolean bool) {
        this.f29369n = bool;
    }

    /* JADX INFO: renamed from: w */
    public void m32614w(String str) {
        this.f29364c = str;
    }

    /* JADX INFO: renamed from: x */
    public void m32615x(Integer num) {
        this.f29363b = num;
    }

    /* JADX INFO: renamed from: y */
    public void m32616y(C7538C c7538c) {
        this.f29370o = c7538c;
    }

    /* JADX INFO: renamed from: z */
    public void m32617z(String str) {
        this.f29365d = str;
    }
}
