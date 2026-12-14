package p250U9;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U9.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2569C {
    /* JADX INFO: renamed from: b */
    public static final AbstractC2568B m9999b(Object obj) {
        if (obj == AbstractC2587b.f9163a) {
            throw new IllegalStateException("Does not contain segment");
        }
        Intrinsics.m34620e(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (AbstractC2568B) obj;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m10000c(Object obj) {
        return obj == AbstractC2587b.f9163a;
    }

    /* JADX INFO: renamed from: a */
    public static Object m9998a(Object obj) {
        return obj;
    }
}
