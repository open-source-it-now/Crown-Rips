package io.sentry.rrweb;

import com.google.firebase.messaging.Constants;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.rrweb.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7624j extends AbstractC7616b implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: c */
    private String f29729c;

    /* JADX INFO: renamed from: d */
    private int f29730d;

    /* JADX INFO: renamed from: e */
    private long f29731e;

    /* JADX INFO: renamed from: f */
    private long f29732f;

    /* JADX INFO: renamed from: i */
    private String f29733i;

    /* JADX INFO: renamed from: n */
    private String f29734n;

    /* JADX INFO: renamed from: o */
    private int f29735o;

    /* JADX INFO: renamed from: p */
    private int f29736p;

    /* JADX INFO: renamed from: q */
    private int f29737q;

    /* JADX INFO: renamed from: r */
    private String f29738r;

    /* JADX INFO: renamed from: s */
    private int f29739s;

    /* JADX INFO: renamed from: t */
    private int f29740t;

    /* JADX INFO: renamed from: u */
    private int f29741u;

    /* JADX INFO: renamed from: v */
    private Map f29742v;

    /* JADX INFO: renamed from: w */
    private Map f29743w;

    /* JADX INFO: renamed from: x */
    private Map f29744x;

    /* JADX INFO: renamed from: io.sentry.rrweb.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        /* JADX INFO: renamed from: c */
        private void m33244c(C7624j c7624j, InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals("payload")) {
                    m33245d(c7624j, interfaceC7478j1, iLogger);
                } else if (strMo32320z0.equals("tag")) {
                    String strMo32309f0 = interfaceC7478j1.mo32309f0();
                    if (strMo32309f0 == null) {
                        strMo32309f0 = "";
                    }
                    c7624j.f29729c = strMo32309f0;
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                }
            }
            c7624j.m33239v(concurrentHashMap);
            interfaceC7478j1.mo32314q();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: d */
        private void m33245d(C7624j c7624j, InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                byte b10 = -1;
                switch (strMo32320z0.hashCode()) {
                    case -1992012396:
                        if (strMo32320z0.equals("duration")) {
                            b10 = 0;
                        }
                        break;
                    case -1627805778:
                        if (strMo32320z0.equals("segmentId")) {
                            b10 = 1;
                        }
                        break;
                    case -1221029593:
                        if (strMo32320z0.equals("height")) {
                            b10 = 2;
                        }
                        break;
                    case -410956671:
                        if (strMo32320z0.equals("container")) {
                            b10 = 3;
                        }
                        break;
                    case -296512606:
                        if (strMo32320z0.equals("frameCount")) {
                            b10 = 4;
                        }
                        break;
                    case 115029:
                        if (strMo32320z0.equals("top")) {
                            b10 = 5;
                        }
                        break;
                    case 3317767:
                        if (strMo32320z0.equals("left")) {
                            b10 = 6;
                        }
                        break;
                    case 3530753:
                        if (strMo32320z0.equals("size")) {
                            b10 = 7;
                        }
                        break;
                    case 113126854:
                        if (strMo32320z0.equals("width")) {
                            b10 = 8;
                        }
                        break;
                    case 545057773:
                        if (strMo32320z0.equals("frameRate")) {
                            b10 = 9;
                        }
                        break;
                    case 1711222099:
                        if (strMo32320z0.equals("encoding")) {
                            b10 = 10;
                        }
                        break;
                    case 2135109831:
                        if (strMo32320z0.equals("frameRateType")) {
                            b10 = 11;
                        }
                        break;
                }
                switch (b10) {
                    case 0:
                        c7624j.f29732f = interfaceC7478j1.nextLong();
                        break;
                    case 1:
                        c7624j.f29730d = interfaceC7478j1.nextInt();
                        break;
                    case 2:
                        Integer numMo32304Q = interfaceC7478j1.mo32304Q();
                        c7624j.f29735o = numMo32304Q != null ? numMo32304Q.intValue() : 0;
                        break;
                    case 3:
                        String strMo32309f0 = interfaceC7478j1.mo32309f0();
                        c7624j.f29734n = strMo32309f0 != null ? strMo32309f0 : "";
                        break;
                    case 4:
                        Integer numMo32304Q2 = interfaceC7478j1.mo32304Q();
                        c7624j.f29737q = numMo32304Q2 != null ? numMo32304Q2.intValue() : 0;
                        break;
                    case 5:
                        Integer numMo32304Q3 = interfaceC7478j1.mo32304Q();
                        c7624j.f29741u = numMo32304Q3 != null ? numMo32304Q3.intValue() : 0;
                        break;
                    case 6:
                        Integer numMo32304Q4 = interfaceC7478j1.mo32304Q();
                        c7624j.f29740t = numMo32304Q4 != null ? numMo32304Q4.intValue() : 0;
                        break;
                    case 7:
                        Long lMo32305V = interfaceC7478j1.mo32305V();
                        c7624j.f29731e = lMo32305V == null ? 0L : lMo32305V.longValue();
                        break;
                    case 8:
                        Integer numMo32304Q5 = interfaceC7478j1.mo32304Q();
                        c7624j.f29736p = numMo32304Q5 != null ? numMo32304Q5.intValue() : 0;
                        break;
                    case 9:
                        Integer numMo32304Q6 = interfaceC7478j1.mo32304Q();
                        c7624j.f29739s = numMo32304Q6 != null ? numMo32304Q6.intValue() : 0;
                        break;
                    case 10:
                        String strMo32309f1 = interfaceC7478j1.mo32309f0();
                        c7624j.f29733i = strMo32309f1 != null ? strMo32309f1 : "";
                        break;
                    case 11:
                        String strMo32309f2 = interfaceC7478j1.mo32309f0();
                        c7624j.f29738r = strMo32309f2 != null ? strMo32309f2 : "";
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            c7624j.m33233B(concurrentHashMap);
            interfaceC7478j1.mo32314q();
        }

        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7624j mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7624j c7624j = new C7624j();
            AbstractC7616b.a aVar = new AbstractC7616b.a();
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) {
                    m33244c(c7624j, interfaceC7478j1, iLogger);
                } else if (!aVar.m33141a(c7624j, strMo32320z0, interfaceC7478j1, iLogger)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                }
            }
            c7624j.m33237F(map);
            interfaceC7478j1.mo32314q();
            return c7624j;
        }
    }

    public C7624j() {
        super(EnumC7617c.Custom);
        this.f29733i = "h264";
        this.f29734n = "mp4";
        this.f29738r = "constant";
        this.f29729c = "video";
    }

    /* JADX INFO: renamed from: t */
    private void m33230t(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("tag").mo32388c(this.f29729c);
        interfaceC7484k1.mo32397l("payload");
        m33231u(interfaceC7484k1, iLogger);
        Map map = this.f29744x;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29744x.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: u */
    private void m33231u(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("segmentId").mo32386a(this.f29730d);
        interfaceC7484k1.mo32397l("size").mo32386a(this.f29731e);
        interfaceC7484k1.mo32397l("duration").mo32386a(this.f29732f);
        interfaceC7484k1.mo32397l("encoding").mo32388c(this.f29733i);
        interfaceC7484k1.mo32397l("container").mo32388c(this.f29734n);
        interfaceC7484k1.mo32397l("height").mo32386a(this.f29735o);
        interfaceC7484k1.mo32397l("width").mo32386a(this.f29736p);
        interfaceC7484k1.mo32397l("frameCount").mo32386a(this.f29737q);
        interfaceC7484k1.mo32397l("frameRate").mo32386a(this.f29739s);
        interfaceC7484k1.mo32397l("frameRateType").mo32388c(this.f29738r);
        interfaceC7484k1.mo32397l("left").mo32386a(this.f29740t);
        interfaceC7484k1.mo32397l("top").mo32386a(this.f29741u);
        Map map = this.f29743w;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29743w.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: A */
    public void m33232A(int i10) {
        this.f29740t = i10;
    }

    /* JADX INFO: renamed from: B */
    public void m33233B(Map map) {
        this.f29743w = map;
    }

    /* JADX INFO: renamed from: C */
    public void m33234C(int i10) {
        this.f29730d = i10;
    }

    /* JADX INFO: renamed from: D */
    public void m33235D(long j10) {
        this.f29731e = j10;
    }

    /* JADX INFO: renamed from: E */
    public void m33236E(int i10) {
        this.f29741u = i10;
    }

    /* JADX INFO: renamed from: F */
    public void m33237F(Map map) {
        this.f29742v = map;
    }

    /* JADX INFO: renamed from: G */
    public void m33238G(int i10) {
        this.f29736p = i10;
    }

    @Override // io.sentry.rrweb.AbstractC7616b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7624j.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        C7624j c7624j = (C7624j) obj;
        return this.f29730d == c7624j.f29730d && this.f29731e == c7624j.f29731e && this.f29732f == c7624j.f29732f && this.f29735o == c7624j.f29735o && this.f29736p == c7624j.f29736p && this.f29737q == c7624j.f29737q && this.f29739s == c7624j.f29739s && this.f29740t == c7624j.f29740t && this.f29741u == c7624j.f29741u && AbstractC7706w.m33456a(this.f29729c, c7624j.f29729c) && AbstractC7706w.m33456a(this.f29733i, c7624j.f29733i) && AbstractC7706w.m33456a(this.f29734n, c7624j.f29734n) && AbstractC7706w.m33456a(this.f29738r, c7624j.f29738r);
    }

    @Override // io.sentry.rrweb.AbstractC7616b
    public int hashCode() {
        return AbstractC7706w.m33457b(Integer.valueOf(super.hashCode()), this.f29729c, Integer.valueOf(this.f29730d), Long.valueOf(this.f29731e), Long.valueOf(this.f29732f), this.f29733i, this.f29734n, Integer.valueOf(this.f29735o), Integer.valueOf(this.f29736p), Integer.valueOf(this.f29737q), this.f29738r, Integer.valueOf(this.f29739s), Integer.valueOf(this.f29740t), Integer.valueOf(this.f29741u));
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        new AbstractC7616b.b().m33142a(this, interfaceC7484k1, iLogger);
        interfaceC7484k1.mo32397l(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
        m33230t(interfaceC7484k1, iLogger);
        Map map = this.f29742v;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29742v.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    /* JADX INFO: renamed from: v */
    public void m33239v(Map map) {
        this.f29744x = map;
    }

    /* JADX INFO: renamed from: w */
    public void m33240w(long j10) {
        this.f29732f = j10;
    }

    /* JADX INFO: renamed from: x */
    public void m33241x(int i10) {
        this.f29737q = i10;
    }

    /* JADX INFO: renamed from: y */
    public void m33242y(int i10) {
        this.f29739s = i10;
    }

    /* JADX INFO: renamed from: z */
    public void m33243z(int i10) {
        this.f29735o = i10;
    }
}
