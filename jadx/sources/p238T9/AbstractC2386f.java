package p238T9;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.AbstractC7992a;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8015K;
import p226S9.InterfaceC2323c;
import p250U9.AbstractC2578L;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: T9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2386f {
    /* JADX INFO: renamed from: b */
    public static final Object m9326b(CoroutineContext coroutineContext, Object obj, Object obj2, Function2 function2, InterfaceC8486c interfaceC8486c) {
        Object objM10026i = AbstractC2578L.m10026i(coroutineContext, obj2);
        try {
            C2400t c2400t = new C2400t(interfaceC8486c, coroutineContext);
            Object objD = !(function2 instanceof AbstractC7992a) ? AbstractC8638b.m37195d(function2, obj, c2400t) : ((Function2) C8015K.m34641f(function2, 2)).invoke(obj, c2400t);
            AbstractC2578L.m10023f(coroutineContext, objM10026i);
            if (objD == AbstractC8638b.m37196e()) {
                AbstractC7999h.m34593c(interfaceC8486c);
            }
            return objD;
        } catch (Throwable th) {
            AbstractC2578L.m10023f(coroutineContext, objM10026i);
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m9327c(CoroutineContext coroutineContext, Object obj, Object obj2, Function2 function2, InterfaceC8486c interfaceC8486c, int i10, Object obj3) {
        if ((i10 & 4) != 0) {
            obj2 = AbstractC2578L.m10024g(coroutineContext);
        }
        return m9326b(coroutineContext, obj, obj2, function2, interfaceC8486c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final InterfaceC2323c m9328d(InterfaceC2323c interfaceC2323c, CoroutineContext coroutineContext) {
        return !(interfaceC2323c instanceof C2399s) ? new C2401u(interfaceC2323c, coroutineContext) : interfaceC2323c;
    }
}
