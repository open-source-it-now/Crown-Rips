package p185P4;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* JADX INFO: renamed from: P4.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1913d {

    /* JADX INFO: renamed from: a */
    private long f6824a;

    /* JADX INFO: renamed from: b */
    private long f6825b;

    /* JADX INFO: renamed from: c */
    private TimeInterpolator f6826c;

    /* JADX INFO: renamed from: d */
    private int f6827d;

    /* JADX INFO: renamed from: e */
    private int f6828e;

    public C1913d(long j10, long j11) {
        this.f6826c = null;
        this.f6827d = 0;
        this.f6828e = 1;
        this.f6824a = j10;
        this.f6825b = j11;
    }

    /* JADX INFO: renamed from: a */
    static C1913d m7394a(ValueAnimator valueAnimator) {
        C1913d c1913d = new C1913d(valueAnimator.getStartDelay(), valueAnimator.getDuration(), valueAnimator.getInterpolator());
        c1913d.f6827d = valueAnimator.getRepeatCount();
        c1913d.f6828e = valueAnimator.getRepeatMode();
        return c1913d;
    }

    /* JADX INFO: renamed from: b */
    public long m7395b() {
        return this.f6824a;
    }

    /* JADX INFO: renamed from: c */
    public long m7396c() {
        return this.f6825b;
    }

    /* JADX INFO: renamed from: d */
    public TimeInterpolator m7397d() {
        TimeInterpolator timeInterpolator = this.f6826c;
        return timeInterpolator != null ? timeInterpolator : AbstractC1910a.f6818b;
    }

    /* JADX INFO: renamed from: e */
    public int m7398e() {
        return this.f6827d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1913d)) {
            return false;
        }
        C1913d c1913d = (C1913d) obj;
        if (m7395b() == c1913d.m7395b() && m7396c() == c1913d.m7396c() && m7398e() == c1913d.m7398e() && m7399f() == c1913d.m7399f()) {
            return m7397d().getClass().equals(c1913d.m7397d().getClass());
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int m7399f() {
        return this.f6828e;
    }

    public int hashCode() {
        return (((((((((int) (m7395b() ^ (m7395b() >>> 32))) * 31) + ((int) (m7396c() ^ (m7396c() >>> 32)))) * 31) + m7397d().getClass().hashCode()) * 31) + m7398e()) * 31) + m7399f();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + m7395b() + " duration: " + m7396c() + " interpolator: " + m7397d().getClass() + " repeatCount: " + m7398e() + " repeatMode: " + m7399f() + "}\n";
    }

    public C1913d(long j10, long j11, TimeInterpolator timeInterpolator) {
        this.f6827d = 0;
        this.f6828e = 1;
        this.f6824a = j10;
        this.f6825b = j11;
        this.f6826c = timeInterpolator;
    }
}
