package p387fa;

import com.facebook.imageutils.JfifUtil;
import java.io.IOException;

/* JADX INFO: renamed from: fa.e0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6582e0 extends AbstractC6575b {
    public C6582e0(InterfaceC6581e interfaceC6581e) {
        super(interfaceC6581e.mo811b().m28973g("DER"), 0);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) throws IOException {
        byte[] bArr = this.f25807a;
        int i10 = bArr[0] & 255;
        int length = bArr.length - 1;
        byte b10 = bArr[length];
        byte b11 = (byte) ((JfifUtil.MARKER_FIRST_BYTE << i10) & b10);
        if (b10 == b11) {
            c6617w.m29004o(z10, 3, bArr);
        } else {
            c6617w.m29006q(z10, 3, bArr, 0, length, b11);
        }
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    boolean mo28806l() {
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, this.f25807a.length);
    }

    public C6582e0(byte[] bArr) {
        this(bArr, 0);
    }

    public C6582e0(byte[] bArr, int i10) {
        super(bArr, i10);
    }

    C6582e0(byte[] bArr, boolean z10) {
        super(bArr, z10);
    }

    @Override // p387fa.AbstractC6575b, p387fa.AbstractC6621y
    /* JADX INFO: renamed from: t */
    AbstractC6621y mo28821t() {
        return this;
    }

    @Override // p387fa.AbstractC6575b, p387fa.AbstractC6621y
    /* JADX INFO: renamed from: u */
    AbstractC6621y mo28822u() {
        return this;
    }
}
