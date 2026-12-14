package p190P9;

import kotlin.coroutines.C7991e;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC7990d;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p250U9.AbstractC2578L;
import p250U9.C2567A;
import p262V9.AbstractC2738a;
import p262V9.AbstractC2739b;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: P9.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC2007k {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC1971W m7752a(InterfaceC1956O interfaceC1956O, CoroutineContext coroutineContext, EnumC1960Q enumC1960Q, Function2 function2) {
        CoroutineContext coroutineContextM7627j = AbstractC1944I.m7627j(interfaceC1956O, coroutineContext);
        C1973X c1947j0 = enumC1960Q.m7663c() ? new C1947J0(coroutineContextM7627j, function2) : new C1973X(coroutineContextM7627j, true);
        c1947j0.m7698L0(enumC1960Q, c1947j0, function2);
        return c1947j0;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC1971W m7753b(InterfaceC1956O interfaceC1956O, CoroutineContext coroutineContext, EnumC1960Q enumC1960Q, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = C7991e.f30709a;
        }
        if ((i10 & 2) != 0) {
            enumC1960Q = EnumC1960Q.DEFAULT;
        }
        return AbstractC2003i.m7743a(interfaceC1956O, coroutineContext, enumC1960Q, function2);
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC1931B0 m7754c(InterfaceC1956O interfaceC1956O, CoroutineContext coroutineContext, EnumC1960Q enumC1960Q, Function2 function2) {
        CoroutineContext coroutineContextM7627j = AbstractC1944I.m7627j(interfaceC1956O, coroutineContext);
        C1968U0 c1949k0 = enumC1960Q.m7663c() ? new C1949K0(coroutineContextM7627j, function2) : new C1968U0(coroutineContextM7627j, true);
        c1949k0.m7698L0(enumC1960Q, c1949k0, function2);
        return c1949k0;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceC1931B0 m7755d(InterfaceC1956O interfaceC1956O, CoroutineContext coroutineContext, EnumC1960Q enumC1960Q, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = C7991e.f30709a;
        }
        if ((i10 & 2) != 0) {
            enumC1960Q = EnumC1960Q.DEFAULT;
        }
        return AbstractC2003i.m7745c(interfaceC1956O, coroutineContext, enumC1960Q, function2);
    }

    /* JADX INFO: renamed from: e */
    public static final Object m7756e(CoroutineContext coroutineContext, Function2 function2, InterfaceC8486c interfaceC8486c) {
        Object objM7702N0;
        CoroutineContext context = interfaceC8486c.getContext();
        CoroutineContext coroutineContextM7628k = AbstractC1944I.m7628k(context, coroutineContext);
        AbstractC1937E0.m7512i(coroutineContextM7628k);
        if (coroutineContextM7628k == context) {
            C2567A c2567a = new C2567A(coroutineContextM7628k, interfaceC8486c);
            objM7702N0 = AbstractC2739b.m10657d(c2567a, c2567a, function2);
        } else {
            InterfaceC7990d.b bVar = InterfaceC7990d.f30707m;
            if (Intrinsics.m34617b(coroutineContextM7628k.get(bVar), context.get(bVar))) {
                C1993e1 c1993e1 = new C1993e1(coroutineContextM7628k, interfaceC8486c);
                CoroutineContext context2 = c1993e1.getContext();
                Object objM10026i = AbstractC2578L.m10026i(context2, null);
                try {
                    Object objM10657d = AbstractC2739b.m10657d(c1993e1, c1993e1, function2);
                    AbstractC2578L.m10023f(context2, objM10026i);
                    objM7702N0 = objM10657d;
                } catch (Throwable th) {
                    AbstractC2578L.m10023f(context2, objM10026i);
                    throw th;
                }
            } else {
                C1983b0 c1983b0 = new C1983b0(coroutineContextM7628k, interfaceC8486c);
                AbstractC2738a.m10652b(function2, c1983b0, c1983b0);
                objM7702N0 = c1983b0.m7702N0();
            }
        }
        if (objM7702N0 == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7702N0;
    }
}
