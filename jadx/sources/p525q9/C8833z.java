package p525q9;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p141L8.InterfaceC1367H;

/* JADX INFO: renamed from: q9.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8833z extends C8809b {

    /* JADX INFO: renamed from: c */
    private final AbstractC0367S f33009c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8833z(List value, AbstractC0367S type) {
        super(value, new C8832y(type));
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f33009c = type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final AbstractC0367S m37743c(AbstractC0367S abstractC0367S, InterfaceC1367H it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return abstractC0367S;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC0367S m37745e() {
        return this.f33009c;
    }
}
