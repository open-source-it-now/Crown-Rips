package p387fa;

import p575ub.AbstractC9170a;
import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: fa.q */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6605q extends AbstractC6621y {

    /* JADX INFO: renamed from: b */
    static final AbstractC6553L f25855b = new a(AbstractC6605q.class, 18);

    /* JADX INFO: renamed from: a */
    final byte[] f25856a;

    /* JADX INFO: renamed from: fa.q$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: d */
        AbstractC6621y mo28809d(C6600n0 c6600n0) {
            return AbstractC6605q.m28971w(c6600n0.m28992z());
        }
    }

    AbstractC6605q(byte[] bArr, boolean z10) {
        this.f25856a = z10 ? AbstractC9170a.m39372f(bArr) : bArr;
    }

    /* JADX INFO: renamed from: w */
    static AbstractC6605q m28971w(byte[] bArr) {
        return new C6598m0(bArr, false);
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public final int hashCode() {
        return AbstractC9170a.m39383q(this.f25856a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    final boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (abstractC6621y instanceof AbstractC6605q) {
            return AbstractC9170a.m39369c(this.f25856a, ((AbstractC6605q) abstractC6621y).f25856a);
        }
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    final void mo28805k(C6617w c6617w, boolean z10) {
        c6617w.m29004o(z10, 18, this.f25856a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    final boolean mo28806l() {
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    final int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, this.f25856a.length);
    }

    public String toString() {
        return m28972x();
    }

    /* JADX INFO: renamed from: x */
    public final String m28972x() {
        return AbstractC9178i.m39410b(this.f25856a);
    }
}
