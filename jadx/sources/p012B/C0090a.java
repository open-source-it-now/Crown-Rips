package p012B;

import p024C.AbstractC0225d;

/* JADX INFO: renamed from: B.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0090a {

    /* JADX INFO: renamed from: a */
    private final float f396a;

    /* JADX INFO: renamed from: b */
    private final float f397b;

    /* JADX INFO: renamed from: c */
    private final float f398c;

    /* JADX INFO: renamed from: d */
    private final float f399d;

    /* JADX INFO: renamed from: e */
    private final float f400e;

    /* JADX INFO: renamed from: f */
    private final float f401f;

    /* JADX INFO: renamed from: g */
    private final float f402g;

    /* JADX INFO: renamed from: h */
    private final float f403h;

    /* JADX INFO: renamed from: i */
    private final float f404i;

    C0090a(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        this.f396a = f10;
        this.f397b = f11;
        this.f398c = f12;
        this.f399d = f13;
        this.f400e = f14;
        this.f401f = f15;
        this.f402g = f16;
        this.f403h = f17;
        this.f404i = f18;
    }

    /* JADX INFO: renamed from: b */
    private static C0090a m357b(float f10, float f11, float f12) {
        float f13 = 100.0f;
        float f14 = 1000.0f;
        float f15 = 0.0f;
        C0090a c0090a = null;
        float f16 = 1000.0f;
        while (Math.abs(f15 - f13) > 0.01f) {
            float f17 = ((f13 - f15) / 2.0f) + f15;
            int iM372p = m360e(f17, f11, f10).m372p();
            float fM374b = AbstractC0091b.m374b(iM372p);
            float fAbs = Math.abs(f12 - fM374b);
            if (fAbs < 0.2f) {
                C0090a c0090aM358c = m358c(iM372p);
                float fM364a = c0090aM358c.m364a(m360e(c0090aM358c.m369k(), c0090aM358c.m367i(), f10));
                if (fM364a <= 1.0f) {
                    c0090a = c0090aM358c;
                    f14 = fAbs;
                    f16 = fM364a;
                }
            }
            if (f14 == 0.0f && f16 == 0.0f) {
                return c0090a;
            }
            if (fM374b < f12) {
                f15 = f17;
            } else {
                f13 = f17;
            }
        }
        return c0090a;
    }

    /* JADX INFO: renamed from: c */
    static C0090a m358c(int i10) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        m359d(i10, C0104o.f438k, fArr, fArr2);
        return new C0090a(fArr2[0], fArr2[1], fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6]);
    }

    /* JADX INFO: renamed from: d */
    static void m359d(int i10, C0104o c0104o, float[] fArr, float[] fArr2) {
        AbstractC0091b.m378f(i10, fArr2);
        float[][] fArr3 = AbstractC0091b.f405a;
        float f10 = fArr2[0];
        float[] fArr4 = fArr3[0];
        float f11 = fArr4[0] * f10;
        float f12 = fArr2[1];
        float f13 = f11 + (fArr4[1] * f12);
        float f14 = fArr2[2];
        float f15 = f13 + (fArr4[2] * f14);
        float[] fArr5 = fArr3[1];
        float f16 = (fArr5[0] * f10) + (fArr5[1] * f12) + (fArr5[2] * f14);
        float[] fArr6 = fArr3[2];
        float f17 = (f10 * fArr6[0]) + (f12 * fArr6[1]) + (f14 * fArr6[2]);
        float f18 = c0104o.m477i()[0] * f15;
        float f19 = c0104o.m477i()[1] * f16;
        float f20 = c0104o.m477i()[2] * f17;
        float fPow = (float) Math.pow(((double) (c0104o.m471c() * Math.abs(f18))) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (c0104o.m471c() * Math.abs(f19))) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (c0104o.m471c() * Math.abs(f20))) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f18) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f19) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f20) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d10 = fSignum3;
        float f21 = ((float) (((((double) fSignum) * 11.0d) + (((double) fSignum2) * (-12.0d))) + d10)) / 11.0f;
        float f22 = ((float) (((double) (fSignum + fSignum2)) - (d10 * 2.0d))) / 9.0f;
        float f23 = fSignum2 * 20.0f;
        float f24 = (((fSignum * 20.0f) + f23) + (21.0f * fSignum3)) / 20.0f;
        float f25 = (((fSignum * 40.0f) + f23) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f22, f21)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f26 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f25 * c0104o.m474f()) / c0104o.m469a(), c0104o.m470b() * c0104o.m478j())) * 100.0f;
        float fM470b = (4.0f / c0104o.m470b()) * ((float) Math.sqrt(fPow4 / 100.0f)) * (c0104o.m469a() + 4.0f) * c0104o.m472d();
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, c0104o.m473e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * c0104o.m475g()) * c0104o.m476h()) * ((float) Math.sqrt((f21 * f21) + (f22 * f22)))) / (f24 + 0.305f), 0.9d));
        float fSqrt = ((float) Math.sqrt(((double) fPow4) / 100.0d)) * fPow5;
        float fM472d = c0104o.m472d() * fSqrt;
        float fSqrt2 = ((float) Math.sqrt((fPow5 * c0104o.m470b()) / (c0104o.m469a() + 4.0f))) * 50.0f;
        float f27 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * fM472d) + 1.0f)) * 43.85965f;
        double d11 = f26;
        float fCos = ((float) Math.cos(d11)) * fLog;
        float fSin = fLog * ((float) Math.sin(d11));
        fArr2[0] = fAtan2;
        fArr2[1] = fSqrt;
        if (fArr != null) {
            fArr[0] = fPow4;
            fArr[1] = fM470b;
            fArr[2] = fM472d;
            fArr[3] = fSqrt2;
            fArr[4] = f27;
            fArr[5] = fCos;
            fArr[6] = fSin;
        }
    }

    /* JADX INFO: renamed from: e */
    private static C0090a m360e(float f10, float f11, float f12) {
        return m361f(f10, f11, f12, C0104o.f438k);
    }

    /* JADX INFO: renamed from: f */
    private static C0090a m361f(float f10, float f11, float f12, C0104o c0104o) {
        double d10 = ((double) f10) / 100.0d;
        float fM470b = (4.0f / c0104o.m470b()) * ((float) Math.sqrt(d10)) * (c0104o.m469a() + 4.0f) * c0104o.m472d();
        float fM472d = c0104o.m472d() * f11;
        float fSqrt = ((float) Math.sqrt(((f11 / ((float) Math.sqrt(d10))) * c0104o.m470b()) / (c0104o.m469a() + 4.0f))) * 50.0f;
        float f13 = (1.7f * f10) / ((0.007f * f10) + 1.0f);
        float fLog = ((float) Math.log((((double) fM472d) * 0.0228d) + 1.0d)) * 43.85965f;
        double d11 = (3.1415927f * f12) / 180.0f;
        return new C0090a(f12, f11, f10, fM470b, fM472d, fSqrt, f13, ((float) Math.cos(d11)) * fLog, fLog * ((float) Math.sin(d11)));
    }

    /* JADX INFO: renamed from: m */
    public static int m362m(float f10, float f11, float f12) {
        return m363n(f10, f11, f12, C0104o.f438k);
    }

    /* JADX INFO: renamed from: n */
    static int m363n(float f10, float f11, float f12, C0104o c0104o) {
        if (f11 < 1.0d || Math.round(f12) <= 0.0d || Math.round(f12) >= 100.0d) {
            return AbstractC0091b.m373a(f12);
        }
        float fMin = f10 < 0.0f ? 0.0f : Math.min(360.0f, f10);
        C0090a c0090a = null;
        boolean z10 = true;
        float f13 = 0.0f;
        float f14 = f11;
        while (Math.abs(f13 - f11) >= 0.4f) {
            C0090a c0090aM357b = m357b(fMin, f14, f12);
            if (!z10) {
                if (c0090aM357b == null) {
                    f11 = f14;
                } else {
                    f13 = f14;
                    c0090a = c0090aM357b;
                }
                f14 = ((f11 - f13) / 2.0f) + f13;
            } else {
                if (c0090aM357b != null) {
                    return c0090aM357b.m371o(c0104o);
                }
                f14 = ((f11 - f13) / 2.0f) + f13;
                z10 = false;
            }
        }
        return c0090a == null ? AbstractC0091b.m373a(f12) : c0090a.m371o(c0104o);
    }

    /* JADX INFO: renamed from: a */
    float m364a(C0090a c0090a) {
        float fM370l = m370l() - c0090a.m370l();
        float fM365g = m365g() - c0090a.m365g();
        float fM366h = m366h() - c0090a.m366h();
        return (float) (Math.pow(Math.sqrt((fM370l * fM370l) + (fM365g * fM365g) + (fM366h * fM366h)), 0.63d) * 1.41d);
    }

    /* JADX INFO: renamed from: g */
    float m365g() {
        return this.f403h;
    }

    /* JADX INFO: renamed from: h */
    float m366h() {
        return this.f404i;
    }

    /* JADX INFO: renamed from: i */
    float m367i() {
        return this.f397b;
    }

    /* JADX INFO: renamed from: j */
    float m368j() {
        return this.f396a;
    }

    /* JADX INFO: renamed from: k */
    float m369k() {
        return this.f398c;
    }

    /* JADX INFO: renamed from: l */
    float m370l() {
        return this.f402g;
    }

    /* JADX INFO: renamed from: o */
    int m371o(C0104o c0104o) {
        float fPow = (float) Math.pow(((double) ((((double) m367i()) == 0.0d || ((double) m369k()) == 0.0d) ? 0.0f : m367i() / ((float) Math.sqrt(((double) m369k()) / 100.0d)))) / Math.pow(1.64d - Math.pow(0.29d, c0104o.m473e()), 0.73d), 1.1111111111111112d);
        double dM368j = (m368j() * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + dM368j) + 3.8d)) * 0.25f;
        float fM469a = c0104o.m469a() * ((float) Math.pow(((double) m369k()) / 100.0d, (1.0d / ((double) c0104o.m470b())) / ((double) c0104o.m478j())));
        float fM475g = fCos * 3846.1538f * c0104o.m475g() * c0104o.m476h();
        float fM474f = fM469a / c0104o.m474f();
        float fSin = (float) Math.sin(dM368j);
        float fCos2 = (float) Math.cos(dM368j);
        float f10 = (((0.305f + fM474f) * 23.0f) * fPow) / (((fM475g * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f11 = fCos2 * f10;
        float f12 = f10 * fSin;
        float f13 = fM474f * 460.0f;
        float f14 = (((451.0f * f11) + f13) + (288.0f * f12)) / 1403.0f;
        float f15 = ((f13 - (891.0f * f11)) - (261.0f * f12)) / 1403.0f;
        float f16 = ((f13 - (f11 * 220.0f)) - (f12 * 6300.0f)) / 1403.0f;
        float fSignum = Math.signum(f14) * (100.0f / c0104o.m471c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f14)) * 27.13d) / (400.0d - ((double) Math.abs(f14)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f15) * (100.0f / c0104o.m471c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f15)) * 27.13d) / (400.0d - ((double) Math.abs(f15)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f16) * (100.0f / c0104o.m471c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f16)) * 27.13d) / (400.0d - ((double) Math.abs(f16)))), 2.380952380952381d));
        float f17 = fSignum / c0104o.m477i()[0];
        float f18 = fSignum2 / c0104o.m477i()[1];
        float f19 = fSignum3 / c0104o.m477i()[2];
        float[][] fArr = AbstractC0091b.f406b;
        float[] fArr2 = fArr[0];
        float f20 = (fArr2[0] * f17) + (fArr2[1] * f18) + (fArr2[2] * f19);
        float[] fArr3 = fArr[1];
        float f21 = (fArr3[0] * f17) + (fArr3[1] * f18) + (fArr3[2] * f19);
        float[] fArr4 = fArr[2];
        return AbstractC0225d.m878b(f20, f21, (f17 * fArr4[0]) + (f18 * fArr4[1]) + (f19 * fArr4[2]));
    }

    /* JADX INFO: renamed from: p */
    int m372p() {
        return m371o(C0104o.f438k);
    }
}
