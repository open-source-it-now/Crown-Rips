package p190P9;

import kotlin.coroutines.C7991e;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC7990d;
import kotlin.coroutines.jvm.internal.InterfaceC7996e;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8009E;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: P9.I */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1944I {
    /* JADX INFO: renamed from: d */
    private static final CoroutineContext m7621d(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, final boolean z10) {
        boolean zM7625h = m7625h(coroutineContext);
        boolean zM7625h2 = m7625h(coroutineContext2);
        if (!zM7625h && !zM7625h2) {
            return coroutineContext.plus(coroutineContext2);
        }
        final C8009E c8009e = new C8009E();
        c8009e.f30725a = coroutineContext2;
        C7991e c7991e = C7991e.f30709a;
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.fold(c7991e, new Function2() { // from class: P9.G
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AbstractC1944I.m7622e(c8009e, z10, (CoroutineContext) obj, (CoroutineContext.Element) obj2);
            }
        });
        if (zM7625h2) {
            c8009e.f30725a = ((CoroutineContext) c8009e.f30725a).fold(c7991e, new Function2() { // from class: P9.H
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AbstractC1944I.m7623f((CoroutineContext) obj, (CoroutineContext.Element) obj2);
                }
            });
        }
        return coroutineContext3.plus((CoroutineContext) c8009e.f30725a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final CoroutineContext m7622e(C8009E c8009e, boolean z10, CoroutineContext coroutineContext, CoroutineContext.Element element) {
        return coroutineContext.plus(element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final CoroutineContext m7623f(CoroutineContext coroutineContext, CoroutineContext.Element element) {
        return coroutineContext.plus(element);
    }

    /* JADX INFO: renamed from: g */
    public static final String m7624g(CoroutineContext coroutineContext) {
        return null;
    }

    /* JADX INFO: renamed from: h */
    private static final boolean m7625h(CoroutineContext coroutineContext) {
        return ((Boolean) coroutineContext.fold(Boolean.FALSE, new Function2() { // from class: P9.F
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(AbstractC1944I.m7626i(((Boolean) obj).booleanValue(), (CoroutineContext.Element) obj2));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final boolean m7626i(boolean z10, CoroutineContext.Element element) {
        return z10;
    }

    /* JADX INFO: renamed from: j */
    public static final CoroutineContext m7627j(InterfaceC1956O interfaceC1956O, CoroutineContext coroutineContext) {
        CoroutineContext coroutineContextM7621d = m7621d(interfaceC1956O.getCoroutineContext(), coroutineContext, true);
        return (coroutineContextM7621d == C1995f0.m7738a() || coroutineContextM7621d.get(InterfaceC7990d.f30707m) != null) ? coroutineContextM7621d : coroutineContextM7621d.plus(C1995f0.m7738a());
    }

    /* JADX INFO: renamed from: k */
    public static final CoroutineContext m7628k(CoroutineContext coroutineContext, CoroutineContext coroutineContext2) {
        return !m7625h(coroutineContext2) ? coroutineContext.plus(coroutineContext2) : m7621d(coroutineContext, coroutineContext2, false);
    }

    /* JADX INFO: renamed from: l */
    public static final C1993e1 m7629l(InterfaceC7996e interfaceC7996e) {
        while (!(interfaceC7996e instanceof C1983b0) && (interfaceC7996e = interfaceC7996e.getCallerFrame()) != null) {
            if (interfaceC7996e instanceof C1993e1) {
                return (C1993e1) interfaceC7996e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static final C1993e1 m7630m(InterfaceC8486c interfaceC8486c, CoroutineContext coroutineContext, Object obj) {
        if (!(interfaceC8486c instanceof InterfaceC7996e) || coroutineContext.get(C1996f1.f6986a) == null) {
            return null;
        }
        C1993e1 c1993e1M7629l = m7629l((InterfaceC7996e) interfaceC8486c);
        if (c1993e1M7629l != null) {
            c1993e1M7629l.m7733P0(coroutineContext, obj);
        }
        return c1993e1M7629l;
    }
}
