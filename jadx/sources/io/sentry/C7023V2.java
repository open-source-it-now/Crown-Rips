package io.sentry;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.protocol.C7539D;
import io.sentry.protocol.C7560m;
import io.sentry.protocol.C7569s;
import io.sentry.protocol.C7574x;
import io.sentry.util.AbstractC7680c;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.V2 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7023V2 extends AbstractC7479j2 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: A */
    private EnumC7422f3 f27779A;

    /* JADX INFO: renamed from: B */
    private String f27780B;

    /* JADX INFO: renamed from: C */
    private List f27781C;

    /* JADX INFO: renamed from: D */
    private Map f27782D;

    /* JADX INFO: renamed from: E */
    private Map f27783E;

    /* JADX INFO: renamed from: v */
    private Date f27784v;

    /* JADX INFO: renamed from: w */
    private C7560m f27785w;

    /* JADX INFO: renamed from: x */
    private String f27786x;

    /* JADX INFO: renamed from: y */
    private C6969K3 f27787y;

    /* JADX INFO: renamed from: z */
    private C6969K3 f27788z;

    /* JADX INFO: renamed from: io.sentry.V2$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7023V2 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7023V2 c7023v2 = new C7023V2();
            AbstractC7479j2.a aVar = new AbstractC7479j2.a();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "fingerprint":
                        List list = (List) interfaceC7478j1.mo32312n1();
                        if (list == null) {
                            break;
                        } else {
                            c7023v2.f27781C = list;
                            break;
                        }
                        break;
                    case "threads":
                        interfaceC7478j1.mo32315u();
                        interfaceC7478j1.mo32320z0();
                        c7023v2.f27787y = new C6969K3(interfaceC7478j1.mo32316u1(iLogger, new C7539D.a()));
                        interfaceC7478j1.mo32314q();
                        break;
                    case "logger":
                        c7023v2.f27786x = interfaceC7478j1.mo32309f0();
                        break;
                    case "timestamp":
                        Date dateMo32301I0 = interfaceC7478j1.mo32301I0(iLogger);
                        if (dateMo32301I0 == null) {
                            break;
                        } else {
                            c7023v2.f27784v = dateMo32301I0;
                            break;
                        }
                        break;
                    case "level":
                        c7023v2.f27779A = (EnumC7422f3) interfaceC7478j1.mo32308d1(iLogger, new EnumC7422f3.a());
                        break;
                    case "message":
                        c7023v2.f27785w = (C7560m) interfaceC7478j1.mo32308d1(iLogger, new C7560m.a());
                        break;
                    case "modules":
                        c7023v2.f27783E = AbstractC7680c.m33363b((Map) interfaceC7478j1.mo32312n1());
                        break;
                    case "exception":
                        interfaceC7478j1.mo32315u();
                        interfaceC7478j1.mo32320z0();
                        c7023v2.f27788z = new C6969K3(interfaceC7478j1.mo32316u1(iLogger, new C7569s.a()));
                        interfaceC7478j1.mo32314q();
                        break;
                    case "transaction":
                        c7023v2.f27780B = interfaceC7478j1.mo32309f0();
                        break;
                    default:
                        if (!aVar.m32379a(c7023v2, strMo32320z0, interfaceC7478j1, iLogger)) {
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                            break;
                        } else {
                            break;
                        }
                        break;
                }
            }
            c7023v2.m30766I0(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7023v2;
        }
    }

    C7023V2(C7574x c7574x, Date date) {
        super(c7574x);
        this.f27784v = date;
    }

    /* JADX INFO: renamed from: A0 */
    public void m30758A0(List list) {
        this.f27788z = new C6969K3(list);
    }

    /* JADX INFO: renamed from: B0 */
    public void m30759B0(List list) {
        this.f27781C = list != null ? new ArrayList(list) : null;
    }

    /* JADX INFO: renamed from: C0 */
    public void m30760C0(EnumC7422f3 enumC7422f3) {
        this.f27779A = enumC7422f3;
    }

    /* JADX INFO: renamed from: D0 */
    public void m30761D0(C7560m c7560m) {
        this.f27785w = c7560m;
    }

    /* JADX INFO: renamed from: E0 */
    public void m30762E0(Map map) {
        this.f27783E = AbstractC7680c.m33364c(map);
    }

    /* JADX INFO: renamed from: F0 */
    public void m30763F0(List list) {
        this.f27787y = new C6969K3(list);
    }

    /* JADX INFO: renamed from: G0 */
    public void m30764G0(Date date) {
        this.f27784v = date;
    }

    /* JADX INFO: renamed from: H0 */
    public void m30765H0(String str) {
        this.f27780B = str;
    }

    /* JADX INFO: renamed from: I0 */
    public void m30766I0(Map map) {
        this.f27782D = map;
    }

    /* JADX INFO: renamed from: p0 */
    public List m30767p0() {
        C6969K3 c6969k3 = this.f27788z;
        if (c6969k3 == null) {
            return null;
        }
        return c6969k3.m30549a();
    }

    /* JADX INFO: renamed from: q0 */
    public List m30768q0() {
        return this.f27781C;
    }

    /* JADX INFO: renamed from: r0 */
    public EnumC7422f3 m30769r0() {
        return this.f27779A;
    }

    /* JADX INFO: renamed from: s0 */
    public C7560m m30770s0() {
        return this.f27785w;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("timestamp").mo32394i(iLogger, this.f27784v);
        if (this.f27785w != null) {
            interfaceC7484k1.mo32397l("message").mo32394i(iLogger, this.f27785w);
        }
        if (this.f27786x != null) {
            interfaceC7484k1.mo32397l("logger").mo32388c(this.f27786x);
        }
        C6969K3 c6969k3 = this.f27787y;
        if (c6969k3 != null && !c6969k3.m30549a().isEmpty()) {
            interfaceC7484k1.mo32397l("threads");
            interfaceC7484k1.mo32400u();
            interfaceC7484k1.mo32397l("values").mo32394i(iLogger, this.f27787y.m30549a());
            interfaceC7484k1.mo32399q();
        }
        C6969K3 c6969k4 = this.f27788z;
        if (c6969k4 != null && !c6969k4.m30549a().isEmpty()) {
            interfaceC7484k1.mo32397l("exception");
            interfaceC7484k1.mo32400u();
            interfaceC7484k1.mo32397l("values").mo32394i(iLogger, this.f27788z.m30549a());
            interfaceC7484k1.mo32399q();
        }
        if (this.f27779A != null) {
            interfaceC7484k1.mo32397l(FirebaseAnalytics.Param.LEVEL).mo32394i(iLogger, this.f27779A);
        }
        if (this.f27780B != null) {
            interfaceC7484k1.mo32397l("transaction").mo32388c(this.f27780B);
        }
        if (this.f27781C != null) {
            interfaceC7484k1.mo32397l("fingerprint").mo32394i(iLogger, this.f27781C);
        }
        if (this.f27783E != null) {
            interfaceC7484k1.mo32397l("modules").mo32394i(iLogger, this.f27783E);
        }
        new AbstractC7479j2.b().m32380a(this, interfaceC7484k1, iLogger);
        Map map = this.f27782D;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f27782D.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: t0 */
    Map m30771t0() {
        return this.f27783E;
    }

    /* JADX INFO: renamed from: u0 */
    public List m30772u0() {
        C6969K3 c6969k3 = this.f27787y;
        if (c6969k3 != null) {
            return c6969k3.m30549a();
        }
        return null;
    }

    /* JADX INFO: renamed from: v0 */
    public Date m30773v0() {
        return (Date) this.f27784v.clone();
    }

    /* JADX INFO: renamed from: w0 */
    public String m30774w0() {
        return this.f27780B;
    }

    /* JADX INFO: renamed from: x0 */
    public C7569s m30775x0() {
        C6969K3 c6969k3 = this.f27788z;
        if (c6969k3 == null) {
            return null;
        }
        for (C7569s c7569s : c6969k3.m30549a()) {
            if (c7569s.m32935g() != null && c7569s.m32935g().m32841l() != null && !c7569s.m32935g().m32841l().booleanValue()) {
                return c7569s;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: y0 */
    public boolean m30776y0() {
        return m30775x0() != null;
    }

    /* JADX INFO: renamed from: z0 */
    public boolean m30777z0() {
        C6969K3 c6969k3 = this.f27788z;
        return (c6969k3 == null || c6969k3.m30549a().isEmpty()) ? false : true;
    }

    public C7023V2(Throwable th) {
        this();
        this.f29216p = th;
    }

    public C7023V2() {
        this(new C7574x(), AbstractC7487l.m32407d());
    }
}
