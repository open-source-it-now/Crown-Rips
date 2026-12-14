package p544s3;

import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s3.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8938g extends AbstractC8936e {

    /* JADX INFO: renamed from: e */
    private double f33498e;

    /* JADX INFO: renamed from: f */
    private double f33499f;

    /* JADX INFO: renamed from: g */
    private long f33500g;

    /* JADX INFO: renamed from: h */
    private double f33501h;

    /* JADX INFO: renamed from: i */
    private double f33502i;

    /* JADX INFO: renamed from: j */
    private int f33503j;

    /* JADX INFO: renamed from: k */
    private int f33504k;

    public C8938g(ReadableMap config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.f33500g = -1L;
        this.f33503j = 1;
        this.f33504k = 1;
        mo38218a(config);
    }

    @Override // p544s3.AbstractC8936e
    /* JADX INFO: renamed from: a */
    public void mo38218a(ReadableMap config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.f33498e = config.getDouble("velocity");
        this.f33499f = config.getDouble("deceleration");
        this.f33500g = -1L;
        this.f33501h = 0.0d;
        this.f33502i = 0.0d;
        int i10 = config.hasKey("iterations") ? config.getInt("iterations") : 1;
        this.f33503j = i10;
        this.f33504k = 1;
        this.f33485a = i10 == 0;
    }

    @Override // p544s3.AbstractC8936e
    /* JADX INFO: renamed from: b */
    public void mo38219b(long j10) {
        C8957z c8957z = this.f33486b;
        if (c8957z == null) {
            throw new IllegalArgumentException("Animated value should not be null");
        }
        long j11 = j10 / ((long) 1000000);
        if (this.f33500g == -1) {
            this.f33500g = j11 - ((long) 16);
            double d10 = this.f33501h;
            if (d10 == this.f33502i) {
                this.f33501h = c8957z.f33603f;
            } else {
                c8957z.f33603f = d10;
            }
            this.f33502i = c8957z.f33603f;
        }
        double d11 = this.f33501h;
        double d12 = this.f33498e;
        double d13 = 1;
        double d14 = this.f33499f;
        double dExp = d11 + ((d12 / (d13 - d14)) * (d13 - Math.exp((-(d13 - d14)) * (j11 - this.f33500g))));
        if (Math.abs(this.f33502i - dExp) < 0.1d) {
            int i10 = this.f33503j;
            if (i10 != -1 && this.f33504k >= i10) {
                this.f33485a = true;
                return;
            } else {
                this.f33500g = -1L;
                this.f33504k++;
            }
        }
        this.f33502i = dExp;
        c8957z.f33603f = dExp;
    }
}
