package p515q;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8655a {

    /* JADX INFO: renamed from: a */
    public static final int[] f32508a = new int[0];

    /* JADX INFO: renamed from: b */
    public static final long[] f32509b = new long[0];

    /* JADX INFO: renamed from: c */
    public static final Object[] f32510c = new Object[0];

    /* JADX INFO: renamed from: a */
    public static final int m37218a(int[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        int i12 = i10 - 1;
        int i13 = 0;
        while (i13 <= i12) {
            int i14 = (i13 + i12) >>> 1;
            int i15 = array[i14];
            if (i15 < i11) {
                i13 = i14 + 1;
            } else {
                if (i15 <= i11) {
                    return i14;
                }
                i12 = i14 - 1;
            }
        }
        return ~i13;
    }

    /* JADX INFO: renamed from: b */
    public static final int m37219b(long[] array, int i10, long j10) {
        Intrinsics.checkNotNullParameter(array, "array");
        int i11 = i10 - 1;
        int i12 = 0;
        while (i12 <= i11) {
            int i13 = (i12 + i11) >>> 1;
            long j11 = array[i13];
            if (j11 < j10) {
                i12 = i13 + 1;
            } else {
                if (j11 <= j10) {
                    return i13;
                }
                i11 = i13 - 1;
            }
        }
        return ~i12;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m37220c(Object obj, Object obj2) {
        return Intrinsics.m34617b(obj, obj2);
    }

    /* JADX INFO: renamed from: d */
    public static final int m37221d(int i10) {
        for (int i11 = 4; i11 < 32; i11++) {
            int i12 = (1 << i11) - 12;
            if (i10 <= i12) {
                return i12;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: e */
    public static final int m37222e(int i10) {
        return m37221d(i10 * 4) / 4;
    }

    /* JADX INFO: renamed from: f */
    public static final int m37223f(int i10) {
        return m37221d(i10 * 8) / 8;
    }
}
