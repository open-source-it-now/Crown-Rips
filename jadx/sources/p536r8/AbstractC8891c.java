package p536r8;

/* JADX INFO: renamed from: r8.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8891c {
    /* JADX INFO: renamed from: a */
    private static final int m38019a(int i10, int i11, int i12) {
        return m38023e(m38023e(i10, i12) - m38023e(i11, i12), i12);
    }

    /* JADX INFO: renamed from: b */
    private static final long m38020b(long j10, long j11, long j12) {
        return m38024f(m38024f(j10, j12) - m38024f(j11, j12), j12);
    }

    /* JADX INFO: renamed from: c */
    public static final int m38021c(int i10, int i11, int i12) {
        if (i12 > 0) {
            if (i10 < i11) {
                return i11 - m38019a(i11, i10, i12);
            }
        } else {
            if (i12 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i10 > i11) {
                return i11 + m38019a(i10, i11, -i12);
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: d */
    public static final long m38022d(long j10, long j11, long j12) {
        if (j12 > 0) {
            return j10 >= j11 ? j11 : j11 - m38020b(j11, j10, j12);
        }
        if (j12 < 0) {
            return j10 <= j11 ? j11 : j11 + m38020b(j10, j11, -j12);
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    /* JADX INFO: renamed from: e */
    private static final int m38023e(int i10, int i11) {
        int i12 = i10 % i11;
        return i12 >= 0 ? i12 : i12 + i11;
    }

    /* JADX INFO: renamed from: f */
    private static final long m38024f(long j10, long j11) {
        long j12 = j10 % j11;
        return j12 >= 0 ? j12 : j12 + j11;
    }
}
