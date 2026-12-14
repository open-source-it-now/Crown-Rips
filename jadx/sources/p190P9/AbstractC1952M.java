package p190P9;

import kotlin.coroutines.CoroutineContext;
import p250U9.AbstractC2592g;
import p462l8.AbstractC8196a;

/* JADX INFO: renamed from: P9.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1952M {
    /* JADX INFO: renamed from: a */
    public static final void m7650a(CoroutineContext coroutineContext, Throwable th) {
        if (th instanceof C1980a0) {
            th = ((C1980a0) th).getCause();
        }
        try {
            InterfaceC1950L interfaceC1950L = (InterfaceC1950L) coroutineContext.get(InterfaceC1950L.f6929h);
            if (interfaceC1950L != null) {
                interfaceC1950L.mo7647U(coroutineContext, th);
            } else {
                AbstractC2592g.m10065a(coroutineContext, th);
            }
        } catch (Throwable th2) {
            AbstractC2592g.m10065a(coroutineContext, m7651b(th, th2));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Throwable m7651b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        AbstractC8196a.m35223a(runtimeException, th);
        return runtimeException;
    }
}
