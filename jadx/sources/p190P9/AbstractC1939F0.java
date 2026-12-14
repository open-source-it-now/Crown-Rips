package p190P9;

import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.sequences.Sequence;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: P9.F0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1939F0 {

    /* JADX INFO: renamed from: P9.F0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class a extends AbstractC8029k implements Function1 {
        a(Object obj) {
            super(1, obj, AbstractC1941G0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m7528b(Throwable th) {
            ((AbstractC1941G0) this.receiver).mo7482w(th);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m7528b((Throwable) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1928A m7516a(InterfaceC1931B0 interfaceC1931B0) {
        return new C1935D0(interfaceC1931B0);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC1928A m7517b(InterfaceC1931B0 interfaceC1931B0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC1931B0 = null;
        }
        return AbstractC1937E0.m7504a(interfaceC1931B0);
    }

    /* JADX INFO: renamed from: c */
    public static final void m7518c(CoroutineContext coroutineContext, CancellationException cancellationException) {
        InterfaceC1931B0 interfaceC1931B0 = (InterfaceC1931B0) coroutineContext.get(InterfaceC1931B0.f6889j);
        if (interfaceC1931B0 != null) {
            interfaceC1931B0.cancel(cancellationException);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m7519d(CoroutineContext coroutineContext, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        AbstractC1937E0.m7506c(coroutineContext, cancellationException);
    }

    /* JADX INFO: renamed from: e */
    public static final void m7520e(CoroutineContext coroutineContext, CancellationException cancellationException) {
        Sequence children;
        InterfaceC1931B0 interfaceC1931B0 = (InterfaceC1931B0) coroutineContext.get(InterfaceC1931B0.f6889j);
        if (interfaceC1931B0 == null || (children = interfaceC1931B0.getChildren()) == null) {
            return;
        }
        Iterator it = children.iterator();
        while (it.hasNext()) {
            ((InterfaceC1931B0) it.next()).cancel(cancellationException);
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m7521f(CoroutineContext coroutineContext, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        AbstractC1937E0.m7508e(coroutineContext, cancellationException);
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC2001h0 m7522g(InterfaceC1931B0 interfaceC1931B0, InterfaceC2001h0 interfaceC2001h0) {
        return m7527l(interfaceC1931B0, false, new C2006j0(interfaceC2001h0), 1, null);
    }

    /* JADX INFO: renamed from: h */
    public static final void m7523h(InterfaceC1931B0 interfaceC1931B0) {
        if (!interfaceC1931B0.isActive()) {
            throw interfaceC1931B0.getCancellationException();
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m7524i(CoroutineContext coroutineContext) {
        InterfaceC1931B0 interfaceC1931B0 = (InterfaceC1931B0) coroutineContext.get(InterfaceC1931B0.f6889j);
        if (interfaceC1931B0 != null) {
            AbstractC1937E0.m7511h(interfaceC1931B0);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceC1931B0 m7525j(CoroutineContext coroutineContext) {
        InterfaceC1931B0 interfaceC1931B0 = (InterfaceC1931B0) coroutineContext.get(InterfaceC1931B0.f6889j);
        if (interfaceC1931B0 != null) {
            return interfaceC1931B0;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + coroutineContext).toString());
    }

    /* JADX INFO: renamed from: k */
    public static final InterfaceC2001h0 m7526k(InterfaceC1931B0 interfaceC1931B0, boolean z10, AbstractC1941G0 abstractC1941G0) {
        return interfaceC1931B0 instanceof C1943H0 ? ((C1943H0) interfaceC1931B0).m7585c0(z10, abstractC1941G0) : interfaceC1931B0.invokeOnCompletion(abstractC1941G0.mo7481v(), z10, new a(abstractC1941G0));
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ InterfaceC2001h0 m7527l(InterfaceC1931B0 interfaceC1931B0, boolean z10, AbstractC1941G0 abstractC1941G0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return AbstractC1937E0.m7514k(interfaceC1931B0, z10, abstractC1941G0);
    }
}
