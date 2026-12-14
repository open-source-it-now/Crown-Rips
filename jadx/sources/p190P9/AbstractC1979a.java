package p190P9;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: P9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1979a extends C1943H0 implements InterfaceC1931B0, InterfaceC8486c, InterfaceC1956O {

    /* JADX INFO: renamed from: c */
    private final CoroutineContext f6952c;

    public AbstractC1979a(CoroutineContext coroutineContext, boolean z10, boolean z11) {
        super(z11);
        if (z10) {
            m7584b0((InterfaceC1931B0) coroutineContext.get(InterfaceC1931B0.f6889j));
        }
        this.f6952c = coroutineContext.plus(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p190P9.C1943H0
    /* JADX INFO: renamed from: H */
    public String mo7576H() {
        return AbstractC1965T.m7664a(this) + " was cancelled";
    }

    /* JADX INFO: renamed from: I0 */
    protected void mo7695I0(Object obj) {
        mo7596x(obj);
    }

    /* JADX INFO: renamed from: L0 */
    public final void m7698L0(EnumC1960Q enumC1960Q, Object obj, Function2 function2) {
        enumC1960Q.m7662b(function2, obj, this);
    }

    @Override // p190P9.C1943H0
    /* JADX INFO: renamed from: a0 */
    public final void mo7583a0(Throwable th) {
        AbstractC1952M.m7650a(this.f6952c, th);
    }

    @Override // p497o8.InterfaceC8486c
    public final CoroutineContext getContext() {
        return this.f6952c;
    }

    @Override // p190P9.C1943H0, p190P9.InterfaceC1931B0
    public boolean isActive() {
        return super.isActive();
    }

    @Override // p190P9.InterfaceC1956O
    /* JADX INFO: renamed from: j */
    public CoroutineContext getCoroutineContext() {
        return this.f6952c;
    }

    @Override // p190P9.C1943H0
    /* JADX INFO: renamed from: j0 */
    public String mo7590j0() {
        String strM7624g = AbstractC1944I.m7624g(this.f6952c);
        if (strM7624g == null) {
            return super.mo7590j0();
        }
        return '\"' + strM7624g + "\":" + super.mo7590j0();
    }

    @Override // p190P9.C1943H0
    /* JADX INFO: renamed from: q0 */
    protected final void mo7592q0(Object obj) {
        if (!(obj instanceof C1932C)) {
            mo7697K0(obj);
        } else {
            C1932C c1932c = (C1932C) obj;
            mo7696J0(c1932c.f6892a, c1932c.m7495a());
        }
    }

    @Override // p497o8.InterfaceC8486c
    public final void resumeWith(Object obj) {
        Object objM7589i0 = m7589i0(AbstractC1936E.m7502b(obj));
        if (objM7589i0 == AbstractC1945I0.f6920b) {
            return;
        }
        mo7695I0(objM7589i0);
    }

    /* JADX INFO: renamed from: J0 */
    protected void mo7696J0(Throwable th, boolean z10) {
    }

    /* JADX INFO: renamed from: K0 */
    protected void mo7697K0(Object obj) {
    }
}
