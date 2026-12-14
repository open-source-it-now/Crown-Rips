package p190P9;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import p250U9.AbstractC2578L;
import p250U9.AbstractC2595j;
import p250U9.C2594i;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: P9.d0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1989d0 {
    /* JADX INFO: renamed from: a */
    public static final void m7714a(AbstractC1986c0 abstractC1986c0, int i10) {
        InterfaceC8486c interfaceC8486cMo7705c = abstractC1986c0.mo7705c();
        boolean z10 = i10 == 4;
        if (z10 || !(interfaceC8486cMo7705c instanceof C2594i) || m7715b(i10) != m7715b(abstractC1986c0.f6957c)) {
            m7717d(abstractC1986c0, interfaceC8486cMo7705c, z10);
            return;
        }
        C2594i c2594i = (C2594i) interfaceC8486cMo7705c;
        AbstractC1948K abstractC1948K = c2594i.f9170d;
        CoroutineContext context = c2594i.getContext();
        if (AbstractC2595j.m10077d(abstractC1948K, context)) {
            AbstractC2595j.m10076c(abstractC1948K, context, abstractC1986c0);
        } else {
            m7718e(abstractC1986c0);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m7715b(int i10) {
        return i10 == 1 || i10 == 2;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m7716c(int i10) {
        return i10 == 2;
    }

    /* JADX INFO: renamed from: d */
    public static final void m7717d(AbstractC1986c0 abstractC1986c0, InterfaceC8486c interfaceC8486c, boolean z10) {
        Object objMo7707h;
        Object objMo7709k = abstractC1986c0.mo7709k();
        Throwable thMo7706g = abstractC1986c0.mo7706g(objMo7709k);
        if (thMo7706g != null) {
            C8208m.a aVar = C8208m.f31136b;
            objMo7707h = AbstractC8209n.m35241a(thMo7706g);
        } else {
            C8208m.a aVar2 = C8208m.f31136b;
            objMo7707h = abstractC1986c0.mo7707h(objMo7709k);
        }
        Object objM35233b = C8208m.m35233b(objMo7707h);
        if (!z10) {
            interfaceC8486c.resumeWith(objM35233b);
            return;
        }
        Intrinsics.m34620e(interfaceC8486c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C2594i c2594i = (C2594i) interfaceC8486c;
        InterfaceC8486c interfaceC8486c2 = c2594i.f9171e;
        Object obj = c2594i.f9173i;
        CoroutineContext context = interfaceC8486c2.getContext();
        Object objM10026i = AbstractC2578L.m10026i(context, obj);
        C1993e1 c1993e1M7630m = objM10026i != AbstractC2578L.f9148a ? AbstractC1944I.m7630m(interfaceC8486c2, context, objM10026i) : null;
        try {
            c2594i.f9171e.resumeWith(objM35233b);
            Unit unit = Unit.f30640a;
        } finally {
            if (c1993e1M7630m == null || c1993e1M7630m.m7732N0()) {
                AbstractC2578L.m10023f(context, objM10026i);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private static final void m7718e(AbstractC1986c0 abstractC1986c0) {
        AbstractC2010l0 abstractC2010l0M7692b = C1978Z0.f6950a.m7692b();
        if (abstractC2010l0M7692b.m7762K1()) {
            abstractC2010l0M7692b.m7768v1(abstractC1986c0);
            return;
        }
        abstractC2010l0M7692b.m7761I1(true);
        try {
            m7717d(abstractC1986c0, abstractC1986c0.mo7705c(), true);
            do {
            } while (abstractC2010l0M7692b.m7765N1());
        } catch (Throwable th) {
            try {
                abstractC1986c0.m7708j(th);
            } finally {
                abstractC2010l0M7692b.m7767k1(true);
            }
        }
    }
}
