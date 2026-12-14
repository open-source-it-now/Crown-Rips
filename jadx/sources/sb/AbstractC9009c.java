package sb;

import java.lang.reflect.Array;

/* JADX INFO: renamed from: sb.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9009c {
    /* JADX INFO: renamed from: a */
    public static C9007a m38623a(C9008b c9008b, C9015i c9015i) {
        int iM38618d = c9008b.m38618d();
        int i10 = 1;
        int i11 = 1 << iM38618d;
        int iM38649g = c9015i.m38649g();
        int i12 = 0;
        Class cls = Integer.TYPE;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, iM38649g, i11);
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) cls, iM38649g, i11);
        for (int i13 = 0; i13 < i11; i13++) {
            iArr2[0][i13] = c9008b.m38620f(c9015i.m38647e(i13));
        }
        for (int i14 = 1; i14 < iM38649g; i14++) {
            for (int i15 = 0; i15 < i11; i15++) {
                iArr2[i14][i15] = c9008b.m38622h(iArr2[i14 - 1][i15], i15);
            }
        }
        for (int i16 = 0; i16 < iM38649g; i16++) {
            for (int i17 = i12; i17 < i11; i17++) {
                int i18 = i12;
                while (i18 <= i16) {
                    int[] iArr3 = iArr[i16];
                    iArr3[i17] = c9008b.m38615a(iArr3[i17], c9008b.m38622h(iArr2[i18][i17], c9015i.m38648f((iM38649g + i18) - i16)));
                    i18++;
                    i10 = i10;
                    i12 = i12;
                }
            }
        }
        int i19 = i10;
        int i20 = i12;
        int[] iArr4 = new int[2];
        iArr4[i19] = (i11 + 31) >>> 5;
        iArr4[i20] = iM38649g * iM38618d;
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) cls, iArr4);
        for (int i21 = i20; i21 < i11; i21++) {
            int i22 = i21 >>> 5;
            int i23 = i19 << (i21 & 31);
            for (int i24 = i20; i24 < iM38649g; i24++) {
                int i25 = iArr[i24][i21];
                for (int i26 = i20; i26 < iM38618d; i26++) {
                    if (((i25 >>> i26) & 1) != 0) {
                        int[] iArr6 = iArr5[(((i24 + 1) * iM38618d) - i26) - 1];
                        iArr6[i22] = iArr6[i22] ^ i23;
                    }
                }
            }
        }
        return new C9007a(i11, iArr5);
    }
}
