package p190P9;

import kotlin.jvm.internal.Intrinsics;
import p286X9.InterfaceC2881c;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: P9.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2035y extends C1943H0 implements InterfaceC2033x {
    public C2035y(InterfaceC1931B0 interfaceC1931B0) {
        super(true);
        m7584b0(interfaceC1931B0);
    }

    @Override // p190P9.InterfaceC2033x
    /* JADX INFO: renamed from: A */
    public boolean mo7848A(Object obj) {
        return m7588h0(obj);
    }

    @Override // p190P9.C1943H0
    /* JADX INFO: renamed from: S */
    public boolean mo7500S() {
        return true;
    }

    @Override // p190P9.InterfaceC1971W
    public Object await(InterfaceC8486c interfaceC8486c) throws Throwable {
        Object objM7597y = m7597y(interfaceC8486c);
        AbstractC8638b.m37196e();
        return objM7597y;
    }

    @Override // p190P9.InterfaceC1971W
    public Object getCompleted() {
        return m7578N();
    }

    @Override // p190P9.InterfaceC1971W
    public InterfaceC2881c getOnAwait() {
        InterfaceC2881c interfaceC2881cM7579R = m7579R();
        Intrinsics.m34620e(interfaceC2881cM7579R, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectClause1<T of kotlinx.coroutines.CompletableDeferredImpl>");
        return interfaceC2881cM7579R;
    }

    @Override // p190P9.InterfaceC2033x
    /* JADX INFO: renamed from: p */
    public boolean mo7849p(Throwable th) {
        return m7588h0(new C1932C(th, false, 2, null));
    }
}
