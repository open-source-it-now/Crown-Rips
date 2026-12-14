package p387fa;

import java.io.IOException;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: fa.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6573a extends AbstractC6621y {

    /* JADX INFO: renamed from: b */
    static final AbstractC6553L f25800b = new a(AbstractC6573a.class, 30);

    /* JADX INFO: renamed from: a */
    final char[] f25801a;

    /* JADX INFO: renamed from: fa.a$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: d */
        AbstractC6621y mo28809d(C6600n0 c6600n0) {
            return AbstractC6573a.m28905w(c6600n0.m28992z());
        }
    }

    AbstractC6573a(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        int length = bArr.length;
        if ((length & 1) != 0) {
            throw new IllegalArgumentException("malformed BMPString encoding encountered");
        }
        int i10 = length / 2;
        char[] cArr = new char[i10];
        for (int i11 = 0; i11 != i10; i11++) {
            int i12 = i11 * 2;
            cArr[i11] = (char) ((bArr[i12 + 1] & 255) | (bArr[i12] << 8));
        }
        this.f25801a = cArr;
    }

    /* JADX INFO: renamed from: w */
    static AbstractC6573a m28905w(byte[] bArr) {
        return new C6580d0(bArr);
    }

    /* JADX INFO: renamed from: x */
    static AbstractC6573a m28906x(char[] cArr) {
        return new C6580d0(cArr);
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public final int hashCode() {
        return AbstractC9170a.m39385s(this.f25801a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    final boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (abstractC6621y instanceof AbstractC6573a) {
            return AbstractC9170a.m39370d(this.f25801a, ((AbstractC6573a) abstractC6621y).f25801a);
        }
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    final void mo28805k(C6617w c6617w, boolean z10) throws IOException {
        int length = this.f25801a.length;
        c6617w.m29008s(z10, 30);
        c6617w.m29001k(length * 2);
        byte[] bArr = new byte[8];
        int i10 = length & (-4);
        int i11 = 0;
        while (i11 < i10) {
            char[] cArr = this.f25801a;
            char c10 = cArr[i11];
            char c11 = cArr[i11 + 1];
            char c12 = cArr[i11 + 2];
            char c13 = cArr[i11 + 3];
            i11 += 4;
            bArr[0] = (byte) (c10 >> '\b');
            bArr[1] = (byte) c10;
            bArr[2] = (byte) (c11 >> '\b');
            bArr[3] = (byte) c11;
            bArr[4] = (byte) (c12 >> '\b');
            bArr[5] = (byte) c12;
            bArr[6] = (byte) (c13 >> '\b');
            bArr[7] = (byte) c13;
            c6617w.m29000j(bArr, 0, 8);
        }
        if (i11 < length) {
            int i12 = 0;
            do {
                char c14 = this.f25801a[i11];
                i11++;
                int i13 = i12 + 1;
                bArr[i12] = (byte) (c14 >> '\b');
                i12 += 2;
                bArr[i13] = (byte) c14;
            } while (i11 < length);
            c6617w.m29000j(bArr, 0, i12);
        }
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    final boolean mo28806l() {
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    final int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, this.f25801a.length * 2);
    }

    public String toString() {
        return m28907y();
    }

    /* JADX INFO: renamed from: y */
    public final String m28907y() {
        return new String(this.f25801a);
    }

    AbstractC6573a(char[] cArr) {
        if (cArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.f25801a = cArr;
    }
}
