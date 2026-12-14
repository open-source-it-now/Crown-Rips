package p206R1;

import com.facebook.webpsupport.WebpBitmapFactoryImpl;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: R1.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2130c {

    /* JADX INFO: renamed from: a */
    public static final boolean f7268a = true;

    /* JADX INFO: renamed from: b */
    public static final boolean f7269b = m8157e();

    /* JADX INFO: renamed from: c */
    public static InterfaceC2129b f7270c = null;

    /* JADX INFO: renamed from: d */
    private static boolean f7271d = false;

    /* JADX INFO: renamed from: e */
    private static final byte[] f7272e = m8153a("RIFF");

    /* JADX INFO: renamed from: f */
    private static final byte[] f7273f = m8153a("WEBP");

    /* JADX INFO: renamed from: g */
    private static final byte[] f7274g = m8153a("VP8 ");

    /* JADX INFO: renamed from: h */
    private static final byte[] f7275h = m8153a("VP8L");

    /* JADX INFO: renamed from: i */
    private static final byte[] f7276i = m8153a("VP8X");

    /* JADX INFO: renamed from: a */
    private static byte[] m8153a(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("ASCII not found!", e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m8154b(byte[] bArr, int i10) {
        return m8162j(bArr, i10 + 12, f7276i) && ((bArr[i10 + 20] & 2) == 2);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m8155c(byte[] bArr, int i10, int i11) {
        return i11 >= 21 && m8162j(bArr, i10 + 12, f7276i);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m8156d(byte[] bArr, int i10) {
        return m8162j(bArr, i10 + 12, f7276i) && ((bArr[i10 + 20] & 16) == 16);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m8157e() {
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m8158f(byte[] bArr, int i10) {
        return m8162j(bArr, i10 + 12, f7275h);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m8159g(byte[] bArr, int i10) {
        return m8162j(bArr, i10 + 12, f7274g);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m8160h(byte[] bArr, int i10, int i11) {
        return i11 >= 20 && m8162j(bArr, i10, f7272e) && m8162j(bArr, i10 + 8, f7273f);
    }

    /* JADX INFO: renamed from: i */
    public static InterfaceC2129b m8161i() {
        InterfaceC2129b interfaceC2129b;
        if (f7271d) {
            return f7270c;
        }
        try {
            interfaceC2129b = (InterfaceC2129b) WebpBitmapFactoryImpl.class.newInstance();
        } catch (Throwable unused) {
            interfaceC2129b = null;
        }
        f7271d = true;
        return interfaceC2129b;
    }

    /* JADX INFO: renamed from: j */
    private static boolean m8162j(byte[] bArr, int i10, byte[] bArr2) {
        if (bArr2 == null || bArr == null || bArr2.length + i10 > bArr.length) {
            return false;
        }
        for (int i11 = 0; i11 < bArr2.length; i11++) {
            if (bArr[i11 + i10] != bArr2[i11]) {
                return false;
            }
        }
        return true;
    }
}
