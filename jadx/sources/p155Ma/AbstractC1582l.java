package p155Ma;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import na.C8387f;
import na.C8389h;

/* JADX INFO: renamed from: Ma.l */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1582l {

    /* JADX INFO: renamed from: a */
    final int f5320a;

    /* JADX INFO: renamed from: Ma.l$a */
    static class a extends AbstractC1582l {

        /* JADX INFO: renamed from: b */
        private final C8389h f5321b;

        /* JADX INFO: renamed from: c */
        private final C8387f f5322c;

        /* JADX INFO: renamed from: d */
        private final C8387f f5323d;

        /* JADX INFO: renamed from: e */
        private final C8389h f5324e;

        a() {
            super(168);
            this.f5321b = new C8389h(128);
            this.f5324e = new C8389h(UserVerificationMethods.USER_VERIFY_HANDPRINT);
            this.f5323d = new C8387f(UserVerificationMethods.USER_VERIFY_HANDPRINT);
            this.f5322c = new C8387f(UserVerificationMethods.USER_VERIFY_NONE);
        }

        @Override // p155Ma.AbstractC1582l
        /* JADX INFO: renamed from: a */
        void mo5957a(byte[] bArr, byte[] bArr2) {
            this.f5322c.update(bArr2, 0, bArr2.length);
            this.f5322c.mo4273a(bArr, 0);
        }

        @Override // p155Ma.AbstractC1582l
        /* JADX INFO: renamed from: b */
        void mo5958b(byte[] bArr, byte[] bArr2, int i10) {
            this.f5323d.update(bArr2, 0, bArr2.length);
            this.f5323d.mo4273a(bArr, i10);
        }

        @Override // p155Ma.AbstractC1582l
        /* JADX INFO: renamed from: c */
        void mo5959c(byte[] bArr, byte[] bArr2, byte b10) {
            int length = bArr2.length + 1;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
            bArr3[bArr2.length] = b10;
            this.f5324e.update(bArr3, 0, length);
            this.f5324e.mo35283c(bArr, 0, bArr.length);
        }

        @Override // p155Ma.AbstractC1582l
        /* JADX INFO: renamed from: d */
        void mo5960d(byte[] bArr, byte b10, byte b11) {
            this.f5321b.m36229p();
            byte[] bArr2 = new byte[bArr.length + 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            bArr2[bArr.length] = b10;
            bArr2[bArr.length + 1] = b11;
            this.f5321b.update(bArr2, 0, bArr.length + 2);
        }

        @Override // p155Ma.AbstractC1582l
        /* JADX INFO: renamed from: e */
        void mo5961e(byte[] bArr, int i10, int i11) {
            this.f5321b.m36254s(bArr, i10, i11);
        }
    }

    AbstractC1582l(int i10) {
        this.f5320a = i10;
    }

    /* JADX INFO: renamed from: a */
    abstract void mo5957a(byte[] bArr, byte[] bArr2);

    /* JADX INFO: renamed from: b */
    abstract void mo5958b(byte[] bArr, byte[] bArr2, int i10);

    /* JADX INFO: renamed from: c */
    abstract void mo5959c(byte[] bArr, byte[] bArr2, byte b10);

    /* JADX INFO: renamed from: d */
    abstract void mo5960d(byte[] bArr, byte b10, byte b11);

    /* JADX INFO: renamed from: e */
    abstract void mo5961e(byte[] bArr, int i10, int i11);
}
