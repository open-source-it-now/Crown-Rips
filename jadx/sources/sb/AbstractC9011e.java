package sb;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: sb.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9011e {

    /* JADX INFO: renamed from: a */
    private static final BigInteger f33803a = BigInteger.valueOf(0);

    /* JADX INFO: renamed from: b */
    private static final BigInteger f33804b = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: c */
    private static final BigInteger f33805c = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: d */
    private static final BigInteger f33806d = BigInteger.valueOf(4);

    /* JADX INFO: renamed from: e */
    private static final int[] f33807e = {3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41};

    /* JADX INFO: renamed from: f */
    private static SecureRandom f33808f = null;

    /* JADX INFO: renamed from: g */
    private static final int[] f33809g = {0, 1, 0, -1, 0, -1, 0, 1};

    /* JADX INFO: renamed from: a */
    public static int m38626a(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 < 0) {
            i10 = -i10;
        }
        int i11 = 0;
        while (i10 > 0) {
            i11++;
            i10 >>>= 8;
        }
        return i11;
    }
}
