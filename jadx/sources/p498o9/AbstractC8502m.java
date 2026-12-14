package p498o9;

import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1387b;

/* JADX INFO: renamed from: o9.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8502m extends AbstractC8503n {
    @Override // p498o9.AbstractC8503n
    /* JADX INFO: renamed from: b */
    public void mo36767b(InterfaceC1387b first, InterfaceC1387b second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        mo261e(first, second);
    }

    @Override // p498o9.AbstractC8503n
    /* JADX INFO: renamed from: c */
    public void mo36768c(InterfaceC1387b fromSuper, InterfaceC1387b fromCurrent) {
        Intrinsics.checkNotNullParameter(fromSuper, "fromSuper");
        Intrinsics.checkNotNullParameter(fromCurrent, "fromCurrent");
        mo261e(fromSuper, fromCurrent);
    }

    /* JADX INFO: renamed from: e */
    protected abstract void mo261e(InterfaceC1387b interfaceC1387b, InterfaceC1387b interfaceC1387b2);
}
