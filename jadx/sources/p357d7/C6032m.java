package p357d7;

import expo.modules.kotlin.exception.CodedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8073m;

/* JADX INFO: renamed from: d7.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6032m extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6032m(String property) {
        super("Value for field '" + property + "' is required, got nil", null, 2, null);
        Intrinsics.checkNotNullParameter(property, "property");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6032m(InterfaceC8073m property) {
        this(property.toString());
        Intrinsics.checkNotNullParameter(property, "property");
    }
}
