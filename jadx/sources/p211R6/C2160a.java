package p211R6;

import kotlin.jvm.internal.Intrinsics;
import p031C6.AbstractC0324a;

/* JADX INFO: renamed from: R6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2160a extends AbstractC0324a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2160a(String type) {
        super("This device doesn't support the selected haptic type: " + type);
        Intrinsics.checkNotNullParameter(type, "type");
    }
}
