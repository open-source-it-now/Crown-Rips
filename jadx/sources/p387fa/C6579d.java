package p387fa;

import java.io.IOException;

/* JADX INFO: renamed from: fa.d */
/* JADX INFO: loaded from: classes3.dex */
public class C6579d extends AbstractC6621y {

    /* JADX INFO: renamed from: b */
    static final AbstractC6553L f25817b = new a(C6579d.class, 1);

    /* JADX INFO: renamed from: c */
    public static final C6579d f25818c = new C6579d((byte) 0);

    /* JADX INFO: renamed from: d */
    public static final C6579d f25819d = new C6579d((byte) -1);

    /* JADX INFO: renamed from: a */
    private final byte f25820a;

    /* JADX INFO: renamed from: fa.d$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: d */
        AbstractC6621y mo28809d(C6600n0 c6600n0) {
            return C6579d.m28917w(c6600n0.m28992z());
        }
    }

    private C6579d(byte b10) {
        this.f25820a = b10;
    }

    /* JADX INFO: renamed from: w */
    static C6579d m28917w(byte[] bArr) {
        if (bArr.length != 1) {
            throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
        }
        byte b10 = bArr[0];
        if (b10 != -1) {
            return b10 != 0 ? new C6579d(b10) : f25818c;
        }
        return f25819d;
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public int hashCode() {
        return m28918x() ? 1 : 0;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    boolean mo28804i(AbstractC6621y abstractC6621y) {
        return (abstractC6621y instanceof C6579d) && m28918x() == ((C6579d) abstractC6621y).m28918x();
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) throws IOException {
        c6617w.m29002m(z10, 1, this.f25820a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    boolean mo28806l() {
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, 1);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: t */
    AbstractC6621y mo28821t() {
        return m28918x() ? f25819d : f25818c;
    }

    public String toString() {
        return m28918x() ? "TRUE" : "FALSE";
    }

    /* JADX INFO: renamed from: x */
    public boolean m28918x() {
        return this.f25820a != 0;
    }
}
