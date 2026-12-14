package p350d0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: d0.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C5962b extends AbstractC5963c {
    /* JADX INFO: renamed from: h */
    public static C5962b m25419h(ByteBuffer byteBuffer) {
        return m25420i(byteBuffer, new C5962b());
    }

    /* JADX INFO: renamed from: i */
    public static C5962b m25420i(ByteBuffer byteBuffer, C5962b c5962b) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return c5962b.m25421f(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    /* JADX INFO: renamed from: f */
    public C5962b m25421f(int i10, ByteBuffer byteBuffer) {
        m25422g(i10, byteBuffer);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m25422g(int i10, ByteBuffer byteBuffer) {
        m25428c(i10, byteBuffer);
    }

    /* JADX INFO: renamed from: j */
    public C5961a m25423j(C5961a c5961a, int i10) {
        int iM25427b = m25427b(6);
        if (iM25427b != 0) {
            return c5961a.m25410f(m25426a(m25429d(iM25427b) + (i10 * 4)), this.f22759b);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public int m25424k() {
        int iM25427b = m25427b(6);
        if (iM25427b != 0) {
            return m25430e(iM25427b);
        }
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public int m25425l() {
        int iM25427b = m25427b(4);
        if (iM25427b != 0) {
            return this.f22759b.getInt(iM25427b + this.f22758a);
        }
        return 0;
    }
}
