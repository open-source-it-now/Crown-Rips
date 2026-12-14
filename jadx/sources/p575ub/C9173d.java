package p575ub;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import na.C8389h;

/* JADX INFO: renamed from: ub.d */
/* JADX INFO: loaded from: classes.dex */
public class C9173d {

    /* JADX INFO: renamed from: b */
    private static char[] f34420b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a */
    private final byte[] f34421a;

    public C9173d(byte[] bArr) {
        this(bArr, 160);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m39389a(byte[] bArr, int i10) {
        if (i10 % 8 != 0) {
            throw new IllegalArgumentException("bitLength must be a multiple of 8");
        }
        C8389h c8389h = new C8389h(UserVerificationMethods.USER_VERIFY_HANDPRINT);
        c8389h.update(bArr, 0, bArr.length);
        int i11 = i10 / 8;
        byte[] bArr2 = new byte[i11];
        c8389h.mo35283c(bArr2, 0, i11);
        return bArr2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C9173d) {
            return AbstractC9170a.m39369c(((C9173d) obj).f34421a, this.f34421a);
        }
        return false;
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(this.f34421a);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 != this.f34421a.length; i10++) {
            if (i10 > 0) {
                stringBuffer.append(":");
            }
            stringBuffer.append(f34420b[(this.f34421a[i10] >>> 4) & 15]);
            stringBuffer.append(f34420b[this.f34421a[i10] & 15]);
        }
        return stringBuffer.toString();
    }

    public C9173d(byte[] bArr, int i10) {
        this.f34421a = m39389a(bArr, i10);
    }
}
