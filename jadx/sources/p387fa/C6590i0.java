package p387fa;

import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: fa.i0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6590i0 extends C6593k {
    public C6590i0(byte[] bArr) {
        super(bArr);
    }

    /* JADX INFO: renamed from: C */
    private byte[] m28932C() {
        byte[] bArr = this.f25840a;
        if (bArr[bArr.length - 1] != 90) {
            return bArr;
        }
        if (!m28938y()) {
            byte[] bArr2 = this.f25840a;
            byte[] bArr3 = new byte[bArr2.length + 4];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length - 1);
            System.arraycopy(AbstractC9178i.m39413e("0000Z"), 0, bArr3, this.f25840a.length - 1, 5);
            return bArr3;
        }
        if (!m28939z()) {
            byte[] bArr4 = this.f25840a;
            byte[] bArr5 = new byte[bArr4.length + 2];
            System.arraycopy(bArr4, 0, bArr5, 0, bArr4.length - 1);
            System.arraycopy(AbstractC9178i.m39413e("00Z"), 0, bArr5, this.f25840a.length - 1, 3);
            return bArr5;
        }
        if (!m28937x()) {
            return this.f25840a;
        }
        int length = this.f25840a.length - 2;
        while (length > 0 && this.f25840a[length] == 48) {
            length--;
        }
        byte[] bArr6 = this.f25840a;
        if (bArr6[length] == 46) {
            byte[] bArr7 = new byte[length + 1];
            System.arraycopy(bArr6, 0, bArr7, 0, length);
            bArr7[length] = 90;
            return bArr7;
        }
        byte[] bArr8 = new byte[length + 2];
        int i10 = length + 1;
        System.arraycopy(bArr6, 0, bArr8, 0, i10);
        bArr8[i10] = 90;
        return bArr8;
    }

    @Override // p387fa.C6593k, p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) {
        c6617w.m29004o(z10, 24, m28932C());
    }

    @Override // p387fa.C6593k, p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, m28932C().length);
    }

    @Override // p387fa.C6593k, p387fa.AbstractC6621y
    /* JADX INFO: renamed from: t */
    AbstractC6621y mo28821t() {
        return this;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: u */
    AbstractC6621y mo28822u() {
        return this;
    }
}
