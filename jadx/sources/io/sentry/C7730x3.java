package io.sentry;

import io.sentry.protocol.C7574x;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.x3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7730x3 extends AbstractC7479j2 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: B */
    private Date f29989B;

    /* JADX INFO: renamed from: F */
    private Map f29993F;

    /* JADX INFO: renamed from: v */
    private File f29994v;

    /* JADX INFO: renamed from: z */
    private int f29998z;

    /* JADX INFO: renamed from: y */
    private C7574x f29997y = new C7574x();

    /* JADX INFO: renamed from: w */
    private String f29995w = "replay_event";

    /* JADX INFO: renamed from: x */
    private b f29996x = b.SESSION;

    /* JADX INFO: renamed from: D */
    private List f29991D = new ArrayList();

    /* JADX INFO: renamed from: E */
    private List f29992E = new ArrayList();

    /* JADX INFO: renamed from: C */
    private List f29990C = new ArrayList();

    /* JADX INFO: renamed from: A */
    private Date f29988A = AbstractC7487l.m32407d();

    /* JADX INFO: renamed from: io.sentry.x3$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7730x3 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            AbstractC7479j2.a aVar = new AbstractC7479j2.a();
            C7730x3 c7730x3 = new C7730x3();
            interfaceC7478j1.mo32315u();
            String strMo32309f0 = null;
            b bVar = null;
            Integer numMo32304Q = null;
            Date dateMo32301I0 = null;
            HashMap map = null;
            C7574x c7574x = null;
            Date dateMo32301I1 = null;
            List list = null;
            List list2 = null;
            List list3 = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "replay_id":
                        c7574x = (C7574x) interfaceC7478j1.mo32308d1(iLogger, new C7574x.a());
                        break;
                    case "replay_start_timestamp":
                        dateMo32301I1 = interfaceC7478j1.mo32301I0(iLogger);
                        break;
                    case "type":
                        strMo32309f0 = interfaceC7478j1.mo32309f0();
                        break;
                    case "urls":
                        list = (List) interfaceC7478j1.mo32312n1();
                        break;
                    case "timestamp":
                        dateMo32301I0 = interfaceC7478j1.mo32301I0(iLogger);
                        break;
                    case "error_ids":
                        list2 = (List) interfaceC7478j1.mo32312n1();
                        break;
                    case "trace_ids":
                        list3 = (List) interfaceC7478j1.mo32312n1();
                        break;
                    case "replay_type":
                        bVar = (b) interfaceC7478j1.mo32308d1(iLogger, new b.a());
                        break;
                    case "segment_id":
                        numMo32304Q = interfaceC7478j1.mo32304Q();
                        break;
                    default:
                        if (!aVar.m32379a(c7730x3, strMo32320z0, interfaceC7478j1, iLogger)) {
                            if (map == null) {
                                map = new HashMap();
                            }
                            interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                            break;
                        } else {
                            break;
                        }
                        break;
                }
            }
            interfaceC7478j1.mo32314q();
            if (strMo32309f0 != null) {
                c7730x3.m33652p0(strMo32309f0);
            }
            if (bVar != null) {
                c7730x3.m33648l0(bVar);
            }
            if (numMo32304Q != null) {
                c7730x3.m33649m0(numMo32304Q.intValue());
            }
            if (dateMo32301I0 != null) {
                c7730x3.m33650n0(dateMo32301I0);
            }
            c7730x3.m33646j0(c7574x);
            c7730x3.m33647k0(dateMo32301I1);
            c7730x3.m33654r0(list);
            c7730x3.m33645i0(list2);
            c7730x3.m33651o0(list3);
            c7730x3.m33653q0(map);
            return c7730x3;
        }
    }

    /* JADX INFO: renamed from: io.sentry.x3$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b implements InterfaceC6921B0 {
        SESSION,
        BUFFER;

        /* JADX INFO: renamed from: io.sentry.x3$b$a */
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
            interfaceC7484k1.mo32388c(name().toLowerCase(Locale.ROOT));
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7730x3.class == obj.getClass()) {
            C7730x3 c7730x3 = (C7730x3) obj;
            if (this.f29998z == c7730x3.f29998z && AbstractC7706w.m33456a(this.f29995w, c7730x3.f29995w) && this.f29996x == c7730x3.f29996x && AbstractC7706w.m33456a(this.f29997y, c7730x3.f29997y) && AbstractC7706w.m33456a(this.f29990C, c7730x3.f29990C) && AbstractC7706w.m33456a(this.f29991D, c7730x3.f29991D) && AbstractC7706w.m33456a(this.f29992E, c7730x3.f29992E)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g0 */
    public Date m33643g0() {
        return this.f29988A;
    }

    /* JADX INFO: renamed from: h0 */
    public File m33644h0() {
        return this.f29994v;
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f29995w, this.f29996x, this.f29997y, Integer.valueOf(this.f29998z), this.f29990C, this.f29991D, this.f29992E);
    }

    /* JADX INFO: renamed from: i0 */
    public void m33645i0(List list) {
        this.f29991D = list;
    }

    /* JADX INFO: renamed from: j0 */
    public void m33646j0(C7574x c7574x) {
        this.f29997y = c7574x;
    }

    /* JADX INFO: renamed from: k0 */
    public void m33647k0(Date date) {
        this.f29989B = date;
    }

    /* JADX INFO: renamed from: l0 */
    public void m33648l0(b bVar) {
        this.f29996x = bVar;
    }

    /* JADX INFO: renamed from: m0 */
    public void m33649m0(int i10) {
        this.f29998z = i10;
    }

    /* JADX INFO: renamed from: n0 */
    public void m33650n0(Date date) {
        this.f29988A = date;
    }

    /* JADX INFO: renamed from: o0 */
    public void m33651o0(List list) {
        this.f29992E = list;
    }

    /* JADX INFO: renamed from: p0 */
    public void m33652p0(String str) {
        this.f29995w = str;
    }

    /* JADX INFO: renamed from: q0 */
    public void m33653q0(Map map) {
        this.f29993F = map;
    }

    /* JADX INFO: renamed from: r0 */
    public void m33654r0(List list) {
        this.f29990C = list;
    }

    /* JADX INFO: renamed from: s0 */
    public void m33655s0(File file) {
        this.f29994v = file;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("type").mo32388c(this.f29995w);
        interfaceC7484k1.mo32397l("replay_type").mo32394i(iLogger, this.f29996x);
        interfaceC7484k1.mo32397l("segment_id").mo32386a(this.f29998z);
        interfaceC7484k1.mo32397l("timestamp").mo32394i(iLogger, this.f29988A);
        if (this.f29997y != null) {
            interfaceC7484k1.mo32397l("replay_id").mo32394i(iLogger, this.f29997y);
        }
        if (this.f29989B != null) {
            interfaceC7484k1.mo32397l("replay_start_timestamp").mo32394i(iLogger, this.f29989B);
        }
        if (this.f29990C != null) {
            interfaceC7484k1.mo32397l("urls").mo32394i(iLogger, this.f29990C);
        }
        if (this.f29991D != null) {
            interfaceC7484k1.mo32397l("error_ids").mo32394i(iLogger, this.f29991D);
        }
        if (this.f29992E != null) {
            interfaceC7484k1.mo32397l("trace_ids").mo32394i(iLogger, this.f29992E);
        }
        new AbstractC7479j2.b().m32380a(this, interfaceC7484k1, iLogger);
        Map map = this.f29993F;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29993F.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
