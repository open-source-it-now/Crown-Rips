package p387fa;

/* JADX INFO: renamed from: fa.L */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC6553L extends AbstractC6545H {

    /* JADX INFO: renamed from: b */
    final C6541F f25773b;

    AbstractC6553L(Class cls, int i10) {
        super(cls);
        this.f25773b = C6541F.m28851a(0, i10);
    }

    /* JADX INFO: renamed from: a */
    final AbstractC6621y m28876a(AbstractC6621y abstractC6621y) {
        if (this.f25760a.isInstance(abstractC6621y)) {
            return abstractC6621y;
        }
        throw new IllegalStateException("unexpected object: " + abstractC6621y.getClass().getName());
    }

    /* JADX INFO: renamed from: b */
    final AbstractC6621y m28877b(byte[] bArr) {
        return m28876a(AbstractC6621y.m29010s(bArr));
    }

    /* JADX INFO: renamed from: c */
    AbstractC6621y mo28826c(AbstractC6533B abstractC6533B) {
        throw new IllegalStateException("unexpected implicit constructed encoding");
    }

    /* JADX INFO: renamed from: d */
    AbstractC6621y mo28809d(C6600n0 c6600n0) {
        throw new IllegalStateException("unexpected implicit primitive encoding");
    }

    /* JADX INFO: renamed from: e */
    final AbstractC6621y m28878e(AbstractC6543G abstractC6543G, boolean z10) {
        return m28876a(AbstractC6555M.m28879a(abstractC6543G).m28857A(z10, this));
    }
}
