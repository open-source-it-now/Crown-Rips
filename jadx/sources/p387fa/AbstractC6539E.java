package p387fa;

import p575ub.AbstractC9170a;
import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: fa.E */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6539E extends AbstractC6621y {

    /* JADX INFO: renamed from: b */
    static final AbstractC6553L f25749b = new a(AbstractC6539E.class, 20);

    /* JADX INFO: renamed from: a */
    final byte[] f25750a;

    /* JADX INFO: renamed from: fa.E$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: d */
        AbstractC6621y mo28809d(C6600n0 c6600n0) {
            return AbstractC6539E.m28848w(c6600n0.m28992z());
        }
    }

    AbstractC6539E(byte[] bArr, boolean z10) {
        this.f25750a = z10 ? AbstractC9170a.m39372f(bArr) : bArr;
    }

    /* JADX INFO: renamed from: w */
    static AbstractC6539E m28848w(byte[] bArr) {
        return new C6612t0(bArr, false);
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public final int hashCode() {
        return AbstractC9170a.m39383q(this.f25750a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    final boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (abstractC6621y instanceof AbstractC6539E) {
            return AbstractC9170a.m39369c(this.f25750a, ((AbstractC6539E) abstractC6621y).f25750a);
        }
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    final void mo28805k(C6617w c6617w, boolean z10) {
        c6617w.m29004o(z10, 20, this.f25750a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    final boolean mo28806l() {
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    final int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, this.f25750a.length);
    }

    public String toString() {
        return m28849x();
    }

    /* JADX INFO: renamed from: x */
    public final String m28849x() {
        return AbstractC9178i.m39410b(this.f25750a);
    }
}
