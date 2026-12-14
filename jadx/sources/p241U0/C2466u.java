package p241U0;

import java.util.ArrayList;
import java.util.List;
import p253V0.AbstractC2617a;
import p253V0.C2620d;
import p314a1.C3198t;
import p328b1.AbstractC3971b;

/* JADX INFO: renamed from: U0.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2466u implements InterfaceC2448c, AbstractC2617a.b {

    /* JADX INFO: renamed from: a */
    private final String f8682a;

    /* JADX INFO: renamed from: b */
    private final boolean f8683b;

    /* JADX INFO: renamed from: c */
    private final List f8684c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private final C3198t.a f8685d;

    /* JADX INFO: renamed from: e */
    private final AbstractC2617a f8686e;

    /* JADX INFO: renamed from: f */
    private final AbstractC2617a f8687f;

    /* JADX INFO: renamed from: g */
    private final AbstractC2617a f8688g;

    public C2466u(AbstractC3971b abstractC3971b, C3198t c3198t) {
        this.f8682a = c3198t.m12452c();
        this.f8683b = c3198t.m12456g();
        this.f8685d = c3198t.m12455f();
        C2620d c2620dMo12123l = c3198t.m12454e().mo12123l();
        this.f8686e = c2620dMo12123l;
        C2620d c2620dMo12123l2 = c3198t.m12451b().mo12123l();
        this.f8687f = c2620dMo12123l2;
        C2620d c2620dMo12123l3 = c3198t.m12453d().mo12123l();
        this.f8688g = c2620dMo12123l3;
        abstractC3971b.m18118j(c2620dMo12123l);
        abstractC3971b.m18118j(c2620dMo12123l2);
        abstractC3971b.m18118j(c2620dMo12123l3);
        c2620dMo12123l.m10147a(this);
        c2620dMo12123l2.m10147a(this);
        c2620dMo12123l3.m10147a(this);
    }

    @Override // p253V0.AbstractC2617a.b
    /* JADX INFO: renamed from: a */
    public void mo9473a() {
        for (int i10 = 0; i10 < this.f8684c.size(); i10++) {
            ((AbstractC2617a.b) this.f8684c.get(i10)).mo9473a();
        }
    }

    /* JADX INFO: renamed from: e */
    void m9513e(AbstractC2617a.b bVar) {
        this.f8684c.add(bVar);
    }

    /* JADX INFO: renamed from: g */
    public AbstractC2617a m9514g() {
        return this.f8687f;
    }

    /* JADX INFO: renamed from: i */
    public AbstractC2617a m9515i() {
        return this.f8688g;
    }

    /* JADX INFO: renamed from: j */
    public AbstractC2617a m9516j() {
        return this.f8686e;
    }

    /* JADX INFO: renamed from: k */
    C3198t.a m9517k() {
        return this.f8685d;
    }

    /* JADX INFO: renamed from: l */
    public boolean m9518l() {
        return this.f8683b;
    }

    @Override // p241U0.InterfaceC2448c
    /* JADX INFO: renamed from: c */
    public void mo9474c(List list, List list2) {
    }
}
