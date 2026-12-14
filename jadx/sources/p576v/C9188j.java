package p576v;

import p564u.C9078e;
import p564u.C9081h;

/* JADX INFO: renamed from: v.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C9188j extends AbstractC9194p {
    public C9188j(C9078e c9078e) {
        super(c9078e);
        c9078e.f34045e.mo39428f();
        c9078e.f34047f.mo39428f();
        this.f34511f = ((C9081h) c9078e).m39068m1();
    }

    /* JADX INFO: renamed from: q */
    private void m39461q(C9184f c9184f) {
        this.f34513h.f34463k.add(c9184f);
        c9184f.f34464l.add(this.f34513h);
    }

    @Override // p576v.AbstractC9194p, p576v.InterfaceC9182d
    /* JADX INFO: renamed from: a */
    public void mo39425a(InterfaceC9182d interfaceC9182d) {
        C9184f c9184f = this.f34513h;
        if (c9184f.f34455c && !c9184f.f34462j) {
            this.f34513h.mo39447d((int) ((((C9184f) c9184f.f34464l.get(0)).f34459g * ((C9081h) this.f34507b).m39071p1()) + 0.5f));
        }
    }

    @Override // p576v.AbstractC9194p
    /* JADX INFO: renamed from: d */
    void mo39426d() {
        C9081h c9081h = (C9081h) this.f34507b;
        int iM39069n1 = c9081h.m39069n1();
        int iM39070o1 = c9081h.m39070o1();
        c9081h.m39071p1();
        if (c9081h.m39068m1() == 1) {
            if (iM39069n1 != -1) {
                this.f34513h.f34464l.add(this.f34507b.f34036Z.f34045e.f34513h);
                this.f34507b.f34036Z.f34045e.f34513h.f34463k.add(this.f34513h);
                this.f34513h.f34458f = iM39069n1;
            } else if (iM39070o1 != -1) {
                this.f34513h.f34464l.add(this.f34507b.f34036Z.f34045e.f34514i);
                this.f34507b.f34036Z.f34045e.f34514i.f34463k.add(this.f34513h);
                this.f34513h.f34458f = -iM39070o1;
            } else {
                C9184f c9184f = this.f34513h;
                c9184f.f34454b = true;
                c9184f.f34464l.add(this.f34507b.f34036Z.f34045e.f34514i);
                this.f34507b.f34036Z.f34045e.f34514i.f34463k.add(this.f34513h);
            }
            m39461q(this.f34507b.f34045e.f34513h);
            m39461q(this.f34507b.f34045e.f34514i);
            return;
        }
        if (iM39069n1 != -1) {
            this.f34513h.f34464l.add(this.f34507b.f34036Z.f34047f.f34513h);
            this.f34507b.f34036Z.f34047f.f34513h.f34463k.add(this.f34513h);
            this.f34513h.f34458f = iM39069n1;
        } else if (iM39070o1 != -1) {
            this.f34513h.f34464l.add(this.f34507b.f34036Z.f34047f.f34514i);
            this.f34507b.f34036Z.f34047f.f34514i.f34463k.add(this.f34513h);
            this.f34513h.f34458f = -iM39070o1;
        } else {
            C9184f c9184f2 = this.f34513h;
            c9184f2.f34454b = true;
            c9184f2.f34464l.add(this.f34507b.f34036Z.f34047f.f34514i);
            this.f34507b.f34036Z.f34047f.f34514i.f34463k.add(this.f34513h);
        }
        m39461q(this.f34507b.f34047f.f34513h);
        m39461q(this.f34507b.f34047f.f34514i);
    }

    @Override // p576v.AbstractC9194p
    /* JADX INFO: renamed from: e */
    public void mo39427e() {
        if (((C9081h) this.f34507b).m39068m1() == 1) {
            this.f34507b.m38939g1(this.f34513h.f34459g);
        } else {
            this.f34507b.m38941h1(this.f34513h.f34459g);
        }
    }

    @Override // p576v.AbstractC9194p
    /* JADX INFO: renamed from: f */
    void mo39428f() {
        this.f34513h.m39446c();
    }

    @Override // p576v.AbstractC9194p
    /* JADX INFO: renamed from: m */
    boolean mo39430m() {
        return false;
    }
}
