package p564u;

import java.util.ArrayList;
import p527r.C8845c;

/* JADX INFO: renamed from: u.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9086m extends C9078e {

    /* JADX INFO: renamed from: J0 */
    public ArrayList f34193J0 = new ArrayList();

    /* JADX INFO: renamed from: a */
    public void m39105a(C9078e c9078e) {
        this.f34193J0.add(c9078e);
        if (c9078e.m38893K() != null) {
            ((AbstractC9086m) c9078e.m38893K()).m39107n1(c9078e);
        }
        c9078e.m38918W0(this);
    }

    /* JADX INFO: renamed from: l1 */
    public ArrayList m39106l1() {
        return this.f34193J0;
    }

    /* JADX INFO: renamed from: m1 */
    public abstract void mo39003m1();

    /* JADX INFO: renamed from: n1 */
    public void m39107n1(C9078e c9078e) {
        this.f34193J0.remove(c9078e);
        c9078e.mo38959q0();
    }

    /* JADX INFO: renamed from: o1 */
    public void m39108o1() {
        this.f34193J0.clear();
    }

    @Override // p564u.C9078e
    /* JADX INFO: renamed from: q0 */
    public void mo38959q0() {
        this.f34193J0.clear();
        super.mo38959q0();
    }

    @Override // p564u.C9078e
    /* JADX INFO: renamed from: t0 */
    public void mo38965t0(C8845c c8845c) {
        super.mo38965t0(c8845c);
        int size = this.f34193J0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((C9078e) this.f34193J0.get(i10)).mo38965t0(c8845c);
        }
    }
}
