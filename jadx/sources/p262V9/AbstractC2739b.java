package p262V9;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.AbstractC7992a;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8015K;
import p190P9.AbstractC1945I0;
import p190P9.C1932C;
import p190P9.C1980a0;
import p190P9.C1981a1;
import p250U9.AbstractC2578L;
import p250U9.C2567A;
import p462l8.AbstractC8209n;
import p462l8.C8199d;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: V9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2739b {
    /* JADX INFO: renamed from: a */
    private static final Void m10654a(C2567A c2567a, C1980a0 c1980a0) throws Throwable {
        c2567a.m7588h0(new C1932C(c1980a0.getCause(), false, 2, null));
        throw c1980a0.getCause();
    }

    /* JADX INFO: renamed from: b */
    private static final boolean m10655b(C2567A c2567a, Throwable th) {
        return ((th instanceof C1981a1) && ((C1981a1) th).f6954a == c2567a) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public static final void m10656c(Function2 function2, Object obj, InterfaceC8486c interfaceC8486c) {
        InterfaceC8486c interfaceC8486cM34591a = AbstractC7999h.m34591a(interfaceC8486c);
        try {
            CoroutineContext context = interfaceC8486cM34591a.getContext();
            Object objM10026i = AbstractC2578L.m10026i(context, null);
            try {
                AbstractC7999h.m34592b(interfaceC8486cM34591a);
                Object objD = !(function2 instanceof AbstractC7992a) ? AbstractC8638b.m37195d(function2, obj, interfaceC8486cM34591a) : ((Function2) C8015K.m34641f(function2, 2)).invoke(obj, interfaceC8486cM34591a);
                AbstractC2578L.m10023f(context, objM10026i);
                if (objD != AbstractC8638b.m37196e()) {
                    interfaceC8486cM34591a.resumeWith(C8208m.m35233b(objD));
                }
            } catch (Throwable th) {
                AbstractC2578L.m10023f(context, objM10026i);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (th instanceof C1980a0) {
                th = ((C1980a0) th).getCause();
            }
            C8208m.a aVar = C8208m.f31136b;
            interfaceC8486cM34591a.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(th)));
        }
    }

    /* JADX INFO: renamed from: d */
    public static final Object m10657d(C2567A c2567a, Object obj, Function2 function2) {
        return m10659f(c2567a, true, obj, function2);
    }

    /* JADX INFO: renamed from: e */
    public static final Object m10658e(C2567A c2567a, Object obj, Function2 function2) {
        return m10659f(c2567a, false, obj, function2);
    }

    /* JADX INFO: renamed from: f */
    private static final Object m10659f(C2567A c2567a, boolean z10, Object obj, Function2 function2) throws Throwable {
        Object c1932c;
        try {
            c1932c = !(function2 instanceof AbstractC7992a) ? AbstractC8638b.m37195d(function2, obj, c2567a) : ((Function2) C8015K.m34641f(function2, 2)).invoke(obj, c2567a);
        } catch (C1980a0 e10) {
            m10654a(c2567a, e10);
            throw new C8199d();
        } catch (Throwable th) {
            c1932c = new C1932C(th, false, 2, null);
        }
        if (c1932c == AbstractC8638b.m37196e()) {
            return AbstractC8638b.m37196e();
        }
        Object objM7589i0 = c2567a.m7589i0(c1932c);
        if (objM7589i0 == AbstractC1945I0.f6920b) {
            return AbstractC8638b.m37196e();
        }
        c2567a.mo7731M0();
        if (!(objM7589i0 instanceof C1932C)) {
            return AbstractC1945I0.m7638h(objM7589i0);
        }
        if (z10 || m10655b(c2567a, ((C1932C) objM7589i0).f6892a)) {
            throw ((C1932C) objM7589i0).f6892a;
        }
        if (c1932c instanceof C1932C) {
            throw ((C1932C) c1932c).f6892a;
        }
        return c1932c;
    }
}
