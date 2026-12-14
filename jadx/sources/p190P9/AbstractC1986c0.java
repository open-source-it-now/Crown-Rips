package p190P9;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import p250U9.AbstractC2578L;
import p250U9.C2594i;
import p274W9.AbstractRunnableC2782h;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: P9.c0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1986c0 extends AbstractRunnableC2782h {

    /* JADX INFO: renamed from: c */
    public int f6957c;

    public AbstractC1986c0(int i10) {
        this.f6957c = i10;
    }

    /* JADX INFO: renamed from: c */
    public abstract InterfaceC8486c mo7705c();

    /* JADX INFO: renamed from: g */
    public Throwable mo7706g(Object obj) {
        C1932C c1932c = obj instanceof C1932C ? (C1932C) obj : null;
        if (c1932c != null) {
            return c1932c.f6892a;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final void m7708j(Throwable th) {
        AbstractC1952M.m7650a(mo7705c().getContext(), new C1963S("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    /* JADX INFO: renamed from: k */
    public abstract Object mo7709k();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            InterfaceC8486c interfaceC8486cMo7705c = mo7705c();
            Intrinsics.m34620e(interfaceC8486cMo7705c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C2594i c2594i = (C2594i) interfaceC8486cMo7705c;
            InterfaceC8486c interfaceC8486c = c2594i.f9171e;
            Object obj = c2594i.f9173i;
            CoroutineContext context = interfaceC8486c.getContext();
            Object objM10026i = AbstractC2578L.m10026i(context, obj);
            InterfaceC1931B0 interfaceC1931B0 = null;
            C1993e1 c1993e1M7630m = objM10026i != AbstractC2578L.f9148a ? AbstractC1944I.m7630m(interfaceC8486c, context, objM10026i) : null;
            try {
                CoroutineContext context2 = interfaceC8486c.getContext();
                Object objMo7709k = mo7709k();
                Throwable thMo7706g = mo7706g(objMo7709k);
                if (thMo7706g == null && AbstractC1989d0.m7715b(this.f6957c)) {
                    interfaceC1931B0 = (InterfaceC1931B0) context2.get(InterfaceC1931B0.f6889j);
                }
                if (interfaceC1931B0 != null && !interfaceC1931B0.isActive()) {
                    CancellationException cancellationException = interfaceC1931B0.getCancellationException();
                    mo7704a(objMo7709k, cancellationException);
                    C8208m.a aVar = C8208m.f31136b;
                    interfaceC8486c.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(cancellationException)));
                } else if (thMo7706g != null) {
                    C8208m.a aVar2 = C8208m.f31136b;
                    interfaceC8486c.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(thMo7706g)));
                } else {
                    C8208m.a aVar3 = C8208m.f31136b;
                    interfaceC8486c.resumeWith(C8208m.m35233b(mo7707h(objMo7709k)));
                }
                Unit unit = Unit.f30640a;
            } finally {
                if (c1993e1M7630m == null || c1993e1M7630m.m7732N0()) {
                    AbstractC2578L.m10023f(context, objM10026i);
                }
            }
        } catch (C1980a0 e10) {
            AbstractC1952M.m7650a(mo7705c().getContext(), e10.getCause());
        } catch (Throwable th) {
            m7708j(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo7704a(Object obj, Throwable th) {
    }

    /* JADX INFO: renamed from: h */
    public Object mo7707h(Object obj) {
        return obj;
    }
}
