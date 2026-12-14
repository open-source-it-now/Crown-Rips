package p544s3;

import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s3.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8952u extends AbstractC8936e {

    /* JADX INFO: renamed from: u */
    public static final a f33567u = new a(null);

    /* JADX INFO: renamed from: e */
    private long f33568e;

    /* JADX INFO: renamed from: f */
    private boolean f33569f;

    /* JADX INFO: renamed from: g */
    private double f33570g;

    /* JADX INFO: renamed from: h */
    private double f33571h;

    /* JADX INFO: renamed from: i */
    private double f33572i;

    /* JADX INFO: renamed from: j */
    private double f33573j;

    /* JADX INFO: renamed from: k */
    private boolean f33574k;

    /* JADX INFO: renamed from: l */
    private final b f33575l;

    /* JADX INFO: renamed from: m */
    private double f33576m;

    /* JADX INFO: renamed from: n */
    private double f33577n;

    /* JADX INFO: renamed from: o */
    private double f33578o;

    /* JADX INFO: renamed from: p */
    private double f33579p;

    /* JADX INFO: renamed from: q */
    private double f33580q;

    /* JADX INFO: renamed from: r */
    private int f33581r;

    /* JADX INFO: renamed from: s */
    private int f33582s;

    /* JADX INFO: renamed from: t */
    private double f33583t;

    /* JADX INFO: renamed from: s3.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: s3.u$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private double f33584a;

        /* JADX INFO: renamed from: b */
        private double f33585b;

        public b(double d10, double d11) {
            this.f33584a = d10;
            this.f33585b = d11;
        }

        /* JADX INFO: renamed from: a */
        public final double m38282a() {
            return this.f33584a;
        }

        /* JADX INFO: renamed from: b */
        public final double m38283b() {
            return this.f33585b;
        }

        /* JADX INFO: renamed from: c */
        public final void m38284c(double d10) {
            this.f33584a = d10;
        }

        /* JADX INFO: renamed from: d */
        public final void m38285d(double d10) {
            this.f33585b = d10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Double.compare(this.f33584a, bVar.f33584a) == 0 && Double.compare(this.f33585b, bVar.f33585b) == 0;
        }

        public int hashCode() {
            return (Double.hashCode(this.f33584a) * 31) + Double.hashCode(this.f33585b);
        }

        public String toString() {
            return "PhysicsState(position=" + this.f33584a + ", velocity=" + this.f33585b + ")";
        }

        public /* synthetic */ b(double d10, double d11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0.0d : d10, (i10 & 2) != 0 ? 0.0d : d11);
        }
    }

    public C8952u(ReadableMap config) {
        Intrinsics.checkNotNullParameter(config, "config");
        b bVar = new b(0.0d, 0.0d, 3, null);
        this.f33575l = bVar;
        bVar.m38285d(config.getDouble("initialVelocity"));
        mo38218a(config);
    }

    /* JADX INFO: renamed from: c */
    private final void m38278c(double d10) {
        double dSin;
        double dSin2;
        if (m38280e()) {
            return;
        }
        this.f33580q += d10 <= 0.064d ? d10 : 0.064d;
        double d11 = this.f33571h;
        double d12 = this.f33572i;
        double d13 = this.f33570g;
        double d14 = -this.f33573j;
        double dSqrt = d11 / (((double) 2) * Math.sqrt(d13 * d12));
        double dSqrt2 = Math.sqrt(d13 / d12);
        double dSqrt3 = Math.sqrt(1.0d - (dSqrt * dSqrt)) * dSqrt2;
        double d15 = this.f33577n - this.f33576m;
        double d16 = this.f33580q;
        if (dSqrt < 1.0d) {
            double dExp = Math.exp((-dSqrt) * dSqrt2 * d16);
            double d17 = dSqrt2 * dSqrt;
            double d18 = d14 + (d17 * d15);
            double d19 = d16 * dSqrt3;
            dSin2 = this.f33577n - ((((d18 / dSqrt3) * Math.sin(d19)) + (Math.cos(d19) * d15)) * dExp);
            dSin = ((d17 * dExp) * (((Math.sin(d19) * d18) / dSqrt3) + (Math.cos(d19) * d15))) - (dExp * ((Math.cos(d19) * d18) - ((dSqrt3 * d15) * Math.sin(d19))));
        } else {
            double dExp2 = Math.exp((-dSqrt2) * d16);
            double d20 = this.f33577n - (((((dSqrt2 * d15) + d14) * d16) + d15) * dExp2);
            dSin = dExp2 * ((d14 * ((d16 * dSqrt2) - ((double) 1))) + (d16 * d15 * dSqrt2 * dSqrt2));
            dSin2 = d20;
        }
        this.f33575l.m38284c(dSin2);
        this.f33575l.m38285d(dSin);
        if (m38280e() || (this.f33574k && m38281f())) {
            if (this.f33570g > 0.0d) {
                double d21 = this.f33577n;
                this.f33576m = d21;
                this.f33575l.m38284c(d21);
            } else {
                double dM38282a = this.f33575l.m38282a();
                this.f33577n = dM38282a;
                this.f33576m = dM38282a;
            }
            this.f33575l.m38285d(0.0d);
        }
    }

    /* JADX INFO: renamed from: d */
    private final double m38279d(b bVar) {
        return Math.abs(this.f33577n - bVar.m38282a());
    }

    /* JADX INFO: renamed from: e */
    private final boolean m38280e() {
        if (Math.abs(this.f33575l.m38283b()) <= this.f33578o) {
            return m38279d(this.f33575l) <= this.f33579p || this.f33570g == 0.0d;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private final boolean m38281f() {
        if (this.f33570g <= 0.0d) {
            return false;
        }
        if (this.f33576m >= this.f33577n || this.f33575l.m38282a() <= this.f33577n) {
            return this.f33576m > this.f33577n && this.f33575l.m38282a() < this.f33577n;
        }
        return true;
    }

    @Override // p544s3.AbstractC8936e
    /* JADX INFO: renamed from: a */
    public void mo38218a(ReadableMap config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.f33570g = config.getDouble("stiffness");
        this.f33571h = config.getDouble("damping");
        this.f33572i = config.getDouble("mass");
        this.f33573j = this.f33575l.m38283b();
        this.f33577n = config.getDouble("toValue");
        this.f33578o = config.getDouble("restSpeedThreshold");
        this.f33579p = config.getDouble("restDisplacementThreshold");
        this.f33574k = config.getBoolean("overshootClamping");
        int i10 = config.hasKey("iterations") ? config.getInt("iterations") : 1;
        this.f33581r = i10;
        this.f33485a = i10 == 0;
        this.f33582s = 0;
        this.f33580q = 0.0d;
        this.f33569f = false;
    }

    @Override // p544s3.AbstractC8936e
    /* JADX INFO: renamed from: b */
    public void mo38219b(long j10) {
        C8957z c8957z = this.f33486b;
        if (c8957z == null) {
            throw new IllegalArgumentException("Animated value should not be null");
        }
        long j11 = j10 / ((long) 1000000);
        if (!this.f33569f) {
            if (this.f33582s == 0) {
                this.f33583t = c8957z.f33603f;
                this.f33582s = 1;
            }
            this.f33575l.m38284c(c8957z.f33603f);
            this.f33576m = this.f33575l.m38282a();
            this.f33568e = j11;
            this.f33580q = 0.0d;
            this.f33569f = true;
        }
        m38278c((j11 - this.f33568e) / 1000.0d);
        this.f33568e = j11;
        c8957z.f33603f = this.f33575l.m38282a();
        if (m38280e()) {
            int i10 = this.f33581r;
            if (i10 != -1 && this.f33582s >= i10) {
                this.f33485a = true;
                return;
            }
            this.f33569f = false;
            c8957z.f33603f = this.f33583t;
            this.f33582s++;
        }
    }
}
