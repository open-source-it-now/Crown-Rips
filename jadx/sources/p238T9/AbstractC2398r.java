package p238T9;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p190P9.InterfaceC1931B0;
import p250U9.C2567A;

/* JADX INFO: renamed from: T9.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2398r {
    /* JADX INFO: renamed from: b */
    public static final void m9344b(final C2395o c2395o, CoroutineContext coroutineContext) {
        if (((Number) coroutineContext.fold(0, new Function2() { // from class: T9.q
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(AbstractC2398r.m9345c(c2395o, ((Integer) obj).intValue(), (CoroutineContext.Element) obj2));
            }
        })).intValue() == c2395o.f8213c) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + c2395o.f8212b + ",\n\t\tbut emission happened in " + coroutineContext + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final int m9345c(C2395o c2395o, int i10, CoroutineContext.Element element) {
        CoroutineContext.InterfaceC7986b key = element.getKey();
        CoroutineContext.Element element2 = c2395o.f8212b.get(key);
        if (key != InterfaceC1931B0.f6889j) {
            if (element != element2) {
                return Integer.MIN_VALUE;
            }
            return i10 + 1;
        }
        InterfaceC1931B0 interfaceC1931B0 = (InterfaceC1931B0) element2;
        Intrinsics.m34620e(element, "null cannot be cast to non-null type kotlinx.coroutines.Job");
        InterfaceC1931B0 interfaceC1931B0M9346d = m9346d((InterfaceC1931B0) element, interfaceC1931B0);
        if (interfaceC1931B0M9346d == interfaceC1931B0) {
            return interfaceC1931B0 == null ? i10 : i10 + 1;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC1931B0M9346d + ", expected child of " + interfaceC1931B0 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC1931B0 m9346d(InterfaceC1931B0 interfaceC1931B0, InterfaceC1931B0 interfaceC1931B1) {
        while (interfaceC1931B0 != null) {
            if (interfaceC1931B0 == interfaceC1931B1 || !(interfaceC1931B0 instanceof C2567A)) {
                return interfaceC1931B0;
            }
            interfaceC1931B0 = ((C2567A) interfaceC1931B0).getParent();
        }
        return null;
    }
}
