package p163N6;

import expo.modules.kotlin.exception.CodedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: N6.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1731p extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1731p(String uri) {
        super("No readable files with the uri '" + uri + "'. Please use other uri", null, 2, null);
        Intrinsics.checkNotNullParameter(uri, "uri");
    }
}
