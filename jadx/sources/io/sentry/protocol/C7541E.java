package io.sentry.protocol;

import io.sentry.AbstractC7479j2;
import io.sentry.AbstractC7487l;
import io.sentry.C6959I3;
import io.sentry.C6994P3;
import io.sentry.C6999Q3;
import io.sentry.C7415e4;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.E */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7541E extends AbstractC7479j2 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: A */
    private final Map f29373A;

    /* JADX INFO: renamed from: B */
    private C7543G f29374B;

    /* JADX INFO: renamed from: C */
    private Map f29375C;

    /* JADX INFO: renamed from: v */
    private String f29376v;

    /* JADX INFO: renamed from: w */
    private Double f29377w;

    /* JADX INFO: renamed from: x */
    private Double f29378x;

    /* JADX INFO: renamed from: y */
    private final List f29379y;

    /* JADX INFO: renamed from: z */
    private final String f29380z;

    /* JADX INFO: renamed from: io.sentry.protocol.E$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7541E mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7541E c7541e = new C7541E("", Double.valueOf(0.0d), null, new ArrayList(), new HashMap(), new C7543G(EnumC7544H.CUSTOM.apiName()));
            AbstractC7479j2.a aVar = new AbstractC7479j2.a();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "start_timestamp":
                        try {
                            Double dMo32317v0 = interfaceC7478j1.mo32317v0();
                            if (dMo32317v0 != null) {
                                c7541e.f29377w = dMo32317v0;
                            }
                            break;
                        } catch (NumberFormatException unused) {
                            Date dateMo32301I0 = interfaceC7478j1.mo32301I0(iLogger);
                            if (dateMo32301I0 != null) {
                                c7541e.f29377w = Double.valueOf(AbstractC7487l.m32405b(dateMo32301I0));
                            }
                            break;
                        }
                        break;
                    case "measurements":
                        Map mapMo32311n0 = interfaceC7478j1.mo32311n0(iLogger, new C7558k.a());
                        if (mapMo32311n0 != null) {
                            c7541e.f29373A.putAll(mapMo32311n0);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "type":
                        interfaceC7478j1.mo32300I();
                        break;
                    case "timestamp":
                        try {
                            Double dMo32317v1 = interfaceC7478j1.mo32317v0();
                            if (dMo32317v1 != null) {
                                c7541e.f29378x = dMo32317v1;
                            }
                            break;
                        } catch (NumberFormatException unused2) {
                            Date dateMo32301I1 = interfaceC7478j1.mo32301I0(iLogger);
                            if (dateMo32301I1 != null) {
                                c7541e.f29378x = Double.valueOf(AbstractC7487l.m32405b(dateMo32301I1));
                            }
                            break;
                        }
                        break;
                    case "spans":
                        List listMo32316u1 = interfaceC7478j1.mo32316u1(iLogger, new C7536A.a());
                        if (listMo32316u1 != null) {
                            c7541e.f29379y.addAll(listMo32316u1);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "transaction_info":
                        c7541e.f29374B = new C7543G.a().mo30240a(interfaceC7478j1, iLogger);
                        break;
                    case "transaction":
                        c7541e.f29376v = interfaceC7478j1.mo32309f0();
                        break;
                    default:
                        if (aVar.m32379a(c7541e, strMo32320z0, interfaceC7478j1, iLogger)) {
                            break;
                        } else {
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                            break;
                        }
                        break;
                }
            }
            c7541e.m32632s0(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7541e;
        }
    }

    public C7541E(C6959I3 c6959i3) {
        super(c6959i3.mo30517n());
        this.f29379y = new ArrayList();
        this.f29380z = "transaction";
        this.f29373A = new HashMap();
        AbstractC7706w.m33458c(c6959i3, "sentryTracer is required");
        this.f29377w = Double.valueOf(AbstractC7487l.m32416m(c6959i3.mo30523t().mo31898f()));
        this.f29378x = Double.valueOf(AbstractC7487l.m32416m(c6959i3.mo30523t().mo32508e(c6959i3.mo30520q())));
        this.f29376v = c6959i3.getName();
        for (C6994P3 c6994p3 : c6959i3.m30493H()) {
            if (Boolean.TRUE.equals(c6994p3.mo30509f())) {
                this.f29379y.add(new C7536A(c6994p3));
            }
        }
        C7550c c7550cM32349C = m32349C();
        c7550cM32349C.mo32170m(c6959i3.m30494I());
        C6999Q3 c6999q3Mo30519p = c6959i3.mo30519p();
        Map mapM30495J = c6959i3.m30495J();
        C6999Q3 c6999q3 = new C6999Q3(c6999q3Mo30519p.m30652p(), c6999q3Mo30519p.m30649m(), c6999q3Mo30519p.m30644h(), c6999q3Mo30519p.m30642f(), c6999q3Mo30519p.m30639c(), c6999q3Mo30519p.m30648l(), c6999q3Mo30519p.m30650n(), c6999q3Mo30519p.m30643g());
        for (Map.Entry entry : c6999q3Mo30519p.m30651o().entrySet()) {
            m32376d0((String) entry.getKey(), (String) entry.getValue());
        }
        if (mapM30495J != null) {
            for (Map.Entry entry2 : mapM30495J.entrySet()) {
                c6999q3.m30653q((String) entry2.getKey(), entry2.getValue());
            }
        }
        C7554g c7554gMo32154g = c6999q3Mo30519p.m30640d().mo32154g();
        if (c7554gMo32154g != null) {
            for (C7553f c7553f : c7554gMo32154g.m32798a()) {
                c6999q3.m30653q("flag.evaluation." + c7553f.m32794a(), c7553f.m32795b());
            }
        }
        c7550cM32349C.mo32181z(c6999q3);
        this.f29374B = new C7543G(c6959i3.m30499O().apiName());
    }

    /* JADX INFO: renamed from: m0 */
    public Map m32626m0() {
        return this.f29373A;
    }

    /* JADX INFO: renamed from: n0 */
    public C7415e4 m32627n0() {
        C6999Q3 c6999q3Mo32167j = m32349C().mo32167j();
        if (c6999q3Mo32167j == null) {
            return null;
        }
        return c6999q3Mo32167j.m30648l();
    }

    /* JADX INFO: renamed from: o0 */
    public List m32628o0() {
        return this.f29379y;
    }

    /* JADX INFO: renamed from: p0 */
    public String m32629p0() {
        return this.f29376v;
    }

    /* JADX INFO: renamed from: q0 */
    public boolean m32630q0() {
        return this.f29378x != null;
    }

    /* JADX INFO: renamed from: r0 */
    public boolean m32631r0() {
        C7415e4 c7415e4M32627n0 = m32627n0();
        if (c7415e4M32627n0 == null) {
            return false;
        }
        return c7415e4M32627n0.m32127e().booleanValue();
    }

    /* JADX INFO: renamed from: s0 */
    public void m32632s0(Map map) {
        this.f29375C = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29376v != null) {
            interfaceC7484k1.mo32397l("transaction").mo32388c(this.f29376v);
        }
        interfaceC7484k1.mo32397l("start_timestamp").mo32394i(iLogger, AbstractC7487l.m32406c(this.f29377w));
        if (this.f29378x != null) {
            interfaceC7484k1.mo32397l("timestamp").mo32394i(iLogger, AbstractC7487l.m32406c(this.f29378x));
        }
        if (!this.f29379y.isEmpty()) {
            interfaceC7484k1.mo32397l("spans").mo32394i(iLogger, this.f29379y);
        }
        interfaceC7484k1.mo32397l("type").mo32388c("transaction");
        if (!this.f29373A.isEmpty()) {
            interfaceC7484k1.mo32397l("measurements").mo32394i(iLogger, this.f29373A);
        }
        interfaceC7484k1.mo32397l("transaction_info").mo32394i(iLogger, this.f29374B);
        new AbstractC7479j2.b().m32380a(this, interfaceC7484k1, iLogger);
        Map map = this.f29375C;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29375C.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public C7541E(String str, Double d10, Double d11, List list, Map map, C7543G c7543g) {
        ArrayList arrayList = new ArrayList();
        this.f29379y = arrayList;
        this.f29380z = "transaction";
        HashMap map2 = new HashMap();
        this.f29373A = map2;
        this.f29376v = str;
        this.f29377w = d10;
        this.f29378x = d11;
        arrayList.addAll(list);
        map2.putAll(map);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f29373A.putAll(((C7536A) it.next()).m32535c());
        }
        this.f29374B = c7543g;
    }
}
