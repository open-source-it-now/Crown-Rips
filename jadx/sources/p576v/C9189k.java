package p576v;

import java.util.Iterator;
import p564u.C9074a;
import p564u.C9078e;

/* JADX INFO: renamed from: v.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C9189k extends AbstractC9194p {
    public C9189k(C9078e c9078e) {
        super(c9078e);
    }

    /* JADX INFO: renamed from: q */
    private void m39462q(C9184f c9184f) {
        this.f34513h.f34463k.add(c9184f);
        c9184f.f34464l.add(this.f34513h);
    }

    @Override // p576v.AbstractC9194p, p576v.InterfaceC9182d
    /* JADX INFO: renamed from: a */
    public void mo39425a(InterfaceC9182d interfaceC9182d) {
        C9074a c9074a = (C9074a) this.f34507b;
        int iM38837p1 = c9074a.m38837p1();
        Iterator it = this.f34513h.f34464l.iterator();
        int i10 = 0;
        int i11 = -1;
        while (it.hasNext()) {
            int i12 = ((C9184f) it.next()).f34459g;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (iM38837p1 == 0 || iM38837p1 == 2) {
            this.f34513h.mo39447d(i11 + c9074a.m38838q1());
        } else {
            this.f34513h.mo39447d(i10 + c9074a.m38838q1());
        }
    }

    @Override // p576v.AbstractC9194p
    /* JADX INFO: renamed from: d */
    void mo39426d() {
        C9078e c9078e = this.f34507b;
        if (c9078e instanceof C9074a) {
            this.f34513h.f34454b = true;
            C9074a c9074a = (C9074a) c9078e;
            int iM38837p1 = c9074a.m38837p1();
            boolean zM38836o1 = c9074a.m38836o1();
            int i10 = 0;
            if (iM38837p1 == 0) {
                this.f34513h.f34457e = C9184f.a.LEFT;
                while (i10 < c9074a.f34178K0) {
                    C9078e c9078e2 = c9074a.f34177J0[i10];
                    if (zM38836o1 || c9078e2.m38909S() != 8) {
                        C9184f c9184f = c9078e2.f34045e.f34513h;
                        c9184f.f34463k.add(this.f34513h);
                        this.f34513h.f34464l.add(c9184f);
                    }
                    i10++;
                }
                m39462q(this.f34507b.f34045e.f34513h);
                m39462q(this.f34507b.f34045e.f34514i);
                return;
            }
            if (iM38837p1 == 1) {
                this.f34513h.f34457e = C9184f.a.RIGHT;
                while (i10 < c9074a.f34178K0) {
                    C9078e c9078e3 = c9074a.f34177J0[i10];
                    if (zM38836o1 || c9078e3.m38909S() != 8) {
                        C9184f c9184f2 = c9078e3.f34045e.f34514i;
                        c9184f2.f34463k.add(this.f34513h);
                        this.f34513h.f34464l.add(c9184f2);
                    }
                    i10++;
                }
                m39462q(this.f34507b.f34045e.f34513h);
                m39462q(this.f34507b.f34045e.f34514i);
                return;
            }
            if (iM38837p1 == 2) {
                this.f34513h.f34457e = C9184f.a.TOP;
                while (i10 < c9074a.f34178K0) {
                    C9078e c9078e4 = c9074a.f34177J0[i10];
                    if (zM38836o1 || c9078e4.m38909S() != 8) {
                        C9184f c9184f3 = c9078e4.f34047f.f34513h;
                        c9184f3.f34463k.add(this.f34513h);
                        this.f34513h.f34464l.add(c9184f3);
                    }
                    i10++;
                }
                m39462q(this.f34507b.f34047f.f34513h);
                m39462q(this.f34507b.f34047f.f34514i);
                return;
            }
            if (iM38837p1 != 3) {
                return;
            }
            this.f34513h.f34457e = C9184f.a.BOTTOM;
            while (i10 < c9074a.f34178K0) {
                C9078e c9078e5 = c9074a.f34177J0[i10];
                if (zM38836o1 || c9078e5.m38909S() != 8) {
                    C9184f c9184f4 = c9078e5.f34047f.f34514i;
                    c9184f4.f34463k.add(this.f34513h);
                    this.f34513h.f34464l.add(c9184f4);
                }
                i10++;
            }
            m39462q(this.f34507b.f34047f.f34513h);
            m39462q(this.f34507b.f34047f.f34514i);
        }
    }

    @Override // p576v.AbstractC9194p
    /* JADX INFO: renamed from: e */
    public void mo39427e() {
        C9078e c9078e = this.f34507b;
        if (c9078e instanceof C9074a) {
            int iM38837p1 = ((C9074a) c9078e).m38837p1();
            if (iM38837p1 == 0 || iM38837p1 == 1) {
                this.f34507b.m38939g1(this.f34513h.f34459g);
            } else {
                this.f34507b.m38941h1(this.f34513h.f34459g);
            }
        }
    }

    @Override // p576v.AbstractC9194p
    /* JADX INFO: renamed from: f */
    void mo39428f() {
        this.f34508c = null;
        this.f34513h.m39446c();
    }

    @Override // p576v.AbstractC9194p
    /* JADX INFO: renamed from: m */
    boolean mo39430m() {
        return false;
    }
}
