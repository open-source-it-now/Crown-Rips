package p243U2;

import android.util.SparseIntArray;

/* JADX INFO: renamed from: U2.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2481k {

    /* JADX INFO: renamed from: a */
    public static final C2481k f8719a = new C2481k();

    /* JADX INFO: renamed from: b */
    private static final int f8720b = Runtime.getRuntime().availableProcessors();

    private C2481k() {
    }

    /* JADX INFO: renamed from: a */
    public static final SparseIntArray m9564a(int i10, int i11, int i12) {
        SparseIntArray sparseIntArray = new SparseIntArray();
        while (i10 <= i11) {
            sparseIntArray.put(i10, i12);
            i10 *= 2;
        }
        return sparseIntArray;
    }

    /* JADX INFO: renamed from: b */
    public static final C2496z m9565b() {
        int i10 = f8720b;
        return new C2496z(4194304, i10 * 4194304, m9564a(131072, 4194304, i10), 131072, 4194304, i10);
    }
}
