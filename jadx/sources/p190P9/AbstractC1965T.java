package p190P9;

import p250U9.C2594i;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: P9.T */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1965T {
    /* JADX INFO: renamed from: a */
    public static final String m7664a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: b */
    public static final String m7665b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* JADX INFO: renamed from: c */
    public static final String m7666c(InterfaceC8486c interfaceC8486c) {
        Object objM35233b;
        if (interfaceC8486c instanceof C2594i) {
            return ((C2594i) interfaceC8486c).toString();
        }
        try {
            C8208m.a aVar = C8208m.f31136b;
            objM35233b = C8208m.m35233b(interfaceC8486c + '@' + m7665b(interfaceC8486c));
        } catch (Throwable th) {
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
        }
        if (C8208m.m35235d(objM35233b) != null) {
            objM35233b = interfaceC8486c.getClass().getName() + '@' + m7665b(interfaceC8486c);
        }
        return (String) objM35233b;
    }
}
