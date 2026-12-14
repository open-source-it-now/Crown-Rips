package p250U9;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p190P9.InterfaceC1974X0;

/* JADX INFO: renamed from: U9.L */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2578L {

    /* JADX INFO: renamed from: a */
    public static final C2571E f9148a = new C2571E("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b */
    private static final Function2 f9149b = new Function2() { // from class: U9.I
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return AbstractC2578L.m10021d(obj, (CoroutineContext.Element) obj2);
        }
    };

    /* JADX INFO: renamed from: c */
    private static final Function2 f9150c = new Function2() { // from class: U9.J
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return AbstractC2578L.m10022e((InterfaceC1974X0) obj, (CoroutineContext.Element) obj2);
        }
    };

    /* JADX INFO: renamed from: d */
    private static final Function2 f9151d = new Function2() { // from class: U9.K
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return AbstractC2578L.m10025h((C2584S) obj, (CoroutineContext.Element) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Object m10021d(Object obj, CoroutineContext.Element element) {
        if (!(element instanceof InterfaceC1974X0)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? element : Integer.valueOf(iIntValue + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final InterfaceC1974X0 m10022e(InterfaceC1974X0 interfaceC1974X0, CoroutineContext.Element element) {
        if (interfaceC1974X0 != null) {
            return interfaceC1974X0;
        }
        if (element instanceof InterfaceC1974X0) {
            return (InterfaceC1974X0) element;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final void m10023f(CoroutineContext coroutineContext, Object obj) {
        if (obj == f9148a) {
            return;
        }
        if (obj instanceof C2584S) {
            ((C2584S) obj).m10043b(coroutineContext);
            return;
        }
        Object objFold = coroutineContext.fold(null, f9150c);
        Intrinsics.m34620e(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((InterfaceC1974X0) objFold).mo7682o(coroutineContext, obj);
    }

    /* JADX INFO: renamed from: g */
    public static final Object m10024g(CoroutineContext coroutineContext) {
        Object objFold = coroutineContext.fold(0, f9149b);
        Intrinsics.m34619d(objFold);
        return objFold;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final C2584S m10025h(C2584S c2584s, CoroutineContext.Element element) {
        if (element instanceof InterfaceC1974X0) {
            InterfaceC1974X0 interfaceC1974X0 = (InterfaceC1974X0) element;
            c2584s.m10042a(interfaceC1974X0, interfaceC1974X0.mo7683x0(c2584s.f9158a));
        }
        return c2584s;
    }

    /* JADX INFO: renamed from: i */
    public static final Object m10026i(CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = m10024g(coroutineContext);
        }
        if (obj == 0) {
            return f9148a;
        }
        if (obj instanceof Integer) {
            return coroutineContext.fold(new C2584S(coroutineContext, ((Number) obj).intValue()), f9151d);
        }
        Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((InterfaceC1974X0) obj).mo7683x0(coroutineContext);
    }
}
