package p243U2;

import android.util.SparseIntArray;

/* JADX INFO: renamed from: U2.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2479i {

    /* JADX INFO: renamed from: a */
    public static final C2479i f8716a = new C2479i();

    /* JADX INFO: renamed from: b */
    private static final SparseIntArray f8717b = new SparseIntArray(0);

    private C2479i() {
    }

    /* JADX INFO: renamed from: a */
    public static final C2496z m9561a() {
        return new C2496z(0, f8716a.m9562b(), f8717b);
    }

    /* JADX INFO: renamed from: b */
    private final int m9562b() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        return iMin > 16777216 ? (iMin / 4) * 3 : iMin / 2;
    }
}
