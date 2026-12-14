package com.facebook.animated.gif;

import android.graphics.Bitmap;
import p051E2.InterfaceC0513d;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class GifFrame implements InterfaceC0513d {
    private long mNativeContext;

    GifFrame(long j10) {
        this.mNativeContext = j10;
    }

    private native void nativeDispose();

    private native void nativeFinalize();

    private native int nativeGetDisposalMode();

    private native int nativeGetDurationMs();

    private native int nativeGetHeight();

    private native int nativeGetTransparentPixelColor();

    private native int nativeGetWidth();

    private native int nativeGetXOffset();

    private native int nativeGetYOffset();

    private native boolean nativeHasTransparency();

    private native void nativeRenderFrame(int i10, int i11, Bitmap bitmap);

    @Override // p051E2.InterfaceC0513d
    /* JADX INFO: renamed from: a */
    public void mo2053a() {
        nativeDispose();
    }

    @Override // p051E2.InterfaceC0513d
    /* JADX INFO: renamed from: b */
    public void mo2054b(int i10, int i11, Bitmap bitmap) {
        nativeRenderFrame(i10, i11, bitmap);
    }

    @Override // p051E2.InterfaceC0513d
    /* JADX INFO: renamed from: c */
    public int mo2055c() {
        return nativeGetXOffset();
    }

    @Override // p051E2.InterfaceC0513d
    /* JADX INFO: renamed from: d */
    public int mo2056d() {
        return nativeGetYOffset();
    }

    /* JADX INFO: renamed from: e */
    public int m19228e() {
        return nativeGetDisposalMode();
    }

    protected void finalize() {
        nativeFinalize();
    }

    @Override // p051E2.InterfaceC0513d
    public int getHeight() {
        return nativeGetHeight();
    }

    @Override // p051E2.InterfaceC0513d
    public int getWidth() {
        return nativeGetWidth();
    }
}
