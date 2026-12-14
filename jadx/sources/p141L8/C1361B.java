package p141L8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L8.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1361B extends IllegalStateException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1361B(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
