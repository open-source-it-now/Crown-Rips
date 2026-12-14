package p360da;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: da.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6083a {
    /* JADX INFO: renamed from: a */
    private static byte[] m25806a(MessageDigest messageDigest, InputStream inputStream) {
        return m25810e(messageDigest, inputStream).digest();
    }

    /* JADX INFO: renamed from: b */
    public static MessageDigest m25807b(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static MessageDigest m25808c() {
        return m25807b("MD5");
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m25809d(InputStream inputStream) {
        return m25806a(m25808c(), inputStream);
    }

    /* JADX INFO: renamed from: e */
    public static MessageDigest m25810e(MessageDigest messageDigest, InputStream inputStream) throws IOException {
        byte[] bArr = new byte[UserVerificationMethods.USER_VERIFY_ALL];
        int i10 = inputStream.read(bArr, 0, UserVerificationMethods.USER_VERIFY_ALL);
        while (i10 > -1) {
            messageDigest.update(bArr, 0, i10);
            i10 = inputStream.read(bArr, 0, UserVerificationMethods.USER_VERIFY_ALL);
        }
        return messageDigest;
    }
}
