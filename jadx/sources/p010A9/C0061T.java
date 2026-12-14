package p010A9;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0205n;

/* JADX INFO: renamed from: A9.T */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0061T extends C0062a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0061T(InterfaceC0205n storageManager, Function0 compute) {
        super(storageManager, compute);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(compute, "compute");
    }

    @Override // p010A9.C0062a, p153M8.InterfaceC1548h
    public boolean isEmpty() {
        return false;
    }
}
