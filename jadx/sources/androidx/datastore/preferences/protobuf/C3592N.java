package androidx.datastore.preferences.protobuf;

import android.support.v4.media.session.AbstractC3267b;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.N */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3592N implements InterfaceC3602Y {

    /* JADX INFO: renamed from: a */
    private final InterfaceC3588J f14110a;

    /* JADX INFO: renamed from: b */
    private final AbstractC3615f0 f14111b;

    /* JADX INFO: renamed from: c */
    private final boolean f14112c;

    /* JADX INFO: renamed from: d */
    private final AbstractC3629n f14113d;

    private C3592N(AbstractC3615f0 abstractC3615f0, AbstractC3629n abstractC3629n, InterfaceC3588J interfaceC3588J) {
        this.f14111b = abstractC3615f0;
        this.f14112c = abstractC3629n.mo15506e(interfaceC3588J);
        this.f14113d = abstractC3629n;
        this.f14110a = interfaceC3588J;
    }

    /* JADX INFO: renamed from: j */
    private int m14919j(AbstractC3615f0 abstractC3615f0, Object obj) {
        return abstractC3615f0.mo15115i(abstractC3615f0.mo15113g(obj));
    }

    /* JADX INFO: renamed from: k */
    private void m14920k(AbstractC3615f0 abstractC3615f0, AbstractC3629n abstractC3629n, Object obj, InterfaceC3601X interfaceC3601X, C3628m c3628m) throws Throwable {
        AbstractC3615f0 abstractC3615f1;
        Object objMo15112f = abstractC3615f0.mo15112f(obj);
        C3632q c3632qMo15505d = abstractC3629n.mo15505d(obj);
        while (interfaceC3601X.mo14976w() != Integer.MAX_VALUE) {
            try {
                C3592N c3592n = this;
                abstractC3615f1 = abstractC3615f0;
                AbstractC3629n abstractC3629n2 = abstractC3629n;
                InterfaceC3601X interfaceC3601X2 = interfaceC3601X;
                C3628m c3628m2 = c3628m;
                try {
                    if (!c3592n.m14922m(interfaceC3601X2, c3628m2, abstractC3629n2, c3632qMo15505d, abstractC3615f1, objMo15112f)) {
                        abstractC3615f1.mo15120o(obj, objMo15112f);
                        return;
                    }
                    this = c3592n;
                    interfaceC3601X = interfaceC3601X2;
                    c3628m = c3628m2;
                    abstractC3629n = abstractC3629n2;
                    abstractC3615f0 = abstractC3615f1;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    abstractC3615f1.mo15120o(obj, objMo15112f);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                abstractC3615f1 = abstractC3615f0;
            }
        }
        abstractC3615f0.mo15120o(obj, objMo15112f);
    }

    /* JADX INFO: renamed from: l */
    static C3592N m14921l(AbstractC3615f0 abstractC3615f0, AbstractC3629n abstractC3629n, InterfaceC3588J interfaceC3588J) {
        return new C3592N(abstractC3615f0, abstractC3629n, interfaceC3588J);
    }

    /* JADX INFO: renamed from: m */
    private boolean m14922m(InterfaceC3601X interfaceC3601X, C3628m c3628m, AbstractC3629n abstractC3629n, C3632q c3632q, AbstractC3615f0 abstractC3615f0, Object obj) throws C3637v {
        int iMo14970q = interfaceC3601X.mo14970q();
        int iMo14964k = 0;
        if (iMo14970q != AbstractC3625k0.f14240a) {
            if (AbstractC3625k0.m15493b(iMo14970q) != 2) {
                return interfaceC3601X.mo14942C();
            }
            Object objMo15503b = abstractC3629n.mo15503b(c3628m, this.f14110a, AbstractC3625k0.m15492a(iMo14970q));
            if (objMo15503b == null) {
                return abstractC3615f0.m15118m(obj, interfaceC3601X, 0);
            }
            abstractC3629n.mo15509h(interfaceC3601X, objMo15503b, c3628m, c3632q);
            return true;
        }
        Object objMo15503b2 = null;
        AbstractC3614f abstractC3614fMo14979z = null;
        while (interfaceC3601X.mo14976w() != Integer.MAX_VALUE) {
            int iMo14970q2 = interfaceC3601X.mo14970q();
            if (iMo14970q2 == AbstractC3625k0.f14242c) {
                iMo14964k = interfaceC3601X.mo14964k();
                objMo15503b2 = abstractC3629n.mo15503b(c3628m, this.f14110a, iMo14964k);
            } else if (iMo14970q2 == AbstractC3625k0.f14243d) {
                if (objMo15503b2 != null) {
                    abstractC3629n.mo15509h(interfaceC3601X, objMo15503b2, c3628m, c3632q);
                } else {
                    abstractC3614fMo14979z = interfaceC3601X.mo14979z();
                }
            } else if (!interfaceC3601X.mo14942C()) {
                break;
            }
        }
        if (interfaceC3601X.mo14970q() != AbstractC3625k0.f14241b) {
            throw C3637v.m15588b();
        }
        if (abstractC3614fMo14979z != null) {
            if (objMo15503b2 != null) {
                abstractC3629n.mo15510i(abstractC3614fMo14979z, objMo15503b2, c3628m, c3632q);
            } else {
                abstractC3615f0.mo15110d(obj, iMo14964k, abstractC3614fMo14979z);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    private void m14923n(AbstractC3615f0 abstractC3615f0, Object obj, InterfaceC3627l0 interfaceC3627l0) {
        abstractC3615f0.mo15124s(abstractC3615f0.mo15113g(obj), interfaceC3627l0);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3602Y
    /* JADX INFO: renamed from: a */
    public void mo14910a(Object obj, Object obj2) {
        AbstractC3605a0.m14992F(this.f14111b, obj, obj2);
        if (this.f14112c) {
            AbstractC3605a0.m14990D(this.f14113d, obj, obj2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3602Y
    /* JADX INFO: renamed from: b */
    public Object mo14911b() {
        InterfaceC3588J interfaceC3588J = this.f14110a;
        return interfaceC3588J instanceof AbstractC3635t ? ((AbstractC3635t) interfaceC3588J).m15558I() : interfaceC3588J.mo14840b().mo14843g();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3602Y
    /* JADX INFO: renamed from: c */
    public void mo14912c(Object obj) {
        this.f14111b.mo15116j(obj);
        this.f14113d.mo15507f(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3602Y
    /* JADX INFO: renamed from: d */
    public final boolean mo14913d(Object obj) {
        return this.f14113d.mo15504c(obj).m15532k();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3602Y
    /* JADX INFO: renamed from: e */
    public boolean mo14914e(Object obj, Object obj2) {
        if (!this.f14111b.mo15113g(obj).equals(this.f14111b.mo15113g(obj2))) {
            return false;
        }
        if (this.f14112c) {
            return this.f14113d.mo15504c(obj).equals(this.f14113d.mo15504c(obj2));
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3602Y
    /* JADX INFO: renamed from: f */
    public int mo14915f(Object obj) {
        int iHashCode = this.f14111b.mo15113g(obj).hashCode();
        return this.f14112c ? (iHashCode * 53) + this.f14113d.mo15504c(obj).hashCode() : iHashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3602Y
    /* JADX INFO: renamed from: g */
    public void mo14916g(Object obj, InterfaceC3601X interfaceC3601X, C3628m c3628m) throws Throwable {
        m14920k(this.f14111b, this.f14113d, obj, interfaceC3601X, c3628m);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3602Y
    /* JADX INFO: renamed from: h */
    public void mo14917h(Object obj, InterfaceC3627l0 interfaceC3627l0) {
        Iterator itM15533n = this.f14113d.mo15504c(obj).m15533n();
        if (itM15533n.hasNext()) {
            AbstractC3267b.m12643a(((Map.Entry) itM15533n.next()).getKey());
            throw null;
        }
        m14923n(this.f14111b, obj, interfaceC3627l0);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3602Y
    /* JADX INFO: renamed from: i */
    public int mo14918i(Object obj) {
        int iM14919j = m14919j(this.f14111b, obj);
        return this.f14112c ? iM14919j + this.f14113d.mo15504c(obj).m15529f() : iM14919j;
    }
}
