package p243U2;

import p098I1.AbstractC0924k;

/* JADX INFO: renamed from: U2.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2488r {

    /* JADX INFO: renamed from: a */
    public static final C2488r f8730a = new C2488r();

    private C2488r() {
    }

    /* JADX INFO: renamed from: a */
    public static final int m9578a(int i10, int i11, int i12) {
        return Math.min(Math.max(0, i12 - i10), i11);
    }

    /* JADX INFO: renamed from: b */
    public static final void m9579b(int i10, int i11, int i12, int i13, int i14) {
        AbstractC0924k.m3499d(i13 >= 0, "count (%d) ! >= 0", Integer.valueOf(i13));
        AbstractC0924k.m3499d(i10 >= 0, "offset (%d) ! >= 0", Integer.valueOf(i10));
        AbstractC0924k.m3499d(i12 >= 0, "otherOffset (%d) ! >= 0", Integer.valueOf(i12));
        AbstractC0924k.m3499d(i10 + i13 <= i14, "offset (%d) + count (%d) ! <= %d", Integer.valueOf(i10), Integer.valueOf(i13), Integer.valueOf(i14));
        AbstractC0924k.m3499d(i12 + i13 <= i11, "otherOffset (%d) + count (%d) ! <= %d", Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i11));
    }
}
