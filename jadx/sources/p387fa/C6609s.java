package p387fa;

import java.io.IOException;

/* JADX INFO: renamed from: fa.s */
/* JADX INFO: loaded from: classes3.dex */
public final class C6609s extends AbstractC6621y {

    /* JADX INFO: renamed from: b */
    static final AbstractC6553L f25858b = new a(C6609s.class, 7);

    /* JADX INFO: renamed from: a */
    private final AbstractC6595l f25859a;

    /* JADX INFO: renamed from: fa.s$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: c */
        AbstractC6621y mo28826c(AbstractC6533B abstractC6533B) {
            return new C6609s((AbstractC6595l) AbstractC6595l.f25841b.mo28826c(abstractC6533B));
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: d */
        AbstractC6621y mo28809d(C6600n0 c6600n0) {
            return new C6609s((AbstractC6595l) AbstractC6595l.f25841b.mo28809d(c6600n0));
        }
    }

    public C6609s(AbstractC6595l abstractC6595l) {
        if (abstractC6595l == null) {
            throw new NullPointerException("'baseGraphicString' cannot be null");
        }
        this.f25859a = abstractC6595l;
    }

    /* JADX INFO: renamed from: w */
    static C6609s m28975w(byte[] bArr) {
        return new C6609s(AbstractC6595l.m28940w(bArr));
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public int hashCode() {
        return ~this.f25859a.hashCode();
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (abstractC6621y instanceof C6609s) {
            return this.f25859a.mo28804i(((C6609s) abstractC6621y).f25859a);
        }
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) throws IOException {
        c6617w.m29008s(z10, 7);
        this.f25859a.mo28805k(c6617w, false);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    boolean mo28806l() {
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        return this.f25859a.mo28807q(z10);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: t */
    AbstractC6621y mo28821t() {
        AbstractC6595l abstractC6595l = (AbstractC6595l) this.f25859a.mo28821t();
        return abstractC6595l == this.f25859a ? this : new C6609s(abstractC6595l);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: u */
    AbstractC6621y mo28822u() {
        AbstractC6595l abstractC6595l = (AbstractC6595l) this.f25859a.mo28822u();
        return abstractC6595l == this.f25859a ? this : new C6609s(abstractC6595l);
    }
}
