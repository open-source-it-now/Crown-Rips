package p126K5;

import java.util.Arrays;

/* JADX INFO: renamed from: K5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1223a implements Cloneable {

    /* JADX INFO: renamed from: a */
    private int[] f3996a;

    /* JADX INFO: renamed from: b */
    private int f3997b;

    public C1223a() {
        this.f3997b = 0;
        this.f3996a = new int[1];
    }

    /* JADX INFO: renamed from: e */
    private void m4574e(int i10) {
        if (i10 > (this.f3996a.length << 5)) {
            int[] iArrM4575k = m4575k(i10);
            int[] iArr = this.f3996a;
            System.arraycopy(iArr, 0, iArrM4575k, 0, iArr.length);
            this.f3996a = iArrM4575k;
        }
    }

    /* JADX INFO: renamed from: k */
    private static int[] m4575k(int i10) {
        return new int[(i10 + 31) / 32];
    }

    /* JADX INFO: renamed from: a */
    public void m4576a(boolean z10) {
        m4574e(this.f3997b + 1);
        if (z10) {
            int[] iArr = this.f3996a;
            int i10 = this.f3997b;
            int i11 = i10 / 32;
            iArr[i11] = (1 << (i10 & 31)) | iArr[i11];
        }
        this.f3997b++;
    }

    /* JADX INFO: renamed from: b */
    public void m4577b(C1223a c1223a) {
        int i10 = c1223a.f3997b;
        m4574e(this.f3997b + i10);
        for (int i11 = 0; i11 < i10; i11++) {
            m4576a(c1223a.m4580f(i11));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m4578c(int i10, int i11) {
        if (i11 < 0 || i11 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        m4574e(this.f3997b + i11);
        while (i11 > 0) {
            boolean z10 = true;
            if (((i10 >> (i11 - 1)) & 1) != 1) {
                z10 = false;
            }
            m4576a(z10);
            i11--;
        }
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C1223a clone() {
        return new C1223a((int[]) this.f3996a.clone(), this.f3997b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1223a)) {
            return false;
        }
        C1223a c1223a = (C1223a) obj;
        return this.f3997b == c1223a.f3997b && Arrays.equals(this.f3996a, c1223a.f3996a);
    }

    /* JADX INFO: renamed from: f */
    public boolean m4580f(int i10) {
        return (this.f3996a[i10 / 32] & (1 << (i10 & 31))) != 0;
    }

    /* JADX INFO: renamed from: h */
    public int m4581h() {
        return this.f3997b;
    }

    public int hashCode() {
        return (this.f3997b * 31) + Arrays.hashCode(this.f3996a);
    }

    /* JADX INFO: renamed from: j */
    public int m4582j() {
        return (this.f3997b + 7) / 8;
    }

    /* JADX INFO: renamed from: l */
    public void m4583l(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = 0;
            for (int i15 = 0; i15 < 8; i15++) {
                if (m4580f(i10)) {
                    i14 |= 1 << (7 - i15);
                }
                i10++;
            }
            bArr[i11 + i13] = (byte) i14;
        }
    }

    /* JADX INFO: renamed from: m */
    public void m4584m(C1223a c1223a) {
        if (this.f3997b != c1223a.f3997b) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i10 = 0;
        while (true) {
            int[] iArr = this.f3996a;
            if (i10 >= iArr.length) {
                return;
            }
            iArr[i10] = iArr[i10] ^ c1223a.f3996a[i10];
            i10++;
        }
    }

    public String toString() {
        int i10 = this.f3997b;
        StringBuilder sb2 = new StringBuilder(i10 + (i10 / 8) + 1);
        for (int i11 = 0; i11 < this.f3997b; i11++) {
            if ((i11 & 7) == 0) {
                sb2.append(' ');
            }
            sb2.append(m4580f(i11) ? 'X' : '.');
        }
        return sb2.toString();
    }

    C1223a(int[] iArr, int i10) {
        this.f3996a = iArr;
        this.f3997b = i10;
    }
}
