package p387fa;

/* JADX INFO: renamed from: fa.B0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6534B0 extends AbstractC6589i {
    public C6534B0(C6540E0 c6540e0) {
        super(c6540e0);
    }

    @Override // p387fa.AbstractC6589i
    /* JADX INFO: renamed from: w */
    AbstractC6533B mo28827w() {
        C6583f c6583f = new C6583f(4);
        C6611t c6611t = this.f25832a;
        if (c6611t != null) {
            c6583f.m28921a(c6611t);
        }
        C6601o c6601o = this.f25833b;
        if (c6601o != null) {
            c6583f.m28921a(c6601o);
        }
        AbstractC6621y abstractC6621y = this.f25834c;
        if (abstractC6621y != null) {
            c6583f.m28921a(abstractC6621y.mo28822u());
        }
        int i10 = this.f25835d;
        c6583f.m28921a(new C6548I0(i10 == 0, i10, this.f25836e));
        return new C6540E0(c6583f);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: u */
    AbstractC6621y mo28822u() {
        return this;
    }
}
