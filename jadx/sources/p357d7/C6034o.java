package p357d7;

import expo.modules.kotlin.exception.CodedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d7.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6034o extends CodedException {
    public /* synthetic */ C6034o(Class cls, Class cls2, Throwable th, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, cls2, (i10 & 4) != 0 ? null : th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6034o(Class argumentType, Class desiredType, Throwable th) {
        super("Argument type '" + argumentType.getSimpleName() + "' is not compatible with expected type '" + desiredType.getSimpleName() + "'.", th);
        Intrinsics.checkNotNullParameter(argumentType, "argumentType");
        Intrinsics.checkNotNullParameter(desiredType, "desiredType");
    }
}
