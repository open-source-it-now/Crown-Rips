package p174O5;

import p090H5.C0868d;

/* JADX INFO: renamed from: O5.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1810p extends AbstractC1807m {

    /* JADX INFO: renamed from: a */
    static final int[] f6471a = {1, 1, 1};

    /* JADX INFO: renamed from: b */
    static final int[] f6472b = {1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: c */
    static final int[] f6473c = {1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: d */
    static final int[][] f6474d;

    /* JADX INFO: renamed from: e */
    static final int[][] f6475e;

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f6474d = iArr;
        int[][] iArr2 = new int[20][];
        f6475e = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i10 = 10; i10 < 20; i10++) {
            int[] iArr3 = f6474d[i10 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i11 = 0; i11 < iArr3.length; i11++) {
                iArr4[i11] = iArr3[(iArr3.length - i11) - 1];
            }
            f6475e[i10] = iArr4;
        }
    }

    /* JADX INFO: renamed from: a */
    static boolean m7031a(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i10 = length - 1;
        return m7032b(charSequence.subSequence(0, i10)) == Character.digit(charSequence.charAt(i10), 10);
    }

    /* JADX INFO: renamed from: b */
    static int m7032b(CharSequence charSequence) throws C0868d {
        int length = charSequence.length();
        int i10 = 0;
        for (int i11 = length - 1; i11 >= 0; i11 -= 2) {
            int iCharAt = charSequence.charAt(i11) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw C0868d.m3321a();
            }
            i10 += iCharAt;
        }
        int i12 = i10 * 3;
        for (int i13 = length - 2; i13 >= 0; i13 -= 2) {
            int iCharAt2 = charSequence.charAt(i13) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw C0868d.m3321a();
            }
            i12 += iCharAt2;
        }
        return (1000 - i12) % 10;
    }
}
