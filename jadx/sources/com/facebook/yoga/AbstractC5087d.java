package com.facebook.yoga;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.yoga.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5087d extends AbstractC5085b {

    /* JADX INFO: renamed from: c */
    protected long f20241c;

    private AbstractC5087d(long j10) {
        this.f20241c = j10;
        if (j10 == 0) {
            throw new IllegalStateException("Failed to allocate native memory");
        }
    }

    @Override // com.facebook.yoga.AbstractC5085b
    /* JADX INFO: renamed from: a */
    public void mo22276a(EnumC5092i errata) {
        Intrinsics.checkNotNullParameter(errata, "errata");
        YogaNative.jni_YGConfigSetErrataJNI(this.f20241c, errata.m22287b());
    }

    @Override // com.facebook.yoga.AbstractC5085b
    /* JADX INFO: renamed from: b */
    public void mo22277b(float f10) {
        YogaNative.jni_YGConfigSetPointScaleFactorJNI(this.f20241c, f10);
    }

    public AbstractC5087d() {
        this(YogaNative.jni_YGConfigNewJNI());
    }
}
