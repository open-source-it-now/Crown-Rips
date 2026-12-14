package p357d7;

import expo.modules.kotlin.exception.CodedException;
import kotlin.jvm.internal.Intrinsics;
import p535r7.C8884d;

/* JADX INFO: renamed from: d7.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6038s extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6038s(C8884d forType) {
        super("Cannot find type converter for '" + forType + "'. Make sure the class implements `expo.modules.kotlin.records.Record` (i.e. `class MyObj : Record`).", null, 2, null);
        Intrinsics.checkNotNullParameter(forType, "forType");
    }
}
