package p215Ra;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.security.SecureRandom;
import la.InterfaceC8232j;
import p499oa.C8513a;
import p575ub.AbstractC9170a;
import qa.C8839f;

/* JADX INFO: renamed from: Ra.c */
/* JADX INFO: loaded from: classes.dex */
class C2228c extends SecureRandom {

    /* JADX INFO: renamed from: a */
    private byte[] f7457a;

    /* JADX INFO: renamed from: b */
    private byte[] f7458b;

    /* JADX INFO: renamed from: c */
    private byte[] f7459c;

    /* JADX INFO: renamed from: d */
    private InterfaceC8232j f7460d;

    public C2228c(byte[] bArr, InterfaceC8232j interfaceC8232j) {
        this.f7457a = bArr;
        this.f7460d = interfaceC8232j;
        m8556c(UserVerificationMethods.USER_VERIFY_HANDPRINT);
    }

    /* JADX INFO: renamed from: a */
    private void m8554a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[48];
        for (int i10 = 0; i10 < 3; i10++) {
            for (int i11 = 15; i11 >= 0; i11--) {
                byte b10 = bArr3[i11];
                if ((b10 & 255) != 255) {
                    bArr3[i11] = (byte) (b10 + 1);
                    break;
                }
                bArr3[i11] = 0;
            }
            m8555b(bArr2, bArr3, bArr4, i10 * 16);
        }
        if (bArr != null) {
            for (int i12 = 0; i12 < 48; i12++) {
                bArr4[i12] = (byte) (bArr4[i12] ^ bArr[i12]);
            }
        }
        System.arraycopy(bArr4, 0, bArr2, 0, bArr2.length);
        System.arraycopy(bArr4, 32, bArr3, 0, bArr3.length);
    }

    /* JADX INFO: renamed from: b */
    private void m8555b(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10) {
        try {
            C8513a c8513a = new C8513a();
            c8513a.m36839i(true, new C8839f(bArr));
            for (int i11 = 0; i11 != bArr2.length; i11 += 16) {
                c8513a.m36840l(bArr2, i11, bArr3, i10 + i11);
            }
        } catch (Throwable th) {
            throw new IllegalStateException("drbg failure: " + th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m8556c(int i10) {
        byte[] bArr = this.f7457a;
        if (bArr.length >= 48) {
            m8557d(bArr, i10);
        } else {
            m8557d(AbstractC9170a.m39374h(this.f7457a, AbstractC2234i.m8581g(this.f7460d, bArr, 48 - bArr.length)), i10);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m8557d(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[48];
        System.arraycopy(bArr, 0, bArr2, 0, 48);
        byte[] bArr3 = new byte[32];
        this.f7458b = bArr3;
        byte[] bArr4 = new byte[16];
        this.f7459c = bArr4;
        m8554a(bArr2, bArr3, bArr4);
    }

    @Override // java.security.SecureRandom, java.util.Random
    public void nextBytes(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int length = bArr.length;
        int i10 = 0;
        while (length > 0) {
            for (int i11 = 15; i11 >= 0; i11--) {
                byte[] bArr3 = this.f7459c;
                byte b10 = bArr3[i11];
                if ((b10 & 255) != 255) {
                    bArr3[i11] = (byte) (b10 + 1);
                    break;
                }
                bArr3[i11] = 0;
            }
            m8555b(this.f7458b, this.f7459c, bArr2, 0);
            if (length > 15) {
                System.arraycopy(bArr2, 0, bArr, i10, 16);
                i10 += 16;
                length -= 16;
            } else {
                System.arraycopy(bArr2, 0, bArr, i10, length);
                length = 0;
            }
        }
        m8554a(null, this.f7458b, this.f7459c);
    }
}
