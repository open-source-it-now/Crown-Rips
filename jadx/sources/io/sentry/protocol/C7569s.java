package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.protocol.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7569s implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29557a;

    /* JADX INFO: renamed from: b */
    private String f29558b;

    /* JADX INFO: renamed from: c */
    private String f29559c;

    /* JADX INFO: renamed from: d */
    private Long f29560d;

    /* JADX INFO: renamed from: e */
    private C7538C f29561e;

    /* JADX INFO: renamed from: f */
    private C7559l f29562f;

    /* JADX INFO: renamed from: i */
    private Map f29563i;

    /* JADX INFO: renamed from: io.sentry.protocol.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7569s mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            C7569s c7569s = new C7569s();
            interfaceC7478j1.mo32315u();
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "thread_id":
                        c7569s.f29560d = interfaceC7478j1.mo32305V();
                        break;
                    case "module":
                        c7569s.f29559c = interfaceC7478j1.mo32309f0();
                        break;
                    case "type":
                        c7569s.f29557a = interfaceC7478j1.mo32309f0();
                        break;
                    case "value":
                        c7569s.f29558b = interfaceC7478j1.mo32309f0();
                        break;
                    case "mechanism":
                        c7569s.f29562f = (C7559l) interfaceC7478j1.mo32308d1(iLogger, new C7559l.a());
                        break;
                    case "stacktrace":
                        c7569s.f29561e = (C7538C) interfaceC7478j1.mo32308d1(iLogger, new C7538C.a());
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
            c7569s.m32945q(map);
            return c7569s;
        }
    }

    /* JADX INFO: renamed from: g */
    public C7559l m32935g() {
        return this.f29562f;
    }

    /* JADX INFO: renamed from: h */
    public String m32936h() {
        return this.f29559c;
    }

    /* JADX INFO: renamed from: i */
    public C7538C m32937i() {
        return this.f29561e;
    }

    /* JADX INFO: renamed from: j */
    public Long m32938j() {
        return this.f29560d;
    }

    /* JADX INFO: renamed from: k */
    public String m32939k() {
        return this.f29557a;
    }

    /* JADX INFO: renamed from: l */
    public void m32940l(C7559l c7559l) {
        this.f29562f = c7559l;
    }

    /* JADX INFO: renamed from: m */
    public void m32941m(String str) {
        this.f29559c = str;
    }

    /* JADX INFO: renamed from: n */
    public void m32942n(C7538C c7538c) {
        this.f29561e = c7538c;
    }

    /* JADX INFO: renamed from: o */
    public void m32943o(Long l10) {
        this.f29560d = l10;
    }

    /* JADX INFO: renamed from: p */
    public void m32944p(String str) {
        this.f29557a = str;
    }

    /* JADX INFO: renamed from: q */
    public void m32945q(Map map) {
        this.f29563i = map;
    }

    /* JADX INFO: renamed from: r */
    public void m32946r(String str) {
        this.f29558b = str;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29557a != null) {
            interfaceC7484k1.mo32397l("type").mo32388c(this.f29557a);
        }
        if (this.f29558b != null) {
            interfaceC7484k1.mo32397l("value").mo32388c(this.f29558b);
        }
        if (this.f29559c != null) {
            interfaceC7484k1.mo32397l("module").mo32388c(this.f29559c);
        }
        if (this.f29560d != null) {
            interfaceC7484k1.mo32397l("thread_id").mo32393h(this.f29560d);
        }
        if (this.f29561e != null) {
            interfaceC7484k1.mo32397l("stacktrace").mo32394i(iLogger, this.f29561e);
        }
        if (this.f29562f != null) {
            interfaceC7484k1.mo32397l("mechanism").mo32394i(iLogger, this.f29562f);
        }
        Map map = this.f29563i;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29563i.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
