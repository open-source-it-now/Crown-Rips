package p253V0;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;
import p217S0.InterfaceC2257T;
import p301Z0.C3114n;
import p328b1.AbstractC3971b;
import p378f1.AbstractC6417o;
import p391g1.C6643a;
import p391g1.C6645c;
import p391g1.C6646d;

/* JADX INFO: renamed from: V0.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2635s {

    /* JADX INFO: renamed from: b */
    private final Matrix f9318b;

    /* JADX INFO: renamed from: c */
    private final Matrix f9319c;

    /* JADX INFO: renamed from: d */
    private final Matrix f9320d;

    /* JADX INFO: renamed from: e */
    private final float[] f9321e;

    /* JADX INFO: renamed from: l */
    private AbstractC2617a f9328l;

    /* JADX INFO: renamed from: m */
    private AbstractC2617a f9329m;

    /* JADX INFO: renamed from: n */
    private AbstractC2617a f9330n;

    /* JADX INFO: renamed from: o */
    private AbstractC2617a f9331o;

    /* JADX INFO: renamed from: p */
    private AbstractC2617a f9332p;

    /* JADX INFO: renamed from: q */
    private C2620d f9333q;

    /* JADX INFO: renamed from: r */
    private C2620d f9334r;

    /* JADX INFO: renamed from: s */
    private C2620d f9335s;

    /* JADX INFO: renamed from: t */
    private C2620d f9336t;

    /* JADX INFO: renamed from: u */
    private C2620d f9337u;

    /* JADX INFO: renamed from: v */
    private AbstractC2617a f9338v;

    /* JADX INFO: renamed from: w */
    private AbstractC2617a f9339w;

    /* JADX INFO: renamed from: x */
    private final boolean f9340x;

    /* JADX INFO: renamed from: a */
    private final Matrix f9317a = new Matrix();

    /* JADX INFO: renamed from: f */
    private float f9322f = Float.NaN;

    /* JADX INFO: renamed from: g */
    private float f9323g = Float.NaN;

    /* JADX INFO: renamed from: h */
    private float f9324h = Float.NaN;

    /* JADX INFO: renamed from: i */
    private float f9325i = 1.0f;

    /* JADX INFO: renamed from: j */
    private float f9326j = 1.0f;

    /* JADX INFO: renamed from: k */
    private boolean f9327k = true;

    public C2635s(C3114n c3114n) {
        this.f9328l = c3114n.m12133c() == null ? null : c3114n.m12133c().mo12123l();
        this.f9329m = c3114n.m12136f() == null ? null : c3114n.m12136f().mo12123l();
        this.f9330n = c3114n.m12141k() == null ? null : c3114n.m12141k().mo12123l();
        this.f9331o = c3114n.m12137g() == null ? null : c3114n.m12137g().mo12123l();
        this.f9333q = c3114n.m12142l() == null ? null : c3114n.m12142l().mo12123l();
        this.f9340x = c3114n.m12145o();
        this.f9335s = c3114n.m12138h() == null ? null : c3114n.m12138h().mo12123l();
        this.f9336t = c3114n.m12139i() == null ? null : c3114n.m12139i().mo12123l();
        this.f9337u = c3114n.m12140j() == null ? null : c3114n.m12140j().mo12123l();
        if (this.f9333q != null) {
            this.f9318b = new Matrix();
            this.f9319c = new Matrix();
            this.f9320d = new Matrix();
            this.f9321e = new float[9];
        } else {
            this.f9318b = null;
            this.f9319c = null;
            this.f9320d = null;
            this.f9321e = null;
        }
        this.f9334r = c3114n.m12143m() == null ? null : c3114n.m12143m().mo12123l();
        if (c3114n.m12135e() != null) {
            this.f9332p = c3114n.m12135e().mo12123l();
        }
        if (c3114n.m12144n() != null) {
            this.f9338v = c3114n.m12144n().mo12123l();
        } else {
            this.f9338v = null;
        }
        if (c3114n.m12134d() != null) {
            this.f9339w = c3114n.m12134d().mo12123l();
        } else {
            this.f9339w = null;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m10206g() {
        for (int i10 = 0; i10 < 9; i10++) {
            this.f9321e[i10] = 0.0f;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m10207d(AbstractC3971b abstractC3971b) {
        abstractC3971b.m18118j(this.f9332p);
        abstractC3971b.m18118j(this.f9338v);
        abstractC3971b.m18118j(this.f9339w);
        abstractC3971b.m18118j(this.f9328l);
        abstractC3971b.m18118j(this.f9329m);
        abstractC3971b.m18118j(this.f9330n);
        abstractC3971b.m18118j(this.f9331o);
        abstractC3971b.m18118j(this.f9333q);
        abstractC3971b.m18118j(this.f9334r);
        abstractC3971b.m18118j(this.f9335s);
        abstractC3971b.m18118j(this.f9336t);
        abstractC3971b.m18118j(this.f9337u);
    }

    /* JADX INFO: renamed from: e */
    public void m10208e(AbstractC2617a.b bVar) {
        AbstractC2617a abstractC2617a = this.f9332p;
        if (abstractC2617a != null) {
            abstractC2617a.m10147a(bVar);
        }
        AbstractC2617a abstractC2617a2 = this.f9338v;
        if (abstractC2617a2 != null) {
            abstractC2617a2.m10147a(bVar);
        }
        AbstractC2617a abstractC2617a3 = this.f9339w;
        if (abstractC2617a3 != null) {
            abstractC2617a3.m10147a(bVar);
        }
        AbstractC2617a abstractC2617a4 = this.f9328l;
        if (abstractC2617a4 != null) {
            abstractC2617a4.m10147a(bVar);
        }
        AbstractC2617a abstractC2617a5 = this.f9329m;
        if (abstractC2617a5 != null) {
            abstractC2617a5.m10147a(bVar);
        }
        AbstractC2617a abstractC2617a6 = this.f9330n;
        if (abstractC2617a6 != null) {
            abstractC2617a6.m10147a(bVar);
        }
        AbstractC2617a abstractC2617a7 = this.f9331o;
        if (abstractC2617a7 != null) {
            abstractC2617a7.m10147a(bVar);
        }
        C2620d c2620d = this.f9333q;
        if (c2620d != null) {
            c2620d.m10147a(bVar);
        }
        C2620d c2620d2 = this.f9334r;
        if (c2620d2 != null) {
            c2620d2.m10147a(bVar);
        }
        C2620d c2620d3 = this.f9335s;
        if (c2620d3 != null) {
            c2620d3.m10147a(bVar);
            this.f9335s.m10147a(new AbstractC2617a.b() { // from class: V0.p
                @Override // p253V0.AbstractC2617a.b
                /* JADX INFO: renamed from: a */
                public final void mo9473a() {
                    this.f9314a.f9327k = true;
                }
            });
        }
        C2620d c2620d4 = this.f9336t;
        if (c2620d4 != null) {
            c2620d4.m10147a(bVar);
            this.f9336t.m10147a(new AbstractC2617a.b() { // from class: V0.q
                @Override // p253V0.AbstractC2617a.b
                /* JADX INFO: renamed from: a */
                public final void mo9473a() {
                    this.f9315a.f9327k = true;
                }
            });
        }
        C2620d c2620d5 = this.f9337u;
        if (c2620d5 != null) {
            c2620d5.m10147a(bVar);
            this.f9337u.m10147a(new AbstractC2617a.b() { // from class: V0.r
                @Override // p253V0.AbstractC2617a.b
                /* JADX INFO: renamed from: a */
                public final void mo9473a() {
                    this.f9316a.f9327k = true;
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m10209f(Object obj, C6645c c6645c) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        if (obj == InterfaceC2257T.f7679f) {
            AbstractC2617a abstractC2617a = this.f9328l;
            if (abstractC2617a == null) {
                this.f9328l = new C2636t(c6645c, new PointF());
                return true;
            }
            abstractC2617a.m10160o(c6645c);
            return true;
        }
        if (obj == InterfaceC2257T.f7680g) {
            AbstractC2617a abstractC2617a2 = this.f9329m;
            if (abstractC2617a2 == null) {
                this.f9329m = new C2636t(c6645c, new PointF());
                return true;
            }
            abstractC2617a2.m10160o(c6645c);
            return true;
        }
        if (obj == InterfaceC2257T.f7681h) {
            AbstractC2617a abstractC2617a3 = this.f9329m;
            if (abstractC2617a3 instanceof C2630n) {
                ((C2630n) abstractC2617a3).m10198t(c6645c);
                return true;
            }
        }
        if (obj == InterfaceC2257T.f7682i) {
            AbstractC2617a abstractC2617a4 = this.f9329m;
            if (abstractC2617a4 instanceof C2630n) {
                ((C2630n) abstractC2617a4).m10199u(c6645c);
                return true;
            }
        }
        if (obj == InterfaceC2257T.f7688o) {
            AbstractC2617a abstractC2617a5 = this.f9330n;
            if (abstractC2617a5 == null) {
                this.f9330n = new C2636t(c6645c, new C6646d());
                return true;
            }
            abstractC2617a5.m10160o(c6645c);
            return true;
        }
        if (obj == InterfaceC2257T.f7689p) {
            AbstractC2617a abstractC2617a6 = this.f9331o;
            if (abstractC2617a6 == null) {
                this.f9331o = new C2636t(c6645c, fValueOf2);
                return true;
            }
            abstractC2617a6.m10160o(c6645c);
            return true;
        }
        if (obj == InterfaceC2257T.f7676c) {
            AbstractC2617a abstractC2617a7 = this.f9332p;
            if (abstractC2617a7 == null) {
                this.f9332p = new C2636t(c6645c, 100);
                return true;
            }
            abstractC2617a7.m10160o(c6645c);
            return true;
        }
        if (obj == InterfaceC2257T.f7660F) {
            AbstractC2617a abstractC2617a8 = this.f9338v;
            if (abstractC2617a8 == null) {
                this.f9338v = new C2636t(c6645c, fValueOf);
                return true;
            }
            abstractC2617a8.m10160o(c6645c);
            return true;
        }
        if (obj == InterfaceC2257T.f7661G) {
            AbstractC2617a abstractC2617a9 = this.f9339w;
            if (abstractC2617a9 == null) {
                this.f9339w = new C2636t(c6645c, fValueOf);
                return true;
            }
            abstractC2617a9.m10160o(c6645c);
            return true;
        }
        if (obj == InterfaceC2257T.f7693t) {
            if (this.f9333q == null) {
                this.f9333q = new C2620d(Collections.singletonList(new C6643a(fValueOf2)));
            }
            this.f9333q.m10160o(c6645c);
            return true;
        }
        if (obj == InterfaceC2257T.f7694u) {
            if (this.f9334r == null) {
                this.f9334r = new C2620d(Collections.singletonList(new C6643a(fValueOf2)));
            }
            this.f9334r.m10160o(c6645c);
            return true;
        }
        if (obj == InterfaceC2257T.f7690q) {
            if (this.f9335s == null) {
                this.f9335s = new C2620d(Collections.singletonList(new C6643a(fValueOf2)));
            }
            this.f9335s.m10160o(c6645c);
            return true;
        }
        if (obj == InterfaceC2257T.f7691r) {
            if (this.f9336t == null) {
                this.f9336t = new C2620d(Collections.singletonList(new C6643a(fValueOf2)));
            }
            this.f9336t.m10160o(c6645c);
            return true;
        }
        if (obj != InterfaceC2257T.f7692s) {
            return false;
        }
        if (this.f9337u == null) {
            this.f9337u = new C2620d(Collections.singletonList(new C6643a(fValueOf2)));
        }
        this.f9337u.m10160o(c6645c);
        return true;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC2617a m10210h() {
        return this.f9339w;
    }

    /* JADX INFO: renamed from: i */
    public Matrix m10211i() {
        C2620d c2620d;
        C2620d c2620d2;
        PointF pointF;
        C6646d c6646d;
        PointF pointF2;
        this.f9317a.reset();
        C2620d c2620d3 = this.f9335s;
        if ((c2620d3 != null && c2620d3.m10179r() != 0.0f) || (((c2620d = this.f9336t) != null && c2620d.m10179r() != 0.0f) || ((c2620d2 = this.f9337u) != null && c2620d2.m10179r() != 0.0f))) {
            C2620d c2620d4 = this.f9335s;
            float fM10179r = c2620d4 != null ? c2620d4.m10179r() : 0.0f;
            C2620d c2620d5 = this.f9336t;
            float fM10179r2 = c2620d5 != null ? c2620d5.m10179r() : 0.0f;
            C2620d c2620d6 = this.f9337u;
            float fM10179r3 = c2620d6 != null ? c2620d6.m10179r() : 0.0f;
            if (this.f9327k || fM10179r != this.f9322f || fM10179r2 != this.f9323g || fM10179r3 != this.f9324h) {
                this.f9322f = fM10179r;
                this.f9323g = fM10179r2;
                this.f9324h = fM10179r3;
                if (fM10179r != 0.0f) {
                    this.f9325i = (float) Math.cos(Math.toRadians(fM10179r));
                } else {
                    this.f9325i = 1.0f;
                }
                if (fM10179r2 != 0.0f) {
                    this.f9326j = (float) Math.cos(Math.toRadians(fM10179r2));
                } else {
                    this.f9326j = 1.0f;
                }
                this.f9327k = false;
            }
            AbstractC2617a abstractC2617a = this.f9328l;
            PointF pointF3 = abstractC2617a == null ? null : (PointF) abstractC2617a.mo10153h();
            AbstractC2617a abstractC2617a2 = this.f9329m;
            PointF pointF4 = abstractC2617a2 == null ? null : (PointF) abstractC2617a2.mo10153h();
            AbstractC2617a abstractC2617a3 = this.f9330n;
            C6646d c6646d2 = abstractC2617a3 != null ? (C6646d) abstractC2617a3.mo10153h() : null;
            AbstractC6417o.m27368b(this.f9317a, pointF3, pointF4, c6646d2 != null ? c6646d2.m29065b() : 1.0f, c6646d2 != null ? c6646d2.m29066c() : 1.0f, fM10179r, fM10179r2, fM10179r3, this.f9325i, this.f9326j);
            return this.f9317a;
        }
        AbstractC2617a abstractC2617a4 = this.f9329m;
        if (abstractC2617a4 != null && (pointF2 = (PointF) abstractC2617a4.mo10153h()) != null) {
            float f10 = pointF2.x;
            if (f10 != 0.0f || pointF2.y != 0.0f) {
                this.f9317a.preTranslate(f10, pointF2.y);
            }
        }
        if (!this.f9340x) {
            AbstractC2617a abstractC2617a5 = this.f9331o;
            if (abstractC2617a5 != null) {
                float fFloatValue = abstractC2617a5 instanceof C2636t ? ((Float) abstractC2617a5.mo10153h()).floatValue() : ((C2620d) abstractC2617a5).m10179r();
                if (fFloatValue != 0.0f) {
                    this.f9317a.preRotate(fFloatValue);
                }
            }
        } else if (abstractC2617a4 != null) {
            float fM10152f = abstractC2617a4.m10152f();
            PointF pointF5 = (PointF) abstractC2617a4.mo10153h();
            float f11 = pointF5.x;
            float f12 = pointF5.y;
            abstractC2617a4.mo10159n(1.0E-4f + fM10152f);
            PointF pointF6 = (PointF) abstractC2617a4.mo10153h();
            abstractC2617a4.mo10159n(fM10152f);
            this.f9317a.preRotate((float) Math.toDegrees(Math.atan2(pointF6.y - f12, pointF6.x - f11)));
        }
        C2620d c2620d7 = this.f9333q;
        if (c2620d7 != null) {
            C2620d c2620d8 = this.f9334r;
            float fCos = c2620d8 == null ? 0.0f : (float) Math.cos(Math.toRadians((-c2620d8.m10179r()) + 90.0f));
            C2620d c2620d9 = this.f9334r;
            float fSin = c2620d9 == null ? 1.0f : (float) Math.sin(Math.toRadians((-c2620d9.m10179r()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(c2620d7.m10179r()));
            m10206g();
            float[] fArr = this.f9321e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f13 = -fSin;
            fArr[3] = f13;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.f9318b.setValues(fArr);
            m10206g();
            float[] fArr2 = this.f9321e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f9319c.setValues(fArr2);
            m10206g();
            float[] fArr3 = this.f9321e;
            fArr3[0] = fCos;
            fArr3[1] = f13;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f9320d.setValues(fArr3);
            this.f9319c.preConcat(this.f9318b);
            this.f9320d.preConcat(this.f9319c);
            this.f9317a.preConcat(this.f9320d);
        }
        AbstractC2617a abstractC2617a6 = this.f9330n;
        if (abstractC2617a6 != null && (c6646d = (C6646d) abstractC2617a6.mo10153h()) != null && (c6646d.m29065b() != 1.0f || c6646d.m29066c() != 1.0f)) {
            this.f9317a.preScale(c6646d.m29065b(), c6646d.m29066c());
        }
        AbstractC2617a abstractC2617a7 = this.f9328l;
        if (abstractC2617a7 != null && (pointF = (PointF) abstractC2617a7.mo10153h()) != null) {
            float f14 = pointF.x;
            if (f14 != 0.0f || pointF.y != 0.0f) {
                this.f9317a.preTranslate(-f14, -pointF.y);
            }
        }
        return this.f9317a;
    }

    /* JADX INFO: renamed from: j */
    public Matrix m10212j(float f10) {
        AbstractC2617a abstractC2617a = this.f9329m;
        PointF pointF = abstractC2617a == null ? null : (PointF) abstractC2617a.mo10153h();
        AbstractC2617a abstractC2617a2 = this.f9330n;
        C6646d c6646d = abstractC2617a2 == null ? null : (C6646d) abstractC2617a2.mo10153h();
        AbstractC2617a abstractC2617a3 = this.f9328l;
        PointF pointF2 = abstractC2617a3 != null ? (PointF) abstractC2617a3.mo10153h() : null;
        this.f9317a.reset();
        if (pointF != null) {
            this.f9317a.preTranslate(pointF.x * f10, pointF.y * f10);
        }
        C2620d c2620d = this.f9335s;
        float fM10179r = c2620d != null ? c2620d.m10179r() * f10 : 0.0f;
        C2620d c2620d2 = this.f9336t;
        float fM10179r2 = c2620d2 != null ? c2620d2.m10179r() * f10 : 0.0f;
        C2620d c2620d3 = this.f9337u;
        float fM10179r3 = c2620d3 != null ? c2620d3.m10179r() * f10 : 0.0f;
        if (fM10179r == 0.0f && fM10179r2 == 0.0f && fM10179r3 == 0.0f) {
            AbstractC2617a abstractC2617a4 = this.f9331o;
            if (abstractC2617a4 != null) {
                this.f9317a.preRotate(((Float) abstractC2617a4.mo10153h()).floatValue() * f10, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
            }
        } else {
            float fCos = fM10179r != 0.0f ? (float) Math.cos(Math.toRadians(fM10179r)) : 1.0f;
            float fCos2 = fM10179r2 != 0.0f ? (float) Math.cos(Math.toRadians(fM10179r2)) : 1.0f;
            if (fM10179r3 != 0.0f) {
                this.f9317a.preRotate(fM10179r3, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
            }
            AbstractC6417o.m27367a(this.f9317a, fM10179r, fM10179r2, 0.0f, fCos, fCos2);
        }
        if (c6646d != null) {
            double d10 = f10;
            this.f9317a.preScale((float) Math.pow(c6646d.m29065b(), d10), (float) Math.pow(c6646d.m29066c(), d10));
        }
        return this.f9317a;
    }

    /* JADX INFO: renamed from: k */
    public AbstractC2617a m10213k() {
        return this.f9332p;
    }

    /* JADX INFO: renamed from: l */
    public AbstractC2617a m10214l() {
        return this.f9338v;
    }

    /* JADX INFO: renamed from: m */
    public void m10215m(float f10) {
        AbstractC2617a abstractC2617a = this.f9332p;
        if (abstractC2617a != null) {
            abstractC2617a.mo10159n(f10);
        }
        AbstractC2617a abstractC2617a2 = this.f9338v;
        if (abstractC2617a2 != null) {
            abstractC2617a2.mo10159n(f10);
        }
        AbstractC2617a abstractC2617a3 = this.f9339w;
        if (abstractC2617a3 != null) {
            abstractC2617a3.mo10159n(f10);
        }
        AbstractC2617a abstractC2617a4 = this.f9328l;
        if (abstractC2617a4 != null) {
            abstractC2617a4.mo10159n(f10);
        }
        AbstractC2617a abstractC2617a5 = this.f9329m;
        if (abstractC2617a5 != null) {
            abstractC2617a5.mo10159n(f10);
        }
        AbstractC2617a abstractC2617a6 = this.f9330n;
        if (abstractC2617a6 != null) {
            abstractC2617a6.mo10159n(f10);
        }
        AbstractC2617a abstractC2617a7 = this.f9331o;
        if (abstractC2617a7 != null) {
            abstractC2617a7.mo10159n(f10);
        }
        C2620d c2620d = this.f9333q;
        if (c2620d != null) {
            c2620d.mo10159n(f10);
        }
        C2620d c2620d2 = this.f9334r;
        if (c2620d2 != null) {
            c2620d2.mo10159n(f10);
        }
        C2620d c2620d3 = this.f9335s;
        if (c2620d3 != null) {
            c2620d3.mo10159n(f10);
        }
        C2620d c2620d4 = this.f9336t;
        if (c2620d4 != null) {
            c2620d4.mo10159n(f10);
        }
        C2620d c2620d5 = this.f9337u;
        if (c2620d5 != null) {
            c2620d5.mo10159n(f10);
        }
    }
}
