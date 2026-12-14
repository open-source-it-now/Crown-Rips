package io.sentry;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import io.sentry.util.AbstractC7680c;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7410e implements InterfaceC6921B0, Comparable {

    /* JADX INFO: renamed from: a */
    private final Long f29077a;

    /* JADX INFO: renamed from: b */
    private Date f29078b;

    /* JADX INFO: renamed from: c */
    private final Long f29079c;

    /* JADX INFO: renamed from: d */
    private String f29080d;

    /* JADX INFO: renamed from: e */
    private String f29081e;

    /* JADX INFO: renamed from: f */
    private Map f29082f;

    /* JADX INFO: renamed from: i */
    private String f29083i;

    /* JADX INFO: renamed from: n */
    private String f29084n;

    /* JADX INFO: renamed from: o */
    private EnumC7422f3 f29085o;

    /* JADX INFO: renamed from: p */
    private Map f29086p;

    /* JADX INFO: renamed from: io.sentry.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7410e mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            Date dateM32407d = AbstractC7487l.m32407d();
            Map concurrentHashMap = new ConcurrentHashMap();
            String strMo32309f0 = null;
            String strMo32309f1 = null;
            String strMo32309f2 = null;
            String strMo32309f3 = null;
            EnumC7422f3 enumC7422f3Mo30240a = null;
            ConcurrentHashMap concurrentHashMap2 = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "origin":
                        strMo32309f3 = interfaceC7478j1.mo32309f0();
                        break;
                    case "data":
                        Map mapM33363b = AbstractC7680c.m33363b((Map) interfaceC7478j1.mo32312n1());
                        if (mapM33363b == null) {
                            break;
                        } else {
                            concurrentHashMap = mapM33363b;
                            break;
                        }
                        break;
                    case "type":
                        strMo32309f1 = interfaceC7478j1.mo32309f0();
                        break;
                    case "category":
                        strMo32309f2 = interfaceC7478j1.mo32309f0();
                        break;
                    case "timestamp":
                        Date dateMo32301I0 = interfaceC7478j1.mo32301I0(iLogger);
                        if (dateMo32301I0 == null) {
                            break;
                        } else {
                            dateM32407d = dateMo32301I0;
                            break;
                        }
                        break;
                    case "level":
                        try {
                            enumC7422f3Mo30240a = new EnumC7422f3.a().mo30240a(interfaceC7478j1, iLogger);
                            break;
                        } catch (Exception e10) {
                            iLogger.mo30528a(EnumC7422f3.ERROR, e10, "Error when deserializing SentryLevel", new Object[0]);
                            break;
                        }
                        break;
                    case "message":
                        strMo32309f0 = interfaceC7478j1.mo32309f0();
                        break;
                    default:
                        if (concurrentHashMap2 == null) {
                            concurrentHashMap2 = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap2, strMo32320z0);
                        break;
                }
            }
            C7410e c7410e = new C7410e(dateM32407d);
            c7410e.f29080d = strMo32309f0;
            c7410e.f29081e = strMo32309f1;
            c7410e.f29082f = concurrentHashMap;
            c7410e.f29083i = strMo32309f2;
            c7410e.f29084n = strMo32309f3;
            c7410e.f29085o = enumC7422f3Mo30240a;
            c7410e.m32104D(concurrentHashMap2);
            interfaceC7478j1.mo32314q();
            return c7410e;
        }
    }

    public C7410e(Date date) {
        this.f29082f = new ConcurrentHashMap();
        this.f29079c = Long.valueOf(System.nanoTime());
        this.f29078b = date;
        this.f29077a = null;
    }

    /* JADX INFO: renamed from: E */
    public static C7410e m32091E(String str, String str2, String str3, String str4, Map map) {
        C7410e c7410e = new C7410e();
        c7410e.m32103C("user");
        c7410e.m32115w("ui." + str);
        if (str2 != null) {
            c7410e.m32116x("view.id", str2);
        }
        if (str3 != null) {
            c7410e.m32116x("view.class", str3);
        }
        if (str4 != null) {
            c7410e.m32116x("view.tag", str4);
        }
        for (Map.Entry entry : map.entrySet()) {
            c7410e.m32108n().put((String) entry.getKey(), entry.getValue());
        }
        c7410e.m32117y(EnumC7422f3.INFO);
        return c7410e;
    }

    /* JADX INFO: renamed from: h */
    private static boolean m32098h(C7410e c7410e, C7410e c7410e2) {
        return c7410e.m32112r().getTime() == c7410e2.m32112r().getTime() && AbstractC7706w.m33456a(c7410e.f29080d, c7410e2.f29080d) && AbstractC7706w.m33456a(c7410e.f29081e, c7410e2.f29081e) && AbstractC7706w.m33456a(c7410e.f29083i, c7410e2.f29083i) && AbstractC7706w.m33456a(c7410e.f29084n, c7410e2.f29084n) && c7410e.f29085o == c7410e2.f29085o;
    }

    /* JADX INFO: renamed from: j */
    private static int m32099j(C7410e c7410e) {
        return AbstractC7706w.m33457b(Long.valueOf(c7410e.m32112r().getTime()), c7410e.f29080d, c7410e.f29081e, c7410e.f29083i, c7410e.f29084n, c7410e.f29085o);
    }

    /* JADX INFO: renamed from: t */
    private static boolean m32100t(C7410e c7410e, C7410e c7410e2) {
        return m32098h(c7410e, c7410e2) && AbstractC7706w.m33456a(c7410e.m32107m("status_code"), c7410e2.m32107m("status_code")) && AbstractC7706w.m33456a(c7410e.m32107m(ImagesContract.URL), c7410e2.m32107m(ImagesContract.URL)) && AbstractC7706w.m33456a(c7410e.m32107m(FirebaseAnalytics.Param.METHOD), c7410e2.m32107m(FirebaseAnalytics.Param.METHOD)) && AbstractC7706w.m33456a(c7410e.m32107m("http.fragment"), c7410e2.m32107m("http.fragment")) && AbstractC7706w.m33456a(c7410e.m32107m("http.query"), c7410e2.m32107m("http.query"));
    }

    /* JADX INFO: renamed from: u */
    private static int m32101u(C7410e c7410e) {
        return AbstractC7706w.m33457b(Long.valueOf(c7410e.m32112r().getTime()), c7410e.f29080d, c7410e.f29081e, c7410e.f29083i, c7410e.f29084n, c7410e.f29085o, c7410e.m32107m("status_code"), c7410e.m32107m(ImagesContract.URL), c7410e.m32107m(FirebaseAnalytics.Param.METHOD), c7410e.m32107m("http.fragment"), c7410e.m32107m("http.query"));
    }

    /* JADX INFO: renamed from: B */
    public void m32102B(String str) {
        this.f29084n = str;
    }

    /* JADX INFO: renamed from: C */
    public void m32103C(String str) {
        this.f29081e = str;
    }

    /* JADX INFO: renamed from: D */
    public void m32104D(Map map) {
        this.f29086p = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7410e.class != obj.getClass()) {
            return false;
        }
        C7410e c7410e = (C7410e) obj;
        return "http".equals(this.f29081e) ? m32100t(this, c7410e) : m32098h(this, c7410e);
    }

    public int hashCode() {
        return "http".equals(this.f29081e) ? m32101u(this) : m32099j(this);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public int compareTo(C7410e c7410e) {
        return this.f29079c.compareTo(c7410e.f29079c);
    }

    /* JADX INFO: renamed from: l */
    public String m32106l() {
        return this.f29083i;
    }

    /* JADX INFO: renamed from: m */
    public Object m32107m(String str) {
        if (str == null) {
            return null;
        }
        return this.f29082f.get(str);
    }

    /* JADX INFO: renamed from: n */
    public Map m32108n() {
        return this.f29082f;
    }

    /* JADX INFO: renamed from: o */
    public EnumC7422f3 m32109o() {
        return this.f29085o;
    }

    /* JADX INFO: renamed from: p */
    public String m32110p() {
        return this.f29080d;
    }

    /* JADX INFO: renamed from: q */
    public String m32111q() {
        return this.f29084n;
    }

    /* JADX INFO: renamed from: r */
    public Date m32112r() {
        Date date = this.f29078b;
        if (date != null) {
            return (Date) date.clone();
        }
        Long l10 = this.f29077a;
        if (l10 == null) {
            throw new IllegalStateException("No timestamp set for breadcrumb");
        }
        Date dateM32408e = AbstractC7487l.m32408e(l10.longValue());
        this.f29078b = dateM32408e;
        return dateM32408e;
    }

    /* JADX INFO: renamed from: s */
    public String m32113s() {
        return this.f29081e;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("timestamp").mo32394i(iLogger, m32112r());
        if (this.f29080d != null) {
            interfaceC7484k1.mo32397l("message").mo32388c(this.f29080d);
        }
        if (this.f29081e != null) {
            interfaceC7484k1.mo32397l("type").mo32388c(this.f29081e);
        }
        interfaceC7484k1.mo32397l(Constants.ScionAnalytics.MessageType.DATA_MESSAGE).mo32394i(iLogger, this.f29082f);
        if (this.f29083i != null) {
            interfaceC7484k1.mo32397l("category").mo32388c(this.f29083i);
        }
        if (this.f29084n != null) {
            interfaceC7484k1.mo32397l("origin").mo32388c(this.f29084n);
        }
        if (this.f29085o != null) {
            interfaceC7484k1.mo32397l(FirebaseAnalytics.Param.LEVEL).mo32394i(iLogger, this.f29085o);
        }
        Map map = this.f29086p;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29086p.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: v */
    public void m32114v(String str) {
        if (str == null) {
            return;
        }
        this.f29082f.remove(str);
    }

    /* JADX INFO: renamed from: w */
    public void m32115w(String str) {
        this.f29083i = str;
    }

    /* JADX INFO: renamed from: x */
    public void m32116x(String str, Object obj) {
        if (str == null) {
            return;
        }
        if (obj == null) {
            m32114v(str);
        } else {
            this.f29082f.put(str, obj);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m32117y(EnumC7422f3 enumC7422f3) {
        this.f29085o = enumC7422f3;
    }

    /* JADX INFO: renamed from: z */
    public void m32118z(String str) {
        this.f29080d = str;
    }

    public C7410e(long j10) {
        this.f29082f = new ConcurrentHashMap();
        this.f29079c = Long.valueOf(System.nanoTime());
        this.f29077a = Long.valueOf(j10);
        this.f29078b = null;
    }

    C7410e(C7410e c7410e) {
        this.f29082f = new ConcurrentHashMap();
        this.f29079c = Long.valueOf(System.nanoTime());
        this.f29078b = c7410e.f29078b;
        this.f29077a = c7410e.f29077a;
        this.f29080d = c7410e.f29080d;
        this.f29081e = c7410e.f29081e;
        this.f29083i = c7410e.f29083i;
        this.f29084n = c7410e.f29084n;
        Map mapM33363b = AbstractC7680c.m33363b(c7410e.f29082f);
        if (mapM33363b != null) {
            this.f29082f = mapM33363b;
        }
        this.f29086p = AbstractC7680c.m33363b(c7410e.f29086p);
        this.f29085o = c7410e.f29085o;
    }

    public C7410e() {
        this(System.currentTimeMillis());
    }
}
