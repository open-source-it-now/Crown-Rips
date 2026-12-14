package p613xb;

/* JADX INFO: renamed from: xb.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C9366h {

    /* JADX INFO: renamed from: a */
    private int f35026a;

    /* JADX INFO: renamed from: b */
    int[] f35027b;

    /* JADX INFO: renamed from: c */
    int[] f35028c;

    C9366h() {
    }

    /* JADX INFO: renamed from: a */
    static void m39943a(C9366h c9366h, C9359a c9359a) {
        int length = c9366h.f35028c.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            c9366h.f35028c[i11] = i10;
            AbstractC9363e.m39927n(c9366h.f35026a, c9366h.f35027b, i10, c9359a);
            i10 += 1080;
        }
    }

    /* JADX INFO: renamed from: b */
    static void m39944b(C9366h c9366h, int i10, int i11) {
        c9366h.f35026a = i10;
        c9366h.f35027b = new int[i11 * 1080];
        c9366h.f35028c = new int[i11];
    }
}
