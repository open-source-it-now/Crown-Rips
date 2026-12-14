package p570u5;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: u5.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC9121c extends AbstractC9120b {

    /* JADX INFO: renamed from: a */
    private final ByteBuffer f34272a;

    /* JADX INFO: renamed from: b */
    private final int f34273b;

    /* JADX INFO: renamed from: c */
    private final int f34274c;

    protected AbstractC9121c(int i10) {
        this(i10, i10);
    }

    /* JADX INFO: renamed from: f */
    private void m39232f() {
        AbstractC9126h.m39248a(this.f34272a);
        while (this.f34272a.remaining() >= this.f34274c) {
            mo39238h(this.f34272a);
        }
        this.f34272a.compact();
    }

    /* JADX INFO: renamed from: g */
    private void m39233g() {
        if (this.f34272a.remaining() < 8) {
            m39232f();
        }
    }

    /* JADX INFO: renamed from: j */
    private InterfaceC9124f m39234j(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= this.f34272a.remaining()) {
            this.f34272a.put(byteBuffer);
            m39233g();
            return this;
        }
        int iPosition = this.f34273b - this.f34272a.position();
        for (int i10 = 0; i10 < iPosition; i10++) {
            this.f34272a.put(byteBuffer.get());
        }
        m39232f();
        while (byteBuffer.remaining() >= this.f34274c) {
            mo39238h(byteBuffer);
        }
        this.f34272a.put(byteBuffer);
        return this;
    }

    @Override // p570u5.InterfaceC9124f
    /* JADX INFO: renamed from: b */
    public final InterfaceC9124f mo39235b(byte b10) {
        this.f34272a.put(b10);
        m39233g();
        return this;
    }

    @Override // p570u5.InterfaceC9124f
    /* JADX INFO: renamed from: c */
    public final AbstractC9122d mo39236c() {
        m39232f();
        AbstractC9126h.m39248a(this.f34272a);
        if (this.f34272a.remaining() > 0) {
            mo39239i(this.f34272a);
            ByteBuffer byteBuffer = this.f34272a;
            AbstractC9126h.m39249b(byteBuffer, byteBuffer.limit());
        }
        return mo39237e();
    }

    @Override // p570u5.AbstractC9120b
    /* JADX INFO: renamed from: d */
    public final InterfaceC9124f mo39231d(byte[] bArr, int i10, int i11) {
        return m39234j(ByteBuffer.wrap(bArr, i10, i11).order(ByteOrder.LITTLE_ENDIAN));
    }

    /* JADX INFO: renamed from: e */
    protected abstract AbstractC9122d mo39237e();

    /* JADX INFO: renamed from: h */
    protected abstract void mo39238h(ByteBuffer byteBuffer);

    /* JADX INFO: renamed from: i */
    protected abstract void mo39239i(ByteBuffer byteBuffer);

    protected AbstractC9121c(int i10, int i11) {
        AbstractC8985n.m38498d(i11 % i10 == 0);
        this.f34272a = ByteBuffer.allocate(i11 + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.f34273b = i11;
        this.f34274c = i10;
    }
}
