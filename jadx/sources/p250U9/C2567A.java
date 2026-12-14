package p250U9;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.InterfaceC7996e;
import p190P9.AbstractC1936E;
import p190P9.AbstractC1979a;
import p190P9.C1980a0;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: U9.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2567A extends AbstractC1979a implements InterfaceC7996e {

    /* JADX INFO: renamed from: d */
    public final InterfaceC8486c f9140d;

    public C2567A(CoroutineContext coroutineContext, InterfaceC8486c interfaceC8486c) {
        super(coroutineContext, true, true);
        this.f9140d = interfaceC8486c;
    }

    @Override // p190P9.AbstractC1979a
    /* JADX INFO: renamed from: I0 */
    protected void mo7695I0(Object obj) {
        InterfaceC8486c interfaceC8486c = this.f9140d;
        interfaceC8486c.resumeWith(AbstractC1936E.m7501a(obj, interfaceC8486c));
    }

    @Override // p190P9.C1943H0
    /* JADX INFO: renamed from: d0 */
    protected final boolean mo7586d0() {
        return true;
    }

    @Override // kotlin.coroutines.jvm.internal.InterfaceC7996e
    public final InterfaceC7996e getCallerFrame() {
        InterfaceC8486c interfaceC8486c = this.f9140d;
        if (interfaceC8486c instanceof InterfaceC7996e) {
            return (InterfaceC7996e) interfaceC8486c;
        }
        return null;
    }

    @Override // p190P9.C1943H0
    /* JADX INFO: renamed from: x */
    protected void mo7596x(Object obj) throws C1980a0 {
        AbstractC2595j.m10075b(AbstractC8638b.m37194c(this.f9140d), AbstractC1936E.m7501a(obj, this.f9140d));
    }

    /* JADX INFO: renamed from: M0 */
    public void mo7731M0() {
    }
}
