package p190P9;

import kotlin.coroutines.C7991e;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC7990d;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: P9.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC2005j {
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX INFO: renamed from: a */
    public static final Object m7750a(CoroutineContext coroutineContext, Function2 function2) {
        AbstractC2010l0 abstractC2010l0M7691a;
        CoroutineContext coroutineContextM7627j;
        Thread threadCurrentThread = Thread.currentThread();
        InterfaceC7990d interfaceC7990d = (InterfaceC7990d) coroutineContext.get(InterfaceC7990d.f30707m);
        if (interfaceC7990d == null) {
            abstractC2010l0M7691a = C1978Z0.f6950a.m7692b();
            coroutineContextM7627j = AbstractC1944I.m7627j(C2030v0.f7023a, coroutineContext.plus(abstractC2010l0M7691a));
        } else {
            AbstractC2010l0 abstractC2010l0 = interfaceC7990d instanceof AbstractC2010l0 ? (AbstractC2010l0) interfaceC7990d : null;
            if (abstractC2010l0 == null) {
                abstractC2010l0M7691a = C1978Z0.f6950a.m7691a();
            } else {
                AbstractC2010l0 abstractC2010l1 = abstractC2010l0.m7766O1() ? abstractC2010l0 : null;
                if (abstractC2010l1 == null) {
                    abstractC2010l0M7691a = C1978Z0.f6950a.m7691a();
                } else {
                    abstractC2010l0M7691a = abstractC2010l1;
                }
            }
            coroutineContextM7627j = AbstractC1944I.m7627j(C2030v0.f7023a, coroutineContext);
        }
        C1997g c1997g = new C1997g(coroutineContextM7627j, threadCurrentThread, abstractC2010l0M7691a);
        c1997g.m7698L0(EnumC1960Q.DEFAULT, c1997g, function2);
        return c1997g.m7741M0();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m7751b(CoroutineContext coroutineContext, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = C7991e.f30709a;
        }
        return AbstractC2003i.m7747e(coroutineContext, function2);
    }
}
