package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.protocol.K */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7547K implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29396a;

    /* JADX INFO: renamed from: b */
    private String f29397b;

    /* JADX INFO: renamed from: c */
    private String f29398c;

    /* JADX INFO: renamed from: d */
    private String f29399d;

    /* JADX INFO: renamed from: e */
    private Double f29400e;

    /* JADX INFO: renamed from: f */
    private Double f29401f;

    /* JADX INFO: renamed from: i */
    private Double f29402i;

    /* JADX INFO: renamed from: n */
    private Double f29403n;

    /* JADX INFO: renamed from: o */
    private String f29404o;

    /* JADX INFO: renamed from: p */
    private Double f29405p;

    /* JADX INFO: renamed from: q */
    private List f29406q;

    /* JADX INFO: renamed from: r */
    private Map f29407r;

    /* JADX INFO: renamed from: io.sentry.protocol.K$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7547K mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            C7547K c7547k = new C7547K();
            interfaceC7478j1.mo32315u();
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "rendering_system":
                        c7547k.f29396a = interfaceC7478j1.mo32309f0();
                        break;
                    case "identifier":
                        c7547k.f29398c = interfaceC7478j1.mo32309f0();
                        break;
                    case "height":
                        c7547k.f29401f = interfaceC7478j1.mo32317v0();
                        break;
                    case "x":
                        c7547k.f29402i = interfaceC7478j1.mo32317v0();
                        break;
                    case "y":
                        c7547k.f29403n = interfaceC7478j1.mo32317v0();
                        break;
                    case "tag":
                        c7547k.f29399d = interfaceC7478j1.mo32309f0();
                        break;
                    case "type":
                        c7547k.f29397b = interfaceC7478j1.mo32309f0();
                        break;
                    case "alpha":
                        c7547k.f29405p = interfaceC7478j1.mo32317v0();
                        break;
                    case "width":
                        c7547k.f29400e = interfaceC7478j1.mo32317v0();
                        break;
                    case "children":
                        c7547k.f29406q = interfaceC7478j1.mo32316u1(iLogger, this);
                        break;
                    case "visibility":
                        c7547k.f29404o = interfaceC7478j1.mo32309f0();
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
            c7547k.m32676q(map);
            return c7547k;
        }
    }

    /* JADX INFO: renamed from: l */
    public void m32671l(Double d10) {
        this.f29405p = d10;
    }

    /* JADX INFO: renamed from: m */
    public void m32672m(List list) {
        this.f29406q = list;
    }

    /* JADX INFO: renamed from: n */
    public void m32673n(Double d10) {
        this.f29401f = d10;
    }

    /* JADX INFO: renamed from: o */
    public void m32674o(String str) {
        this.f29398c = str;
    }

    /* JADX INFO: renamed from: p */
    public void m32675p(String str) {
        this.f29397b = str;
    }

    /* JADX INFO: renamed from: q */
    public void m32676q(Map map) {
        this.f29407r = map;
    }

    /* JADX INFO: renamed from: r */
    public void m32677r(String str) {
        this.f29404o = str;
    }

    /* JADX INFO: renamed from: s */
    public void m32678s(Double d10) {
        this.f29400e = d10;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29396a != null) {
            interfaceC7484k1.mo32397l("rendering_system").mo32388c(this.f29396a);
        }
        if (this.f29397b != null) {
            interfaceC7484k1.mo32397l("type").mo32388c(this.f29397b);
        }
        if (this.f29398c != null) {
            interfaceC7484k1.mo32397l("identifier").mo32388c(this.f29398c);
        }
        if (this.f29399d != null) {
            interfaceC7484k1.mo32397l("tag").mo32388c(this.f29399d);
        }
        if (this.f29400e != null) {
            interfaceC7484k1.mo32397l("width").mo32393h(this.f29400e);
        }
        if (this.f29401f != null) {
            interfaceC7484k1.mo32397l("height").mo32393h(this.f29401f);
        }
        if (this.f29402i != null) {
            interfaceC7484k1.mo32397l("x").mo32393h(this.f29402i);
        }
        if (this.f29403n != null) {
            interfaceC7484k1.mo32397l("y").mo32393h(this.f29403n);
        }
        if (this.f29404o != null) {
            interfaceC7484k1.mo32397l("visibility").mo32388c(this.f29404o);
        }
        if (this.f29405p != null) {
            interfaceC7484k1.mo32397l("alpha").mo32393h(this.f29405p);
        }
        List list = this.f29406q;
        if (list != null && !list.isEmpty()) {
            interfaceC7484k1.mo32397l("children").mo32394i(iLogger, this.f29406q);
        }
        Map map = this.f29407r;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29407r.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: t */
    public void m32679t(Double d10) {
        this.f29402i = d10;
    }

    /* JADX INFO: renamed from: u */
    public void m32680u(Double d10) {
        this.f29403n = d10;
    }
}
