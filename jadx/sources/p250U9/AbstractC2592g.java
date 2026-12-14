package p250U9;

import java.util.Iterator;
import kotlin.coroutines.CoroutineContext;
import p190P9.AbstractC1952M;
import p190P9.InterfaceC1950L;
import p462l8.AbstractC8196a;

/* JADX INFO: renamed from: U9.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2592g {
    /* JADX INFO: renamed from: a */
    public static final void m10065a(CoroutineContext coroutineContext, Throwable th) {
        Iterator it = AbstractC2591f.m10063a().iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1950L) it.next()).mo7647U(coroutineContext, th);
            } catch (Throwable th2) {
                AbstractC2591f.m10064b(AbstractC1952M.m7651b(th, th2));
            }
        }
        try {
            AbstractC8196a.m35223a(th, new C2593h(coroutineContext));
        } catch (Throwable unused) {
        }
        AbstractC2591f.m10064b(th);
    }
}
