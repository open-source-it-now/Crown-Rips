package ca;

import ba.AbstractC4039a;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: ca.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4160a {

    /* JADX INFO: renamed from: a */
    public static final Charset f16919a = AbstractC4039a.f16620f;

    /* JADX INFO: renamed from: b */
    private static final char[] f16920b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: c */
    private static final char[] f16921c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a */
    public static char[] m18709a(byte[] bArr) {
        return m18710b(bArr, true);
    }

    /* JADX INFO: renamed from: b */
    public static char[] m18710b(byte[] bArr, boolean z10) {
        return m18711c(bArr, z10 ? f16920b : f16921c);
    }

    /* JADX INFO: renamed from: c */
    protected static char[] m18711c(byte[] bArr, char[] cArr) {
        char[] cArr2 = new char[bArr.length << 1];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = i10 + 1;
            cArr2[i10] = cArr[(b10 & 240) >>> 4];
            i10 += 2;
            cArr2[i11] = cArr[b10 & 15];
        }
        return cArr2;
    }
}
