package p117J8;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0205n;
import p141L8.InterfaceC1393e;
import p586v9.AbstractC9257f;

/* JADX INFO: renamed from: J8.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1101d extends AbstractC9257f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1101d(InterfaceC0205n storageManager, C1099b containingClass) {
        super(storageManager, containingClass);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingClass, "containingClass");
    }

    @Override // p586v9.AbstractC9257f
    /* JADX INFO: renamed from: j */
    protected List mo2777j() {
        InterfaceC1393e interfaceC1393eM39729m = m39729m();
        Intrinsics.m34620e(interfaceC1393eM39729m, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        AbstractC1103f abstractC1103fM4187S0 = ((C1099b) interfaceC1393eM39729m).m4187S0();
        if (Intrinsics.m34617b(abstractC1103fM4187S0, AbstractC1103f.a.f3547f)) {
            return CollectionsKt.m34519e(C1102e.f3541K.m4198a((C1099b) m39729m(), false));
        }
        return Intrinsics.m34617b(abstractC1103fM4187S0, AbstractC1103f.d.f3550f) ? CollectionsKt.m34519e(C1102e.f3541K.m4198a((C1099b) m39729m(), true)) : CollectionsKt.m34527m();
    }
}
