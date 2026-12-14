package p241U0;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
import p217S0.C2250L;
import p217S0.InterfaceC2257T;
import p253V0.AbstractC2617a;
import p253V0.C2620d;
import p289Y0.C2904e;
import p314a1.C3189k;
import p314a1.C3198t;
import p328b1.AbstractC3971b;
import p378f1.AbstractC6412j;
import p391g1.C6645c;

/* JADX INFO: renamed from: U0.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2459n implements InterfaceC2458m, AbstractC2617a.b, InterfaceC2456k {

    /* JADX INFO: renamed from: e */
    private final String f8630e;

    /* JADX INFO: renamed from: f */
    private final C2250L f8631f;

    /* JADX INFO: renamed from: g */
    private final C3189k.a f8632g;

    /* JADX INFO: renamed from: h */
    private final boolean f8633h;

    /* JADX INFO: renamed from: i */
    private final boolean f8634i;

    /* JADX INFO: renamed from: j */
    private final AbstractC2617a f8635j;

    /* JADX INFO: renamed from: k */
    private final AbstractC2617a f8636k;

    /* JADX INFO: renamed from: l */
    private final AbstractC2617a f8637l;

    /* JADX INFO: renamed from: m */
    private final AbstractC2617a f8638m;

    /* JADX INFO: renamed from: n */
    private final AbstractC2617a f8639n;

    /* JADX INFO: renamed from: o */
    private final AbstractC2617a f8640o;

    /* JADX INFO: renamed from: p */
    private final AbstractC2617a f8641p;

    /* JADX INFO: renamed from: r */
    private boolean f8643r;

    /* JADX INFO: renamed from: a */
    private final Path f8626a = new Path();

    /* JADX INFO: renamed from: b */
    private final Path f8627b = new Path();

    /* JADX INFO: renamed from: c */
    private final PathMeasure f8628c = new PathMeasure();

    /* JADX INFO: renamed from: d */
    private final float[] f8629d = new float[2];

    /* JADX INFO: renamed from: q */
    private final C2447b f8642q = new C2447b();

    /* JADX INFO: renamed from: U0.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f8644a;

        static {
            int[] iArr = new int[C3189k.a.values().length];
            f8644a = iArr;
            try {
                iArr[C3189k.a.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8644a[C3189k.a.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C2459n(C2250L c2250l, AbstractC3971b abstractC3971b, C3189k c3189k) {
        this.f8631f = c2250l;
        this.f8630e = c3189k.m12397d();
        C3189k.a aVarM12403j = c3189k.m12403j();
        this.f8632g = aVarM12403j;
        this.f8633h = c3189k.m12404k();
        this.f8634i = c3189k.m12405l();
        C2620d c2620dMo12123l = c3189k.m12400g().mo12123l();
        this.f8635j = c2620dMo12123l;
        AbstractC2617a abstractC2617aMo12123l = c3189k.m12401h().mo12123l();
        this.f8636k = abstractC2617aMo12123l;
        C2620d c2620dMo12123l2 = c3189k.m12402i().mo12123l();
        this.f8637l = c2620dMo12123l2;
        C2620d c2620dMo12123l3 = c3189k.m12398e().mo12123l();
        this.f8639n = c2620dMo12123l3;
        C2620d c2620dMo12123l4 = c3189k.m12399f().mo12123l();
        this.f8641p = c2620dMo12123l4;
        C3189k.a aVar = C3189k.a.STAR;
        if (aVarM12403j == aVar) {
            this.f8638m = c3189k.m12395b().mo12123l();
            this.f8640o = c3189k.m12396c().mo12123l();
        } else {
            this.f8638m = null;
            this.f8640o = null;
        }
        abstractC3971b.m18118j(c2620dMo12123l);
        abstractC3971b.m18118j(abstractC2617aMo12123l);
        abstractC3971b.m18118j(c2620dMo12123l2);
        abstractC3971b.m18118j(c2620dMo12123l3);
        abstractC3971b.m18118j(c2620dMo12123l4);
        if (aVarM12403j == aVar) {
            abstractC3971b.m18118j(this.f8638m);
            abstractC3971b.m18118j(this.f8640o);
        }
        c2620dMo12123l.m10147a(this);
        abstractC2617aMo12123l.m10147a(this);
        c2620dMo12123l2.m10147a(this);
        c2620dMo12123l3.m10147a(this);
        c2620dMo12123l4.m10147a(this);
        if (aVarM12403j == aVar) {
            this.f8638m.m10147a(this);
            this.f8640o.m10147a(this);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m9502g() {
        double d10;
        float f10;
        float f11;
        float f12;
        int iFloor = (int) Math.floor(((Float) this.f8635j.mo10153h()).floatValue());
        AbstractC2617a abstractC2617a = this.f8637l;
        double radians = Math.toRadians((abstractC2617a == null ? 0.0d : ((Float) abstractC2617a.mo10153h()).floatValue()) - 90.0d);
        double d11 = iFloor;
        float fFloatValue = ((Float) this.f8641p.mo10153h()).floatValue() / 100.0f;
        float fFloatValue2 = ((Float) this.f8639n.mo10153h()).floatValue();
        double d12 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d12);
        float fSin = (float) (Math.sin(radians) * d12);
        this.f8626a.moveTo(fCos, fSin);
        double d13 = (float) (6.283185307179586d / d11);
        double dCeil = Math.ceil(d11);
        double d14 = radians + d13;
        int i10 = 0;
        while (true) {
            double d15 = i10;
            if (d15 >= dCeil) {
                PointF pointF = (PointF) this.f8636k.mo10153h();
                this.f8626a.offset(pointF.x, pointF.y);
                this.f8626a.close();
                return;
            }
            float fCos2 = (float) (d12 * Math.cos(d14));
            float fSin2 = (float) (Math.sin(d14) * d12);
            if (fFloatValue != 0.0f) {
                d10 = dCeil;
                f10 = fFloatValue;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f13 = fFloatValue2 * f10 * 0.25f;
                float f14 = f13 * fCos3;
                float f15 = f13 * fSin3;
                float fCos4 = ((float) Math.cos(dAtan3)) * f13;
                float fSin4 = f13 * ((float) Math.sin(dAtan3));
                if (d15 == d10 - 1.0d) {
                    this.f8627b.reset();
                    this.f8627b.moveTo(fCos, fSin);
                    float f16 = fCos - f14;
                    float f17 = fSin - f15;
                    float f18 = fCos2 + fCos4;
                    float f19 = fSin2 + fSin4;
                    f11 = fCos2;
                    f12 = fSin2;
                    this.f8627b.cubicTo(f16, f17, f18, f19, f11, f12);
                    this.f8628c.setPath(this.f8627b, false);
                    PathMeasure pathMeasure = this.f8628c;
                    pathMeasure.getPosTan(pathMeasure.getLength() * 0.9999f, this.f8629d, null);
                    Path path = this.f8626a;
                    float[] fArr = this.f8629d;
                    path.cubicTo(f16, f17, f18, f19, fArr[0], fArr[1]);
                } else {
                    f11 = fCos2;
                    f12 = fSin2;
                    this.f8626a.cubicTo(fCos - f14, fSin - f15, f11 + fCos4, f12 + fSin4, f11, f12);
                }
                fCos = f11;
                fSin = f12;
            } else {
                fCos = fCos2;
                fSin = fSin2;
                d10 = dCeil;
                f10 = fFloatValue;
                if (d15 != d10 - 1.0d) {
                    this.f8626a.lineTo(fCos, fSin);
                }
                i10++;
                dCeil = d10;
                fFloatValue = f10;
            }
            d14 += d13;
            i10++;
            dCeil = d10;
            fFloatValue = f10;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m9503j() {
        float f10;
        float f11;
        float fCos;
        float fSin;
        float f12;
        double d10;
        float f13;
        float f14;
        float f15;
        float fFloatValue = ((Float) this.f8635j.mo10153h()).floatValue();
        AbstractC2617a abstractC2617a = this.f8637l;
        double radians = Math.toRadians((abstractC2617a == null ? 0.0d : ((Float) abstractC2617a.mo10153h()).floatValue()) - 90.0d);
        double d11 = fFloatValue;
        float f16 = (float) (6.283185307179586d / d11);
        if (this.f8634i) {
            f16 *= -1.0f;
        }
        float f17 = f16 / 2.0f;
        float f18 = fFloatValue - ((int) fFloatValue);
        if (f18 != 0.0f) {
            radians += (double) ((1.0f - f18) * f17);
        }
        float fFloatValue2 = ((Float) this.f8639n.mo10153h()).floatValue();
        float fFloatValue3 = ((Float) this.f8638m.mo10153h()).floatValue();
        AbstractC2617a abstractC2617a2 = this.f8640o;
        float fFloatValue4 = abstractC2617a2 != null ? ((Float) abstractC2617a2.mo10153h()).floatValue() / 100.0f : 0.0f;
        AbstractC2617a abstractC2617a3 = this.f8641p;
        float fFloatValue5 = abstractC2617a3 != null ? ((Float) abstractC2617a3.mo10153h()).floatValue() / 100.0f : 0.0f;
        if (f18 != 0.0f) {
            f13 = ((fFloatValue2 - fFloatValue3) * f18) + fFloatValue3;
            f11 = 0.0f;
            double d12 = f13;
            f10 = 2.0f;
            float fCos2 = (float) (d12 * Math.cos(radians));
            fSin = (float) (d12 * Math.sin(radians));
            this.f8626a.moveTo(fCos2, fSin);
            d10 = radians + ((double) ((f16 * f18) / 2.0f));
            fCos = fCos2;
            f12 = f17;
        } else {
            f10 = 2.0f;
            f11 = 0.0f;
            double d13 = fFloatValue2;
            fCos = (float) (Math.cos(radians) * d13);
            fSin = (float) (d13 * Math.sin(radians));
            this.f8626a.moveTo(fCos, fSin);
            f12 = f17;
            d10 = radians + ((double) f12);
            f13 = 0.0f;
        }
        double dCeil = Math.ceil(d11) * 2.0d;
        int i10 = 0;
        boolean z10 = false;
        double d14 = d10;
        float f19 = fSin;
        float f20 = fCos;
        double d15 = d14;
        while (true) {
            double d16 = i10;
            if (d16 >= dCeil) {
                PointF pointF = (PointF) this.f8636k.mo10153h();
                this.f8626a.offset(pointF.x, pointF.y);
                this.f8626a.close();
                return;
            }
            float f21 = z10 ? fFloatValue2 : fFloatValue3;
            float f22 = (f13 == f11 || d16 != dCeil - 2.0d) ? f12 : (f16 * f18) / f10;
            double d17 = (f13 == f11 || d16 != dCeil - 1.0d) ? f21 : f13;
            float fCos3 = (float) (d17 * Math.cos(d15));
            float f23 = f16;
            float fSin2 = (float) (d17 * Math.sin(d15));
            if (fFloatValue4 == f11 && fFloatValue5 == f11) {
                this.f8626a.lineTo(fCos3, fSin2);
                f15 = fCos3;
                f14 = fSin2;
            } else {
                double dAtan2 = (float) (Math.atan2(f19, f20) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                float f24 = f20;
                float f25 = f19;
                f14 = fSin2;
                double dAtan3 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan3);
                float fSin4 = (float) Math.sin(dAtan3);
                float f26 = z10 ? fFloatValue4 : fFloatValue5;
                float f27 = z10 ? fFloatValue5 : fFloatValue4;
                float f28 = (z10 ? fFloatValue3 : fFloatValue2) * f26 * 0.47829f;
                float f29 = fCos4 * f28;
                float f30 = f28 * fSin3;
                float f31 = (z10 ? fFloatValue2 : fFloatValue3) * f27 * 0.47829f;
                float f32 = fCos5 * f31;
                float f33 = f31 * fSin4;
                if (f18 != 0.0f) {
                    if (i10 == 0) {
                        f29 *= f18;
                        f30 *= f18;
                    } else if (d16 == dCeil - 1.0d) {
                        f32 *= f18;
                        f33 *= f18;
                    }
                }
                f15 = fCos3;
                this.f8626a.cubicTo(f24 - f29, f25 - f30, fCos3 + f32, f14 + f33, f15, f14);
            }
            d15 += (double) f22;
            z10 = !z10;
            i10++;
            f12 = f12;
            f20 = f15;
            f19 = f14;
            f16 = f23;
        }
    }

    /* JADX INFO: renamed from: k */
    private void m9504k() {
        this.f8643r = false;
        this.f8631f.invalidateSelf();
    }

    @Override // p253V0.AbstractC2617a.b
    /* JADX INFO: renamed from: a */
    public void mo9473a() {
        m9504k();
    }

    @Override // p241U0.InterfaceC2448c
    /* JADX INFO: renamed from: c */
    public void mo9474c(List list, List list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            InterfaceC2448c interfaceC2448c = (InterfaceC2448c) list.get(i10);
            if (interfaceC2448c instanceof C2466u) {
                C2466u c2466u = (C2466u) interfaceC2448c;
                if (c2466u.m9517k() == C3198t.a.SIMULTANEOUSLY) {
                    this.f8642q.m9481a(c2466u);
                    c2466u.m9513e(this);
                }
            }
        }
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: e */
    public void mo9476e(Object obj, C6645c c6645c) {
        AbstractC2617a abstractC2617a;
        AbstractC2617a abstractC2617a2;
        if (obj == InterfaceC2257T.f7699z) {
            this.f8635j.m10160o(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7655A) {
            this.f8637l.m10160o(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7687n) {
            this.f8636k.m10160o(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7656B && (abstractC2617a2 = this.f8638m) != null) {
            abstractC2617a2.m10160o(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7657C) {
            this.f8639n.m10160o(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7658D && (abstractC2617a = this.f8640o) != null) {
            abstractC2617a.m10160o(c6645c);
        } else if (obj == InterfaceC2257T.f7659E) {
            this.f8641p.m10160o(c6645c);
        }
    }

    @Override // p241U0.InterfaceC2448c
    public String getName() {
        return this.f8630e;
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: i */
    public void mo9478i(C2904e c2904e, int i10, List list, C2904e c2904e2) {
        AbstractC6412j.m27346k(c2904e, i10, list, c2904e2, this);
    }

    @Override // p241U0.InterfaceC2458m
    /* JADX INFO: renamed from: t */
    public Path mo9489t() {
        if (this.f8643r) {
            return this.f8626a;
        }
        this.f8626a.reset();
        if (this.f8633h) {
            this.f8643r = true;
            return this.f8626a;
        }
        int i10 = a.f8644a[this.f8632g.ordinal()];
        if (i10 == 1) {
            m9503j();
        } else if (i10 == 2) {
            m9502g();
        }
        this.f8626a.close();
        this.f8642q.m9482b(this.f8626a);
        this.f8643r = true;
        return this.f8626a;
    }
}
