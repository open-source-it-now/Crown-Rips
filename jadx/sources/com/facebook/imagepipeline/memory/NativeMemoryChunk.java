package com.facebook.imagepipeline.memory;

import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;
import p098I1.AbstractC0924k;
import p243U2.C2488r;
import p243U2.InterfaceC2487q;
import p556t4.AbstractC9044a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class NativeMemoryChunk implements InterfaceC2487q, Closeable {

    /* JADX INFO: renamed from: a */
    private final long f17649a;

    /* JADX INFO: renamed from: b */
    private final int f17650b;

    /* JADX INFO: renamed from: c */
    private boolean f17651c;

    static {
        AbstractC9044a.m38766d("imagepipeline");
    }

    public NativeMemoryChunk(int i10) {
        AbstractC0924k.m3497b(Boolean.valueOf(i10 > 0));
        this.f17650b = i10;
        this.f17649a = nativeAllocate(i10);
        this.f17651c = false;
    }

    /* JADX INFO: renamed from: j */
    private void m19399j(int i10, InterfaceC2487q interfaceC2487q, int i11, int i12) {
        if (!(interfaceC2487q instanceof NativeMemoryChunk)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        AbstractC0924k.m3504i(!isClosed());
        AbstractC0924k.m3504i(!interfaceC2487q.isClosed());
        C2488r.m9579b(i10, interfaceC2487q.mo9531c(), i11, i12, this.f17650b);
        nativeMemcpy(interfaceC2487q.mo9538x() + ((long) i11), this.f17649a + ((long) i10), i12);
    }

    private static native long nativeAllocate(int i10);

    private static native void nativeCopyFromByteArray(long j10, byte[] bArr, int i10, int i11);

    private static native void nativeCopyToByteArray(long j10, byte[] bArr, int i10, int i11);

    private static native void nativeFree(long j10);

    private static native void nativeMemcpy(long j10, long j11, int i10);

    private static native byte nativeReadByte(long j10);

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: c */
    public int mo9531c() {
        return this.f17650b;
    }

    @Override // p243U2.InterfaceC2487q, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (!this.f17651c) {
            this.f17651c = true;
            nativeFree(this.f17649a);
        }
    }

    protected void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        Log.w("NativeMemoryChunk", "finalize: Chunk " + Integer.toHexString(System.identityHashCode(this)) + " still active. ");
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: g */
    public long mo9532g() {
        return this.f17649a;
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: h */
    public synchronized int mo9533h(int i10, byte[] bArr, int i11, int i12) {
        int iM9578a;
        AbstractC0924k.m3502g(bArr);
        AbstractC0924k.m3504i(!isClosed());
        iM9578a = C2488r.m9578a(i10, i12, this.f17650b);
        C2488r.m9579b(i10, bArr.length, i11, iM9578a, this.f17650b);
        nativeCopyFromByteArray(this.f17649a + ((long) i10), bArr, i11, iM9578a);
        return iM9578a;
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: i */
    public void mo9534i(int i10, InterfaceC2487q interfaceC2487q, int i11, int i12) {
        AbstractC0924k.m3502g(interfaceC2487q);
        if (interfaceC2487q.mo9532g() == mo9532g()) {
            Log.w("NativeMemoryChunk", "Copying from NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(this)) + " to NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(interfaceC2487q)) + " which share the same address " + Long.toHexString(this.f17649a));
            AbstractC0924k.m3497b(Boolean.FALSE);
        }
        if (interfaceC2487q.mo9532g() < mo9532g()) {
            synchronized (interfaceC2487q) {
                synchronized (this) {
                    m19399j(i10, interfaceC2487q, i11, i12);
                }
            }
        } else {
            synchronized (this) {
                synchronized (interfaceC2487q) {
                    m19399j(i10, interfaceC2487q, i11, i12);
                }
            }
        }
    }

    @Override // p243U2.InterfaceC2487q
    public synchronized boolean isClosed() {
        return this.f17651c;
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: n */
    public synchronized byte mo9535n(int i10) {
        boolean z10 = true;
        AbstractC0924k.m3504i(!isClosed());
        AbstractC0924k.m3497b(Boolean.valueOf(i10 >= 0));
        if (i10 >= this.f17650b) {
            z10 = false;
        }
        AbstractC0924k.m3497b(Boolean.valueOf(z10));
        return nativeReadByte(this.f17649a + ((long) i10));
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: r */
    public synchronized int mo9536r(int i10, byte[] bArr, int i11, int i12) {
        int iM9578a;
        AbstractC0924k.m3502g(bArr);
        AbstractC0924k.m3504i(!isClosed());
        iM9578a = C2488r.m9578a(i10, i12, this.f17650b);
        C2488r.m9579b(i10, bArr.length, i11, iM9578a, this.f17650b);
        nativeCopyToByteArray(this.f17649a + ((long) i10), bArr, i11, iM9578a);
        return iM9578a;
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: s */
    public ByteBuffer mo9537s() {
        return null;
    }

    @Override // p243U2.InterfaceC2487q
    /* JADX INFO: renamed from: x */
    public long mo9538x() {
        return this.f17649a;
    }

    public NativeMemoryChunk() {
        this.f17650b = 0;
        this.f17649a = 0L;
        this.f17651c = true;
    }
}
