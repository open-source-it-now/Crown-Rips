package io.sentry.protocol;

import com.google.firebase.messaging.Constants;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7680c;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.protocol.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7559l implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private final transient Thread f29494a;

    /* JADX INFO: renamed from: b */
    private String f29495b;

    /* JADX INFO: renamed from: c */
    private String f29496c;

    /* JADX INFO: renamed from: d */
    private String f29497d;

    /* JADX INFO: renamed from: e */
    private Boolean f29498e;

    /* JADX INFO: renamed from: f */
    private Map f29499f;

    /* JADX INFO: renamed from: i */
    private Map f29500i;

    /* JADX INFO: renamed from: n */
    private Boolean f29501n;

    /* JADX INFO: renamed from: o */
    private Integer f29502o;

    /* JADX INFO: renamed from: p */
    private Integer f29503p;

    /* JADX INFO: renamed from: q */
    private Boolean f29504q;

    /* JADX INFO: renamed from: r */
    private Map f29505r;

    /* JADX INFO: renamed from: io.sentry.protocol.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7559l mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            C7559l c7559l = new C7559l();
            interfaceC7478j1.mo32315u();
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "description":
                        c7559l.f29496c = interfaceC7478j1.mo32309f0();
                        break;
                    case "exception_id":
                        c7559l.f29502o = interfaceC7478j1.mo32304Q();
                        break;
                    case "data":
                        c7559l.f29500i = AbstractC7680c.m33363b((Map) interfaceC7478j1.mo32312n1());
                        break;
                    case "meta":
                        c7559l.f29499f = AbstractC7680c.m33363b((Map) interfaceC7478j1.mo32312n1());
                        break;
                    case "type":
                        c7559l.f29495b = interfaceC7478j1.mo32309f0();
                        break;
                    case "handled":
                        c7559l.f29498e = interfaceC7478j1.mo32302M0();
                        break;
                    case "synthetic":
                        c7559l.f29501n = interfaceC7478j1.mo32302M0();
                        break;
                    case "is_exception_group":
                        c7559l.f29504q = interfaceC7478j1.mo32302M0();
                        break;
                    case "help_link":
                        c7559l.f29497d = interfaceC7478j1.mo32309f0();
                        break;
                    case "parent_id":
                        c7559l.f29503p = interfaceC7478j1.mo32304Q();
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
            c7559l.m32848s(map);
            return c7559l;
        }
    }

    public C7559l() {
        this(null);
    }

    /* JADX INFO: renamed from: k */
    public String m32840k() {
        return this.f29495b;
    }

    /* JADX INFO: renamed from: l */
    public Boolean m32841l() {
        return this.f29498e;
    }

    /* JADX INFO: renamed from: m */
    public void m32842m(Integer num) {
        this.f29502o = num;
    }

    /* JADX INFO: renamed from: n */
    public void m32843n(Boolean bool) {
        this.f29498e = bool;
    }

    /* JADX INFO: renamed from: o */
    public void m32844o(Map map) {
        this.f29499f = AbstractC7680c.m33364c(map);
    }

    /* JADX INFO: renamed from: p */
    public void m32845p(Integer num) {
        this.f29503p = num;
    }

    /* JADX INFO: renamed from: q */
    public void m32846q(Boolean bool) {
        this.f29501n = bool;
    }

    /* JADX INFO: renamed from: r */
    public void m32847r(String str) {
        this.f29495b = str;
    }

    /* JADX INFO: renamed from: s */
    public void m32848s(Map map) {
        this.f29505r = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29495b != null) {
            interfaceC7484k1.mo32397l("type").mo32388c(this.f29495b);
        }
        if (this.f29496c != null) {
            interfaceC7484k1.mo32397l("description").mo32388c(this.f29496c);
        }
        if (this.f29497d != null) {
            interfaceC7484k1.mo32397l("help_link").mo32388c(this.f29497d);
        }
        if (this.f29498e != null) {
            interfaceC7484k1.mo32397l("handled").mo32395j(this.f29498e);
        }
        if (this.f29499f != null) {
            interfaceC7484k1.mo32397l("meta").mo32394i(iLogger, this.f29499f);
        }
        if (this.f29500i != null) {
            interfaceC7484k1.mo32397l(Constants.ScionAnalytics.MessageType.DATA_MESSAGE).mo32394i(iLogger, this.f29500i);
        }
        if (this.f29501n != null) {
            interfaceC7484k1.mo32397l("synthetic").mo32395j(this.f29501n);
        }
        if (this.f29502o != null) {
            interfaceC7484k1.mo32397l("exception_id").mo32394i(iLogger, this.f29502o);
        }
        if (this.f29503p != null) {
            interfaceC7484k1.mo32397l("parent_id").mo32394i(iLogger, this.f29503p);
        }
        if (this.f29504q != null) {
            interfaceC7484k1.mo32397l("is_exception_group").mo32395j(this.f29504q);
        }
        Map map = this.f29505r;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29505r.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public C7559l(Thread thread) {
        this.f29494a = thread;
    }
}
