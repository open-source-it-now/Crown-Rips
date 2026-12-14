package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import p098I1.AbstractC0924k;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class NativeRoundingFilter {
    static {
        AbstractC4376b.m19458a();
    }

    private static native void nativeAddRoundedCornersFilter(Bitmap bitmap, int i10, int i11, int i12, int i13);

    private static native void nativeToCircleFastFilter(Bitmap bitmap, boolean z10);

    private static native void nativeToCircleFilter(Bitmap bitmap, boolean z10);

    private static native void nativeToCircleWithBorderFilter(Bitmap bitmap, int i10, int i11, boolean z10);

    public static void toCircle(Bitmap bitmap, boolean z10) {
        AbstractC0924k.m3502g(bitmap);
        if (bitmap.getWidth() < 3 || bitmap.getHeight() < 3) {
            return;
        }
        nativeToCircleFilter(bitmap, z10);
    }

    public static void toCircleFast(Bitmap bitmap, boolean z10) {
        AbstractC0924k.m3502g(bitmap);
        if (bitmap.getWidth() < 3 || bitmap.getHeight() < 3) {
            return;
        }
        nativeToCircleFastFilter(bitmap, z10);
    }
}
