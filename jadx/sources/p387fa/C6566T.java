package p387fa;

import java.io.IOException;

/* JADX INFO: renamed from: fa.T */
/* JADX INFO: loaded from: classes3.dex */
public class C6566T extends AbstractC6613u {

    /* JADX INFO: renamed from: d */
    private final int f25795d;

    /* JADX INFO: renamed from: e */
    private final AbstractC6613u[] f25796e;

    public C6566T(byte[] bArr) {
        this(bArr, 1000);
    }

    /* JADX INFO: renamed from: A */
    static byte[] m28900A(AbstractC6613u[] abstractC6613uArr) {
        int length = abstractC6613uArr.length;
        if (length == 0) {
            return AbstractC6613u.f25868c;
        }
        if (length == 1) {
            return abstractC6613uArr[0].f25869a;
        }
        int length2 = 0;
        for (AbstractC6613u abstractC6613u : abstractC6613uArr) {
            length2 += abstractC6613u.f25869a.length;
        }
        byte[] bArr = new byte[length2];
        int length3 = 0;
        for (AbstractC6613u abstractC6613u2 : abstractC6613uArr) {
            byte[] bArr2 = abstractC6613u2.f25869a;
            System.arraycopy(bArr2, 0, bArr, length3, bArr2.length);
            length3 += bArr2.length;
        }
        return bArr;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) throws IOException {
        c6617w.m29008s(z10, 36);
        c6617w.m28999i(128);
        AbstractC6613u[] abstractC6613uArr = this.f25796e;
        if (abstractC6613uArr == null) {
            int i10 = 0;
            while (true) {
                byte[] bArr = this.f25869a;
                if (i10 >= bArr.length) {
                    break;
                }
                int iMin = Math.min(bArr.length - i10, this.f25795d);
                C6600n0.m28956A(c6617w, true, this.f25869a, i10, iMin);
                i10 += iMin;
            }
        } else {
            c6617w.mo28847v(abstractC6613uArr);
        }
        c6617w.m28999i(0);
        c6617w.m28999i(0);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    boolean mo28806l() {
        return true;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        int iMo28807q = z10 ? 4 : 3;
        if (this.f25796e == null) {
            int length = this.f25869a.length;
            int i10 = this.f25795d;
            int i11 = length / i10;
            int iM28957C = iMo28807q + (C6600n0.m28957C(true, i10) * i11);
            int length2 = this.f25869a.length - (i11 * this.f25795d);
            return length2 > 0 ? iM28957C + C6600n0.m28957C(true, length2) : iM28957C;
        }
        int i12 = 0;
        while (true) {
            AbstractC6613u[] abstractC6613uArr = this.f25796e;
            if (i12 >= abstractC6613uArr.length) {
                return iMo28807q;
            }
            iMo28807q += abstractC6613uArr[i12].mo28807q(true);
            i12++;
        }
    }

    public C6566T(byte[] bArr, int i10) {
        this(bArr, null, i10);
    }

    private C6566T(byte[] bArr, AbstractC6613u[] abstractC6613uArr, int i10) {
        super(bArr);
        this.f25796e = abstractC6613uArr;
        this.f25795d = i10;
    }

    public C6566T(AbstractC6613u[] abstractC6613uArr) {
        this(abstractC6613uArr, 1000);
    }

    public C6566T(AbstractC6613u[] abstractC6613uArr, int i10) {
        this(m28900A(abstractC6613uArr), abstractC6613uArr, i10);
    }
}
