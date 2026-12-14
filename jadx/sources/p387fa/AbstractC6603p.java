package p387fa;

/* JADX INFO: renamed from: fa.p */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6603p extends AbstractC6621y {

    /* JADX INFO: renamed from: a */
    static final AbstractC6553L f25854a = new a(AbstractC6603p.class, 5);

    /* JADX INFO: renamed from: fa.p$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: d */
        AbstractC6621y mo28809d(C6600n0 c6600n0) {
            return AbstractC6603p.m28969w(c6600n0.m28992z());
        }
    }

    AbstractC6603p() {
    }

    /* JADX INFO: renamed from: w */
    static AbstractC6603p m28969w(byte[] bArr) {
        if (bArr.length == 0) {
            return C6596l0.f25843b;
        }
        throw new IllegalStateException("malformed NULL encoding encountered");
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public int hashCode() {
        return -1;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    boolean mo28804i(AbstractC6621y abstractC6621y) {
        return abstractC6621y instanceof AbstractC6603p;
    }

    public String toString() {
        return "NULL";
    }
}
