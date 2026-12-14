package sb;

/* JADX INFO: renamed from: sb.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9010d {
    /* JADX INFO: renamed from: a */
    public static int[] m38624a(int[] iArr) {
        int[] iArr2 = new int[iArr.length];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m38625b(int[] iArr, int[] iArr2) {
        if (iArr.length != iArr2.length) {
            return false;
        }
        boolean z10 = true;
        for (int length = iArr.length - 1; length >= 0; length--) {
            z10 &= iArr[length] == iArr2[length];
        }
        return z10;
    }
}
