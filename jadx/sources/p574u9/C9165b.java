package p574u9;

import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0193b;
import p022B9.InterfaceC0205n;

/* JADX INFO: renamed from: u9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9165b implements InterfaceC9164a {

    /* JADX INFO: renamed from: a */
    private final Iterable f34402a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0193b f34403b;

    public C9165b(InterfaceC0205n storageManager, Iterable samWithReceiverResolvers) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(samWithReceiverResolvers, "samWithReceiverResolvers");
        this.f34402a = samWithReceiverResolvers;
        this.f34403b = storageManager.mo764a();
    }
}
