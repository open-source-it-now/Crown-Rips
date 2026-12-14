package sb;

/* JADX INFO: renamed from: sb.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9016j {
    /* JADX INFO: renamed from: a */
    public static int m38654a(int i10) {
        int i11 = -1;
        while (i10 != 0) {
            i11++;
            i10 >>>= 1;
        }
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public static int m38655b(int i10, int i11) {
        while (true) {
            int i12 = i11;
            int i13 = i10;
            i10 = i12;
            if (i10 == 0) {
                return i13;
            }
            i11 = m38658e(i13, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m38656c(int i10) {
        if (i10 == 0) {
            return false;
        }
        int iM38654a = m38654a(i10) >>> 1;
        int iM38657d = 2;
        for (int i11 = 0; i11 < iM38654a; i11++) {
            iM38657d = m38657d(iM38657d, iM38657d, i10);
            if (m38655b(iM38657d ^ 2, i10) != 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static int m38657d(int i10, int i11, int i12) {
        int iM38658e = m38658e(i10, i12);
        int iM38658e2 = m38658e(i11, i12);
        int i13 = 0;
        if (iM38658e2 != 0) {
            int iM38654a = 1 << m38654a(i12);
            while (iM38658e != 0) {
                if (((byte) (iM38658e & 1)) == 1) {
                    i13 ^= iM38658e2;
                }
                iM38658e >>>= 1;
                iM38658e2 <<= 1;
                if (iM38658e2 >= iM38654a) {
                    iM38658e2 ^= i12;
                }
            }
        }
        return i13;
    }

    /* JADX INFO: renamed from: e */
    public static int m38658e(int i10, int i11) {
        if (i11 == 0) {
            System.err.println("Error: to be divided by 0");
            return 0;
        }
        while (m38654a(i10) >= m38654a(i11)) {
            i10 ^= i11 << (m38654a(i10) - m38654a(i11));
        }
        return i10;
    }
}
