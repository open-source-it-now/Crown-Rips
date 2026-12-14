package p243U2;

import android.os.SharedMemory;
import android.system.ErrnoException;
import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;
import p098I1.AbstractC0924k;

/* JADX INFO: renamed from: U2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2471a implements InterfaceC2487q, Closeable {

    /* JADX INFO: renamed from: a */
    private SharedMemory f8692a;

    /* JADX INFO: renamed from: b */
    private ByteBuffer f8693b;

    /* JADX INFO: renamed from: c */
    private final long f8694c;

    public C2471a(int i10) {
        AbstractC0924k.m3497b(Boolean.valueOf(i10 > 0));
        try {
            SharedMemory sharedMemoryCreate = SharedMemory.create("AshmemMemoryChunk", i10);
            this.f8692a = sharedMemoryCreate;
            this.f8693b = sharedMemoryCreate.mapReadWrite();
            this.f8694c = System.identityHashCode(this);
        } catch (ErrnoException e10) {
            throw new RuntimeException("Fail to create AshmemMemory", e10);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m9530j(int i10, InterfaceC2487q interfaceC2487q, int i11, int i12) {
        if (!(interfaceC2487q instanceof C2471a)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        AbstractC0924k.m3504i(!isClosed());
        AbstractC0924k.m3504i(!interfaceC2487q.isClosed());
        AbstractC0924k.m3502g(this.f8693b);
        AbstractC0924k.m3502g(interfaceC2487q.mo9537s());
        C2488r.m9579b(i10, interfaceC2487q.mo9531c(), i11, i12, mo9531c());
        this.f8693b.position(i10);
        interfaceC2487q.mo9537s().position(i11);
        byte[] bArr = new byte[i12];
        this.f8693b.get(bArr, 0, i12);
        interfaceC2487q.mo9537s().put(bArr, 0, i12);
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: c */
    public int mo9531c() {
        AbstractC0924k.m3502g(this.f8692a);
        return this.f8692a.getSize();
    }

    @Override // p243U2.InterfaceC2487q, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (!isClosed()) {
                SharedMemory sharedMemory = this.f8692a;
                if (sharedMemory != null) {
                    sharedMemory.close();
                }
                ByteBuffer byteBuffer = this.f8693b;
                if (byteBuffer != null) {
                    SharedMemory.unmap(byteBuffer);
                }
                this.f8693b = null;
                this.f8692a = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: g */
    public long mo9532g() {
        return this.f8694c;
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: h */
    public synchronized int mo9533h(int i10, byte[] bArr, int i11, int i12) {
        int iM9578a;
        AbstractC0924k.m3502g(bArr);
        AbstractC0924k.m3502g(this.f8693b);
        iM9578a = C2488r.m9578a(i10, i12, mo9531c());
        C2488r.m9579b(i10, bArr.length, i11, iM9578a, mo9531c());
        this.f8693b.position(i10);
        this.f8693b.put(bArr, i11, iM9578a);
        return iM9578a;
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: i */
    public void mo9534i(int i10, InterfaceC2487q interfaceC2487q, int i11, int i12) {
        AbstractC0924k.m3502g(interfaceC2487q);
        if (interfaceC2487q.mo9532g() == mo9532g()) {
            Log.w("AshmemMemoryChunk", "Copying from AshmemMemoryChunk " + Long.toHexString(mo9532g()) + " to AshmemMemoryChunk " + Long.toHexString(interfaceC2487q.mo9532g()) + " which are the same ");
            AbstractC0924k.m3497b(Boolean.FALSE);
        }
        if (interfaceC2487q.mo9532g() < mo9532g()) {
            synchronized (interfaceC2487q) {
                synchronized (this) {
                    m9530j(i10, interfaceC2487q, i11, i12);
                }
            }
        } else {
            synchronized (this) {
                synchronized (interfaceC2487q) {
                    m9530j(i10, interfaceC2487q, i11, i12);
                }
            }
        }
    }

    @Override // p243U2.InterfaceC2487q
    public synchronized boolean isClosed() {
        return this.f8693b == null || this.f8692a == null;
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: n */
    public synchronized byte mo9535n(int i10) {
        boolean z10 = true;
        AbstractC0924k.m3504i(!isClosed());
        AbstractC0924k.m3497b(Boolean.valueOf(i10 >= 0));
        if (i10 >= mo9531c()) {
            z10 = false;
        }
        AbstractC0924k.m3497b(Boolean.valueOf(z10));
        AbstractC0924k.m3502g(this.f8693b);
        return this.f8693b.get(i10);
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: r */
    public synchronized int mo9536r(int i10, byte[] bArr, int i11, int i12) {
        int iM9578a;
        AbstractC0924k.m3502g(bArr);
        AbstractC0924k.m3502g(this.f8693b);
        iM9578a = C2488r.m9578a(i10, i12, mo9531c());
        C2488r.m9579b(i10, bArr.length, i11, iM9578a, mo9531c());
        this.f8693b.position(i10);
        this.f8693b.get(bArr, i11, iM9578a);
        return iM9578a;
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: s */
    public ByteBuffer mo9537s() {
        return this.f8693b;
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: x */
    public long mo9538x() {
        throw new UnsupportedOperationException("Cannot get the pointer of an  AshmemMemoryChunk");
    }
}
