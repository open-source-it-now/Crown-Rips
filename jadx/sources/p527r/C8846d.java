package p527r;

import java.util.Arrays;
import java.util.HashMap;
import p564u.C9077d;
import p564u.C9078e;

/* JADX INFO: renamed from: r.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8846d {

    /* JADX INFO: renamed from: r */
    public static boolean f33061r = false;

    /* JADX INFO: renamed from: s */
    public static boolean f33062s = true;

    /* JADX INFO: renamed from: t */
    public static boolean f33063t = true;

    /* JADX INFO: renamed from: u */
    public static boolean f33064u = true;

    /* JADX INFO: renamed from: v */
    public static boolean f33065v = false;

    /* JADX INFO: renamed from: w */
    private static int f33066w = 1000;

    /* JADX INFO: renamed from: x */
    public static long f33067x;

    /* JADX INFO: renamed from: y */
    public static long f33068y;

    /* JADX INFO: renamed from: d */
    private a f33072d;

    /* JADX INFO: renamed from: g */
    C8844b[] f33075g;

    /* JADX INFO: renamed from: n */
    final C8845c f33082n;

    /* JADX INFO: renamed from: q */
    private a f33085q;

    /* JADX INFO: renamed from: a */
    public boolean f33069a = false;

    /* JADX INFO: renamed from: b */
    int f33070b = 0;

    /* JADX INFO: renamed from: c */
    private HashMap f33071c = null;

    /* JADX INFO: renamed from: e */
    private int f33073e = 32;

    /* JADX INFO: renamed from: f */
    private int f33074f = 32;

    /* JADX INFO: renamed from: h */
    public boolean f33076h = false;

    /* JADX INFO: renamed from: i */
    public boolean f33077i = false;

    /* JADX INFO: renamed from: j */
    private boolean[] f33078j = new boolean[32];

    /* JADX INFO: renamed from: k */
    int f33079k = 1;

    /* JADX INFO: renamed from: l */
    int f33080l = 0;

    /* JADX INFO: renamed from: m */
    private int f33081m = 32;

    /* JADX INFO: renamed from: o */
    private C8851i[] f33083o = new C8851i[f33066w];

    /* JADX INFO: renamed from: p */
    private int f33084p = 0;

    /* JADX INFO: renamed from: r.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo37783a(a aVar);

        /* JADX INFO: renamed from: b */
        void mo37784b(C8851i c8851i);

        /* JADX INFO: renamed from: c */
        C8851i mo37785c(C8846d c8846d, boolean[] zArr);

        void clear();

        C8851i getKey();

        boolean isEmpty();
    }

    /* JADX INFO: renamed from: r.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends C8844b {
        public b(C8845c c8845c) {
            this.f33055e = new C8852j(this, c8845c);
        }
    }

    public C8846d() {
        this.f33075g = null;
        this.f33075g = new C8844b[32];
        m37808C();
        C8845c c8845c = new C8845c();
        this.f33082n = c8845c;
        this.f33072d = new C8850h(c8845c);
        if (f33065v) {
            this.f33085q = new b(c8845c);
        } else {
            this.f33085q = new C8844b(c8845c);
        }
    }

    /* JADX INFO: renamed from: B */
    private final int m37807B(a aVar, boolean z10) {
        for (int i10 = 0; i10 < this.f33079k; i10++) {
            this.f33078j[i10] = false;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            i11++;
            if (i11 < this.f33079k * 2) {
                if (aVar.getKey() != null) {
                    this.f33078j[aVar.getKey().f33102c] = true;
                }
                C8851i c8851iMo37785c = aVar.mo37785c(this, this.f33078j);
                if (c8851iMo37785c != null) {
                    boolean[] zArr = this.f33078j;
                    int i12 = c8851iMo37785c.f33102c;
                    if (!zArr[i12]) {
                        zArr[i12] = true;
                    }
                }
                if (c8851iMo37785c != null) {
                    float f10 = Float.MAX_VALUE;
                    int i13 = -1;
                    for (int i14 = 0; i14 < this.f33080l; i14++) {
                        C8844b c8844b = this.f33075g[i14];
                        if (c8844b.f33051a.f33109p != C8851i.a.UNRESTRICTED && !c8844b.f33056f && c8844b.m37802t(c8851iMo37785c)) {
                            float fMo37772g = c8844b.f33055e.mo37772g(c8851iMo37785c);
                            if (fMo37772g < 0.0f) {
                                float f11 = (-c8844b.f33052b) / fMo37772g;
                                if (f11 < f10) {
                                    i13 = i14;
                                    f10 = f11;
                                }
                            }
                        }
                    }
                    if (i13 > -1) {
                        C8844b c8844b2 = this.f33075g[i13];
                        c8844b2.f33051a.f33103d = -1;
                        c8844b2.m37804x(c8851iMo37785c);
                        C8851i c8851i = c8844b2.f33051a;
                        c8851i.f33103d = i13;
                        c8851i.m37856j(this, c8844b2);
                    }
                } else {
                    z11 = true;
                }
            }
            return i11;
        }
        return i11;
    }

    /* JADX INFO: renamed from: C */
    private void m37808C() {
        int i10 = 0;
        if (f33065v) {
            while (i10 < this.f33080l) {
                C8844b c8844b = this.f33075g[i10];
                if (c8844b != null) {
                    this.f33082n.f33057a.mo37837a(c8844b);
                }
                this.f33075g[i10] = null;
                i10++;
            }
            return;
        }
        while (i10 < this.f33080l) {
            C8844b c8844b2 = this.f33075g[i10];
            if (c8844b2 != null) {
                this.f33082n.f33058b.mo37837a(c8844b2);
            }
            this.f33075g[i10] = null;
            i10++;
        }
    }

    /* JADX INFO: renamed from: a */
    private C8851i m37809a(C8851i.a aVar, String str) {
        C8851i c8851i = (C8851i) this.f33082n.f33059c.mo37838b();
        if (c8851i == null) {
            c8851i = new C8851i(aVar, str);
            c8851i.m37855h(aVar, str);
        } else {
            c8851i.m37853e();
            c8851i.m37855h(aVar, str);
        }
        int i10 = this.f33084p;
        int i11 = f33066w;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            f33066w = i12;
            this.f33083o = (C8851i[]) Arrays.copyOf(this.f33083o, i12);
        }
        C8851i[] c8851iArr = this.f33083o;
        int i13 = this.f33084p;
        this.f33084p = i13 + 1;
        c8851iArr[i13] = c8851i;
        return c8851i;
    }

    /* JADX INFO: renamed from: l */
    private final void m37810l(C8844b c8844b) {
        int i10;
        if (f33063t && c8844b.f33056f) {
            c8844b.f33051a.m37854f(this, c8844b.f33052b);
        } else {
            C8844b[] c8844bArr = this.f33075g;
            int i11 = this.f33080l;
            c8844bArr[i11] = c8844b;
            C8851i c8851i = c8844b.f33051a;
            c8851i.f33103d = i11;
            this.f33080l = i11 + 1;
            c8851i.m37856j(this, c8844b);
        }
        if (f33063t && this.f33069a) {
            int i12 = 0;
            while (i12 < this.f33080l) {
                if (this.f33075g[i12] == null) {
                    System.out.println("WTF");
                }
                C8844b c8844b2 = this.f33075g[i12];
                if (c8844b2 != null && c8844b2.f33056f) {
                    c8844b2.f33051a.m37854f(this, c8844b2.f33052b);
                    if (f33065v) {
                        this.f33082n.f33057a.mo37837a(c8844b2);
                    } else {
                        this.f33082n.f33058b.mo37837a(c8844b2);
                    }
                    this.f33075g[i12] = null;
                    int i13 = i12 + 1;
                    int i14 = i13;
                    while (true) {
                        i10 = this.f33080l;
                        if (i13 >= i10) {
                            break;
                        }
                        C8844b[] c8844bArr2 = this.f33075g;
                        int i15 = i13 - 1;
                        C8844b c8844b3 = c8844bArr2[i13];
                        c8844bArr2[i15] = c8844b3;
                        C8851i c8851i2 = c8844b3.f33051a;
                        if (c8851i2.f33103d == i13) {
                            c8851i2.f33103d = i15;
                        }
                        i14 = i13;
                        i13++;
                    }
                    if (i14 < i10) {
                        this.f33075g[i14] = null;
                    }
                    this.f33080l = i10 - 1;
                    i12--;
                }
                i12++;
            }
            this.f33069a = false;
        }
    }

    /* JADX INFO: renamed from: n */
    private void m37811n() {
        for (int i10 = 0; i10 < this.f33080l; i10++) {
            C8844b c8844b = this.f33075g[i10];
            c8844b.f33051a.f33105f = c8844b.f33052b;
        }
    }

    /* JADX INFO: renamed from: s */
    public static C8844b m37812s(C8846d c8846d, C8851i c8851i, C8851i c8851i2, float f10) {
        return c8846d.m37832r().m37792j(c8851i, c8851i2, f10);
    }

    /* JADX INFO: renamed from: u */
    private int m37813u(a aVar) {
        float f10;
        for (int i10 = 0; i10 < this.f33080l; i10++) {
            C8844b c8844b = this.f33075g[i10];
            if (c8844b.f33051a.f33109p != C8851i.a.UNRESTRICTED) {
                float f11 = 0.0f;
                if (c8844b.f33052b < 0.0f) {
                    boolean z10 = false;
                    int i11 = 0;
                    while (!z10) {
                        i11++;
                        float f12 = Float.MAX_VALUE;
                        int i12 = 0;
                        int i13 = -1;
                        int i14 = -1;
                        int i15 = 0;
                        while (true) {
                            if (i12 >= this.f33080l) {
                                break;
                            }
                            C8844b c8844b2 = this.f33075g[i12];
                            if (c8844b2.f33051a.f33109p == C8851i.a.UNRESTRICTED || c8844b2.f33056f || c8844b2.f33052b >= f11) {
                                f10 = f11;
                            } else if (f33064u) {
                                int iMo37767b = c8844b2.f33055e.mo37767b();
                                int i16 = 0;
                                while (i16 < iMo37767b) {
                                    C8851i c8851iMo37768c = c8844b2.f33055e.mo37768c(i16);
                                    float fMo37772g = c8844b2.f33055e.mo37772g(c8851iMo37768c);
                                    if (fMo37772g > f11) {
                                        for (int i17 = 0; i17 < 9; i17++) {
                                            float f13 = c8851iMo37768c.f33107n[i17] / fMo37772g;
                                            if ((f13 < f12 && i17 == i15) || i17 > i15) {
                                                i15 = i17;
                                                i14 = c8851iMo37768c.f33102c;
                                                i13 = i12;
                                                f12 = f13;
                                            }
                                        }
                                    }
                                    i16++;
                                    f11 = f11;
                                }
                                f10 = f11;
                            } else {
                                f10 = f11;
                                for (int i18 = 1; i18 < this.f33079k; i18++) {
                                    C8851i c8851i = this.f33082n.f33060d[i18];
                                    float fMo37772g2 = c8844b2.f33055e.mo37772g(c8851i);
                                    if (fMo37772g2 > f10) {
                                        for (int i19 = 0; i19 < 9; i19++) {
                                            float f14 = c8851i.f33107n[i19] / fMo37772g2;
                                            if ((f14 < f12 && i19 == i15) || i19 > i15) {
                                                i15 = i19;
                                                i13 = i12;
                                                i14 = i18;
                                                f12 = f14;
                                            }
                                        }
                                    }
                                }
                            }
                            i12++;
                            f11 = f10;
                        }
                        float f15 = f11;
                        if (i13 != -1) {
                            C8844b c8844b3 = this.f33075g[i13];
                            c8844b3.f33051a.f33103d = -1;
                            c8844b3.m37804x(this.f33082n.f33060d[i14]);
                            C8851i c8851i2 = c8844b3.f33051a;
                            c8851i2.f33103d = i13;
                            c8851i2.m37856j(this, c8844b3);
                        } else {
                            z10 = true;
                        }
                        if (i11 > this.f33079k / 2) {
                            z10 = true;
                        }
                        f11 = f15;
                    }
                    return i11;
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: w */
    public static AbstractC8847e m37814w() {
        return null;
    }

    /* JADX INFO: renamed from: y */
    private void m37815y() {
        int i10 = this.f33073e * 2;
        this.f33073e = i10;
        this.f33075g = (C8844b[]) Arrays.copyOf(this.f33075g, i10);
        C8845c c8845c = this.f33082n;
        c8845c.f33060d = (C8851i[]) Arrays.copyOf(c8845c.f33060d, this.f33073e);
        int i11 = this.f33073e;
        this.f33078j = new boolean[i11];
        this.f33074f = i11;
        this.f33081m = i11;
    }

    /* JADX INFO: renamed from: A */
    void m37816A(a aVar) {
        m37813u(aVar);
        m37807B(aVar, false);
        m37811n();
    }

    /* JADX INFO: renamed from: D */
    public void m37817D() {
        C8845c c8845c;
        int i10 = 0;
        while (true) {
            c8845c = this.f33082n;
            C8851i[] c8851iArr = c8845c.f33060d;
            if (i10 >= c8851iArr.length) {
                break;
            }
            C8851i c8851i = c8851iArr[i10];
            if (c8851i != null) {
                c8851i.m37853e();
            }
            i10++;
        }
        c8845c.f33059c.mo37839c(this.f33083o, this.f33084p);
        this.f33084p = 0;
        Arrays.fill(this.f33082n.f33060d, (Object) null);
        HashMap map = this.f33071c;
        if (map != null) {
            map.clear();
        }
        this.f33070b = 0;
        this.f33072d.clear();
        this.f33079k = 1;
        for (int i11 = 0; i11 < this.f33080l; i11++) {
            C8844b c8844b = this.f33075g[i11];
            if (c8844b != null) {
                c8844b.f33053c = false;
            }
        }
        m37808C();
        this.f33080l = 0;
        if (f33065v) {
            this.f33085q = new b(this.f33082n);
        } else {
            this.f33085q = new C8844b(this.f33082n);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m37818b(C9078e c9078e, C9078e c9078e2, float f10, int i10) {
        C9077d.b bVar = C9077d.b.LEFT;
        C8851i c8851iM37831q = m37831q(c9078e.mo38954o(bVar));
        C9077d.b bVar2 = C9077d.b.TOP;
        C8851i c8851iM37831q2 = m37831q(c9078e.mo38954o(bVar2));
        C9077d.b bVar3 = C9077d.b.RIGHT;
        C8851i c8851iM37831q3 = m37831q(c9078e.mo38954o(bVar3));
        C9077d.b bVar4 = C9077d.b.BOTTOM;
        C8851i c8851iM37831q4 = m37831q(c9078e.mo38954o(bVar4));
        C8851i c8851iM37831q5 = m37831q(c9078e2.mo38954o(bVar));
        C8851i c8851iM37831q6 = m37831q(c9078e2.mo38954o(bVar2));
        C8851i c8851iM37831q7 = m37831q(c9078e2.mo38954o(bVar3));
        C8851i c8851iM37831q8 = m37831q(c9078e2.mo38954o(bVar4));
        C8844b c8844bM37832r = m37832r();
        double d10 = f10;
        double d11 = i10;
        c8844bM37832r.m37799q(c8851iM37831q2, c8851iM37831q4, c8851iM37831q6, c8851iM37831q8, (float) (Math.sin(d10) * d11));
        m37820d(c8844bM37832r);
        C8844b c8844bM37832r2 = m37832r();
        c8844bM37832r2.m37799q(c8851iM37831q, c8851iM37831q3, c8851iM37831q5, c8851iM37831q7, (float) (Math.cos(d10) * d11));
        m37820d(c8844bM37832r2);
    }

    /* JADX INFO: renamed from: c */
    public void m37819c(C8851i c8851i, C8851i c8851i2, int i10, float f10, C8851i c8851i3, C8851i c8851i4, int i11, int i12) {
        C8844b c8844bM37832r = m37832r();
        c8844bM37832r.m37790h(c8851i, c8851i2, i10, f10, c8851i3, c8851i4, i11);
        if (i12 != 8) {
            c8844bM37832r.m37786d(this, i12);
        }
        m37820d(c8844bM37832r);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c  */
    /* JADX INFO: renamed from: d */
    public void m37820d(C8844b c8844b) {
        C8851i c8851iM37803v;
        if (c8844b == null) {
            return;
        }
        boolean z10 = true;
        if (this.f33080l + 1 >= this.f33081m || this.f33079k + 1 >= this.f33074f) {
            m37815y();
        }
        boolean z11 = false;
        if (!c8844b.f33056f) {
            c8844b.m37782D(this);
            if (c8844b.isEmpty()) {
                return;
            }
            c8844b.m37800r();
            if (c8844b.m37788f(this)) {
                C8851i c8851iM37830p = m37830p();
                c8844b.f33051a = c8851iM37830p;
                int i10 = this.f33080l;
                m37810l(c8844b);
                if (this.f33080l == i10 + 1) {
                    this.f33085q.mo37783a(c8844b);
                    m37807B(this.f33085q, true);
                    if (c8851iM37830p.f33103d == -1) {
                        if (c8844b.f33051a == c8851iM37830p && (c8851iM37803v = c8844b.m37803v(c8851iM37830p)) != null) {
                            c8844b.m37804x(c8851iM37803v);
                        }
                        if (!c8844b.f33056f) {
                            c8844b.f33051a.m37856j(this, c8844b);
                        }
                        if (f33065v) {
                            this.f33082n.f33057a.mo37837a(c8844b);
                        } else {
                            this.f33082n.f33058b.mo37837a(c8844b);
                        }
                        this.f33080l--;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (!c8844b.m37801s()) {
                return;
            } else {
                z11 = z10;
            }
        }
        if (z11) {
            return;
        }
        m37810l(c8844b);
    }

    /* JADX INFO: renamed from: e */
    public C8844b m37821e(C8851i c8851i, C8851i c8851i2, int i10, int i11) {
        if (f33062s && i11 == 8 && c8851i2.f33106i && c8851i.f33103d == -1) {
            c8851i.m37854f(this, c8851i2.f33105f + i10);
            return null;
        }
        C8844b c8844bM37832r = m37832r();
        c8844bM37832r.m37796n(c8851i, c8851i2, i10);
        if (i11 != 8) {
            c8844bM37832r.m37786d(this, i11);
        }
        m37820d(c8844bM37832r);
        return c8844bM37832r;
    }

    /* JADX INFO: renamed from: f */
    public void m37822f(C8851i c8851i, int i10) {
        if (f33062s && c8851i.f33103d == -1) {
            float f10 = i10;
            c8851i.m37854f(this, f10);
            for (int i11 = 0; i11 < this.f33070b + 1; i11++) {
                C8851i c8851i2 = this.f33082n.f33060d[i11];
                if (c8851i2 != null && c8851i2.f33113t && c8851i2.f33114u == c8851i.f33102c) {
                    c8851i2.m37854f(this, c8851i2.f33115v + f10);
                }
            }
            return;
        }
        int i12 = c8851i.f33103d;
        if (i12 == -1) {
            C8844b c8844bM37832r = m37832r();
            c8844bM37832r.m37791i(c8851i, i10);
            m37820d(c8844bM37832r);
            return;
        }
        C8844b c8844b = this.f33075g[i12];
        if (c8844b.f33056f) {
            c8844b.f33052b = i10;
            return;
        }
        if (c8844b.f33055e.mo37767b() == 0) {
            c8844b.f33056f = true;
            c8844b.f33052b = i10;
        } else {
            C8844b c8844bM37832r2 = m37832r();
            c8844bM37832r2.m37795m(c8851i, i10);
            m37820d(c8844bM37832r2);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m37823g(C8851i c8851i, C8851i c8851i2, int i10, boolean z10) {
        C8844b c8844bM37832r = m37832r();
        C8851i c8851iM37833t = m37833t();
        c8851iM37833t.f33104e = 0;
        c8844bM37832r.m37797o(c8851i, c8851i2, c8851iM37833t, i10);
        m37820d(c8844bM37832r);
    }

    /* JADX INFO: renamed from: h */
    public void m37824h(C8851i c8851i, C8851i c8851i2, int i10, int i11) {
        C8844b c8844bM37832r = m37832r();
        C8851i c8851iM37833t = m37833t();
        c8851iM37833t.f33104e = 0;
        c8844bM37832r.m37797o(c8851i, c8851i2, c8851iM37833t, i10);
        if (i11 != 8) {
            m37828m(c8844bM37832r, (int) (c8844bM37832r.f33055e.mo37772g(c8851iM37833t) * (-1.0f)), i11);
        }
        m37820d(c8844bM37832r);
    }

    /* JADX INFO: renamed from: i */
    public void m37825i(C8851i c8851i, C8851i c8851i2, int i10, boolean z10) {
        C8844b c8844bM37832r = m37832r();
        C8851i c8851iM37833t = m37833t();
        c8851iM37833t.f33104e = 0;
        c8844bM37832r.m37798p(c8851i, c8851i2, c8851iM37833t, i10);
        m37820d(c8844bM37832r);
    }

    /* JADX INFO: renamed from: j */
    public void m37826j(C8851i c8851i, C8851i c8851i2, int i10, int i11) {
        C8844b c8844bM37832r = m37832r();
        C8851i c8851iM37833t = m37833t();
        c8851iM37833t.f33104e = 0;
        c8844bM37832r.m37798p(c8851i, c8851i2, c8851iM37833t, i10);
        if (i11 != 8) {
            m37828m(c8844bM37832r, (int) (c8844bM37832r.f33055e.mo37772g(c8851iM37833t) * (-1.0f)), i11);
        }
        m37820d(c8844bM37832r);
    }

    /* JADX INFO: renamed from: k */
    public void m37827k(C8851i c8851i, C8851i c8851i2, C8851i c8851i3, C8851i c8851i4, float f10, int i10) {
        C8844b c8844bM37832r = m37832r();
        c8844bM37832r.m37793k(c8851i, c8851i2, c8851i3, c8851i4, f10);
        if (i10 != 8) {
            c8844bM37832r.m37786d(this, i10);
        }
        m37820d(c8844bM37832r);
    }

    /* JADX INFO: renamed from: m */
    void m37828m(C8844b c8844b, int i10, int i11) {
        c8844b.m37787e(m37829o(i11, null), i10);
    }

    /* JADX INFO: renamed from: o */
    public C8851i m37829o(int i10, String str) {
        if (this.f33079k + 1 >= this.f33074f) {
            m37815y();
        }
        C8851i c8851iM37809a = m37809a(C8851i.a.ERROR, str);
        int i11 = this.f33070b + 1;
        this.f33070b = i11;
        this.f33079k++;
        c8851iM37809a.f33102c = i11;
        c8851iM37809a.f33104e = i10;
        this.f33082n.f33060d[i11] = c8851iM37809a;
        this.f33072d.mo37784b(c8851iM37809a);
        return c8851iM37809a;
    }

    /* JADX INFO: renamed from: p */
    public C8851i m37830p() {
        if (this.f33079k + 1 >= this.f33074f) {
            m37815y();
        }
        C8851i c8851iM37809a = m37809a(C8851i.a.SLACK, null);
        int i10 = this.f33070b + 1;
        this.f33070b = i10;
        this.f33079k++;
        c8851iM37809a.f33102c = i10;
        this.f33082n.f33060d[i10] = c8851iM37809a;
        return c8851iM37809a;
    }

    /* JADX INFO: renamed from: q */
    public C8851i m37831q(Object obj) {
        C8851i c8851iM38857i = null;
        if (obj == null) {
            return null;
        }
        if (this.f33079k + 1 >= this.f33074f) {
            m37815y();
        }
        if (obj instanceof C9077d) {
            C9077d c9077d = (C9077d) obj;
            c8851iM38857i = c9077d.m38857i();
            if (c8851iM38857i == null) {
                c9077d.m38867s(this.f33082n);
                c8851iM38857i = c9077d.m38857i();
            }
            int i10 = c8851iM38857i.f33102c;
            if (i10 != -1 && i10 <= this.f33070b && this.f33082n.f33060d[i10] != null) {
                return c8851iM38857i;
            }
            if (i10 != -1) {
                c8851iM38857i.m37853e();
            }
            int i11 = this.f33070b + 1;
            this.f33070b = i11;
            this.f33079k++;
            c8851iM38857i.f33102c = i11;
            c8851iM38857i.f33109p = C8851i.a.UNRESTRICTED;
            this.f33082n.f33060d[i11] = c8851iM38857i;
        }
        return c8851iM38857i;
    }

    /* JADX INFO: renamed from: r */
    public C8844b m37832r() {
        C8844b c8844b;
        if (f33065v) {
            c8844b = (C8844b) this.f33082n.f33057a.mo37838b();
            if (c8844b == null) {
                c8844b = new b(this.f33082n);
                f33068y++;
            } else {
                c8844b.m37805y();
            }
        } else {
            c8844b = (C8844b) this.f33082n.f33058b.mo37838b();
            if (c8844b == null) {
                c8844b = new C8844b(this.f33082n);
                f33067x++;
            } else {
                c8844b.m37805y();
            }
        }
        C8851i.m37849c();
        return c8844b;
    }

    /* JADX INFO: renamed from: t */
    public C8851i m37833t() {
        if (this.f33079k + 1 >= this.f33074f) {
            m37815y();
        }
        C8851i c8851iM37809a = m37809a(C8851i.a.SLACK, null);
        int i10 = this.f33070b + 1;
        this.f33070b = i10;
        this.f33079k++;
        c8851iM37809a.f33102c = i10;
        this.f33082n.f33060d[i10] = c8851iM37809a;
        return c8851iM37809a;
    }

    /* JADX INFO: renamed from: v */
    public C8845c m37834v() {
        return this.f33082n;
    }

    /* JADX INFO: renamed from: x */
    public int m37835x(Object obj) {
        C8851i c8851iM38857i = ((C9077d) obj).m38857i();
        if (c8851iM38857i != null) {
            return (int) (c8851iM38857i.f33105f + 0.5f);
        }
        return 0;
    }

    /* JADX INFO: renamed from: z */
    public void m37836z() {
        if (this.f33072d.isEmpty()) {
            m37811n();
            return;
        }
        if (!this.f33076h && !this.f33077i) {
            m37816A(this.f33072d);
            return;
        }
        for (int i10 = 0; i10 < this.f33080l; i10++) {
            if (!this.f33075g[i10].f33056f) {
                m37816A(this.f33072d);
                return;
            }
        }
        m37811n();
    }
}
