package p387fa;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: fa.N */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6557N extends AbstractC6621y {

    /* JADX INFO: renamed from: b */
    static final AbstractC6553L f25778b = new a(AbstractC6557N.class, 21);

    /* JADX INFO: renamed from: a */
    final byte[] f25779a;

    /* JADX INFO: renamed from: fa.N$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: d */
        AbstractC6621y mo28809d(C6600n0 c6600n0) {
            return AbstractC6557N.m28887w(c6600n0.m28992z());
        }
    }

    AbstractC6557N(byte[] bArr, boolean z10) {
        this.f25779a = z10 ? AbstractC9170a.m39372f(bArr) : bArr;
    }

    /* JADX INFO: renamed from: w */
    static AbstractC6557N m28887w(byte[] bArr) {
        return new C6620x0(bArr, false);
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public final int hashCode() {
        return AbstractC9170a.m39383q(this.f25779a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    final boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (abstractC6621y instanceof AbstractC6557N) {
            return AbstractC9170a.m39369c(this.f25779a, ((AbstractC6557N) abstractC6621y).f25779a);
        }
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    final void mo28805k(C6617w c6617w, boolean z10) {
        c6617w.m29004o(z10, 21, this.f25779a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    final boolean mo28806l() {
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    final int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, this.f25779a.length);
    }
}
