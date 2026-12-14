package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import p098I1.AbstractC0924k;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class Bitmaps {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f17678a = 0;

    static {
        AbstractC4375a.m19457a();
    }

    public static void copyBitmap(Bitmap bitmap, Bitmap bitmap2) {
        AbstractC0924k.m3497b(Boolean.valueOf(bitmap2.getConfig() == bitmap.getConfig()));
        AbstractC0924k.m3497b(Boolean.valueOf(bitmap.isMutable()));
        AbstractC0924k.m3497b(Boolean.valueOf(bitmap.getWidth() == bitmap2.getWidth()));
        AbstractC0924k.m3497b(Boolean.valueOf(bitmap.getHeight() == bitmap2.getHeight()));
        nativeCopyBitmap(bitmap, bitmap.getRowBytes(), bitmap2, bitmap2.getRowBytes(), bitmap.getHeight());
    }

    private static native void nativeCopyBitmap(Bitmap bitmap, int i10, Bitmap bitmap2, int i11, int i12);
}
