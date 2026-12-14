package p240U;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2443x extends AbstractC2412D {

    /* JADX INFO: renamed from: b */
    private final Throwable f8529b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2443x(Throwable readException, int i10) {
        super(i10, null);
        Intrinsics.checkNotNullParameter(readException, "readException");
        this.f8529b = readException;
    }

    /* JADX INFO: renamed from: b */
    public final Throwable m9468b() {
        return this.f8529b;
    }
}
