package p190P9;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC7990d;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: P9.Z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1977Z {
    /* JADX INFO: renamed from: a */
    public static final Object m7689a(long j10, InterfaceC8486c interfaceC8486c) {
        if (j10 <= 0) {
            return Unit.f30640a;
        }
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        if (j10 < Long.MAX_VALUE) {
            m7690b(c2017p.getContext()).mo7686F(j10, c2017p);
        }
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y == AbstractC8638b.m37196e() ? objM7829y : Unit.f30640a;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1975Y m7690b(CoroutineContext coroutineContext) {
        CoroutineContext.Element element = coroutineContext.get(InterfaceC7990d.f30707m);
        InterfaceC1975Y interfaceC1975Y = element instanceof InterfaceC1975Y ? (InterfaceC1975Y) element : null;
        return interfaceC1975Y == null ? AbstractC1969V.m7677a() : interfaceC1975Y;
    }
}
