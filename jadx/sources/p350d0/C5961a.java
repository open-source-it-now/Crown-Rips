package p350d0;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: d0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C5961a extends AbstractC5963c {
    /* JADX INFO: renamed from: f */
    public C5961a m25410f(int i10, ByteBuffer byteBuffer) {
        m25411g(i10, byteBuffer);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m25411g(int i10, ByteBuffer byteBuffer) {
        m25428c(i10, byteBuffer);
    }

    /* JADX INFO: renamed from: h */
    public int m25412h(int i10) {
        int iM25427b = m25427b(16);
        if (iM25427b != 0) {
            return this.f22759b.getInt(m25429d(iM25427b) + (i10 * 4));
        }
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public int m25413i() {
        int iM25427b = m25427b(16);
        if (iM25427b != 0) {
            return m25430e(iM25427b);
        }
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public boolean m25414j() {
        int iM25427b = m25427b(6);
        return (iM25427b == 0 || this.f22759b.get(iM25427b + this.f22758a) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: k */
    public short m25415k() {
        int iM25427b = m25427b(14);
        if (iM25427b != 0) {
            return this.f22759b.getShort(iM25427b + this.f22758a);
        }
        return (short) 0;
    }

    /* JADX INFO: renamed from: l */
    public int m25416l() {
        int iM25427b = m25427b(4);
        if (iM25427b != 0) {
            return this.f22759b.getInt(iM25427b + this.f22758a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public short m25417m() {
        int iM25427b = m25427b(8);
        if (iM25427b != 0) {
            return this.f22759b.getShort(iM25427b + this.f22758a);
        }
        return (short) 0;
    }

    /* JADX INFO: renamed from: n */
    public short m25418n() {
        int iM25427b = m25427b(12);
        if (iM25427b != 0) {
            return this.f22759b.getShort(iM25427b + this.f22758a);
        }
        return (short) 0;
    }
}
