package p243U2;

import java.nio.ByteBuffer;
import p098I1.AbstractC0924k;
import p134L1.InterfaceC1296h;
import p146M1.AbstractC1460a;

/* JADX INFO: renamed from: U2.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2489s implements InterfaceC1296h {

    /* JADX INFO: renamed from: a */
    private final int f8731a;

    /* JADX INFO: renamed from: b */
    AbstractC1460a f8732b;

    public C2489s(AbstractC1460a abstractC1460a, int i10) {
        AbstractC0924k.m3502g(abstractC1460a);
        AbstractC0924k.m3497b(Boolean.valueOf(i10 >= 0 && i10 <= ((InterfaceC2487q) abstractC1460a.m5392B()).mo9531c()));
        this.f8732b = abstractC1460a.clone();
        this.f8731a = i10;
    }

    /* JADX INFO: renamed from: c */
    synchronized void m9580c() {
        if (isClosed()) {
            throw new InterfaceC1296h.a();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        AbstractC1460a.m5390v(this.f8732b);
        this.f8732b = null;
    }

    @Override // p134L1.InterfaceC1296h
    public synchronized boolean isClosed() {
        return !AbstractC1460a.m5391x0(this.f8732b);
    }

    @Override // p134L1.InterfaceC1296h
    /* JADX INFO: renamed from: n */
    public synchronized byte mo4855n(int i10) {
        m9580c();
        AbstractC0924k.m3497b(Boolean.valueOf(i10 >= 0));
        AbstractC0924k.m3497b(Boolean.valueOf(i10 < this.f8731a));
        AbstractC0924k.m3502g(this.f8732b);
        return ((InterfaceC2487q) this.f8732b.m5392B()).mo9535n(i10);
    }

    @Override // p134L1.InterfaceC1296h
    /* JADX INFO: renamed from: r */
    public synchronized int mo4856r(int i10, byte[] bArr, int i11, int i12) {
        m9580c();
        AbstractC0924k.m3497b(Boolean.valueOf(i10 + i12 <= this.f8731a));
        AbstractC0924k.m3502g(this.f8732b);
        return ((InterfaceC2487q) this.f8732b.m5392B()).mo9536r(i10, bArr, i11, i12);
    }

    @Override // p134L1.InterfaceC1296h
    /* JADX INFO: renamed from: s */
    public synchronized ByteBuffer mo4857s() {
        AbstractC0924k.m3502g(this.f8732b);
        return ((InterfaceC2487q) this.f8732b.m5392B()).mo9537s();
    }

    @Override // p134L1.InterfaceC1296h
    public synchronized int size() {
        m9580c();
        return this.f8731a;
    }

    @Override // p134L1.InterfaceC1296h
    /* JADX INFO: renamed from: x */
    public synchronized long mo4858x() {
        m9580c();
        AbstractC0924k.m3502g(this.f8732b);
        return ((InterfaceC2487q) this.f8732b.m5392B()).mo9538x();
    }
}
