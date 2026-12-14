package p387fa;

import p575ub.AbstractC9170a;
import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: fa.j */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6591j extends AbstractC6621y {

    /* JADX INFO: renamed from: b */
    static final AbstractC6553L f25837b = new a(AbstractC6591j.class, 27);

    /* JADX INFO: renamed from: a */
    final byte[] f25838a;

    /* JADX INFO: renamed from: fa.j$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: d */
        AbstractC6621y mo28809d(C6600n0 c6600n0) {
            return AbstractC6591j.m28933w(c6600n0.m28992z());
        }
    }

    AbstractC6591j(byte[] bArr, boolean z10) {
        this.f25838a = z10 ? AbstractC9170a.m39372f(bArr) : bArr;
    }

    /* JADX INFO: renamed from: w */
    static AbstractC6591j m28933w(byte[] bArr) {
        return new C6588h0(bArr, false);
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public final int hashCode() {
        return AbstractC9170a.m39383q(this.f25838a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    final boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (abstractC6621y instanceof AbstractC6591j) {
            return AbstractC9170a.m39369c(this.f25838a, ((AbstractC6591j) abstractC6621y).f25838a);
        }
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    final void mo28805k(C6617w c6617w, boolean z10) {
        c6617w.m29004o(z10, 27, this.f25838a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    final boolean mo28806l() {
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    final int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, this.f25838a.length);
    }

    public String toString() {
        return m28934x();
    }

    /* JADX INFO: renamed from: x */
    public final String m28934x() {
        return AbstractC9178i.m39410b(this.f25838a);
    }
}
