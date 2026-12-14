package com.facebook.animated.gif;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import p051E2.C0511b;
import p051E2.InterfaceC0512c;
import p063F2.InterfaceC0599c;
import p098I1.AbstractC0924k;
import p135L2.C1303c;
import p556t4.AbstractC9044a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class GifImage implements InterfaceC0512c, InterfaceC0599c {

    /* JADX INFO: renamed from: b */
    private static volatile boolean f17367b;

    /* JADX INFO: renamed from: a */
    private Bitmap.Config f17368a = null;
    private long mNativeContext;

    public GifImage() {
    }

    /* JADX INFO: renamed from: f */
    public static GifImage m19229f(ByteBuffer byteBuffer, C1303c c1303c) {
        m19231h();
        byteBuffer.rewind();
        GifImage gifImageNativeCreateFromDirectByteBuffer = nativeCreateFromDirectByteBuffer(byteBuffer, c1303c.f4296b, c1303c.f4301g);
        gifImageNativeCreateFromDirectByteBuffer.f17368a = c1303c.f4303i;
        return gifImageNativeCreateFromDirectByteBuffer;
    }

    /* JADX INFO: renamed from: g */
    public static GifImage m19230g(long j10, int i10, C1303c c1303c) {
        m19231h();
        AbstractC0924k.m3497b(Boolean.valueOf(j10 != 0));
        GifImage gifImageNativeCreateFromNativeMemory = nativeCreateFromNativeMemory(j10, i10, c1303c.f4296b, c1303c.f4301g);
        gifImageNativeCreateFromNativeMemory.f17368a = c1303c.f4303i;
        return gifImageNativeCreateFromNativeMemory;
    }

    /* JADX INFO: renamed from: h */
    private static synchronized void m19231h() {
        if (!f17367b) {
            f17367b = true;
            AbstractC9044a.m38766d("gifimage");
        }
    }

    /* JADX INFO: renamed from: i */
    private static C0511b.b m19232i(int i10) {
        if (i10 == 0) {
            return C0511b.b.DISPOSE_DO_NOT;
        }
        if (i10 == 1) {
            return C0511b.b.DISPOSE_DO_NOT;
        }
        if (i10 == 2) {
            return C0511b.b.DISPOSE_TO_BACKGROUND;
        }
        return i10 == 3 ? C0511b.b.DISPOSE_TO_PREVIOUS : C0511b.b.DISPOSE_DO_NOT;
    }

    private static native GifImage nativeCreateFromDirectByteBuffer(ByteBuffer byteBuffer, int i10, boolean z10);

    private static native GifImage nativeCreateFromFileDescriptor(int i10, int i11, boolean z10);

    private static native GifImage nativeCreateFromNativeMemory(long j10, int i10, int i11, boolean z10);

    private native void nativeDispose();

    private native void nativeFinalize();

    private native int nativeGetDuration();

    private native GifFrame nativeGetFrame(int i10);

    private native int nativeGetFrameCount();

    private native int[] nativeGetFrameDurations();

    private native int nativeGetHeight();

    private native int nativeGetLoopCount();

    private native int nativeGetSizeInBytes();

    private native int nativeGetWidth();

    private native boolean nativeIsAnimated();

    @Override // p051E2.InterfaceC0512c
    /* JADX INFO: renamed from: B */
    public boolean mo2046B() {
        return false;
    }

    @Override // p051E2.InterfaceC0512c
    /* JADX INFO: renamed from: C */
    public int[] mo2047C() {
        return nativeGetFrameDurations();
    }

    @Override // p051E2.InterfaceC0512c
    /* JADX INFO: renamed from: a */
    public int mo2048a() {
        return nativeGetFrameCount();
    }

    @Override // p051E2.InterfaceC0512c
    /* JADX INFO: renamed from: b */
    public int mo2049b() {
        int iNativeGetLoopCount = nativeGetLoopCount();
        if (iNativeGetLoopCount == -1) {
            return 1;
        }
        if (iNativeGetLoopCount != 0) {
            return iNativeGetLoopCount + 1;
        }
        return 0;
    }

    @Override // p051E2.InterfaceC0512c
    /* JADX INFO: renamed from: c */
    public C0511b mo2050c(int i10) {
        GifFrame gifFrameMo2045A = mo2045A(i10);
        try {
            return new C0511b(i10, gifFrameMo2045A.mo2055c(), gifFrameMo2045A.mo2056d(), gifFrameMo2045A.getWidth(), gifFrameMo2045A.getHeight(), C0511b.a.BLEND_WITH_PREVIOUS, m19232i(gifFrameMo2045A.m19228e()));
        } finally {
            gifFrameMo2045A.mo2053a();
        }
    }

    @Override // p063F2.InterfaceC0599c
    /* JADX INFO: renamed from: d */
    public InterfaceC0512c mo2376d(ByteBuffer byteBuffer, C1303c c1303c) {
        return m19229f(byteBuffer, c1303c);
    }

    @Override // p063F2.InterfaceC0599c
    /* JADX INFO: renamed from: e */
    public InterfaceC0512c mo2377e(long j10, int i10, C1303c c1303c) {
        return m19230g(j10, i10, c1303c);
    }

    protected void finalize() {
        nativeFinalize();
    }

    @Override // p051E2.InterfaceC0512c
    public int getHeight() {
        return nativeGetHeight();
    }

    @Override // p051E2.InterfaceC0512c
    public int getWidth() {
        return nativeGetWidth();
    }

    @Override // p051E2.InterfaceC0512c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public GifFrame mo2045A(int i10) {
        return nativeGetFrame(i10);
    }

    @Override // p051E2.InterfaceC0512c
    /* JADX INFO: renamed from: y */
    public int mo2051y() {
        return nativeGetSizeInBytes();
    }

    @Override // p051E2.InterfaceC0512c
    /* JADX INFO: renamed from: z */
    public Bitmap.Config mo2052z() {
        return this.f17368a;
    }

    GifImage(long j10) {
        this.mNativeContext = j10;
    }
}
