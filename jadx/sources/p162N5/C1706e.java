package p162N5;

import java.util.Arrays;

/* JADX INFO: renamed from: N5.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1706e {

    /* JADX INFO: renamed from: a */
    private final CharSequence f5583a;

    /* JADX INFO: renamed from: b */
    private final int f5584b;

    /* JADX INFO: renamed from: c */
    private final int f5585c;

    /* JADX INFO: renamed from: d */
    private final byte[] f5586d;

    public C1706e(CharSequence charSequence, int i10, int i11) {
        this.f5583a = charSequence;
        this.f5585c = i10;
        this.f5584b = i11;
        byte[] bArr = new byte[i10 * i11];
        this.f5586d = bArr;
        Arrays.fill(bArr, (byte) -1);
    }

    /* JADX INFO: renamed from: a */
    private void m6590a(int i10) {
        m6595g(this.f5584b - 1, 0, i10, 1);
        m6595g(this.f5584b - 1, 1, i10, 2);
        m6595g(this.f5584b - 1, 2, i10, 3);
        m6595g(0, this.f5585c - 2, i10, 4);
        m6595g(0, this.f5585c - 1, i10, 5);
        m6595g(1, this.f5585c - 1, i10, 6);
        m6595g(2, this.f5585c - 1, i10, 7);
        m6595g(3, this.f5585c - 1, i10, 8);
    }

    /* JADX INFO: renamed from: b */
    private void m6591b(int i10) {
        m6595g(this.f5584b - 3, 0, i10, 1);
        m6595g(this.f5584b - 2, 0, i10, 2);
        m6595g(this.f5584b - 1, 0, i10, 3);
        m6595g(0, this.f5585c - 4, i10, 4);
        m6595g(0, this.f5585c - 3, i10, 5);
        m6595g(0, this.f5585c - 2, i10, 6);
        m6595g(0, this.f5585c - 1, i10, 7);
        m6595g(1, this.f5585c - 1, i10, 8);
    }

    /* JADX INFO: renamed from: c */
    private void m6592c(int i10) {
        m6595g(this.f5584b - 3, 0, i10, 1);
        m6595g(this.f5584b - 2, 0, i10, 2);
        m6595g(this.f5584b - 1, 0, i10, 3);
        m6595g(0, this.f5585c - 2, i10, 4);
        m6595g(0, this.f5585c - 1, i10, 5);
        m6595g(1, this.f5585c - 1, i10, 6);
        m6595g(2, this.f5585c - 1, i10, 7);
        m6595g(3, this.f5585c - 1, i10, 8);
    }

    /* JADX INFO: renamed from: d */
    private void m6593d(int i10) {
        m6595g(this.f5584b - 1, 0, i10, 1);
        m6595g(this.f5584b - 1, this.f5585c - 1, i10, 2);
        m6595g(0, this.f5585c - 3, i10, 3);
        m6595g(0, this.f5585c - 2, i10, 4);
        m6595g(0, this.f5585c - 1, i10, 5);
        m6595g(1, this.f5585c - 3, i10, 6);
        m6595g(1, this.f5585c - 2, i10, 7);
        m6595g(1, this.f5585c - 1, i10, 8);
    }

    /* JADX INFO: renamed from: f */
    private boolean m6594f(int i10, int i11) {
        return this.f5586d[(i11 * this.f5585c) + i10] >= 0;
    }

    /* JADX INFO: renamed from: g */
    private void m6595g(int i10, int i11, int i12, int i13) {
        if (i10 < 0) {
            int i14 = this.f5584b;
            i10 += i14;
            i11 += 4 - ((i14 + 4) % 8);
        }
        if (i11 < 0) {
            int i15 = this.f5585c;
            i11 += i15;
            i10 += 4 - ((i15 + 4) % 8);
        }
        m6596i(i11, i10, (this.f5583a.charAt(i12) & (1 << (8 - i13))) != 0);
    }

    /* JADX INFO: renamed from: i */
    private void m6596i(int i10, int i11, boolean z10) {
        this.f5586d[(i11 * this.f5585c) + i10] = z10 ? (byte) 1 : (byte) 0;
    }

    /* JADX INFO: renamed from: j */
    private void m6597j(int i10, int i11, int i12) {
        int i13 = i10 - 2;
        int i14 = i11 - 2;
        m6595g(i13, i14, i12, 1);
        int i15 = i11 - 1;
        m6595g(i13, i15, i12, 2);
        int i16 = i10 - 1;
        m6595g(i16, i14, i12, 3);
        m6595g(i16, i15, i12, 4);
        m6595g(i16, i11, i12, 5);
        m6595g(i10, i14, i12, 6);
        m6595g(i10, i15, i12, 7);
        m6595g(i10, i11, i12, 8);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m6598e(int i10, int i11) {
        return this.f5586d[(i11 * this.f5585c) + i10] == 1;
    }

    /* JADX INFO: renamed from: h */
    public final void m6599h() {
        int i10;
        int i11;
        int i12 = 0;
        int i13 = 0;
        int i14 = 4;
        while (true) {
            if (i14 == this.f5584b && i12 == 0) {
                m6590a(i13);
                i13++;
            }
            if (i14 == this.f5584b - 2 && i12 == 0 && this.f5585c % 4 != 0) {
                m6591b(i13);
                i13++;
            }
            if (i14 == this.f5584b - 2 && i12 == 0 && this.f5585c % 8 == 4) {
                m6592c(i13);
                i13++;
            }
            if (i14 == this.f5584b + 4 && i12 == 2 && this.f5585c % 8 == 0) {
                m6593d(i13);
                i13++;
            }
            while (true) {
                if (i14 < this.f5584b && i12 >= 0 && !m6594f(i12, i14)) {
                    m6597j(i14, i12, i13);
                    i13++;
                }
                int i15 = i14 - 2;
                int i16 = i12 + 2;
                if (i15 < 0 || i16 >= this.f5585c) {
                    break;
                }
                i14 = i15;
                i12 = i16;
            }
            int i17 = i14 - 1;
            int i18 = i12 + 5;
            while (true) {
                if (i17 >= 0 && i18 < this.f5585c && !m6594f(i18, i17)) {
                    m6597j(i17, i18, i13);
                    i13++;
                }
                int i19 = i17 + 2;
                int i20 = i18 - 2;
                i10 = this.f5584b;
                if (i19 >= i10 || i20 < 0) {
                    break;
                }
                i17 = i19;
                i18 = i20;
            }
            i14 = i17 + 5;
            i12 = i18 - 1;
            if (i14 >= i10 && i12 >= (i11 = this.f5585c)) {
                break;
            }
        }
        if (m6594f(i11 - 1, i10 - 1)) {
            return;
        }
        m6596i(this.f5585c - 1, this.f5584b - 1, true);
        m6596i(this.f5585c - 2, this.f5584b - 2, true);
    }
}
