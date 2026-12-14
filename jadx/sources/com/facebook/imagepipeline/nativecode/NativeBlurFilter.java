package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import p098I1.AbstractC0924k;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class NativeBlurFilter {
    static {
        AbstractC4376b.m19458a();
    }

    /* JADX INFO: renamed from: a */
    public static void m19454a(Bitmap bitmap, int i10, int i11) {
        AbstractC0924k.m3502g(bitmap);
        AbstractC0924k.m3497b(Boolean.valueOf(i10 > 0));
        AbstractC0924k.m3497b(Boolean.valueOf(i11 > 0));
        nativeIterativeBoxBlur(bitmap, i10, i11);
    }

    private static native void nativeIterativeBoxBlur(Bitmap bitmap, int i10, int i11);
}
