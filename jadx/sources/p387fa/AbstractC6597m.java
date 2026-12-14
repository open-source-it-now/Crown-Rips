package p387fa;

import p575ub.AbstractC9170a;
import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: fa.m */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6597m extends AbstractC6621y {

    /* JADX INFO: renamed from: b */
    static final AbstractC6553L f25845b = new a(AbstractC6597m.class, 22);

    /* JADX INFO: renamed from: a */
    final byte[] f25846a;

    /* JADX INFO: renamed from: fa.m$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: d */
        AbstractC6621y mo28809d(C6600n0 c6600n0) {
            return AbstractC6597m.m28941w(c6600n0.m28992z());
        }
    }

    AbstractC6597m(byte[] bArr, boolean z10) {
        this.f25846a = z10 ? AbstractC9170a.m39372f(bArr) : bArr;
    }

    /* JADX INFO: renamed from: w */
    static AbstractC6597m m28941w(byte[] bArr) {
        return new C6594k0(bArr, false);
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public final int hashCode() {
        return AbstractC9170a.m39383q(this.f25846a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    final boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (abstractC6621y instanceof AbstractC6597m) {
            return AbstractC9170a.m39369c(this.f25846a, ((AbstractC6597m) abstractC6621y).f25846a);
        }
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    final void mo28805k(C6617w c6617w, boolean z10) {
        c6617w.m29004o(z10, 22, this.f25846a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    final boolean mo28806l() {
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    final int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, this.f25846a.length);
    }

    public String toString() {
        return m28942x();
    }

    /* JADX INFO: renamed from: x */
    public final String m28942x() {
        return AbstractC9178i.m39410b(this.f25846a);
    }
}
