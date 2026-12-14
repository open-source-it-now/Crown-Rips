package p067F6;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F6.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0623f {
    /* JADX INFO: renamed from: a */
    public static final String m2554a(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        String localizedMessage = th.getLocalizedMessage();
        Throwable cause = th.getCause();
        return CollectionsKt.m34297s0(CollectionsKt.m34532r(localizedMessage, cause != null ? m2554a(cause) : null), ": ", null, null, 0, null, null, 62, null);
    }
}
