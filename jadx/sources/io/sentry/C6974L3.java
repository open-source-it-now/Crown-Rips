package io.sentry;

import io.sentry.protocol.C7545I;
import io.sentry.util.AbstractC7671D;
import io.sentry.util.C7678a;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.sentry.L3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6974L3 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private final Date f27661a;

    /* JADX INFO: renamed from: b */
    private Date f27662b;

    /* JADX INFO: renamed from: c */
    private final AtomicInteger f27663c;

    /* JADX INFO: renamed from: d */
    private final String f27664d;

    /* JADX INFO: renamed from: e */
    private final String f27665e;

    /* JADX INFO: renamed from: f */
    private Boolean f27666f;

    /* JADX INFO: renamed from: i */
    private b f27667i;

    /* JADX INFO: renamed from: n */
    private Long f27668n;

    /* JADX INFO: renamed from: o */
    private Double f27669o;

    /* JADX INFO: renamed from: p */
    private final String f27670p;

    /* JADX INFO: renamed from: q */
    private String f27671q;

    /* JADX INFO: renamed from: r */
    private final String f27672r;

    /* JADX INFO: renamed from: s */
    private final String f27673s;

    /* JADX INFO: renamed from: t */
    private String f27674t;

    /* JADX INFO: renamed from: u */
    private final C7678a f27675u;

    /* JADX INFO: renamed from: v */
    private Map f27676v;

    /* JADX INFO: renamed from: io.sentry.L3$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        /* JADX INFO: renamed from: c */
        private Exception m30590c(String str, ILogger iLogger) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            iLogger.mo30529b(EnumC7422f3.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C6974L3 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) throws Exception {
            interfaceC7478j1.mo32315u();
            Integer numMo32304Q = null;
            ConcurrentHashMap concurrentHashMap = null;
            b bVarValueOf = null;
            Date dateMo32301I0 = null;
            Date dateMo32301I1 = null;
            String strMo32309f0 = null;
            String str = null;
            Boolean boolMo32302M0 = null;
            Long lMo32305V = null;
            Double dMo32317v0 = null;
            String strMo32309f1 = null;
            String strMo32309f2 = null;
            String strMo32309f3 = null;
            String strMo32309f4 = null;
            String strMo32309f5 = null;
            while (true) {
                Integer num = numMo32304Q;
                ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
                b bVar = bVarValueOf;
                Date date = dateMo32301I0;
                Date date2 = dateMo32301I1;
                if (interfaceC7478j1.peek() != EnumC7718b.NAME) {
                    if (bVar == null) {
                        throw m30590c("status", iLogger);
                    }
                    if (date == null) {
                        throw m30590c("started", iLogger);
                    }
                    if (num == null) {
                        throw m30590c("errors", iLogger);
                    }
                    if (strMo32309f4 == null) {
                        throw m30590c("release", iLogger);
                    }
                    C6974L3 c6974l3 = new C6974L3(bVar, date, date2, num.intValue(), strMo32309f0, str, boolMo32302M0, lMo32305V, dMo32317v0, strMo32309f1, strMo32309f2, strMo32309f3, strMo32309f4, strMo32309f5);
                    c6974l3.m30587o(concurrentHashMap2);
                    interfaceC7478j1.mo32314q();
                    return c6974l3;
                }
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "duration":
                        dMo32317v0 = interfaceC7478j1.mo32317v0();
                        numMo32304Q = num;
                        concurrentHashMap = concurrentHashMap2;
                        bVarValueOf = bVar;
                        dateMo32301I0 = date;
                        dateMo32301I1 = date2;
                        break;
                    case "started":
                        dateMo32301I0 = interfaceC7478j1.mo32301I0(iLogger);
                        numMo32304Q = num;
                        concurrentHashMap = concurrentHashMap2;
                        bVarValueOf = bVar;
                        dateMo32301I1 = date2;
                        break;
                    case "errors":
                        numMo32304Q = interfaceC7478j1.mo32304Q();
                        concurrentHashMap = concurrentHashMap2;
                        bVarValueOf = bVar;
                        dateMo32301I0 = date;
                        dateMo32301I1 = date2;
                        break;
                    case "status":
                        String strM33341c = AbstractC7671D.m33341c(interfaceC7478j1.mo32309f0());
                        if (strM33341c != null) {
                            bVarValueOf = b.valueOf(strM33341c);
                            numMo32304Q = num;
                            concurrentHashMap = concurrentHashMap2;
                        } else {
                            numMo32304Q = num;
                            concurrentHashMap = concurrentHashMap2;
                            bVarValueOf = bVar;
                        }
                        dateMo32301I0 = date;
                        dateMo32301I1 = date2;
                        break;
                    case "did":
                        strMo32309f0 = interfaceC7478j1.mo32309f0();
                        numMo32304Q = num;
                        concurrentHashMap = concurrentHashMap2;
                        bVarValueOf = bVar;
                        dateMo32301I0 = date;
                        dateMo32301I1 = date2;
                        break;
                    case "seq":
                        lMo32305V = interfaceC7478j1.mo32305V();
                        numMo32304Q = num;
                        concurrentHashMap = concurrentHashMap2;
                        bVarValueOf = bVar;
                        dateMo32301I0 = date;
                        dateMo32301I1 = date2;
                        break;
                    case "sid":
                        String strMo32309f6 = interfaceC7478j1.mo32309f0();
                        if (strMo32309f6 == null || !(strMo32309f6.length() == 36 || strMo32309f6.length() == 32)) {
                            iLogger.mo30530c(EnumC7422f3.ERROR, "%s sid is not valid.", strMo32309f6);
                        } else {
                            str = strMo32309f6;
                        }
                        numMo32304Q = num;
                        concurrentHashMap = concurrentHashMap2;
                        bVarValueOf = bVar;
                        dateMo32301I0 = date;
                        dateMo32301I1 = date2;
                        break;
                    case "init":
                        boolMo32302M0 = interfaceC7478j1.mo32302M0();
                        numMo32304Q = num;
                        concurrentHashMap = concurrentHashMap2;
                        bVarValueOf = bVar;
                        dateMo32301I0 = date;
                        dateMo32301I1 = date2;
                        break;
                    case "timestamp":
                        dateMo32301I1 = interfaceC7478j1.mo32301I0(iLogger);
                        numMo32304Q = num;
                        concurrentHashMap = concurrentHashMap2;
                        bVarValueOf = bVar;
                        dateMo32301I0 = date;
                        break;
                    case "attrs":
                        interfaceC7478j1.mo32315u();
                        while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                            String strMo32320z1 = interfaceC7478j1.mo32320z0();
                            strMo32320z1.getClass();
                            switch (strMo32320z1) {
                                case "environment":
                                    strMo32309f3 = interfaceC7478j1.mo32309f0();
                                    break;
                                case "release":
                                    strMo32309f4 = interfaceC7478j1.mo32309f0();
                                    break;
                                case "ip_address":
                                    strMo32309f1 = interfaceC7478j1.mo32309f0();
                                    break;
                                case "user_agent":
                                    strMo32309f2 = interfaceC7478j1.mo32309f0();
                                    break;
                                default:
                                    interfaceC7478j1.mo32303O();
                                    break;
                            }
                        }
                        interfaceC7478j1.mo32314q();
                        numMo32304Q = num;
                        concurrentHashMap = concurrentHashMap2;
                        bVarValueOf = bVar;
                        dateMo32301I0 = date;
                        dateMo32301I1 = date2;
                        break;
                    case "abnormal_mechanism":
                        strMo32309f5 = interfaceC7478j1.mo32309f0();
                        numMo32304Q = num;
                        concurrentHashMap = concurrentHashMap2;
                        bVarValueOf = bVar;
                        dateMo32301I0 = date;
                        dateMo32301I1 = date2;
                        break;
                    default:
                        concurrentHashMap = concurrentHashMap2 == null ? new ConcurrentHashMap() : concurrentHashMap2;
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        numMo32304Q = num;
                        bVarValueOf = bVar;
                        dateMo32301I0 = date;
                        dateMo32301I1 = date2;
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.L3$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b {
        Ok,
        Exited,
        Crashed,
        Abnormal
    }

    public C6974L3(b bVar, Date date, Date date2, int i10, String str, String str2, Boolean bool, Long l10, Double d10, String str3, String str4, String str5, String str6, String str7) {
        this.f27675u = new C7678a();
        this.f27667i = bVar;
        this.f27661a = date;
        this.f27662b = date2;
        this.f27663c = new AtomicInteger(i10);
        this.f27664d = str;
        this.f27665e = str2;
        this.f27666f = bool;
        this.f27668n = l10;
        this.f27669o = d10;
        this.f27670p = str3;
        this.f27671q = str4;
        this.f27672r = str5;
        this.f27673s = str6;
        this.f27674t = str7;
    }

    /* JADX INFO: renamed from: a */
    private double m30573a(Date date) {
        return Math.abs(date.getTime() - this.f27661a.getTime()) / 1000.0d;
    }

    /* JADX INFO: renamed from: i */
    private long m30574i(Date date) {
        long time = date.getTime();
        return time < 0 ? Math.abs(time) : time;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C6974L3 clone() {
        return new C6974L3(this.f27667i, this.f27661a, this.f27662b, this.f27663c.get(), this.f27664d, this.f27665e, this.f27666f, this.f27668n, this.f27669o, this.f27670p, this.f27671q, this.f27672r, this.f27673s, this.f27674t);
    }

    /* JADX INFO: renamed from: c */
    public void m30576c() {
        m30577d(AbstractC7487l.m32407d());
    }

    /* JADX INFO: renamed from: d */
    public void m30577d(Date date) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27675u.m33360a();
        try {
            this.f27666f = null;
            if (this.f27667i == b.Ok) {
                this.f27667i = b.Exited;
            }
            if (date != null) {
                this.f27662b = date;
            } else {
                this.f27662b = AbstractC7487l.m32407d();
            }
            Date date2 = this.f27662b;
            if (date2 != null) {
                this.f27669o = Double.valueOf(m30573a(date2));
                this.f27668n = Long.valueOf(m30574i(this.f27662b));
            }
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

    /* JADX INFO: renamed from: e */
    public int m30578e() {
        return this.f27663c.get();
    }

    /* JADX INFO: renamed from: f */
    public String m30579f() {
        return this.f27674t;
    }

    /* JADX INFO: renamed from: g */
    public Boolean m30580g() {
        return this.f27666f;
    }

    /* JADX INFO: renamed from: h */
    public String m30581h() {
        return this.f27673s;
    }

    /* JADX INFO: renamed from: j */
    public String m30582j() {
        return this.f27665e;
    }

    /* JADX INFO: renamed from: k */
    public Date m30583k() {
        Date date = this.f27661a;
        if (date == null) {
            return null;
        }
        return (Date) date.clone();
    }

    /* JADX INFO: renamed from: l */
    public b m30584l() {
        return this.f27667i;
    }

    /* JADX INFO: renamed from: m */
    public boolean m30585m() {
        return this.f27667i != b.Ok;
    }

    /* JADX INFO: renamed from: n */
    public void m30586n() {
        this.f27666f = Boolean.TRUE;
    }

    /* JADX INFO: renamed from: o */
    public void m30587o(Map map) {
        this.f27676v = map;
    }

    /* JADX INFO: renamed from: p */
    public boolean m30588p(b bVar, String str, boolean z10) {
        return m30589q(bVar, str, z10, null);
    }

    /* JADX INFO: renamed from: q */
    public boolean m30589q(b bVar, String str, boolean z10, String str2) {
        boolean z11;
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27675u.m33360a();
        boolean z12 = true;
        if (bVar != null) {
            try {
                this.f27667i = bVar;
                z11 = true;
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
        } else {
            z11 = false;
        }
        if (str != null) {
            this.f27671q = str;
            z11 = true;
        }
        if (z10) {
            this.f27663c.addAndGet(1);
            z11 = true;
        }
        if (str2 != null) {
            this.f27674t = str2;
        } else {
            z12 = z11;
        }
        if (z12) {
            this.f27666f = null;
            Date dateM32407d = AbstractC7487l.m32407d();
            this.f27662b = dateM32407d;
            if (dateM32407d != null) {
                this.f27668n = Long.valueOf(m30574i(dateM32407d));
            }
        }
        if (interfaceC7411e0M33360a != null) {
            interfaceC7411e0M33360a.close();
        }
        return z12;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f27665e != null) {
            interfaceC7484k1.mo32397l("sid").mo32388c(this.f27665e);
        }
        if (this.f27664d != null) {
            interfaceC7484k1.mo32397l("did").mo32388c(this.f27664d);
        }
        if (this.f27666f != null) {
            interfaceC7484k1.mo32397l("init").mo32395j(this.f27666f);
        }
        interfaceC7484k1.mo32397l("started").mo32394i(iLogger, this.f27661a);
        interfaceC7484k1.mo32397l("status").mo32394i(iLogger, this.f27667i.name().toLowerCase(Locale.ROOT));
        if (this.f27668n != null) {
            interfaceC7484k1.mo32397l("seq").mo32393h(this.f27668n);
        }
        interfaceC7484k1.mo32397l("errors").mo32386a(this.f27663c.intValue());
        if (this.f27669o != null) {
            interfaceC7484k1.mo32397l("duration").mo32393h(this.f27669o);
        }
        if (this.f27662b != null) {
            interfaceC7484k1.mo32397l("timestamp").mo32394i(iLogger, this.f27662b);
        }
        if (this.f27674t != null) {
            interfaceC7484k1.mo32397l("abnormal_mechanism").mo32394i(iLogger, this.f27674t);
        }
        interfaceC7484k1.mo32397l("attrs");
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("release").mo32394i(iLogger, this.f27673s);
        if (this.f27672r != null) {
            interfaceC7484k1.mo32397l("environment").mo32394i(iLogger, this.f27672r);
        }
        if (this.f27670p != null) {
            interfaceC7484k1.mo32397l("ip_address").mo32394i(iLogger, this.f27670p);
        }
        if (this.f27671q != null) {
            interfaceC7484k1.mo32397l("user_agent").mo32394i(iLogger, this.f27671q);
        }
        interfaceC7484k1.mo32399q();
        Map map = this.f27676v;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f27676v.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public C6974L3(String str, C7545I c7545i, String str2, String str3) {
        this(b.Ok, AbstractC7487l.m32407d(), AbstractC7487l.m32407d(), 0, str, AbstractC6964J3.m30539a(), Boolean.TRUE, null, null, c7545i != null ? c7545i.m32648j() : null, null, str2, str3, null);
    }
}
