package io.sentry.android.core;

/* JADX INFO: renamed from: io.sentry.android.core.U0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7106U0 {

    /* JADX INFO: renamed from: a */
    private int f28053a;

    /* JADX INFO: renamed from: b */
    private int f28054b;

    /* JADX INFO: renamed from: c */
    private long f28055c;

    /* JADX INFO: renamed from: d */
    private long f28056d;

    /* JADX INFO: renamed from: e */
    private long f28057e;

    /* JADX INFO: renamed from: a */
    public void m31038a(long j10, long j11, boolean z10, boolean z11) {
        this.f28057e += j10;
        if (z11) {
            this.f28056d += j11;
            this.f28054b++;
        } else if (z10) {
            this.f28055c += j11;
            this.f28053a++;
        }
    }

    /* JADX INFO: renamed from: b */
    public int m31039b() {
        return this.f28054b;
    }

    /* JADX INFO: renamed from: c */
    public long m31040c() {
        return this.f28056d;
    }

    /* JADX INFO: renamed from: d */
    public int m31041d() {
        return this.f28053a;
    }

    /* JADX INFO: renamed from: e */
    public long m31042e() {
        return this.f28055c;
    }

    /* JADX INFO: renamed from: f */
    public int m31043f() {
        return this.f28053a + this.f28054b;
    }

    /* JADX INFO: renamed from: g */
    public long m31044g() {
        return this.f28057e;
    }
}
