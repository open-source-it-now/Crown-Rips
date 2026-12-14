package p143La;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import na.C8389h;

/* JADX INFO: renamed from: La.n */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1449n {

    /* JADX INFO: renamed from: a */
    final int f4703a;

    /* JADX INFO: renamed from: b */
    final int f4704b;

    /* JADX INFO: renamed from: La.n$a */
    static class a extends AbstractC1449n {

        /* JADX INFO: renamed from: c */
        private final C8389h f4705c;

        /* JADX INFO: renamed from: d */
        private final C8389h f4706d;

        a() {
            super(168, 136);
            this.f4705c = new C8389h(128);
            this.f4706d = new C8389h(UserVerificationMethods.USER_VERIFY_HANDPRINT);
        }

        /* JADX INFO: renamed from: e */
        private void m5364e(C8389h c8389h, byte[] bArr, short s10) {
            c8389h.m36229p();
            c8389h.update(bArr, 0, bArr.length);
            c8389h.update(new byte[]{(byte) s10, (byte) (s10 >> 8)}, 0, 2);
        }

        @Override // p143La.AbstractC1449n
        /* JADX INFO: renamed from: a */
        void mo5360a(byte[] bArr, short s10) {
            m5364e(this.f4705c, bArr, s10);
        }

        @Override // p143La.AbstractC1449n
        /* JADX INFO: renamed from: b */
        void mo5361b(byte[] bArr, int i10, int i11) {
            this.f4705c.m36254s(bArr, i10, i11);
        }

        @Override // p143La.AbstractC1449n
        /* JADX INFO: renamed from: c */
        void mo5362c(byte[] bArr, short s10) {
            m5364e(this.f4706d, bArr, s10);
        }

        @Override // p143La.AbstractC1449n
        /* JADX INFO: renamed from: d */
        void mo5363d(byte[] bArr, int i10, int i11) {
            this.f4706d.m36254s(bArr, i10, i11);
        }
    }

    AbstractC1449n(int i10, int i11) {
        this.f4703a = i10;
        this.f4704b = i11;
    }

    /* JADX INFO: renamed from: a */
    abstract void mo5360a(byte[] bArr, short s10);

    /* JADX INFO: renamed from: b */
    abstract void mo5361b(byte[] bArr, int i10, int i11);

    /* JADX INFO: renamed from: c */
    abstract void mo5362c(byte[] bArr, short s10);

    /* JADX INFO: renamed from: d */
    abstract void mo5363d(byte[] bArr, int i10, int i11);
}
