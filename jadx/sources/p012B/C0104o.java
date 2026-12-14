package p012B;

/* JADX INFO: renamed from: B.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0104o {

    /* JADX INFO: renamed from: k */
    static final C0104o f438k = m468k(AbstractC0091b.f407c, (float) ((((double) AbstractC0091b.m380h(50.0f)) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);

    /* JADX INFO: renamed from: a */
    private final float f439a;

    /* JADX INFO: renamed from: b */
    private final float f440b;

    /* JADX INFO: renamed from: c */
    private final float f441c;

    /* JADX INFO: renamed from: d */
    private final float f442d;

    /* JADX INFO: renamed from: e */
    private final float f443e;

    /* JADX INFO: renamed from: f */
    private final float f444f;

    /* JADX INFO: renamed from: g */
    private final float[] f445g;

    /* JADX INFO: renamed from: h */
    private final float f446h;

    /* JADX INFO: renamed from: i */
    private final float f447i;

    /* JADX INFO: renamed from: j */
    private final float f448j;

    private C0104o(float f10, float f11, float f12, float f13, float f14, float f15, float[] fArr, float f16, float f17, float f18) {
        this.f444f = f10;
        this.f439a = f11;
        this.f440b = f12;
        this.f441c = f13;
        this.f442d = f14;
        this.f443e = f15;
        this.f445g = fArr;
        this.f446h = f16;
        this.f447i = f17;
        this.f448j = f18;
    }

    /* JADX INFO: renamed from: k */
    static C0104o m468k(float[] fArr, float f10, float f11, float f12, boolean z10) {
        float[][] fArr2 = AbstractC0091b.f405a;
        float f13 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f14 = fArr3[0] * f13;
        float f15 = fArr[1];
        float f16 = f14 + (fArr3[1] * f15);
        float f17 = fArr[2];
        float f18 = f16 + (fArr3[2] * f17);
        float[] fArr4 = fArr2[1];
        float f19 = (fArr4[0] * f13) + (fArr4[1] * f15) + (fArr4[2] * f17);
        float[] fArr5 = fArr2[2];
        float f20 = (f13 * fArr5[0]) + (f15 * fArr5[1]) + (f17 * fArr5[2]);
        float f21 = (f12 / 10.0f) + 0.8f;
        float fM376d = ((double) f21) >= 0.9d ? AbstractC0091b.m376d(0.59f, 0.69f, (f21 - 0.9f) * 10.0f) : AbstractC0091b.m376d(0.525f, 0.59f, (f21 - 0.8f) * 10.0f);
        float fExp = z10 ? 1.0f : (1.0f - (((float) Math.exp(((-f10) - 42.0f) / 92.0f)) * 0.2777778f)) * f21;
        double d10 = fExp;
        if (d10 > 1.0d) {
            fExp = 1.0f;
        } else if (d10 < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f18) * fExp) + 1.0f) - fExp, (((100.0f / f19) * fExp) + 1.0f) - fExp, (((100.0f / f20) * fExp) + 1.0f) - fExp};
        float f22 = 1.0f / ((5.0f * f10) + 1.0f);
        float f23 = f22 * f22 * f22 * f22;
        float f24 = 1.0f - f23;
        float fCbrt = (f23 * f10) + (0.1f * f24 * f24 * ((float) Math.cbrt(((double) f10) * 5.0d)));
        float fM380h = AbstractC0091b.m380h(f11) / fArr[1];
        double d11 = fM380h;
        float fSqrt = ((float) Math.sqrt(d11)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d11, 0.2d));
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f18)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f19)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f20)) / 100.0d, 0.42d)};
        float f25 = fArr7[0];
        float f26 = (f25 * 400.0f) / (f25 + 27.13f);
        float f27 = fArr7[1];
        float f28 = (f27 * 400.0f) / (f27 + 27.13f);
        float f29 = fArr7[2];
        float[] fArr8 = {f26, f28, (400.0f * f29) / (f29 + 27.13f)};
        return new C0104o(fM380h, ((fArr8[0] * 2.0f) + fArr8[1] + (fArr8[2] * 0.05f)) * fPow, fPow, fPow, fM376d, f21, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    /* JADX INFO: renamed from: a */
    float m469a() {
        return this.f439a;
    }

    /* JADX INFO: renamed from: b */
    float m470b() {
        return this.f442d;
    }

    /* JADX INFO: renamed from: c */
    float m471c() {
        return this.f446h;
    }

    /* JADX INFO: renamed from: d */
    float m472d() {
        return this.f447i;
    }

    /* JADX INFO: renamed from: e */
    float m473e() {
        return this.f444f;
    }

    /* JADX INFO: renamed from: f */
    float m474f() {
        return this.f440b;
    }

    /* JADX INFO: renamed from: g */
    float m475g() {
        return this.f443e;
    }

    /* JADX INFO: renamed from: h */
    float m476h() {
        return this.f441c;
    }

    /* JADX INFO: renamed from: i */
    float[] m477i() {
        return this.f445g;
    }

    /* JADX INFO: renamed from: j */
    float m478j() {
        return this.f448j;
    }
}
