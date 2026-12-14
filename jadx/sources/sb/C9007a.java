package sb;

import com.facebook.imageutils.JfifUtil;
import java.lang.reflect.Array;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: sb.a */
/* JADX INFO: loaded from: classes.dex */
public class C9007a extends AbstractC9013g {

    /* JADX INFO: renamed from: c */
    private int[][] f33799c;

    /* JADX INFO: renamed from: d */
    private int f33800d;

    public C9007a(int i10, int[][] iArr) {
        int[] iArr2 = iArr[0];
        if (iArr2.length != ((i10 + 31) >> 5)) {
            throw new ArithmeticException("Int array does not match given number of columns.");
        }
        this.f33811b = i10;
        this.f33810a = iArr.length;
        this.f33800d = iArr2.length;
        int i11 = i10 & 31;
        int i12 = i11 == 0 ? -1 : (1 << i11) - 1;
        for (int i13 = 0; i13 < this.f33810a; i13++) {
            int[] iArr3 = iArr[i13];
            int i14 = this.f33800d - 1;
            iArr3[i14] = iArr3[i14] & i12;
        }
        this.f33799c = iArr;
    }

    /* JADX INFO: renamed from: c */
    public byte[] m38613c() {
        int i10 = (this.f33811b + 7) >>> 3;
        int i11 = this.f33810a;
        int i12 = 8;
        byte[] bArr = new byte[(i10 * i11) + 8];
        AbstractC9012f.m38627a(i11, bArr, 0);
        AbstractC9012f.m38627a(this.f33811b, bArr, 4);
        int i13 = this.f33811b;
        int i14 = i13 >>> 5;
        int i15 = i13 & 31;
        for (int i16 = 0; i16 < this.f33810a; i16++) {
            int i17 = 0;
            while (i17 < i14) {
                AbstractC9012f.m38627a(this.f33799c[i16][i17], bArr, i12);
                i17++;
                i12 += 4;
            }
            int i18 = 0;
            while (i18 < i15) {
                bArr[i12] = (byte) ((this.f33799c[i16][i14] >>> i18) & JfifUtil.MARKER_FIRST_BYTE);
                i18 += 8;
                i12++;
            }
        }
        return bArr;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C9007a)) {
            return false;
        }
        C9007a c9007a = (C9007a) obj;
        if (this.f33810a != c9007a.f33810a || this.f33811b != c9007a.f33811b || this.f33800d != c9007a.f33800d) {
            return false;
        }
        for (int i10 = 0; i10 < this.f33810a; i10++) {
            if (!AbstractC9010d.m38625b(this.f33799c[i10], c9007a.f33799c[i10])) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iM39386t = (((this.f33810a * 31) + this.f33811b) * 31) + this.f33800d;
        for (int i10 = 0; i10 < this.f33810a; i10++) {
            iM39386t = (iM39386t * 31) + AbstractC9170a.m39386t(this.f33799c[i10]);
        }
        return iM39386t;
    }

    public String toString() {
        int i10 = this.f33811b & 31;
        int i11 = this.f33800d;
        if (i10 != 0) {
            i11--;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < this.f33810a; i12++) {
            stringBuffer.append(i12 + ": ");
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = this.f33799c[i12][i13];
                for (int i15 = 0; i15 < 32; i15++) {
                    if (((i14 >>> i15) & 1) == 0) {
                        stringBuffer.append('0');
                    } else {
                        stringBuffer.append('1');
                    }
                }
                stringBuffer.append(' ');
            }
            int i16 = this.f33799c[i12][this.f33800d - 1];
            for (int i17 = 0; i17 < i10; i17++) {
                if (((i16 >>> i17) & 1) == 0) {
                    stringBuffer.append('0');
                } else {
                    stringBuffer.append('1');
                }
            }
            stringBuffer.append('\n');
        }
        return stringBuffer.toString();
    }

    public C9007a(C9007a c9007a) {
        this.f33811b = c9007a.m38633a();
        this.f33810a = c9007a.m38634b();
        this.f33800d = c9007a.f33800d;
        this.f33799c = new int[c9007a.f33799c.length][];
        int i10 = 0;
        while (true) {
            int[][] iArr = this.f33799c;
            if (i10 >= iArr.length) {
                return;
            }
            iArr[i10] = AbstractC9010d.m38624a(c9007a.f33799c[i10]);
            i10++;
        }
    }

    public C9007a(byte[] bArr) {
        if (bArr.length < 9) {
            throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
        }
        this.f33810a = AbstractC9012f.m38631e(bArr, 0);
        int iM38631e = AbstractC9012f.m38631e(bArr, 4);
        this.f33811b = iM38631e;
        int i10 = this.f33810a;
        int i11 = ((iM38631e + 7) >>> 3) * i10;
        if (i10 > 0) {
            int i12 = 8;
            if (i11 == bArr.length - 8) {
                int i13 = (iM38631e + 31) >>> 5;
                this.f33800d = i13;
                this.f33799c = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i10, i13);
                int i14 = this.f33811b;
                int i15 = i14 >> 5;
                int i16 = i14 & 31;
                for (int i17 = 0; i17 < this.f33810a; i17++) {
                    int i18 = 0;
                    while (i18 < i15) {
                        this.f33799c[i17][i18] = AbstractC9012f.m38631e(bArr, i12);
                        i18++;
                        i12 += 4;
                    }
                    int i19 = 0;
                    while (i19 < i16) {
                        int[] iArr = this.f33799c[i17];
                        iArr[i15] = ((bArr[i12] & 255) << i19) ^ iArr[i15];
                        i19 += 8;
                        i12++;
                    }
                }
                return;
            }
        }
        throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
    }
}
