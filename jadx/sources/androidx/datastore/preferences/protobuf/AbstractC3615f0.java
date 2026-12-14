package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3615f0 {

    /* JADX INFO: renamed from: a */
    private static volatile int f14169a = 100;

    AbstractC3615f0() {
    }

    /* JADX INFO: renamed from: l */
    private final void m15106l(Object obj, InterfaceC3601X interfaceC3601X, int i10) {
        while (interfaceC3601X.mo14976w() != Integer.MAX_VALUE && m15118m(obj, interfaceC3601X, i10)) {
        }
    }

    /* JADX INFO: renamed from: a */
    abstract void mo15107a(Object obj, int i10, int i11);

    /* JADX INFO: renamed from: b */
    abstract void mo15108b(Object obj, int i10, long j10);

    /* JADX INFO: renamed from: c */
    abstract void mo15109c(Object obj, int i10, Object obj2);

    /* JADX INFO: renamed from: d */
    abstract void mo15110d(Object obj, int i10, AbstractC3614f abstractC3614f);

    /* JADX INFO: renamed from: e */
    abstract void mo15111e(Object obj, int i10, long j10);

    /* JADX INFO: renamed from: f */
    abstract Object mo15112f(Object obj);

    /* JADX INFO: renamed from: g */
    abstract Object mo15113g(Object obj);

    /* JADX INFO: renamed from: h */
    abstract int mo15114h(Object obj);

    /* JADX INFO: renamed from: i */
    abstract int mo15115i(Object obj);

    /* JADX INFO: renamed from: j */
    abstract void mo15116j(Object obj);

    /* JADX INFO: renamed from: k */
    abstract Object mo15117k(Object obj, Object obj2);

    /* JADX INFO: renamed from: m */
    final boolean m15118m(Object obj, InterfaceC3601X interfaceC3601X, int i10) throws C3637v {
        int iMo14970q = interfaceC3601X.mo14970q();
        int iM15492a = AbstractC3625k0.m15492a(iMo14970q);
        int iM15493b = AbstractC3625k0.m15493b(iMo14970q);
        if (iM15493b == 0) {
            mo15111e(obj, iM15492a, interfaceC3601X.mo14946G());
            return true;
        }
        if (iM15493b == 1) {
            mo15108b(obj, iM15492a, interfaceC3601X.mo14956c());
            return true;
        }
        if (iM15493b == 2) {
            mo15110d(obj, iM15492a, interfaceC3601X.mo14979z());
            return true;
        }
        if (iM15493b != 3) {
            if (iM15493b == 4) {
                return false;
            }
            if (iM15493b != 5) {
                throw C3637v.m15591e();
            }
            mo15107a(obj, iM15492a, interfaceC3601X.mo14960g());
            return true;
        }
        Object objMo15119n = mo15119n();
        int iM15494c = AbstractC3625k0.m15494c(iM15492a, 4);
        int i11 = i10 + 1;
        if (i11 >= f14169a) {
            throw C3637v.m15595i();
        }
        m15106l(objMo15119n, interfaceC3601X, i11);
        if (iM15494c != interfaceC3601X.mo14970q()) {
            throw C3637v.m15588b();
        }
        mo15109c(obj, iM15492a, mo15123r(objMo15119n));
        return true;
    }

    /* JADX INFO: renamed from: n */
    abstract Object mo15119n();

    /* JADX INFO: renamed from: o */
    abstract void mo15120o(Object obj, Object obj2);

    /* JADX INFO: renamed from: p */
    abstract void mo15121p(Object obj, Object obj2);

    /* JADX INFO: renamed from: q */
    abstract boolean mo15122q(InterfaceC3601X interfaceC3601X);

    /* JADX INFO: renamed from: r */
    abstract Object mo15123r(Object obj);

    /* JADX INFO: renamed from: s */
    abstract void mo15124s(Object obj, InterfaceC3627l0 interfaceC3627l0);

    /* JADX INFO: renamed from: t */
    abstract void mo15125t(Object obj, InterfaceC3627l0 interfaceC3627l0);
}
