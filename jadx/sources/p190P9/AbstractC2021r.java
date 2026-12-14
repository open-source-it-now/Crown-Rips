package p190P9;

import p250U9.C2594i;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: P9.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2021r {
    /* JADX INFO: renamed from: a */
    public static final void m7835a(InterfaceC2013n interfaceC2013n, InterfaceC2001h0 interfaceC2001h0) {
        m7837c(interfaceC2013n, new C2004i0(interfaceC2001h0));
    }

    /* JADX INFO: renamed from: b */
    public static final C2017p m7836b(InterfaceC8486c interfaceC8486c) {
        if (!(interfaceC8486c instanceof C2594i)) {
            return new C2017p(interfaceC8486c, 1);
        }
        C2017p c2017pM10069n = ((C2594i) interfaceC8486c).m10069n();
        if (c2017pM10069n != null) {
            if (!c2017pM10069n.m7823N()) {
                c2017pM10069n = null;
            }
            if (c2017pM10069n != null) {
                return c2017pM10069n;
            }
        }
        return new C2017p(interfaceC8486c, 2);
    }

    /* JADX INFO: renamed from: c */
    public static final void m7837c(InterfaceC2013n interfaceC2013n, InterfaceC2011m interfaceC2011m) {
        if (!(interfaceC2013n instanceof C2017p)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((C2017p) interfaceC2013n).m7820H(interfaceC2011m);
    }
}
