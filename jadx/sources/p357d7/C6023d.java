package p357d7;

import expo.modules.kotlin.exception.CodedException;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d7.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6023d extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6023d(Class enumType, Enum[] enumConstants, Object obj) {
        super("'" + obj + "' is not present in " + enumType.getSimpleName() + " enum, it must be one of: " + AbstractC7967j.m34497m0(enumConstants, ", ", null, null, 0, null, new Function1() { // from class: d7.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return C6023d.m25615b((Enum) obj2);
            }
        }, 30, null), null, 2, null);
        Intrinsics.checkNotNullParameter(enumType, "enumType");
        Intrinsics.checkNotNullParameter(enumConstants, "enumConstants");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final CharSequence m25615b(Enum it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "'" + it.name() + "'";
    }
}
