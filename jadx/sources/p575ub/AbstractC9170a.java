package p575ub;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: ub.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9170a {

    /* JADX INFO: renamed from: ub.a$a */
    public static class a implements Iterator {

        /* JADX INFO: renamed from: a */
        private final Object[] f34412a;

        /* JADX INFO: renamed from: b */
        private int f34413b = 0;

        public a(Object[] objArr) {
            this.f34412a = objArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f34413b < this.f34412a.length;
        }

        @Override // java.util.Iterator
        public Object next() {
            int i10 = this.f34413b;
            Object[] objArr = this.f34412a;
            if (i10 != objArr.length) {
                this.f34413b = i10 + 1;
                return objArr[i10];
            }
            throw new NoSuchElementException("Out of elements: " + this.f34413b);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Cannot remove element from an Array.");
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m39367a(byte[] bArr, byte b10) {
        if (bArr == null) {
            return new byte[]{b10};
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        bArr2[length] = b10;
        return bArr2;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m39368b(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13) {
        int i14 = i11 - i10;
        if (i14 != i13 - i12) {
            return false;
        }
        for (int i15 = 0; i15 < i14; i15++) {
            if (bArr[i10 + i15] != bArr2[i12 + i15]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m39369c(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m39370d(char[] cArr, char[] cArr2) {
        return Arrays.equals(cArr, cArr2);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m39371e(short[] sArr, short[] sArr2) {
        return Arrays.equals(sArr, sArr2);
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m39372f(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    /* JADX INFO: renamed from: g */
    public static short[] m39373g(short[] sArr) {
        if (sArr == null) {
            return null;
        }
        return (short[]) sArr.clone();
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m39374h(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return m39372f(bArr2);
        }
        if (bArr2 == null) {
            return m39372f(bArr);
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    /* JADX INFO: renamed from: i */
    public static byte[] m39375i(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            return m39374h(bArr2, bArr3);
        }
        if (bArr2 == null) {
            return m39374h(bArr, bArr3);
        }
        if (bArr3 == null) {
            return m39374h(bArr, bArr2);
        }
        byte[] bArr4 = new byte[bArr.length + bArr2.length + bArr3.length];
        System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr4, length, bArr2.length);
        System.arraycopy(bArr3, 0, bArr4, length + bArr2.length, bArr3.length);
        return bArr4;
    }

    /* JADX INFO: renamed from: j */
    public static byte[] m39376j(byte[][] bArr) {
        int length = 0;
        for (int i10 = 0; i10 != bArr.length; i10++) {
            length += bArr[i10].length;
        }
        byte[] bArr2 = new byte[length];
        int length2 = 0;
        for (int i11 = 0; i11 != bArr.length; i11++) {
            byte[] bArr3 = bArr[i11];
            System.arraycopy(bArr3, 0, bArr2, length2, bArr3.length);
            length2 += bArr[i11].length;
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m39377k(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null) {
            if (bArr == bArr2) {
                return true;
            }
            int length = bArr.length < bArr2.length ? bArr.length : bArr2.length;
            int length2 = bArr.length ^ bArr2.length;
            for (int i10 = 0; i10 != length; i10++) {
                length2 |= bArr[i10] ^ bArr2[i10];
            }
            while (length < bArr2.length) {
                byte b10 = bArr2[length];
                length2 |= b10 ^ (~b10);
                length++;
            }
            if (length2 == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static byte[] m39378l(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i10));
        return bArr2;
    }

    /* JADX INFO: renamed from: m */
    public static byte[] m39379m(byte[] bArr, int i10, int i11) {
        int iM39382p = m39382p(i10, i11);
        byte[] bArr2 = new byte[iM39382p];
        System.arraycopy(bArr, i10, bArr2, 0, Math.min(bArr.length - i10, iM39382p));
        return bArr2;
    }

    /* JADX INFO: renamed from: n */
    public static int[] m39380n(int[] iArr, int i10, int i11) {
        int iM39382p = m39382p(i10, i11);
        int[] iArr2 = new int[iM39382p];
        System.arraycopy(iArr, i10, iArr2, 0, Math.min(iArr.length - i10, iM39382p));
        return iArr2;
    }

    /* JADX INFO: renamed from: o */
    public static void m39381o(byte[] bArr, byte b10) {
        Arrays.fill(bArr, b10);
    }

    /* JADX INFO: renamed from: p */
    private static int m39382p(int i10, int i11) {
        int i12 = i11 - i10;
        if (i12 >= 0) {
            return i12;
        }
        throw new IllegalArgumentException(i10 + " > " + i11);
    }

    /* JADX INFO: renamed from: q */
    public static int m39383q(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int length = bArr.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i10;
            }
            i10 = (i10 * 257) ^ bArr[length];
        }
    }

    /* JADX INFO: renamed from: r */
    public static int m39384r(byte[] bArr, int i10, int i11) {
        if (bArr == null) {
            return 0;
        }
        int i12 = i11 + 1;
        while (true) {
            i11--;
            if (i11 < 0) {
                return i12;
            }
            i12 = (i12 * 257) ^ bArr[i10 + i11];
        }
    }

    /* JADX INFO: renamed from: s */
    public static int m39385s(char[] cArr) {
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i10;
            }
            i10 = (i10 * 257) ^ cArr[length];
        }
    }

    /* JADX INFO: renamed from: t */
    public static int m39386t(int[] iArr) {
        if (iArr == null) {
            return 0;
        }
        int length = iArr.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i10;
            }
            i10 = (i10 * 257) ^ iArr[length];
        }
    }

    /* JADX INFO: renamed from: u */
    public static int m39387u(short[] sArr) {
        if (sArr == null) {
            return 0;
        }
        int length = sArr.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i10;
            }
            i10 = (i10 * 257) ^ (sArr[length] & 255);
        }
    }

    /* JADX INFO: renamed from: v */
    public static byte[] m39388v(byte[] bArr, byte b10) {
        if (bArr == null) {
            return new byte[]{b10};
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, 0, bArr2, 1, length);
        bArr2[0] = b10;
        return bArr2;
    }
}
