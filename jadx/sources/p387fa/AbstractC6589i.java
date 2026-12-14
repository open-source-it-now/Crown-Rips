package p387fa;

import java.io.IOException;
import p575ub.AbstractC9175f;

/* JADX INFO: renamed from: fa.i */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6589i extends AbstractC6621y {

    /* JADX INFO: renamed from: f */
    static final AbstractC6553L f25831f = new a(AbstractC6589i.class, 8);

    /* JADX INFO: renamed from: a */
    C6611t f25832a;

    /* JADX INFO: renamed from: b */
    C6601o f25833b;

    /* JADX INFO: renamed from: c */
    AbstractC6621y f25834c;

    /* JADX INFO: renamed from: d */
    int f25835d;

    /* JADX INFO: renamed from: e */
    AbstractC6621y f25836e;

    /* JADX INFO: renamed from: fa.i$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: c */
        AbstractC6621y mo28826c(AbstractC6533B abstractC6533B) {
            return abstractC6533B.mo28817D();
        }
    }

    AbstractC6589i(C6611t c6611t, C6601o c6601o, AbstractC6621y abstractC6621y, int i10, AbstractC6621y abstractC6621y2) {
        this.f25832a = c6611t;
        this.f25833b = c6601o;
        this.f25834c = abstractC6621y;
        this.f25835d = m28929x(i10);
        this.f25836e = m28930y(i10, abstractC6621y2);
    }

    /* JADX INFO: renamed from: A */
    private static AbstractC6621y m28928A(AbstractC6533B abstractC6533B, int i10) {
        if (abstractC6533B.size() > i10) {
            return abstractC6533B.mo28825z(i10).mo811b();
        }
        throw new IllegalArgumentException("too few objects in input sequence");
    }

    /* JADX INFO: renamed from: x */
    private static int m28929x(int i10) {
        if (i10 >= 0 && i10 <= 2) {
            return i10;
        }
        throw new IllegalArgumentException("invalid encoding value: " + i10);
    }

    /* JADX INFO: renamed from: y */
    private static AbstractC6621y m28930y(int i10, AbstractC6621y abstractC6621y) {
        AbstractC6553L abstractC6553L;
        if (i10 == 1) {
            abstractC6553L = AbstractC6613u.f25867b;
        } else {
            if (i10 != 2) {
                return abstractC6621y;
            }
            abstractC6553L = AbstractC6575b.f25805b;
        }
        return abstractC6553L.m28876a(abstractC6621y);
    }

    /* JADX INFO: renamed from: z */
    private static AbstractC6621y m28931z(AbstractC6543G abstractC6543G) {
        AbstractC6555M.m28879a(abstractC6543G);
        int iM28860G = abstractC6543G.m28860G();
        if (iM28860G == 0) {
            return abstractC6543G.m28858C().mo811b();
        }
        if (iM28860G == 1) {
            return AbstractC6613u.m28990x(abstractC6543G, false);
        }
        if (iM28860G == 2) {
            return AbstractC6575b.m28909y(abstractC6543G, false);
        }
        throw new IllegalArgumentException("invalid tag: " + AbstractC6555M.m28884f(abstractC6543G));
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public int hashCode() {
        return this.f25836e.hashCode() ^ (((AbstractC9175f.m39393b(this.f25832a) ^ AbstractC9175f.m39393b(this.f25833b)) ^ AbstractC9175f.m39393b(this.f25834c)) ^ this.f25835d);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (this == abstractC6621y) {
            return true;
        }
        if (!(abstractC6621y instanceof AbstractC6589i)) {
            return false;
        }
        AbstractC6589i abstractC6589i = (AbstractC6589i) abstractC6621y;
        return AbstractC9175f.m39392a(this.f25832a, abstractC6589i.f25832a) && AbstractC9175f.m39392a(this.f25833b, abstractC6589i.f25833b) && AbstractC9175f.m39392a(this.f25834c, abstractC6589i.f25834c) && this.f25835d == abstractC6589i.f25835d && this.f25836e.m29013r(abstractC6589i.f25836e);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) throws IOException {
        c6617w.m29008s(z10, 40);
        mo28827w().mo28805k(c6617w, false);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    boolean mo28806l() {
        return true;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        return mo28827w().mo28807q(z10);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: t */
    AbstractC6621y mo28821t() {
        return new C6584f0(this.f25832a, this.f25833b, this.f25834c, this.f25835d, this.f25836e);
    }

    /* JADX INFO: renamed from: w */
    abstract AbstractC6533B mo28827w();

    AbstractC6589i(AbstractC6533B abstractC6533B) {
        int i10 = 0;
        AbstractC6621y abstractC6621yM28928A = m28928A(abstractC6533B, 0);
        if (abstractC6621yM28928A instanceof C6611t) {
            this.f25832a = (C6611t) abstractC6621yM28928A;
            abstractC6621yM28928A = m28928A(abstractC6533B, 1);
            i10 = 1;
        }
        if (abstractC6621yM28928A instanceof C6601o) {
            this.f25833b = (C6601o) abstractC6621yM28928A;
            i10++;
            abstractC6621yM28928A = m28928A(abstractC6533B, i10);
        }
        if (!(abstractC6621yM28928A instanceof AbstractC6543G)) {
            this.f25834c = abstractC6621yM28928A;
            i10++;
            abstractC6621yM28928A = m28928A(abstractC6533B, i10);
        }
        if (abstractC6533B.size() != i10 + 1) {
            throw new IllegalArgumentException("input sequence too large");
        }
        if (!(abstractC6621yM28928A instanceof AbstractC6543G)) {
            throw new IllegalArgumentException("No tagged object found in sequence. Structure doesn't seem to be of type External");
        }
        AbstractC6543G abstractC6543G = (AbstractC6543G) abstractC6621yM28928A;
        this.f25835d = m28929x(abstractC6543G.m28860G());
        this.f25836e = m28931z(abstractC6543G);
    }
}
