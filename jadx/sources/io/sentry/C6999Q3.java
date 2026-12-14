package io.sentry;

import com.google.firebase.messaging.Constants;
import io.sentry.featureflags.C7427d;
import io.sentry.featureflags.InterfaceC7425b;
import io.sentry.protocol.C7574x;
import io.sentry.util.AbstractC7680c;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.thread.InterfaceC7701a;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.Q3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6999Q3 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private final C7574x f27724a;

    /* JADX INFO: renamed from: b */
    private final C7024V3 f27725b;

    /* JADX INFO: renamed from: c */
    private C7024V3 f27726c;

    /* JADX INFO: renamed from: d */
    private transient C7415e4 f27727d;

    /* JADX INFO: renamed from: e */
    protected String f27728e;

    /* JADX INFO: renamed from: f */
    protected String f27729f;

    /* JADX INFO: renamed from: i */
    protected EnumC7034X3 f27730i;

    /* JADX INFO: renamed from: n */
    protected Map f27731n;

    /* JADX INFO: renamed from: o */
    protected String f27732o;

    /* JADX INFO: renamed from: p */
    protected Map f27733p;

    /* JADX INFO: renamed from: q */
    private Map f27734q;

    /* JADX INFO: renamed from: r */
    private EnumC7521o0 f27735r;

    /* JADX INFO: renamed from: s */
    protected C7404d f27736s;

    /* JADX INFO: renamed from: t */
    protected InterfaceC7425b f27737t;

    /* JADX INFO: renamed from: u */
    private C7574x f27738u;

    /* JADX INFO: renamed from: io.sentry.Q3$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C6999Q3 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            String strMo32300I = null;
            C7574x c7574xMo30240a = null;
            C7024V3 c7024v3M30780b = null;
            C7024V3 c7024v3 = null;
            ConcurrentHashMap concurrentHashMap = null;
            String strMo32300I2 = null;
            EnumC7034X3 enumC7034X3 = null;
            String strMo32300I3 = null;
            Map mapM33363b = null;
            Map map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "span_id":
                        c7024v3M30780b = new C7024V3.a().mo30240a(interfaceC7478j1, iLogger);
                        break;
                    case "parent_span_id":
                        c7024v3 = (C7024V3) interfaceC7478j1.mo32308d1(iLogger, new C7024V3.a());
                        break;
                    case "description":
                        strMo32300I2 = interfaceC7478j1.mo32300I();
                        break;
                    case "origin":
                        strMo32300I3 = interfaceC7478j1.mo32300I();
                        break;
                    case "status":
                        enumC7034X3 = (EnumC7034X3) interfaceC7478j1.mo32308d1(iLogger, new EnumC7034X3.a());
                        break;
                    case "op":
                        strMo32300I = interfaceC7478j1.mo32300I();
                        break;
                    case "data":
                        map = (Map) interfaceC7478j1.mo32312n1();
                        break;
                    case "tags":
                        mapM33363b = AbstractC7680c.m33363b((Map) interfaceC7478j1.mo32312n1());
                        break;
                    case "trace_id":
                        c7574xMo30240a = new C7574x.a().mo30240a(interfaceC7478j1, iLogger);
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            if (c7574xMo30240a == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"trace_id\"");
                iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"trace_id\"", illegalStateException);
                throw illegalStateException;
            }
            if (c7024v3M30780b == null) {
                IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"span_id\"");
                iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"span_id\"", illegalStateException2);
                throw illegalStateException2;
            }
            if (strMo32300I == null) {
                strMo32300I = "";
            }
            C6999Q3 c6999q3 = new C6999Q3(c7574xMo30240a, c7024v3M30780b, strMo32300I, c7024v3, null);
            c6999q3.m30654r(strMo32300I2);
            c6999q3.m30658v(enumC7034X3);
            c6999q3.m30656t(strMo32300I3);
            if (mapM33363b != null) {
                c6999q3.f27731n = mapM33363b;
            }
            if (map != null) {
                c6999q3.f27733p = map;
            }
            c6999q3.m30659w(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c6999q3;
        }
    }

    public C6999Q3(String str) {
        this(new C7574x(), new C7024V3(), str, null, null);
    }

    /* JADX INFO: renamed from: a */
    public C6999Q3 m30637a(String str, C7024V3 c7024v3, C7024V3 c7024v4) {
        C7574x c7574x = this.f27724a;
        if (c7024v4 == null) {
            c7024v4 = new C7024V3();
        }
        return new C6999Q3(c7574x, c7024v4, c7024v3, str, null, this.f27727d, null, "manual");
    }

    /* JADX INFO: renamed from: b */
    public C7404d m30638b() {
        return this.f27736s;
    }

    /* JADX INFO: renamed from: c */
    public String m30639c() {
        return this.f27729f;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC7425b m30640d() {
        return this.f27737t;
    }

    /* JADX INFO: renamed from: e */
    public EnumC7521o0 m30641e() {
        return this.f27735r;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6999Q3)) {
            return false;
        }
        C6999Q3 c6999q3 = (C6999Q3) obj;
        return this.f27724a.equals(c6999q3.f27724a) && this.f27725b.equals(c6999q3.f27725b) && AbstractC7706w.m33456a(this.f27726c, c6999q3.f27726c) && this.f27728e.equals(c6999q3.f27728e) && AbstractC7706w.m33456a(this.f27729f, c6999q3.f27729f) && m30650n() == c6999q3.m30650n();
    }

    /* JADX INFO: renamed from: f */
    public String m30642f() {
        return this.f27728e;
    }

    /* JADX INFO: renamed from: g */
    public String m30643g() {
        return this.f27732o;
    }

    /* JADX INFO: renamed from: h */
    public C7024V3 m30644h() {
        return this.f27726c;
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f27724a, this.f27725b, this.f27726c, this.f27728e, this.f27729f, m30650n());
    }

    /* JADX INFO: renamed from: i */
    public Boolean m30645i() {
        C7415e4 c7415e4 = this.f27727d;
        if (c7415e4 == null) {
            return null;
        }
        return c7415e4.m32124b();
    }

    /* JADX INFO: renamed from: j */
    public C7574x m30646j() {
        return this.f27738u;
    }

    /* JADX INFO: renamed from: k */
    public Boolean m30647k() {
        C7415e4 c7415e4 = this.f27727d;
        if (c7415e4 == null) {
            return null;
        }
        return c7415e4.m32127e();
    }

    /* JADX INFO: renamed from: l */
    public C7415e4 m30648l() {
        return this.f27727d;
    }

    /* JADX INFO: renamed from: m */
    public C7024V3 m30649m() {
        return this.f27725b;
    }

    /* JADX INFO: renamed from: n */
    public EnumC7034X3 m30650n() {
        return this.f27730i;
    }

    /* JADX INFO: renamed from: o */
    public Map m30651o() {
        return this.f27731n;
    }

    /* JADX INFO: renamed from: p */
    public C7574x m30652p() {
        return this.f27724a;
    }

    /* JADX INFO: renamed from: q */
    public void m30653q(String str, Object obj) {
        if (str == null) {
            return;
        }
        if (obj == null) {
            this.f27733p.remove(str);
        } else {
            this.f27733p.put(str, obj);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m30654r(String str) {
        this.f27729f = str;
    }

    /* JADX INFO: renamed from: s */
    public void m30655s(EnumC7521o0 enumC7521o0) {
        this.f27735r = enumC7521o0;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("trace_id");
        this.f27724a.serialize(interfaceC7484k1, iLogger);
        interfaceC7484k1.mo32397l("span_id");
        this.f27725b.serialize(interfaceC7484k1, iLogger);
        if (this.f27726c != null) {
            interfaceC7484k1.mo32397l("parent_span_id");
            this.f27726c.serialize(interfaceC7484k1, iLogger);
        }
        interfaceC7484k1.mo32397l("op").mo32388c(this.f27728e);
        if (this.f27729f != null) {
            interfaceC7484k1.mo32397l("description").mo32388c(this.f27729f);
        }
        if (m30650n() != null) {
            interfaceC7484k1.mo32397l("status").mo32394i(iLogger, m30650n());
        }
        if (this.f27732o != null) {
            interfaceC7484k1.mo32397l("origin").mo32394i(iLogger, this.f27732o);
        }
        if (!this.f27731n.isEmpty()) {
            interfaceC7484k1.mo32397l("tags").mo32394i(iLogger, this.f27731n);
        }
        if (!this.f27733p.isEmpty()) {
            interfaceC7484k1.mo32397l(Constants.ScionAnalytics.MessageType.DATA_MESSAGE).mo32394i(iLogger, this.f27733p);
        }
        Map map = this.f27734q;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f27734q.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: t */
    public void m30656t(String str) {
        this.f27732o = str;
    }

    /* JADX INFO: renamed from: u */
    public void m30657u(C7415e4 c7415e4) {
        this.f27727d = c7415e4;
        C7404d c7404d = this.f27736s;
        if (c7404d != null) {
            c7404d.m32056G(c7415e4);
        }
    }

    /* JADX INFO: renamed from: v */
    public void m30658v(EnumC7034X3 enumC7034X3) {
        this.f27730i = enumC7034X3;
    }

    /* JADX INFO: renamed from: w */
    public void m30659w(Map map) {
        this.f27734q = map;
    }

    public C6999Q3(C7574x c7574x, C7024V3 c7024v3, String str, C7024V3 c7024v4, C7415e4 c7415e4) {
        this(c7574x, c7024v3, c7024v4, str, null, c7415e4, null, "manual");
    }

    public C6999Q3(C7574x c7574x, C7024V3 c7024v3, C7024V3 c7024v4, String str, String str2, C7415e4 c7415e4, EnumC7034X3 enumC7034X3, String str3) {
        this.f27731n = new ConcurrentHashMap();
        this.f27732o = "manual";
        this.f27733p = new ConcurrentHashMap();
        this.f27735r = EnumC7521o0.SENTRY;
        this.f27737t = C7427d.m32156a();
        this.f27738u = C7574x.f29569b;
        this.f27724a = (C7574x) AbstractC7706w.m33458c(c7574x, "traceId is required");
        this.f27725b = (C7024V3) AbstractC7706w.m33458c(c7024v3, "spanId is required");
        this.f27728e = (String) AbstractC7706w.m33458c(str, "operation is required");
        this.f27726c = c7024v4;
        this.f27729f = str2;
        this.f27730i = enumC7034X3;
        this.f27732o = str3;
        m30657u(c7415e4);
        InterfaceC7701a threadChecker = C6997Q1.m30636z().mo30559j().getThreadChecker();
        this.f27733p.put("thread.id", String.valueOf(threadChecker.mo31310b()));
        this.f27733p.put("thread.name", threadChecker.mo31309a());
    }

    public C6999Q3(C6999Q3 c6999q3) {
        this.f27731n = new ConcurrentHashMap();
        this.f27732o = "manual";
        this.f27733p = new ConcurrentHashMap();
        this.f27735r = EnumC7521o0.SENTRY;
        this.f27737t = C7427d.m32156a();
        this.f27738u = C7574x.f29569b;
        this.f27724a = c6999q3.f27724a;
        this.f27725b = c6999q3.f27725b;
        this.f27726c = c6999q3.f27726c;
        m30657u(c6999q3.f27727d);
        this.f27728e = c6999q3.f27728e;
        this.f27729f = c6999q3.f27729f;
        this.f27730i = c6999q3.f27730i;
        Map mapM33363b = AbstractC7680c.m33363b(c6999q3.f27731n);
        if (mapM33363b != null) {
            this.f27731n = mapM33363b;
        }
        Map mapM33363b2 = AbstractC7680c.m33363b(c6999q3.f27734q);
        if (mapM33363b2 != null) {
            this.f27734q = mapM33363b2;
        }
        this.f27736s = c6999q3.f27736s;
        Map mapM33363b3 = AbstractC7680c.m33363b(c6999q3.f27733p);
        if (mapM33363b3 != null) {
            this.f27733p = mapM33363b3;
        }
    }
}
