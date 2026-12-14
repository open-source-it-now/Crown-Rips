package p045D8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: D8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0463b extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0463b(IllegalAccessException cause) {
        super("Cannot obtain the delegate of a non-accessible property. Use \"isAccessible = true\" to make the property accessible", cause);
        Intrinsics.checkNotNullParameter(cause, "cause");
    }
}
