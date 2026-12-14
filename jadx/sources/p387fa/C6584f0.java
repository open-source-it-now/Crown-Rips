package p387fa;

/* JADX INFO: renamed from: fa.f0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6584f0 extends AbstractC6589i {
    public C6584f0(C6611t c6611t, C6601o c6601o, AbstractC6621y abstractC6621y, int i10, AbstractC6621y abstractC6621y2) {
        super(c6611t, c6601o, abstractC6621y, i10, abstractC6621y2);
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
            c6583f.m28921a(abstractC6621y.mo28821t());
        }
        int i10 = this.f25835d;
        c6583f.m28921a(new C6614u0(i10 == 0, i10, this.f25836e));
        return new C6608r0(c6583f);
    }

    public C6584f0(C6608r0 c6608r0) {
        super(c6608r0);
    }

    @Override // p387fa.AbstractC6589i, p387fa.AbstractC6621y
    /* JADX INFO: renamed from: t */
    AbstractC6621y mo28821t() {
        return this;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: u */
    AbstractC6621y mo28822u() {
        return this;
    }
}
