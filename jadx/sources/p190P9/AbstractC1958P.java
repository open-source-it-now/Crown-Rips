package p190P9;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.jvm.functions.Function2;
import p250U9.C2567A;
import p250U9.C2590e;
import p262V9.AbstractC2739b;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: P9.P */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1958P {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC1956O m7654a(CoroutineContext coroutineContext) {
        if (coroutineContext.get(InterfaceC1931B0.f6889j) == null) {
            coroutineContext = coroutineContext.plus(AbstractC1939F0.m7517b(null, 1, null));
        }
        return new C2590e(coroutineContext);
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1956O m7655b() {
        return new C2590e(AbstractC1972W0.m7680b(null, 1, null).plus(C1995f0.m7740c()));
    }

    /* JADX INFO: renamed from: c */
    public static final void m7656c(InterfaceC1956O interfaceC1956O, CancellationException cancellationException) {
        InterfaceC1931B0 interfaceC1931B0 = (InterfaceC1931B0) interfaceC1956O.getCoroutineContext().get(InterfaceC1931B0.f6889j);
        if (interfaceC1931B0 != null) {
            interfaceC1931B0.cancel(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + interfaceC1956O).toString());
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m7657d(InterfaceC1956O interfaceC1956O, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        m7656c(interfaceC1956O, cancellationException);
    }

    /* JADX INFO: renamed from: e */
    public static final Object m7658e(Function2 function2, InterfaceC8486c interfaceC8486c) {
        C2567A c2567a = new C2567A(interfaceC8486c.getContext(), interfaceC8486c);
        Object objM10657d = AbstractC2739b.m10657d(c2567a, c2567a, function2);
        if (objM10657d == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM10657d;
    }

    /* JADX INFO: renamed from: f */
    public static final void m7659f(InterfaceC1956O interfaceC1956O) {
        AbstractC1937E0.m7512i(interfaceC1956O.getCoroutineContext());
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m7660g(InterfaceC1956O interfaceC1956O) {
        InterfaceC1931B0 interfaceC1931B0 = (InterfaceC1931B0) interfaceC1956O.getCoroutineContext().get(InterfaceC1931B0.f6889j);
        if (interfaceC1931B0 != null) {
            return interfaceC1931B0.isActive();
        }
        return true;
    }
}
