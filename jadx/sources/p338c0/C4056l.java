package p338c0;

/* JADX INFO: renamed from: c0.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4056l {

    /* JADX INFO: renamed from: a */
    double f16684a;

    /* JADX INFO: renamed from: b */
    double f16685b;

    /* JADX INFO: renamed from: c */
    private boolean f16686c;

    /* JADX INFO: renamed from: d */
    private double f16687d;

    /* JADX INFO: renamed from: e */
    private double f16688e;

    /* JADX INFO: renamed from: f */
    private double f16689f;

    /* JADX INFO: renamed from: g */
    private double f16690g;

    /* JADX INFO: renamed from: h */
    private double f16691h;

    /* JADX INFO: renamed from: i */
    private double f16692i;

    /* JADX INFO: renamed from: j */
    private final AbstractC4052h.o f16693j;

    public C4056l() {
        this.f16684a = Math.sqrt(1500.0d);
        this.f16685b = 0.5d;
        this.f16686c = false;
        this.f16692i = Double.MAX_VALUE;
        this.f16693j = new AbstractC4052h.o();
    }

    /* JADX INFO: renamed from: d */
    private void m18343d() {
        if (this.f16686c) {
            return;
        }
        if (this.f16692i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d10 = this.f16685b;
        if (d10 > 1.0d) {
            double d11 = this.f16684a;
            this.f16689f = ((-d10) * d11) + (d11 * Math.sqrt((d10 * d10) - 1.0d));
            double d12 = this.f16685b;
            double d13 = this.f16684a;
            this.f16690g = ((-d12) * d13) - (d13 * Math.sqrt((d12 * d12) - 1.0d));
        } else if (d10 >= 0.0d && d10 < 1.0d) {
            this.f16691h = this.f16684a * Math.sqrt(1.0d - (d10 * d10));
        }
        this.f16686c = true;
    }

    /* JADX INFO: renamed from: a */
    public float m18344a() {
        return (float) this.f16685b;
    }

    /* JADX INFO: renamed from: b */
    public float m18345b() {
        return (float) this.f16692i;
    }

    /* JADX INFO: renamed from: c */
    public float m18346c() {
        double d10 = this.f16684a;
        return (float) (d10 * d10);
    }

    /* JADX INFO: renamed from: e */
    public boolean m18347e(float f10, float f11) {
        return ((double) Math.abs(f11)) < this.f16688e && ((double) Math.abs(f10 - m18345b())) < this.f16687d;
    }

    /* JADX INFO: renamed from: f */
    public C4056l m18348f(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f16685b = f10;
        this.f16686c = false;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C4056l m18349g(float f10) {
        this.f16692i = f10;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public C4056l m18350h(float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f16684a = Math.sqrt(f10);
        this.f16686c = false;
        return this;
    }

    /* JADX INFO: renamed from: i */
    void m18351i(double d10) {
        double dAbs = Math.abs(d10);
        this.f16687d = dAbs;
        this.f16688e = dAbs * 62.5d;
    }

    /* JADX INFO: renamed from: j */
    AbstractC4052h.o m18352j(double d10, double d11, long j10) {
        double dPow;
        double dCos;
        m18343d();
        double d12 = j10 / 1000.0d;
        double d13 = d10 - this.f16692i;
        double d14 = this.f16685b;
        if (d14 > 1.0d) {
            double d15 = this.f16690g;
            double d16 = this.f16689f;
            double d17 = d13 - (((d15 * d13) - d11) / (d15 - d16));
            double d18 = ((d13 * d15) - d11) / (d15 - d16);
            dPow = (Math.pow(2.718281828459045d, d15 * d12) * d17) + (Math.pow(2.718281828459045d, this.f16689f * d12) * d18);
            double d19 = this.f16690g;
            double dPow2 = d17 * d19 * Math.pow(2.718281828459045d, d19 * d12);
            double d20 = this.f16689f;
            dCos = dPow2 + (d18 * d20 * Math.pow(2.718281828459045d, d20 * d12));
        } else if (d14 == 1.0d) {
            double d21 = this.f16684a;
            double d22 = d11 + (d21 * d13);
            double d23 = d13 + (d22 * d12);
            dPow = Math.pow(2.718281828459045d, (-d21) * d12) * d23;
            double dPow3 = d23 * Math.pow(2.718281828459045d, (-this.f16684a) * d12);
            double d24 = this.f16684a;
            dCos = (d22 * Math.pow(2.718281828459045d, (-d24) * d12)) + (dPow3 * (-d24));
        } else {
            double d25 = 1.0d / this.f16691h;
            double d26 = this.f16684a;
            double d27 = d25 * ((d14 * d26 * d13) + d11);
            dPow = Math.pow(2.718281828459045d, (-d14) * d26 * d12) * ((Math.cos(this.f16691h * d12) * d13) + (Math.sin(this.f16691h * d12) * d27));
            double d28 = this.f16684a;
            double d29 = this.f16685b;
            double dPow4 = Math.pow(2.718281828459045d, (-d29) * d28 * d12);
            double d30 = this.f16691h;
            double dSin = (-d30) * d13 * Math.sin(d30 * d12);
            double d31 = this.f16691h;
            dCos = ((-d28) * dPow * d29) + (dPow4 * (dSin + (d27 * d31 * Math.cos(d31 * d12))));
        }
        AbstractC4052h.o oVar = this.f16693j;
        oVar.f16678a = (float) (dPow + this.f16692i);
        oVar.f16679b = (float) dCos;
        return oVar;
    }

    public C4056l(float f10) {
        this.f16684a = Math.sqrt(1500.0d);
        this.f16685b = 0.5d;
        this.f16686c = false;
        this.f16692i = Double.MAX_VALUE;
        this.f16693j = new AbstractC4052h.o();
        this.f16692i = f10;
    }
}
