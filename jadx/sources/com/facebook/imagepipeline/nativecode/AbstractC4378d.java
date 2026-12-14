package com.facebook.imagepipeline.nativecode;

import p556t4.AbstractC9044a;

/* JADX INFO: renamed from: com.facebook.imagepipeline.nativecode.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4378d {

    /* JADX INFO: renamed from: a */
    private static boolean f17689a;

    /* JADX INFO: renamed from: a */
    public static synchronized void m19460a() {
        if (!f17689a) {
            AbstractC9044a.m38766d("native-imagetranscoder");
            f17689a = true;
        }
    }
}
