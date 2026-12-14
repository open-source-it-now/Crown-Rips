package p243U2;

import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;
import p098I1.AbstractC0924k;

/* JADX INFO: renamed from: U2.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2478h implements InterfaceC2487q, Closeable {

    /* JADX INFO: renamed from: a */
    private ByteBuffer f8713a;

    /* JADX INFO: renamed from: b */
    private final int f8714b;

    /* JADX INFO: renamed from: c */
    private final long f8715c = System.identityHashCode(this);

    public C2478h(int i10) {
        this.f8713a = ByteBuffer.allocateDirect(i10);
        this.f8714b = i10;
    }

    /* JADX INFO: renamed from: j */
    private void m9560j(int i10, InterfaceC2487q interfaceC2487q, int i11, int i12) {
        if (!(interfaceC2487q instanceof C2478h)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        AbstractC0924k.m3504i(!isClosed());
        AbstractC0924k.m3504i(!interfaceC2487q.isClosed());
        AbstractC0924k.m3502g(this.f8713a);
        C2488r.m9579b(i10, interfaceC2487q.mo9531c(), i11, i12, this.f8714b);
        this.f8713a.position(i10);
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC0924k.m3502g(interfaceC2487q.mo9537s());
        byteBuffer.position(i11);
        byte[] bArr = new byte[i12];
        this.f8713a.get(bArr, 0, i12);
        byteBuffer.put(bArr, 0, i12);
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: c */
    public int mo9531c() {
        return this.f8714b;
    }

    @Override // p243U2.InterfaceC2487q, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f8713a = null;
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: g */
    public long mo9532g() {
        return this.f8715c;
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: h */
    public synchronized int mo9533h(int i10, byte[] bArr, int i11, int i12) {
        int iM9578a;
        AbstractC0924k.m3502g(bArr);
        AbstractC0924k.m3504i(!isClosed());
        AbstractC0924k.m3502g(this.f8713a);
        iM9578a = C2488r.m9578a(i10, i12, this.f8714b);
        C2488r.m9579b(i10, bArr.length, i11, iM9578a, this.f8714b);
        this.f8713a.position(i10);
        this.f8713a.put(bArr, i11, iM9578a);
        return iM9578a;
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: i */
    public void mo9534i(int i10, InterfaceC2487q interfaceC2487q, int i11, int i12) {
        AbstractC0924k.m3502g(interfaceC2487q);
        if (interfaceC2487q.mo9532g() == mo9532g()) {
            Log.w("BufferMemoryChunk", "Copying from BufferMemoryChunk " + Long.toHexString(mo9532g()) + " to BufferMemoryChunk " + Long.toHexString(interfaceC2487q.mo9532g()) + " which are the same ");
            AbstractC0924k.m3497b(Boolean.FALSE);
        }
        if (interfaceC2487q.mo9532g() < mo9532g()) {
            synchronized (interfaceC2487q) {
                synchronized (this) {
                    m9560j(i10, interfaceC2487q, i11, i12);
                }
            }
        } else {
            synchronized (this) {
                synchronized (interfaceC2487q) {
                    m9560j(i10, interfaceC2487q, i11, i12);
                }
            }
        }
    }

    @Override // p243U2.InterfaceC2487q
    public synchronized boolean isClosed() {
        return this.f8713a == null;
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: n */
    public synchronized byte mo9535n(int i10) {
        boolean z10 = true;
        AbstractC0924k.m3504i(!isClosed());
        AbstractC0924k.m3497b(Boolean.valueOf(i10 >= 0));
        if (i10 >= this.f8714b) {
            z10 = false;
        }
        AbstractC0924k.m3497b(Boolean.valueOf(z10));
        AbstractC0924k.m3502g(this.f8713a);
        return this.f8713a.get(i10);
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: r */
    public synchronized int mo9536r(int i10, byte[] bArr, int i11, int i12) {
        int iM9578a;
        AbstractC0924k.m3502g(bArr);
        AbstractC0924k.m3504i(!isClosed());
        AbstractC0924k.m3502g(this.f8713a);
        iM9578a = C2488r.m9578a(i10, i12, this.f8714b);
        C2488r.m9579b(i10, bArr.length, i11, iM9578a, this.f8714b);
        this.f8713a.position(i10);
        this.f8713a.get(bArr, i11, iM9578a);
        return iM9578a;
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: s */
    public synchronized ByteBuffer mo9537s() {
        return this.f8713a;
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: x */
    public long mo9538x() {
        throw new UnsupportedOperationException("Cannot get the pointer of a BufferMemoryChunk");
    }
}
