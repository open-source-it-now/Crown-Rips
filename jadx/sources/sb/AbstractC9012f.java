package sb;

import com.facebook.imageutils.JfifUtil;

/* JADX INFO: renamed from: sb.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9012f {
    /* JADX INFO: renamed from: a */
    public static void m38627a(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }

    /* JADX INFO: renamed from: b */
    public static void m38628b(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i12 - 1; i13 >= 0; i13--) {
            bArr[i11 + i13] = (byte) (i10 >>> (i13 * 8));
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m38629c(int i10) {
        return new byte[]{(byte) i10, (byte) (i10 >>> 8), (byte) (i10 >>> 16), (byte) (i10 >>> 24)};
    }

    /* JADX INFO: renamed from: d */
    public static int m38630d(byte[] bArr) {
        return ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
    }

    /* JADX INFO: renamed from: e */
    public static int m38631e(byte[] bArr, int i10) {
        int i11 = ((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255);
        return ((bArr[i10 + 3] & 255) << 24) | i11 | ((bArr[i10 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: f */
    public static int m38632f(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        for (int i13 = i11 - 1; i13 >= 0; i13--) {
            i12 |= (bArr[i10 + i13] & JfifUtil.MARKER_FIRST_BYTE) << (i13 * 8);
        }
        return i12;
    }
}
