package p387fa;

import java.io.IOException;

/* JADX INFO: renamed from: fa.P */
/* JADX INFO: loaded from: classes3.dex */
public class C6561P extends AbstractC6575b {

    /* JADX INFO: renamed from: d */
    private final int f25785d;

    /* JADX INFO: renamed from: e */
    private final AbstractC6575b[] f25786e;

    public C6561P(byte[] bArr, int i10) {
        this(bArr, i10, 1000);
    }

    /* JADX INFO: renamed from: D */
    static byte[] m28893D(AbstractC6575b[] abstractC6575bArr) {
        int length = abstractC6575bArr.length;
        if (length == 0) {
            return new byte[]{0};
        }
        if (length == 1) {
            return abstractC6575bArr[0].f25807a;
        }
        int i10 = length - 1;
        int length2 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            byte[] bArr = abstractC6575bArr[i11].f25807a;
            if (bArr[0] != 0) {
                throw new IllegalArgumentException("only the last nested bitstring can have padding");
            }
            length2 += bArr.length - 1;
        }
        byte[] bArr2 = abstractC6575bArr[i10].f25807a;
        byte b10 = bArr2[0];
        byte[] bArr3 = new byte[length2 + bArr2.length];
        bArr3[0] = b10;
        int i12 = 1;
        for (AbstractC6575b abstractC6575b : abstractC6575bArr) {
            byte[] bArr4 = abstractC6575b.f25807a;
            int length3 = bArr4.length - 1;
            System.arraycopy(bArr4, 1, bArr3, i12, length3);
            i12 += length3;
        }
        return bArr3;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) throws IOException {
        C6617w c6617w2;
        if (!mo28806l()) {
            byte[] bArr = this.f25807a;
            C6624z0.m29017E(c6617w, z10, bArr, 0, bArr.length);
            return;
        }
        c6617w.m29008s(z10, 35);
        c6617w.m28999i(128);
        AbstractC6575b[] abstractC6575bArr = this.f25786e;
        if (abstractC6575bArr == null) {
            byte[] bArr2 = this.f25807a;
            if (bArr2.length >= 2) {
                byte b10 = bArr2[0];
                int length = bArr2.length;
                int i10 = length - 1;
                int i11 = this.f25785d - 1;
                while (i10 > i11) {
                    C6617w c6617w3 = c6617w;
                    C6624z0.m29016D(c6617w3, true, (byte) 0, this.f25807a, length - i10, i11);
                    i10 -= i11;
                    c6617w = c6617w3;
                }
                c6617w2 = c6617w;
                C6624z0.m29016D(c6617w2, true, b10, this.f25807a, length - i10, i10);
            }
            c6617w2.m28999i(0);
            c6617w2.m28999i(0);
        }
        c6617w.mo28847v(abstractC6575bArr);
        c6617w2 = c6617w;
        c6617w2.m28999i(0);
        c6617w2.m28999i(0);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    boolean mo28806l() {
        return this.f25786e != null || this.f25807a.length > this.f25785d;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        if (!mo28806l()) {
            return C6624z0.m29018G(z10, this.f25807a.length);
        }
        int iMo28807q = z10 ? 4 : 3;
        if (this.f25786e == null) {
            byte[] bArr = this.f25807a;
            if (bArr.length < 2) {
                return iMo28807q;
            }
            int length = bArr.length - 2;
            int i10 = this.f25785d;
            int i11 = length / (i10 - 1);
            return iMo28807q + (C6624z0.m29018G(true, i10) * i11) + C6624z0.m29018G(true, this.f25807a.length - (i11 * (this.f25785d - 1)));
        }
        int i12 = 0;
        while (true) {
            AbstractC6575b[] abstractC6575bArr = this.f25786e;
            if (i12 >= abstractC6575bArr.length) {
                return iMo28807q;
            }
            iMo28807q += abstractC6575bArr[i12].mo28807q(true);
            i12++;
        }
    }

    public C6561P(byte[] bArr, int i10, int i11) {
        super(bArr, i10);
        this.f25786e = null;
        this.f25785d = i11;
    }

    public C6561P(AbstractC6575b[] abstractC6575bArr) {
        this(abstractC6575bArr, 1000);
    }

    public C6561P(AbstractC6575b[] abstractC6575bArr, int i10) {
        super(m28893D(abstractC6575bArr), false);
        this.f25786e = abstractC6575bArr;
        this.f25785d = i10;
    }
}
