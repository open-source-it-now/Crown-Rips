package p190P9;

import p462l8.C8208m;

/* JADX INFO: renamed from: P9.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2037z {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC2033x m7850a(InterfaceC1931B0 interfaceC1931B0) {
        return new C2035y(interfaceC1931B0);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC2033x m7851b(InterfaceC1931B0 interfaceC1931B0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC1931B0 = null;
        }
        return m7850a(interfaceC1931B0);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m7852c(InterfaceC2033x interfaceC2033x, Object obj) {
        Throwable thM35235d = C8208m.m35235d(obj);
        return thM35235d == null ? interfaceC2033x.mo7848A(obj) : interfaceC2033x.mo7849p(thM35235d);
    }
}
