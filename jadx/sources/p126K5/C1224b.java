package p126K5;

import java.util.Arrays;

/* JADX INFO: renamed from: K5.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1224b implements Cloneable {

    /* JADX INFO: renamed from: a */
    private final int f3998a;

    /* JADX INFO: renamed from: b */
    private final int f3999b;

    /* JADX INFO: renamed from: c */
    private final int f4000c;

    /* JADX INFO: renamed from: d */
    private final int[] f4001d;

    public C1224b(int i10) {
        this(i10, i10);
    }

    /* JADX INFO: renamed from: a */
    private String m4585a(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(this.f3999b * (this.f3998a + 1));
        for (int i10 = 0; i10 < this.f3999b; i10++) {
            for (int i11 = 0; i11 < this.f3998a; i11++) {
                sb2.append(m4588d(i11, i10) ? str : str2);
            }
            sb2.append(str3);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public void m4586b() {
        int length = this.f4001d.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f4001d[i10] = 0;
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C1224b clone() {
        return new C1224b(this.f3998a, this.f3999b, this.f4000c, (int[]) this.f4001d.clone());
    }

    /* JADX INFO: renamed from: d */
    public boolean m4588d(int i10, int i11) {
        return ((this.f4001d[(i11 * this.f4000c) + (i10 / 32)] >>> (i10 & 31)) & 1) != 0;
    }

    /* JADX INFO: renamed from: e */
    public int m4589e() {
        return this.f3999b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1224b)) {
            return false;
        }
        C1224b c1224b = (C1224b) obj;
        return this.f3998a == c1224b.f3998a && this.f3999b == c1224b.f3999b && this.f4000c == c1224b.f4000c && Arrays.equals(this.f4001d, c1224b.f4001d);
    }

    /* JADX INFO: renamed from: f */
    public int m4590f() {
        return this.f3998a;
    }

    /* JADX INFO: renamed from: h */
    public void m4591h(int i10, int i11) {
        int i12 = (i11 * this.f4000c) + (i10 / 32);
        int[] iArr = this.f4001d;
        iArr[i12] = (1 << (i10 & 31)) | iArr[i12];
    }

    public int hashCode() {
        int i10 = this.f3998a;
        return (((((((i10 * 31) + i10) * 31) + this.f3999b) * 31) + this.f4000c) * 31) + Arrays.hashCode(this.f4001d);
    }

    /* JADX INFO: renamed from: j */
    public void m4592j(int i10, int i11, int i12, int i13) {
        if (i11 < 0 || i10 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i13 <= 0 || i12 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i14 = i12 + i10;
        int i15 = i13 + i11;
        if (i15 > this.f3999b || i14 > this.f3998a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i11 < i15) {
            int i16 = this.f4000c * i11;
            for (int i17 = i10; i17 < i14; i17++) {
                int[] iArr = this.f4001d;
                int i18 = (i17 / 32) + i16;
                iArr[i18] = iArr[i18] | (1 << (i17 & 31));
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: k */
    public String m4593k(String str, String str2) {
        return m4585a(str, str2, "\n");
    }

    public String toString() {
        return m4593k("X ", "  ");
    }

    public C1224b(int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f3998a = i10;
        this.f3999b = i11;
        int i12 = (i10 + 31) / 32;
        this.f4000c = i12;
        this.f4001d = new int[i12 * i11];
    }

    private C1224b(int i10, int i11, int i12, int[] iArr) {
        this.f3998a = i10;
        this.f3999b = i11;
        this.f4000c = i12;
        this.f4001d = iArr;
    }
}
