package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7680c;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7538C implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private List f29357a;

    /* JADX INFO: renamed from: b */
    private Map f29358b;

    /* JADX INFO: renamed from: c */
    private Boolean f29359c;

    /* JADX INFO: renamed from: d */
    private b f29360d;

    /* JADX INFO: renamed from: e */
    private Map f29361e;

    /* JADX INFO: renamed from: io.sentry.protocol.C$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7538C mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            C7538C c7538c = new C7538C();
            interfaceC7478j1.mo32315u();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "frames":
                        c7538c.f29357a = interfaceC7478j1.mo32316u1(iLogger, new C7537B.a());
                        break;
                    case "instruction_addr_adjustment":
                        c7538c.f29360d = (b) interfaceC7478j1.mo32308d1(iLogger, new b.a());
                        break;
                    case "registers":
                        c7538c.f29358b = AbstractC7680c.m33363b((Map) interfaceC7478j1.mo32312n1());
                        break;
                    case "snapshot":
                        c7538c.f29359c = interfaceC7478j1.mo32302M0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            c7538c.m32588j(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7538c;
        }
    }

    /* JADX INFO: renamed from: io.sentry.protocol.C$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b implements InterfaceC6921B0 {
        AUTO,
        ALL,
        ALL_BUT_FIRST,
        NONE;

        /* JADX INFO: renamed from: io.sentry.protocol.C$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements InterfaceC7583r0 {
            @Override // io.sentry.InterfaceC7583r0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
                return b.valueOf(interfaceC7478j1.mo32300I().toUpperCase(Locale.ROOT));
            }
        }

        @Override // io.sentry.InterfaceC6921B0
        public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
            interfaceC7484k1.mo32388c(toString().toLowerCase(Locale.ROOT));
        }
    }

    public C7538C() {
    }

    /* JADX INFO: renamed from: e */
    public List m32583e() {
        return this.f29357a;
    }

    /* JADX INFO: renamed from: f */
    public void m32584f(List list) {
        this.f29357a = list;
    }

    /* JADX INFO: renamed from: g */
    public void m32585g(b bVar) {
        this.f29360d = bVar;
    }

    /* JADX INFO: renamed from: h */
    public void m32586h(Map map) {
        this.f29358b = map;
    }

    /* JADX INFO: renamed from: i */
    public void m32587i(Boolean bool) {
        this.f29359c = bool;
    }

    /* JADX INFO: renamed from: j */
    public void m32588j(Map map) {
        this.f29361e = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29357a != null) {
            interfaceC7484k1.mo32397l("frames").mo32394i(iLogger, this.f29357a);
        }
        if (this.f29358b != null) {
            interfaceC7484k1.mo32397l("registers").mo32394i(iLogger, this.f29358b);
        }
        if (this.f29359c != null) {
            interfaceC7484k1.mo32397l("snapshot").mo32395j(this.f29359c);
        }
        if (this.f29360d != null) {
            interfaceC7484k1.mo32397l("instruction_addr_adjustment").mo32394i(iLogger, this.f29360d);
        }
        Map map = this.f29361e;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29361e.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public C7538C(List list) {
        this.f29357a = list;
    }
}
