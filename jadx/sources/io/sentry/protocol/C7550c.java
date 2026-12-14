package io.sentry.protocol;

import com.google.android.gms.common.Scopes;
import io.sentry.C6999Q3;
import io.sentry.C7627s1;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7411e0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7678a;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7550c implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private final ConcurrentHashMap f29425a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    protected final C7678a f29426b = new C7678a();

    /* JADX INFO: renamed from: io.sentry.protocol.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7550c mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            C7550c c7550c = new C7550c();
            interfaceC7478j1.mo32315u();
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "device":
                        c7550c.mo32174q(new C7552e.a().mo30240a(interfaceC7478j1, iLogger));
                        break;
                    case "spring":
                        c7550c.mo32180y(new C7542F.a().mo30240a(interfaceC7478j1, iLogger));
                        break;
                    case "response":
                        c7550c.mo32178w(new C7563p.a().mo30240a(interfaceC7478j1, iLogger));
                        break;
                    case "profile":
                        c7550c.m32714v(new C7627s1.a().mo30240a(interfaceC7478j1, iLogger));
                        break;
                    case "feedback":
                        c7550c.m32713s(new C7555h.a().mo30240a(interfaceC7478j1, iLogger));
                        break;
                    case "os":
                        c7550c.mo32177u(new C7561n.a().mo30240a(interfaceC7478j1, iLogger));
                        break;
                    case "app":
                        c7550c.mo32172o(new C7548a.a().mo30240a(interfaceC7478j1, iLogger));
                        break;
                    case "gpu":
                        c7550c.mo32176t(new C7557j.a().mo30240a(interfaceC7478j1, iLogger));
                        break;
                    case "flags":
                        c7550c.mo32175r(new C7554g.a().mo30240a(interfaceC7478j1, iLogger));
                        break;
                    case "trace":
                        c7550c.mo32181z(new C6999Q3.a().mo30240a(interfaceC7478j1, iLogger));
                        break;
                    case "browser":
                        c7550c.mo32173p(new C7549b.a().mo30240a(interfaceC7478j1, iLogger));
                        break;
                    case "runtime":
                        c7550c.mo32179x(new C7576z.a().mo30240a(interfaceC7478j1, iLogger));
                        break;
                    default:
                        Object objMo32312n1 = interfaceC7478j1.mo32312n1();
                        if (objMo32312n1 == null) {
                            break;
                        } else {
                            c7550c.mo32169l(strMo32320z0, objMo32312n1);
                            break;
                        }
                        break;
                }
            }
            interfaceC7478j1.mo32314q();
            return c7550c;
        }
    }

    public C7550c() {
    }

    /* JADX INFO: renamed from: A */
    private Object m32711A(String str, Class cls) {
        Object objMo32161c = mo32161c(str);
        if (cls.isInstance(objMo32161c)) {
            return cls.cast(objMo32161c);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo32159a(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.f29425a.containsKey(obj);
    }

    /* JADX INFO: renamed from: b */
    public Set mo32160b() {
        return this.f29425a.entrySet();
    }

    /* JADX INFO: renamed from: c */
    public Object mo32161c(Object obj) {
        if (obj == null) {
            return null;
        }
        return this.f29425a.get(obj);
    }

    /* JADX INFO: renamed from: d */
    public C7548a mo32162d() {
        return (C7548a) m32711A("app", C7548a.class);
    }

    /* JADX INFO: renamed from: e */
    public C7552e mo32163e() {
        return (C7552e) m32711A("device", C7552e.class);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C7550c)) {
            return false;
        }
        return this.f29425a.equals(((C7550c) obj).f29425a);
    }

    /* JADX INFO: renamed from: f */
    public C7554g mo32164f() {
        return (C7554g) m32711A("flags", C7554g.class);
    }

    /* JADX INFO: renamed from: g */
    public C7555h m32712g() {
        return (C7555h) m32711A("feedback", C7555h.class);
    }

    /* JADX INFO: renamed from: h */
    public C7561n mo32165h() {
        return (C7561n) m32711A("os", C7561n.class);
    }

    public int hashCode() {
        return this.f29425a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public C7576z mo32166i() {
        return (C7576z) m32711A("runtime", C7576z.class);
    }

    /* JADX INFO: renamed from: j */
    public C6999Q3 mo32167j() {
        return (C6999Q3) m32711A("trace", C6999Q3.class);
    }

    /* JADX INFO: renamed from: k */
    public Enumeration mo32168k() {
        return this.f29425a.keys();
    }

    /* JADX INFO: renamed from: l */
    public Object mo32169l(String str, Object obj) {
        if (str == null) {
            return null;
        }
        return obj == null ? this.f29425a.remove(str) : this.f29425a.put(str, obj);
    }

    /* JADX INFO: renamed from: m */
    public void mo32170m(C7550c c7550c) {
        if (c7550c == null) {
            return;
        }
        this.f29425a.putAll(c7550c.f29425a);
    }

    /* JADX INFO: renamed from: n */
    public Object mo32171n(Object obj) {
        if (obj == null) {
            return null;
        }
        return this.f29425a.remove(obj);
    }

    /* JADX INFO: renamed from: o */
    public void mo32172o(C7548a c7548a) {
        mo32169l("app", c7548a);
    }

    /* JADX INFO: renamed from: p */
    public void mo32173p(C7549b c7549b) {
        mo32169l("browser", c7549b);
    }

    /* JADX INFO: renamed from: q */
    public void mo32174q(C7552e c7552e) {
        mo32169l("device", c7552e);
    }

    /* JADX INFO: renamed from: r */
    public void mo32175r(C7554g c7554g) {
        mo32169l("flags", c7554g);
    }

    /* JADX INFO: renamed from: s */
    public void m32713s(C7555h c7555h) {
        mo32169l("feedback", c7555h);
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        ArrayList<String> list = Collections.list(mo32168k());
        Collections.sort(list);
        for (String str : list) {
            Object objMo32161c = mo32161c(str);
            if (objMo32161c != null) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, objMo32161c);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: t */
    public void mo32176t(C7557j c7557j) {
        mo32169l("gpu", c7557j);
    }

    /* JADX INFO: renamed from: u */
    public void mo32177u(C7561n c7561n) {
        mo32169l("os", c7561n);
    }

    /* JADX INFO: renamed from: v */
    public void m32714v(C7627s1 c7627s1) {
        AbstractC7706w.m33458c(c7627s1, "profileContext is required");
        mo32169l(Scopes.PROFILE, c7627s1);
    }

    /* JADX INFO: renamed from: w */
    public void mo32178w(C7563p c7563p) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f29426b.m33360a();
        try {
            mo32169l("response", c7563p);
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: x */
    public void mo32179x(C7576z c7576z) {
        mo32169l("runtime", c7576z);
    }

    /* JADX INFO: renamed from: y */
    public void mo32180y(C7542F c7542f) {
        mo32169l("spring", c7542f);
    }

    /* JADX INFO: renamed from: z */
    public void mo32181z(C6999Q3 c6999q3) {
        AbstractC7706w.m33458c(c6999q3, "traceContext is required");
        mo32169l("trace", c6999q3);
    }

    public C7550c(C7550c c7550c) {
        for (Map.Entry entry : c7550c.mo32160b()) {
            if (entry != null) {
                Object value = entry.getValue();
                if ("app".equals(entry.getKey()) && (value instanceof C7548a)) {
                    mo32172o(new C7548a((C7548a) value));
                } else if ("browser".equals(entry.getKey()) && (value instanceof C7549b)) {
                    mo32173p(new C7549b((C7549b) value));
                } else if ("device".equals(entry.getKey()) && (value instanceof C7552e)) {
                    mo32174q(new C7552e((C7552e) value));
                } else if ("os".equals(entry.getKey()) && (value instanceof C7561n)) {
                    mo32177u(new C7561n((C7561n) value));
                } else if ("runtime".equals(entry.getKey()) && (value instanceof C7576z)) {
                    mo32179x(new C7576z((C7576z) value));
                } else if ("feedback".equals(entry.getKey()) && (value instanceof C7555h)) {
                    m32713s(new C7555h((C7555h) value));
                } else if ("gpu".equals(entry.getKey()) && (value instanceof C7557j)) {
                    mo32176t(new C7557j((C7557j) value));
                } else if ("trace".equals(entry.getKey()) && (value instanceof C6999Q3)) {
                    mo32181z(new C6999Q3((C6999Q3) value));
                } else if (Scopes.PROFILE.equals(entry.getKey()) && (value instanceof C7627s1)) {
                    m32714v(new C7627s1((C7627s1) value));
                } else if ("response".equals(entry.getKey()) && (value instanceof C7563p)) {
                    mo32178w(new C7563p((C7563p) value));
                } else if ("spring".equals(entry.getKey()) && (value instanceof C7542F)) {
                    mo32180y(new C7542F((C7542F) value));
                } else {
                    mo32169l((String) entry.getKey(), value);
                }
            }
        }
    }
}
