package kotlin.random;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.random.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8049e {
    /* JADX INFO: renamed from: a */
    public static final String m34682a(Object from, Object until) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(until, "until");
        return "Random range is empty: [" + from + ", " + until + ").";
    }

    /* JADX INFO: renamed from: b */
    public static final void m34683b(int i10, int i11) {
        if (i11 <= i10) {
            throw new IllegalArgumentException(m34682a(Integer.valueOf(i10), Integer.valueOf(i11)).toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m34684c(int i10) {
        return 31 - Integer.numberOfLeadingZeros(i10);
    }

    /* JADX INFO: renamed from: d */
    public static final int m34685d(int i10, int i11) {
        return (i10 >>> (32 - i11)) & ((-i11) >> 31);
    }
}
