package p250U9;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import p190P9.AbstractC1936E;
import p190P9.AbstractC1944I;
import p190P9.AbstractC1948K;
import p190P9.AbstractC2010l0;
import p190P9.C1978Z0;
import p190P9.C1980a0;
import p190P9.C1993e1;
import p190P9.InterfaceC1931B0;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: U9.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2595j {

    /* JADX INFO: renamed from: a */
    private static final C2571E f9174a = new C2571E("UNDEFINED");

    /* JADX INFO: renamed from: b */
    public static final C2571E f9175b = new C2571E("REUSABLE_CLAIMED");

    /* JADX INFO: renamed from: b */
    public static final void m10075b(InterfaceC8486c interfaceC8486c, Object obj) throws C1980a0 {
        if (!(interfaceC8486c instanceof C2594i)) {
            interfaceC8486c.resumeWith(obj);
            return;
        }
        C2594i c2594i = (C2594i) interfaceC8486c;
        Object objM7502b = AbstractC1936E.m7502b(obj);
        if (m10077d(c2594i.f9170d, c2594i.getContext())) {
            c2594i.f9172f = objM7502b;
            c2594i.f6957c = 1;
            m10076c(c2594i.f9170d, c2594i.getContext(), c2594i);
            return;
        }
        AbstractC2010l0 abstractC2010l0M7692b = C1978Z0.f6950a.m7692b();
        if (abstractC2010l0M7692b.m7762K1()) {
            c2594i.f9172f = objM7502b;
            c2594i.f6957c = 1;
            abstractC2010l0M7692b.m7768v1(c2594i);
            return;
        }
        abstractC2010l0M7692b.m7761I1(true);
        try {
            InterfaceC1931B0 interfaceC1931B0 = (InterfaceC1931B0) c2594i.getContext().get(InterfaceC1931B0.f6889j);
            if (interfaceC1931B0 == null || interfaceC1931B0.isActive()) {
                InterfaceC8486c interfaceC8486c2 = c2594i.f9171e;
                Object obj2 = c2594i.f9173i;
                CoroutineContext context = interfaceC8486c2.getContext();
                Object objM10026i = AbstractC2578L.m10026i(context, obj2);
                C1993e1 c1993e1M7630m = objM10026i != AbstractC2578L.f9148a ? AbstractC1944I.m7630m(interfaceC8486c2, context, objM10026i) : null;
                try {
                    c2594i.f9171e.resumeWith(obj);
                    Unit unit = Unit.f30640a;
                    if (c1993e1M7630m == null || c1993e1M7630m.m7732N0()) {
                        AbstractC2578L.m10023f(context, objM10026i);
                    }
                } catch (Throwable th) {
                    if (c1993e1M7630m == null || c1993e1M7630m.m7732N0()) {
                        AbstractC2578L.m10023f(context, objM10026i);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationException = interfaceC1931B0.getCancellationException();
                c2594i.mo7704a(objM7502b, cancellationException);
                C8208m.a aVar = C8208m.f31136b;
                c2594i.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(cancellationException)));
            }
            while (abstractC2010l0M7692b.m7765N1()) {
            }
        } catch (Throwable th2) {
            try {
                c2594i.m7708j(th2);
            } finally {
                abstractC2010l0M7692b.m7767k1(true);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m10076c(AbstractC1948K abstractC1948K, CoroutineContext coroutineContext, Runnable runnable) throws C1980a0 {
        try {
            abstractC1948K.mo7640C0(coroutineContext, runnable);
        } catch (Throwable th) {
            throw new C1980a0(th, abstractC1948K, coroutineContext);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m10077d(AbstractC1948K abstractC1948K, CoroutineContext coroutineContext) throws C1980a0 {
        try {
            return abstractC1948K.mo7641Y0(coroutineContext);
        } catch (Throwable th) {
            throw new C1980a0(th, abstractC1948K, coroutineContext);
        }
    }
}
