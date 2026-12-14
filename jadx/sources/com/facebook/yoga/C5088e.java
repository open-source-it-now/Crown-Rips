package com.facebook.yoga;

/* JADX INFO: renamed from: com.facebook.yoga.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C5088e extends AbstractC5087d {
    /* JADX INFO: renamed from: c */
    public final void m22279c() {
        long j10 = this.f20241c;
        if (j10 != 0) {
            this.f20241c = 0L;
            YogaNative.jni_YGConfigFreeJNI(j10);
        }
    }

    protected final void finalize() {
        m22279c();
    }
}
