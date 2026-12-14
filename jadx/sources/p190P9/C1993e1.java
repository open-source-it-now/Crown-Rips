package p190P9;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC7990d;
import p250U9.AbstractC2578L;
import p250U9.C2567A;
import p462l8.AbstractC8213r;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: P9.e1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1993e1 extends C2567A {

    /* JADX INFO: renamed from: e */
    private final ThreadLocal f6974e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1993e1(CoroutineContext coroutineContext, InterfaceC8486c interfaceC8486c) {
        C1996f1 c1996f1 = C1996f1.f6986a;
        super(coroutineContext.get(c1996f1) == null ? coroutineContext.plus(c1996f1) : coroutineContext, interfaceC8486c);
        this.f6974e = new ThreadLocal();
        if (interfaceC8486c.getContext().get(InterfaceC7990d.f30707m) instanceof AbstractC1948K) {
            return;
        }
        Object objM10026i = AbstractC2578L.m10026i(coroutineContext, null);
        AbstractC2578L.m10023f(coroutineContext, objM10026i);
        m7733P0(coroutineContext, objM10026i);
    }

    /* JADX INFO: renamed from: O0 */
    private final void m7730O0() {
        if (this.threadLocalIsSet) {
            Pair pair = (Pair) this.f6974e.get();
            if (pair != null) {
                AbstractC2578L.m10023f((CoroutineContext) pair.getFirst(), pair.getSecond());
            }
            this.f6974e.remove();
        }
    }

    @Override // p250U9.C2567A, p190P9.AbstractC1979a
    /* JADX INFO: renamed from: I0 */
    protected void mo7695I0(Object obj) {
        m7730O0();
        Object objM7501a = AbstractC1936E.m7501a(obj, this.f9140d);
        InterfaceC8486c interfaceC8486c = this.f9140d;
        CoroutineContext context = interfaceC8486c.getContext();
        Object objM10026i = AbstractC2578L.m10026i(context, null);
        C1993e1 c1993e1M7630m = objM10026i != AbstractC2578L.f9148a ? AbstractC1944I.m7630m(interfaceC8486c, context, objM10026i) : null;
        try {
            this.f9140d.resumeWith(objM7501a);
            Unit unit = Unit.f30640a;
        } finally {
            if (c1993e1M7630m == null || c1993e1M7630m.m7732N0()) {
                AbstractC2578L.m10023f(context, objM10026i);
            }
        }
    }

    @Override // p250U9.C2567A
    /* JADX INFO: renamed from: M0 */
    public void mo7731M0() {
        m7730O0();
    }

    /* JADX INFO: renamed from: N0 */
    public final boolean m7732N0() {
        boolean z10 = this.threadLocalIsSet && this.f6974e.get() == null;
        this.f6974e.remove();
        return !z10;
    }

    /* JADX INFO: renamed from: P0 */
    public final void m7733P0(CoroutineContext coroutineContext, Object obj) {
        this.threadLocalIsSet = true;
        this.f6974e.set(AbstractC8213r.m35247a(coroutineContext, obj));
    }
}
