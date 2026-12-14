package p530r2;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;
import p554t2.InterfaceC9034b;

/* JADX INFO: renamed from: r2.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8857c {

    /* JADX INFO: renamed from: a */
    private final InterfaceC9034b f33166a;

    /* JADX INFO: renamed from: b */
    private boolean f33167b;

    /* JADX INFO: renamed from: c */
    private long f33168c;

    /* JADX INFO: renamed from: d */
    private long f33169d;

    /* JADX INFO: renamed from: e */
    private long f33170e;

    /* JADX INFO: renamed from: f */
    private long f33171f;

    /* JADX INFO: renamed from: g */
    private long f33172g;

    /* JADX INFO: renamed from: h */
    private long f33173h;

    /* JADX INFO: renamed from: i */
    private long f33174i;

    /* JADX INFO: renamed from: j */
    private int f33175j;

    /* JADX INFO: renamed from: k */
    private int f33176k;

    /* JADX INFO: renamed from: l */
    private int f33177l;

    public C8857c(InterfaceC9034b frameScheduler) {
        Intrinsics.checkNotNullParameter(frameScheduler, "frameScheduler");
        this.f33166a = frameScheduler;
        this.f33168c = 8L;
        this.f33175j = -1;
        this.f33176k = -1;
    }

    /* JADX INFO: renamed from: d */
    private final long m37871d() {
        return SystemClock.uptimeMillis();
    }

    /* JADX INFO: renamed from: a */
    public final int m37872a() {
        long jM37871d = this.f33167b ? (m37871d() - this.f33171f) + this.f33169d : Math.max(this.f33173h, 0L);
        int iMo38733b = this.f33166a.mo38733b(jM37871d, this.f33173h);
        this.f33173h = jM37871d;
        return iMo38733b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m37873b() {
        return this.f33167b;
    }

    /* JADX INFO: renamed from: c */
    public final long m37874c() {
        if (!this.f33167b) {
            return -1L;
        }
        long jMo38732a = this.f33166a.mo38732a(m37871d() - this.f33171f);
        if (jMo38732a == -1) {
            this.f33167b = false;
            return -1L;
        }
        long j10 = jMo38732a + this.f33168c;
        this.f33172g = this.f33171f + j10;
        return j10;
    }

    /* JADX INFO: renamed from: e */
    public final void m37875e() {
        this.f33177l++;
    }

    /* JADX INFO: renamed from: f */
    public final void m37876f(int i10) {
        this.f33175j = i10;
    }

    /* JADX INFO: renamed from: g */
    public final void m37877g(boolean z10) {
        this.f33167b = z10;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m37878h() {
        return this.f33175j != -1 && m37871d() >= this.f33172g;
    }

    /* JADX INFO: renamed from: i */
    public final void m37879i() {
        if (this.f33167b) {
            return;
        }
        long jM37871d = m37871d();
        long j10 = jM37871d - this.f33170e;
        this.f33171f = j10;
        this.f33172g = j10;
        this.f33173h = jM37871d - this.f33174i;
        this.f33175j = this.f33176k;
        this.f33167b = true;
    }

    /* JADX INFO: renamed from: j */
    public final void m37880j() {
        if (this.f33167b) {
            long jM37871d = m37871d();
            this.f33170e = jM37871d - this.f33171f;
            this.f33174i = jM37871d - this.f33173h;
            this.f33171f = 0L;
            this.f33172g = 0L;
            this.f33173h = -1L;
            this.f33175j = -1;
            this.f33167b = false;
        }
    }
}
