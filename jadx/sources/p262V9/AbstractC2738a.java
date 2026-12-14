package p262V9;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p190P9.C1980a0;
import p250U9.AbstractC2595j;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: V9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2738a {
    /* JADX INFO: renamed from: a */
    private static final void m10651a(InterfaceC8486c interfaceC8486c, Throwable th) throws Throwable {
        if (th instanceof C1980a0) {
            th = ((C1980a0) th).getCause();
        }
        C8208m.a aVar = C8208m.f31136b;
        interfaceC8486c.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(th)));
        throw th;
    }

    /* JADX INFO: renamed from: b */
    public static final void m10652b(Function2 function2, Object obj, InterfaceC8486c interfaceC8486c) {
        try {
            InterfaceC8486c interfaceC8486cC = AbstractC8638b.m37194c(AbstractC8638b.m37192a(function2, obj, interfaceC8486c));
            C8208m.a aVar = C8208m.f31136b;
            AbstractC2595j.m10075b(interfaceC8486cC, C8208m.m35233b(Unit.f30640a));
        } catch (Throwable th) {
            m10651a(interfaceC8486c, th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m10653c(InterfaceC8486c interfaceC8486c, InterfaceC8486c interfaceC8486c2) throws Throwable {
        try {
            InterfaceC8486c interfaceC8486cC = AbstractC8638b.m37194c(interfaceC8486c);
            C8208m.a aVar = C8208m.f31136b;
            AbstractC2595j.m10075b(interfaceC8486cC, C8208m.m35233b(Unit.f30640a));
        } catch (Throwable th) {
            m10651a(interfaceC8486c2, th);
        }
    }
}
