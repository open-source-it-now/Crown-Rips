package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.H */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5750H implements InterfaceC5760S {

    /* JADX INFO: renamed from: a */
    private final InterfaceC5746D f22221a;

    /* JADX INFO: renamed from: b */
    private final AbstractC5766Y f22222b;

    /* JADX INFO: renamed from: c */
    private final boolean f22223c;

    /* JADX INFO: renamed from: d */
    private final AbstractC5783k f22224d;

    private C5750H(AbstractC5766Y abstractC5766Y, AbstractC5783k abstractC5783k, InterfaceC5746D interfaceC5746D) {
        this.f22222b = abstractC5766Y;
        this.f22223c = abstractC5783k.mo24910d(interfaceC5746D);
        this.f22224d = abstractC5783k;
        this.f22221a = interfaceC5746D;
    }

    /* JADX INFO: renamed from: h */
    private void m24557h(AbstractC5766Y abstractC5766Y, AbstractC5783k abstractC5783k, Object obj, InterfaceC5759Q interfaceC5759Q, C5782j c5782j) throws Throwable {
        AbstractC5766Y abstractC5766Y2;
        Object objMo24640f = abstractC5766Y.mo24640f(obj);
        AbstractC5786n abstractC5786nMo24909c = abstractC5783k.mo24909c(obj);
        while (interfaceC5759Q.mo24612w() != Integer.MAX_VALUE) {
            try {
                C5750H c5750h = this;
                abstractC5766Y2 = abstractC5766Y;
                AbstractC5783k abstractC5783k2 = abstractC5783k;
                InterfaceC5759Q interfaceC5759Q2 = interfaceC5759Q;
                C5782j c5782j2 = c5782j;
                try {
                    if (!c5750h.m24559j(interfaceC5759Q2, c5782j2, abstractC5783k2, abstractC5786nMo24909c, abstractC5766Y2, objMo24640f)) {
                        abstractC5766Y2.mo24646m(obj, objMo24640f);
                        return;
                    }
                    this = c5750h;
                    interfaceC5759Q = interfaceC5759Q2;
                    c5782j = c5782j2;
                    abstractC5783k = abstractC5783k2;
                    abstractC5766Y = abstractC5766Y2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    abstractC5766Y2.mo24646m(obj, objMo24640f);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                abstractC5766Y2 = abstractC5766Y;
            }
        }
        abstractC5766Y.mo24646m(obj, objMo24640f);
    }

    /* JADX INFO: renamed from: i */
    static C5750H m24558i(AbstractC5766Y abstractC5766Y, AbstractC5783k abstractC5783k, InterfaceC5746D interfaceC5746D) {
        return new C5750H(abstractC5766Y, abstractC5783k, interfaceC5746D);
    }

    /* JADX INFO: renamed from: j */
    private boolean m24559j(InterfaceC5759Q interfaceC5759Q, C5782j c5782j, AbstractC5783k abstractC5783k, AbstractC5786n abstractC5786n, AbstractC5766Y abstractC5766Y, Object obj) throws C5790r {
        int iMo24606q = interfaceC5759Q.mo24606q();
        int iMo24600k = 0;
        if (iMo24606q != AbstractC5777e0.f22300a) {
            if (AbstractC5777e0.m24821b(iMo24606q) != 2) {
                return interfaceC5759Q.mo24578C();
            }
            Object objMo24907a = abstractC5783k.mo24907a(c5782j, this.f22221a, AbstractC5777e0.m24820a(iMo24606q));
            if (objMo24907a == null) {
                return abstractC5766Y.m24644k(obj, interfaceC5759Q, 0);
            }
            abstractC5783k.mo24913g(interfaceC5759Q, objMo24907a, c5782j, abstractC5786n);
            return true;
        }
        Object objMo24907a2 = null;
        AbstractC5776e abstractC5776eMo24615z = null;
        while (interfaceC5759Q.mo24612w() != Integer.MAX_VALUE) {
            int iMo24606q2 = interfaceC5759Q.mo24606q();
            if (iMo24606q2 == AbstractC5777e0.f22302c) {
                iMo24600k = interfaceC5759Q.mo24600k();
                objMo24907a2 = abstractC5783k.mo24907a(c5782j, this.f22221a, iMo24600k);
            } else if (iMo24606q2 == AbstractC5777e0.f22303d) {
                if (objMo24907a2 != null) {
                    abstractC5783k.mo24913g(interfaceC5759Q, objMo24907a2, c5782j, abstractC5786n);
                } else {
                    abstractC5776eMo24615z = interfaceC5759Q.mo24615z();
                }
            } else if (!interfaceC5759Q.mo24578C()) {
                break;
            }
        }
        if (interfaceC5759Q.mo24606q() != AbstractC5777e0.f22301b) {
            throw C5790r.m24964b();
        }
        if (abstractC5776eMo24615z != null) {
            if (objMo24907a2 != null) {
                abstractC5783k.mo24914h(abstractC5776eMo24615z, objMo24907a2, c5782j, abstractC5786n);
            } else {
                abstractC5766Y.mo24638d(obj, iMo24600k, abstractC5776eMo24615z);
            }
        }
        return true;
    }

    @Override // com.google.protobuf.InterfaceC5760S
    /* JADX INFO: renamed from: a */
    public void mo24550a(Object obj, Object obj2) {
        AbstractC5762U.m24623g(this.f22222b, obj, obj2);
        if (this.f22223c) {
            AbstractC5762U.m24621e(this.f22224d, obj, obj2);
        }
    }

    @Override // com.google.protobuf.InterfaceC5760S
    /* JADX INFO: renamed from: b */
    public Object mo24551b() {
        InterfaceC5746D interfaceC5746D = this.f22221a;
        return interfaceC5746D instanceof AbstractC5788p ? ((AbstractC5788p) interfaceC5746D).m24949z() : interfaceC5746D.mo24493b().mo24494g();
    }

    @Override // com.google.protobuf.InterfaceC5760S
    /* JADX INFO: renamed from: c */
    public void mo24552c(Object obj) {
        this.f22222b.mo24642h(obj);
        this.f22224d.mo24911e(obj);
    }

    @Override // com.google.protobuf.InterfaceC5760S
    /* JADX INFO: renamed from: d */
    public final boolean mo24553d(Object obj) {
        return this.f22224d.mo24908b(obj).m24919b();
    }

    @Override // com.google.protobuf.InterfaceC5760S
    /* JADX INFO: renamed from: e */
    public boolean mo24554e(Object obj, Object obj2) {
        if (!this.f22222b.mo24641g(obj).equals(this.f22222b.mo24641g(obj2))) {
            return false;
        }
        if (this.f22223c) {
            return this.f22224d.mo24908b(obj).equals(this.f22224d.mo24908b(obj2));
        }
        return true;
    }

    @Override // com.google.protobuf.InterfaceC5760S
    /* JADX INFO: renamed from: f */
    public int mo24555f(Object obj) {
        int iHashCode = this.f22222b.mo24641g(obj).hashCode();
        return this.f22223c ? (iHashCode * 53) + this.f22224d.mo24908b(obj).hashCode() : iHashCode;
    }

    @Override // com.google.protobuf.InterfaceC5760S
    /* JADX INFO: renamed from: g */
    public void mo24556g(Object obj, InterfaceC5759Q interfaceC5759Q, C5782j c5782j) throws Throwable {
        m24557h(this.f22222b, this.f22224d, obj, interfaceC5759Q, c5782j);
    }
}
