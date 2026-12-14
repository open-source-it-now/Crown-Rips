package com.facebook.yoga;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.yoga.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C5101r extends YogaNodeJNIBase {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5101r(AbstractC5085b config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
    }

    /* JADX INFO: renamed from: S */
    public final void m22298S() {
        long j10 = this.f20215d;
        if (j10 != 0) {
            this.f20215d = 0L;
            YogaNative.jni_YGNodeFinalizeJNI(j10);
        }
    }

    public Object clone() {
        return super.clone();
    }

    protected final void finalize() {
        m22298S();
    }
}
