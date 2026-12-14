package p527r;

import java.util.ArrayList;

/* JADX INFO: renamed from: r.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8844b implements C8846d.a {

    /* JADX INFO: renamed from: e */
    public a f33055e;

    /* JADX INFO: renamed from: a */
    C8851i f33051a = null;

    /* JADX INFO: renamed from: b */
    float f33052b = 0.0f;

    /* JADX INFO: renamed from: c */
    boolean f33053c = false;

    /* JADX INFO: renamed from: d */
    ArrayList f33054d = new ArrayList();

    /* JADX INFO: renamed from: f */
    boolean f33056f = false;

    /* JADX INFO: renamed from: r.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        float mo37766a(C8844b c8844b, boolean z10);

        /* JADX INFO: renamed from: b */
        int mo37767b();

        /* JADX INFO: renamed from: c */
        C8851i mo37768c(int i10);

        void clear();

        /* JADX INFO: renamed from: d */
        void mo37769d();

        /* JADX INFO: renamed from: e */
        float mo37770e(int i10);

        /* JADX INFO: renamed from: f */
        boolean mo37771f(C8851i c8851i);

        /* JADX INFO: renamed from: g */
        float mo37772g(C8851i c8851i);

        /* JADX INFO: renamed from: h */
        void mo37773h(C8851i c8851i, float f10);

        /* JADX INFO: renamed from: i */
        float mo37774i(C8851i c8851i, boolean z10);

        /* JADX INFO: renamed from: j */
        void mo37775j(C8851i c8851i, float f10, boolean z10);

        /* JADX INFO: renamed from: k */
        void mo37776k(float f10);
    }

    public C8844b() {
    }

    /* JADX INFO: renamed from: u */
    private boolean m37777u(C8851i c8851i, C8846d c8846d) {
        return c8851i.f33112s <= 1;
    }

    /* JADX INFO: renamed from: w */
    private C8851i m37778w(boolean[] zArr, C8851i c8851i) {
        C8851i.a aVar;
        int iMo37767b = this.f33055e.mo37767b();
        C8851i c8851i2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < iMo37767b; i10++) {
            float fMo37770e = this.f33055e.mo37770e(i10);
            if (fMo37770e < 0.0f) {
                C8851i c8851iMo37768c = this.f33055e.mo37768c(i10);
                if ((zArr == null || !zArr[c8851iMo37768c.f33102c]) && c8851iMo37768c != c8851i && (((aVar = c8851iMo37768c.f33109p) == C8851i.a.SLACK || aVar == C8851i.a.ERROR) && fMo37770e < f10)) {
                    f10 = fMo37770e;
                    c8851i2 = c8851iMo37768c;
                }
            }
        }
        return c8851i2;
    }

    /* JADX INFO: renamed from: A */
    public void m37779A(C8846d c8846d, C8851i c8851i, boolean z10) {
        if (c8851i == null || !c8851i.f33106i) {
            return;
        }
        this.f33052b += c8851i.f33105f * this.f33055e.mo37772g(c8851i);
        this.f33055e.mo37774i(c8851i, z10);
        if (z10) {
            c8851i.m37852d(this);
        }
        if (C8846d.f33063t && this.f33055e.mo37767b() == 0) {
            this.f33056f = true;
            c8846d.f33069a = true;
        }
    }

    /* JADX INFO: renamed from: B */
    public void mo37780B(C8846d c8846d, C8844b c8844b, boolean z10) {
        this.f33052b += c8844b.f33052b * this.f33055e.mo37766a(c8844b, z10);
        if (z10) {
            c8844b.f33051a.m37852d(this);
        }
        if (C8846d.f33063t && this.f33051a != null && this.f33055e.mo37767b() == 0) {
            this.f33056f = true;
            c8846d.f33069a = true;
        }
    }

    /* JADX INFO: renamed from: C */
    public void m37781C(C8846d c8846d, C8851i c8851i, boolean z10) {
        if (c8851i == null || !c8851i.f33113t) {
            return;
        }
        float fMo37772g = this.f33055e.mo37772g(c8851i);
        this.f33052b += c8851i.f33115v * fMo37772g;
        this.f33055e.mo37774i(c8851i, z10);
        if (z10) {
            c8851i.m37852d(this);
        }
        this.f33055e.mo37775j(c8846d.f33082n.f33060d[c8851i.f33114u], fMo37772g, z10);
        if (C8846d.f33063t && this.f33055e.mo37767b() == 0) {
            this.f33056f = true;
            c8846d.f33069a = true;
        }
    }

    /* JADX INFO: renamed from: D */
    public void m37782D(C8846d c8846d) {
        if (c8846d.f33075g.length == 0) {
            return;
        }
        boolean z10 = false;
        while (!z10) {
            int iMo37767b = this.f33055e.mo37767b();
            for (int i10 = 0; i10 < iMo37767b; i10++) {
                C8851i c8851iMo37768c = this.f33055e.mo37768c(i10);
                if (c8851iMo37768c.f33103d != -1 || c8851iMo37768c.f33106i || c8851iMo37768c.f33113t) {
                    this.f33054d.add(c8851iMo37768c);
                }
            }
            int size = this.f33054d.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    C8851i c8851i = (C8851i) this.f33054d.get(i11);
                    if (c8851i.f33106i) {
                        m37779A(c8846d, c8851i, true);
                    } else if (c8851i.f33113t) {
                        m37781C(c8846d, c8851i, true);
                    } else {
                        mo37780B(c8846d, c8846d.f33075g[c8851i.f33103d], true);
                    }
                }
                this.f33054d.clear();
            } else {
                z10 = true;
            }
        }
        if (C8846d.f33063t && this.f33051a != null && this.f33055e.mo37767b() == 0) {
            this.f33056f = true;
            c8846d.f33069a = true;
        }
    }

    @Override // p527r.C8846d.a
    /* JADX INFO: renamed from: a */
    public void mo37783a(C8846d.a aVar) {
        if (aVar instanceof C8844b) {
            C8844b c8844b = (C8844b) aVar;
            this.f33051a = null;
            this.f33055e.clear();
            for (int i10 = 0; i10 < c8844b.f33055e.mo37767b(); i10++) {
                this.f33055e.mo37775j(c8844b.f33055e.mo37768c(i10), c8844b.f33055e.mo37770e(i10), true);
            }
        }
    }

    @Override // p527r.C8846d.a
    /* JADX INFO: renamed from: b */
    public void mo37784b(C8851i c8851i) {
        int i10 = c8851i.f33104e;
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                f10 = 1000.0f;
            } else if (i10 == 3) {
                f10 = 1000000.0f;
            } else if (i10 == 4) {
                f10 = 1.0E9f;
            } else if (i10 == 5) {
                f10 = 1.0E12f;
            }
        }
        this.f33055e.mo37773h(c8851i, f10);
    }

    @Override // p527r.C8846d.a
    /* JADX INFO: renamed from: c */
    public C8851i mo37785c(C8846d c8846d, boolean[] zArr) {
        return m37778w(zArr, null);
    }

    @Override // p527r.C8846d.a
    public void clear() {
        this.f33055e.clear();
        this.f33051a = null;
        this.f33052b = 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public C8844b m37786d(C8846d c8846d, int i10) {
        this.f33055e.mo37773h(c8846d.m37829o(i10, "ep"), 1.0f);
        this.f33055e.mo37773h(c8846d.m37829o(i10, "em"), -1.0f);
        return this;
    }

    /* JADX INFO: renamed from: e */
    C8844b m37787e(C8851i c8851i, int i10) {
        this.f33055e.mo37773h(c8851i, i10);
        return this;
    }

    /* JADX INFO: renamed from: f */
    boolean m37788f(C8846d c8846d) {
        boolean z10;
        C8851i c8851iM37789g = m37789g(c8846d);
        if (c8851iM37789g == null) {
            z10 = true;
        } else {
            m37804x(c8851iM37789g);
            z10 = false;
        }
        if (this.f33055e.mo37767b() == 0) {
            this.f33056f = true;
        }
        return z10;
    }

    /* JADX INFO: renamed from: g */
    C8851i m37789g(C8846d c8846d) {
        int iMo37767b = this.f33055e.mo37767b();
        C8851i c8851i = null;
        float f10 = 0.0f;
        float f11 = 0.0f;
        boolean z10 = false;
        boolean z11 = false;
        C8851i c8851i2 = null;
        for (int i10 = 0; i10 < iMo37767b; i10++) {
            float fMo37770e = this.f33055e.mo37770e(i10);
            C8851i c8851iMo37768c = this.f33055e.mo37768c(i10);
            if (c8851iMo37768c.f33109p == C8851i.a.UNRESTRICTED) {
                if (c8851i == null || f10 > fMo37770e) {
                    boolean zM37777u = m37777u(c8851iMo37768c, c8846d);
                    z10 = zM37777u;
                    f10 = fMo37770e;
                    c8851i = c8851iMo37768c;
                } else if (!z10 && m37777u(c8851iMo37768c, c8846d)) {
                    f10 = fMo37770e;
                    c8851i = c8851iMo37768c;
                    z10 = true;
                }
            } else if (c8851i == null && fMo37770e < 0.0f) {
                if (c8851i2 == null || f11 > fMo37770e) {
                    boolean zM37777u2 = m37777u(c8851iMo37768c, c8846d);
                    z11 = zM37777u2;
                    f11 = fMo37770e;
                    c8851i2 = c8851iMo37768c;
                } else if (!z11 && m37777u(c8851iMo37768c, c8846d)) {
                    f11 = fMo37770e;
                    c8851i2 = c8851iMo37768c;
                    z11 = true;
                }
            }
        }
        return c8851i != null ? c8851i : c8851i2;
    }

    @Override // p527r.C8846d.a
    public C8851i getKey() {
        return this.f33051a;
    }

    /* JADX INFO: renamed from: h */
    C8844b m37790h(C8851i c8851i, C8851i c8851i2, int i10, float f10, C8851i c8851i3, C8851i c8851i4, int i11) {
        if (c8851i2 == c8851i3) {
            this.f33055e.mo37773h(c8851i, 1.0f);
            this.f33055e.mo37773h(c8851i4, 1.0f);
            this.f33055e.mo37773h(c8851i2, -2.0f);
            return this;
        }
        if (f10 == 0.5f) {
            this.f33055e.mo37773h(c8851i, 1.0f);
            this.f33055e.mo37773h(c8851i2, -1.0f);
            this.f33055e.mo37773h(c8851i3, -1.0f);
            this.f33055e.mo37773h(c8851i4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                this.f33052b = (-i10) + i11;
                return this;
            }
        } else {
            if (f10 <= 0.0f) {
                this.f33055e.mo37773h(c8851i, -1.0f);
                this.f33055e.mo37773h(c8851i2, 1.0f);
                this.f33052b = i10;
                return this;
            }
            if (f10 >= 1.0f) {
                this.f33055e.mo37773h(c8851i4, -1.0f);
                this.f33055e.mo37773h(c8851i3, 1.0f);
                this.f33052b = -i11;
                return this;
            }
            float f11 = 1.0f - f10;
            this.f33055e.mo37773h(c8851i, f11 * 1.0f);
            this.f33055e.mo37773h(c8851i2, f11 * (-1.0f));
            this.f33055e.mo37773h(c8851i3, (-1.0f) * f10);
            this.f33055e.mo37773h(c8851i4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                this.f33052b = ((-i10) * f11) + (i11 * f10);
                return this;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    C8844b m37791i(C8851i c8851i, int i10) {
        this.f33051a = c8851i;
        float f10 = i10;
        c8851i.f33105f = f10;
        this.f33052b = f10;
        this.f33056f = true;
        return this;
    }

    @Override // p527r.C8846d.a
    public boolean isEmpty() {
        return this.f33051a == null && this.f33052b == 0.0f && this.f33055e.mo37767b() == 0;
    }

    /* JADX INFO: renamed from: j */
    C8844b m37792j(C8851i c8851i, C8851i c8851i2, float f10) {
        this.f33055e.mo37773h(c8851i, -1.0f);
        this.f33055e.mo37773h(c8851i2, f10);
        return this;
    }

    /* JADX INFO: renamed from: k */
    public C8844b m37793k(C8851i c8851i, C8851i c8851i2, C8851i c8851i3, C8851i c8851i4, float f10) {
        this.f33055e.mo37773h(c8851i, -1.0f);
        this.f33055e.mo37773h(c8851i2, 1.0f);
        this.f33055e.mo37773h(c8851i3, f10);
        this.f33055e.mo37773h(c8851i4, -f10);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public C8844b m37794l(float f10, float f11, float f12, C8851i c8851i, C8851i c8851i2, C8851i c8851i3, C8851i c8851i4) {
        this.f33052b = 0.0f;
        if (f11 == 0.0f || f10 == f12) {
            this.f33055e.mo37773h(c8851i, 1.0f);
            this.f33055e.mo37773h(c8851i2, -1.0f);
            this.f33055e.mo37773h(c8851i4, 1.0f);
            this.f33055e.mo37773h(c8851i3, -1.0f);
            return this;
        }
        if (f10 == 0.0f) {
            this.f33055e.mo37773h(c8851i, 1.0f);
            this.f33055e.mo37773h(c8851i2, -1.0f);
            return this;
        }
        if (f12 == 0.0f) {
            this.f33055e.mo37773h(c8851i3, 1.0f);
            this.f33055e.mo37773h(c8851i4, -1.0f);
            return this;
        }
        float f13 = (f10 / f11) / (f12 / f11);
        this.f33055e.mo37773h(c8851i, 1.0f);
        this.f33055e.mo37773h(c8851i2, -1.0f);
        this.f33055e.mo37773h(c8851i4, f13);
        this.f33055e.mo37773h(c8851i3, -f13);
        return this;
    }

    /* JADX INFO: renamed from: m */
    public C8844b m37795m(C8851i c8851i, int i10) {
        if (i10 < 0) {
            this.f33052b = i10 * (-1);
            this.f33055e.mo37773h(c8851i, 1.0f);
            return this;
        }
        this.f33052b = i10;
        this.f33055e.mo37773h(c8851i, -1.0f);
        return this;
    }

    /* JADX INFO: renamed from: n */
    public C8844b m37796n(C8851i c8851i, C8851i c8851i2, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f33052b = i10;
        }
        if (z10) {
            this.f33055e.mo37773h(c8851i, 1.0f);
            this.f33055e.mo37773h(c8851i2, -1.0f);
            return this;
        }
        this.f33055e.mo37773h(c8851i, -1.0f);
        this.f33055e.mo37773h(c8851i2, 1.0f);
        return this;
    }

    /* JADX INFO: renamed from: o */
    public C8844b m37797o(C8851i c8851i, C8851i c8851i2, C8851i c8851i3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f33052b = i10;
        }
        if (z10) {
            this.f33055e.mo37773h(c8851i, 1.0f);
            this.f33055e.mo37773h(c8851i2, -1.0f);
            this.f33055e.mo37773h(c8851i3, -1.0f);
            return this;
        }
        this.f33055e.mo37773h(c8851i, -1.0f);
        this.f33055e.mo37773h(c8851i2, 1.0f);
        this.f33055e.mo37773h(c8851i3, 1.0f);
        return this;
    }

    /* JADX INFO: renamed from: p */
    public C8844b m37798p(C8851i c8851i, C8851i c8851i2, C8851i c8851i3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f33052b = i10;
        }
        if (z10) {
            this.f33055e.mo37773h(c8851i, 1.0f);
            this.f33055e.mo37773h(c8851i2, -1.0f);
            this.f33055e.mo37773h(c8851i3, 1.0f);
            return this;
        }
        this.f33055e.mo37773h(c8851i, -1.0f);
        this.f33055e.mo37773h(c8851i2, 1.0f);
        this.f33055e.mo37773h(c8851i3, -1.0f);
        return this;
    }

    /* JADX INFO: renamed from: q */
    public C8844b m37799q(C8851i c8851i, C8851i c8851i2, C8851i c8851i3, C8851i c8851i4, float f10) {
        this.f33055e.mo37773h(c8851i3, 0.5f);
        this.f33055e.mo37773h(c8851i4, 0.5f);
        this.f33055e.mo37773h(c8851i, -0.5f);
        this.f33055e.mo37773h(c8851i2, -0.5f);
        this.f33052b = -f10;
        return this;
    }

    /* JADX INFO: renamed from: r */
    void m37800r() {
        float f10 = this.f33052b;
        if (f10 < 0.0f) {
            this.f33052b = f10 * (-1.0f);
            this.f33055e.mo37769d();
        }
    }

    /* JADX INFO: renamed from: s */
    boolean m37801s() {
        C8851i c8851i = this.f33051a;
        if (c8851i != null) {
            return c8851i.f33109p == C8851i.a.UNRESTRICTED || this.f33052b >= 0.0f;
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    boolean m37802t(C8851i c8851i) {
        return this.f33055e.mo37771f(c8851i);
    }

    public String toString() {
        return m37806z();
    }

    /* JADX INFO: renamed from: v */
    public C8851i m37803v(C8851i c8851i) {
        return m37778w(null, c8851i);
    }

    /* JADX INFO: renamed from: x */
    void m37804x(C8851i c8851i) {
        C8851i c8851i2 = this.f33051a;
        if (c8851i2 != null) {
            this.f33055e.mo37773h(c8851i2, -1.0f);
            this.f33051a.f33103d = -1;
            this.f33051a = null;
        }
        float fMo37774i = this.f33055e.mo37774i(c8851i, true) * (-1.0f);
        this.f33051a = c8851i;
        if (fMo37774i == 1.0f) {
            return;
        }
        this.f33052b /= fMo37774i;
        this.f33055e.mo37776k(fMo37774i);
    }

    /* JADX INFO: renamed from: y */
    public void m37805y() {
        this.f33051a = null;
        this.f33055e.clear();
        this.f33052b = 0.0f;
        this.f33056f = false;
    }

    /* JADX INFO: renamed from: z */
    String m37806z() {
        boolean z10;
        String str = (this.f33051a == null ? "0" : "" + this.f33051a) + " = ";
        if (this.f33052b != 0.0f) {
            str = str + this.f33052b;
            z10 = true;
        } else {
            z10 = false;
        }
        int iMo37767b = this.f33055e.mo37767b();
        for (int i10 = 0; i10 < iMo37767b; i10++) {
            C8851i c8851iMo37768c = this.f33055e.mo37768c(i10);
            if (c8851iMo37768c != null) {
                float fMo37770e = this.f33055e.mo37770e(i10);
                if (fMo37770e != 0.0f) {
                    String string = c8851iMo37768c.toString();
                    if (z10) {
                        if (fMo37770e > 0.0f) {
                            str = str + " + ";
                        } else {
                            str = str + " - ";
                            fMo37770e *= -1.0f;
                        }
                    } else if (fMo37770e < 0.0f) {
                        str = str + "- ";
                        fMo37770e *= -1.0f;
                    }
                    str = fMo37770e == 1.0f ? str + string : str + fMo37770e + " " + string;
                    z10 = true;
                }
            }
        }
        if (z10) {
            return str;
        }
        return str + "0.0";
    }

    public C8844b(C8845c c8845c) {
        this.f33055e = new C8843a(this, c8845c);
    }
}
