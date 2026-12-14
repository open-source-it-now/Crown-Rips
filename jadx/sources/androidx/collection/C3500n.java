package androidx.collection;

import kotlin.collections.AbstractC7967j;

/* JADX INFO: renamed from: androidx.collection.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3500n extends AbstractC3501o {

    /* JADX INFO: renamed from: f */
    private int f13030f;

    public C3500n(int i10) {
        super(null);
        if (i10 < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.");
        }
        m14181h(AbstractC3502p.m14190d(i10));
    }

    /* JADX INFO: renamed from: f */
    private final void m14179f() {
        this.f13030f = AbstractC3502p.m14187a(m14184c()) - this.f13035e;
    }

    /* JADX INFO: renamed from: g */
    private final void m14180g(int i10) {
        long[] jArr;
        if (i10 == 0) {
            jArr = AbstractC3502p.f13036a;
        } else {
            long[] jArr2 = new long[((i10 + 15) & (-8)) >> 3];
            AbstractC7967j.m34422r(jArr2, -9187201950435737472L, 0, 0, 6, null);
            jArr = jArr2;
        }
        this.f13031a = jArr;
        int i11 = i10 >> 3;
        long j10 = 255 << ((i10 & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        m14179f();
    }

    /* JADX INFO: renamed from: h */
    private final void m14181h(int i10) {
        int iMax = i10 > 0 ? Math.max(7, AbstractC3502p.m14189c(i10)) : 0;
        this.f13034d = iMax;
        m14180g(iMax);
        this.f13032b = new Object[iMax];
        this.f13033c = new Object[iMax];
    }
}
