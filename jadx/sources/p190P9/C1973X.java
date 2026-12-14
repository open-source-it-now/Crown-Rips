package p190P9;

import kotlin.coroutines.CoroutineContext;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: P9.X */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C1973X extends AbstractC1979a implements InterfaceC1971W {
    public C1973X(CoroutineContext coroutineContext, boolean z10) {
        super(coroutineContext, true, z10);
    }

    /* JADX INFO: renamed from: M0 */
    static /* synthetic */ Object m7681M0(C1973X c1973x, InterfaceC8486c interfaceC8486c) throws Throwable {
        Object objM7597y = c1973x.m7597y(interfaceC8486c);
        AbstractC8638b.m37196e();
        return objM7597y;
    }

    @Override // p190P9.InterfaceC1971W
    public Object await(InterfaceC8486c interfaceC8486c) {
        return m7681M0(this, interfaceC8486c);
    }

    @Override // p190P9.InterfaceC1971W
    public Object getCompleted() {
        return m7578N();
    }
}
