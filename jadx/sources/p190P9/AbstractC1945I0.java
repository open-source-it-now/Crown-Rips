package p190P9;

import p250U9.C2571E;

/* JADX INFO: renamed from: P9.I0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1945I0 {

    /* JADX INFO: renamed from: a */
    private static final C2571E f6919a = new C2571E("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: b */
    public static final C2571E f6920b = new C2571E("COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: c */
    private static final C2571E f6921c = new C2571E("COMPLETING_RETRY");

    /* JADX INFO: renamed from: d */
    private static final C2571E f6922d = new C2571E("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: e */
    private static final C2571E f6923e = new C2571E("SEALED");

    /* JADX INFO: renamed from: f */
    private static final C2008k0 f6924f = new C2008k0(false);

    /* JADX INFO: renamed from: g */
    private static final C2008k0 f6925g = new C2008k0(true);

    /* JADX INFO: renamed from: g */
    public static final Object m7637g(Object obj) {
        return obj instanceof InterfaceC2034x0 ? new C2036y0((InterfaceC2034x0) obj) : obj;
    }

    /* JADX INFO: renamed from: h */
    public static final Object m7638h(Object obj) {
        InterfaceC2034x0 interfaceC2034x0;
        C2036y0 c2036y0 = obj instanceof C2036y0 ? (C2036y0) obj : null;
        return (c2036y0 == null || (interfaceC2034x0 = c2036y0.f7025a) == null) ? obj : interfaceC2034x0;
    }
}
