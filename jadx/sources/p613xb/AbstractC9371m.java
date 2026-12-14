package p613xb;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: renamed from: xb.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC9371m {

    /* JADX INFO: renamed from: a */
    private static final byte[] f35095a = new byte[UserVerificationMethods.USER_VERIFY_ALL];

    /* JADX INFO: renamed from: b */
    private static final int[] f35096b = new int[UserVerificationMethods.USER_VERIFY_ALL];

    /* JADX INFO: renamed from: a */
    static void m39952a(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        while (i12 < i11) {
            int iMin = Math.min(i12 + UserVerificationMethods.USER_VERIFY_ALL, i11) - i12;
            System.arraycopy(f35095a, 0, bArr, i10 + i12, iMin);
            i12 += iMin;
        }
    }

    /* JADX INFO: renamed from: b */
    static void m39953b(int[] iArr, int i10, int i11) {
        int i12 = 0;
        while (i12 < i11) {
            int iMin = Math.min(i12 + UserVerificationMethods.USER_VERIFY_ALL, i11) - i12;
            System.arraycopy(f35096b, 0, iArr, i10 + i12, iMin);
            i12 += iMin;
        }
    }
}
