package androidx.collection;

import kotlin.collections.AbstractC7967j;

/* JADX INFO: renamed from: androidx.collection.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3499m extends AbstractC3493g {

    /* JADX INFO: renamed from: e */
    private int f13029e;

    public C3499m(int i10) {
        super(null);
        if (i10 < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.");
        }
        m14178g(AbstractC3502p.m14190d(i10));
    }

    /* JADX INFO: renamed from: e */
    private final void m14176e() {
        this.f13029e = AbstractC3502p.m14187a(m14148b()) - this.f13020d;
    }

    /* JADX INFO: renamed from: f */
    private final void m14177f(int i10) {
        long[] jArr;
        if (i10 == 0) {
            jArr = AbstractC3502p.f13036a;
        } else {
            long[] jArr2 = new long[((i10 + 15) & (-8)) >> 3];
            AbstractC7967j.m34422r(jArr2, -9187201950435737472L, 0, 0, 6, null);
            jArr = jArr2;
        }
        this.f13017a = jArr;
        int i11 = i10 >> 3;
        long j10 = 255 << ((i10 & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        m14176e();
    }

    /* JADX INFO: renamed from: g */
    private final void m14178g(int i10) {
        int iMax = i10 > 0 ? Math.max(7, AbstractC3502p.m14189c(i10)) : 0;
        this.f13019c = iMax;
        m14177f(iMax);
        this.f13018b = new int[iMax];
    }
}
