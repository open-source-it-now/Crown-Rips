package p190P9;

import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: P9.E */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1936E {
    /* JADX INFO: renamed from: a */
    public static final Object m7501a(Object obj, InterfaceC8486c interfaceC8486c) {
        if (!(obj instanceof C1932C)) {
            return C8208m.m35233b(obj);
        }
        C8208m.a aVar = C8208m.f31136b;
        return C8208m.m35233b(AbstractC8209n.m35241a(((C1932C) obj).f6892a));
    }

    /* JADX INFO: renamed from: b */
    public static final Object m7502b(Object obj) {
        Throwable thM35235d = C8208m.m35235d(obj);
        return thM35235d == null ? obj : new C1932C(thM35235d, false, 2, null);
    }

    /* JADX INFO: renamed from: c */
    public static final Object m7503c(Object obj, InterfaceC2013n interfaceC2013n) {
        Throwable thM35235d = C8208m.m35235d(obj);
        return thM35235d == null ? obj : new C1932C(thM35235d, false, 2, null);
    }
}
