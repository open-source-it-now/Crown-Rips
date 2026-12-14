package androidx.collection;

/* JADX INFO: renamed from: androidx.collection.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3502p {

    /* JADX INFO: renamed from: a */
    public static final long[] f13036a = {-9187201950435737345L, -1};

    /* JADX INFO: renamed from: b */
    private static final C3500n f13037b = new C3500n(0);

    /* JADX INFO: renamed from: a */
    public static final int m14187a(int i10) {
        if (i10 == 7) {
            return 6;
        }
        return i10 - (i10 / 8);
    }

    /* JADX INFO: renamed from: b */
    public static final int m14188b(int i10) {
        if (i10 == 0) {
            return 6;
        }
        return (i10 * 2) + 1;
    }

    /* JADX INFO: renamed from: c */
    public static final int m14189c(int i10) {
        if (i10 > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i10);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public static final int m14190d(int i10) {
        if (i10 == 7) {
            return 8;
        }
        return i10 + ((i10 - 1) / 7);
    }
}
