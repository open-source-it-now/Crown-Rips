package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.Y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5766Y {

    /* JADX INFO: renamed from: a */
    private static volatile int f22246a = 100;

    AbstractC5766Y() {
    }

    /* JADX INFO: renamed from: j */
    private final void m24634j(Object obj, InterfaceC5759Q interfaceC5759Q, int i10) {
        while (interfaceC5759Q.mo24612w() != Integer.MAX_VALUE && m24644k(obj, interfaceC5759Q, i10)) {
        }
    }

    /* JADX INFO: renamed from: a */
    abstract void mo24635a(Object obj, int i10, int i11);

    /* JADX INFO: renamed from: b */
    abstract void mo24636b(Object obj, int i10, long j10);

    /* JADX INFO: renamed from: c */
    abstract void mo24637c(Object obj, int i10, Object obj2);

    /* JADX INFO: renamed from: d */
    abstract void mo24638d(Object obj, int i10, AbstractC5776e abstractC5776e);

    /* JADX INFO: renamed from: e */
    abstract void mo24639e(Object obj, int i10, long j10);

    /* JADX INFO: renamed from: f */
    abstract Object mo24640f(Object obj);

    /* JADX INFO: renamed from: g */
    abstract Object mo24641g(Object obj);

    /* JADX INFO: renamed from: h */
    abstract void mo24642h(Object obj);

    /* JADX INFO: renamed from: i */
    abstract Object mo24643i(Object obj, Object obj2);

    /* JADX INFO: renamed from: k */
    final boolean m24644k(Object obj, InterfaceC5759Q interfaceC5759Q, int i10) throws C5790r {
        int iMo24606q = interfaceC5759Q.mo24606q();
        int iM24820a = AbstractC5777e0.m24820a(iMo24606q);
        int iM24821b = AbstractC5777e0.m24821b(iMo24606q);
        if (iM24821b == 0) {
            mo24639e(obj, iM24820a, interfaceC5759Q.mo24582G());
            return true;
        }
        if (iM24821b == 1) {
            mo24636b(obj, iM24820a, interfaceC5759Q.mo24592c());
            return true;
        }
        if (iM24821b == 2) {
            mo24638d(obj, iM24820a, interfaceC5759Q.mo24615z());
            return true;
        }
        if (iM24821b != 3) {
            if (iM24821b == 4) {
                return false;
            }
            if (iM24821b != 5) {
                throw C5790r.m24967e();
            }
            mo24635a(obj, iM24820a, interfaceC5759Q.mo24596g());
            return true;
        }
        Object objMo24645l = mo24645l();
        int iM24822c = AbstractC5777e0.m24822c(iM24820a, 4);
        int i11 = i10 + 1;
        if (i11 >= f22246a) {
            throw C5790r.m24971i();
        }
        m24634j(objMo24645l, interfaceC5759Q, i11);
        if (iM24822c != interfaceC5759Q.mo24606q()) {
            throw C5790r.m24964b();
        }
        mo24637c(obj, iM24820a, mo24649p(objMo24645l));
        return true;
    }

    /* JADX INFO: renamed from: l */
    abstract Object mo24645l();

    /* JADX INFO: renamed from: m */
    abstract void mo24646m(Object obj, Object obj2);

    /* JADX INFO: renamed from: n */
    abstract void mo24647n(Object obj, Object obj2);

    /* JADX INFO: renamed from: o */
    abstract boolean mo24648o(InterfaceC5759Q interfaceC5759Q);

    /* JADX INFO: renamed from: p */
    abstract Object mo24649p(Object obj);
}
