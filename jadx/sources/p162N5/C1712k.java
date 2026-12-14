package p162N5;

import com.facebook.imageutils.JfifUtil;
import p090H5.AbstractC0866b;

/* JADX INFO: renamed from: N5.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1712k {

    /* JADX INFO: renamed from: i */
    static final C1712k[] f5598i;

    /* JADX INFO: renamed from: j */
    private static C1712k[] f5599j;

    /* JADX INFO: renamed from: a */
    private final boolean f5600a;

    /* JADX INFO: renamed from: b */
    private final int f5601b;

    /* JADX INFO: renamed from: c */
    private final int f5602c;

    /* JADX INFO: renamed from: d */
    public final int f5603d;

    /* JADX INFO: renamed from: e */
    public final int f5604e;

    /* JADX INFO: renamed from: f */
    private final int f5605f;

    /* JADX INFO: renamed from: g */
    private final int f5606g;

    /* JADX INFO: renamed from: h */
    private final int f5607h;

    static {
        C1712k[] c1712kArr = {new C1712k(false, 3, 5, 8, 8, 1), new C1712k(false, 5, 7, 10, 10, 1), new C1712k(true, 5, 7, 16, 6, 1), new C1712k(false, 8, 10, 12, 12, 1), new C1712k(true, 10, 11, 14, 6, 2), new C1712k(false, 12, 12, 14, 14, 1), new C1712k(true, 16, 14, 24, 10, 1), new C1712k(false, 18, 14, 16, 16, 1), new C1712k(false, 22, 18, 18, 18, 1), new C1712k(true, 22, 18, 16, 10, 2), new C1712k(false, 30, 20, 20, 20, 1), new C1712k(true, 32, 24, 16, 14, 2), new C1712k(false, 36, 24, 22, 22, 1), new C1712k(false, 44, 28, 24, 24, 1), new C1712k(true, 49, 28, 22, 14, 2), new C1712k(false, 62, 36, 14, 14, 4), new C1712k(false, 86, 42, 16, 16, 4), new C1712k(false, 114, 48, 18, 18, 4), new C1712k(false, 144, 56, 20, 20, 4), new C1712k(false, 174, 68, 22, 22, 4), new C1712k(false, 204, 84, 24, 24, 4, 102, 42), new C1712k(false, 280, 112, 14, 14, 16, 140, 56), new C1712k(false, 368, 144, 16, 16, 16, 92, 36), new C1712k(false, 456, JfifUtil.MARKER_SOFn, 18, 18, 16, 114, 48), new C1712k(false, 576, 224, 20, 20, 16, 144, 56), new C1712k(false, 696, 272, 22, 22, 16, 174, 68), new C1712k(false, 816, 336, 24, 24, 16, 136, 56), new C1712k(false, 1050, 408, 18, 18, 36, 175, 68), new C1712k(false, 1304, 496, 20, 20, 36, 163, 62), new C1705d()};
        f5598i = c1712kArr;
        f5599j = c1712kArr;
    }

    public C1712k(boolean z10, int i10, int i11, int i12, int i13, int i14) {
        this(z10, i10, i11, i12, i13, i14, i10, i11);
    }

    /* JADX INFO: renamed from: e */
    private int m6641e() {
        int i10 = this.f5605f;
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2 && i10 != 4) {
                if (i10 == 16) {
                    return 4;
                }
                if (i10 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: k */
    private int m6642k() {
        int i10 = this.f5605f;
        if (i10 == 1 || i10 == 2) {
            return 1;
        }
        if (i10 == 4) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    /* JADX INFO: renamed from: l */
    public static C1712k m6643l(int i10, EnumC1713l enumC1713l, AbstractC0866b abstractC0866b, AbstractC0866b abstractC0866b2, boolean z10) {
        for (C1712k c1712k : f5599j) {
            if (!(enumC1713l == EnumC1713l.FORCE_SQUARE && c1712k.f5600a) && ((enumC1713l != EnumC1713l.FORCE_RECTANGLE || c1712k.f5600a) && i10 <= c1712k.f5601b)) {
                return c1712k;
            }
        }
        if (z10) {
            throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i10)));
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final int m6644a() {
        return this.f5601b;
    }

    /* JADX INFO: renamed from: b */
    public int mo6588b(int i10) {
        return this.f5606g;
    }

    /* JADX INFO: renamed from: c */
    public final int m6645c() {
        return this.f5602c;
    }

    /* JADX INFO: renamed from: d */
    public final int m6646d(int i10) {
        return this.f5607h;
    }

    /* JADX INFO: renamed from: f */
    public int mo6589f() {
        return this.f5601b / this.f5606g;
    }

    /* JADX INFO: renamed from: g */
    public final int m6647g() {
        return m6642k() * this.f5604e;
    }

    /* JADX INFO: renamed from: h */
    public final int m6648h() {
        return m6641e() * this.f5603d;
    }

    /* JADX INFO: renamed from: i */
    public final int m6649i() {
        return m6647g() + (m6642k() << 1);
    }

    /* JADX INFO: renamed from: j */
    public final int m6650j() {
        return m6648h() + (m6641e() << 1);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f5600a ? "Rectangular Symbol:" : "Square Symbol:");
        sb2.append(" data region ");
        sb2.append(this.f5603d);
        sb2.append('x');
        sb2.append(this.f5604e);
        sb2.append(", symbol size ");
        sb2.append(m6650j());
        sb2.append('x');
        sb2.append(m6649i());
        sb2.append(", symbol data size ");
        sb2.append(m6648h());
        sb2.append('x');
        sb2.append(m6647g());
        sb2.append(", codewords ");
        sb2.append(this.f5601b);
        sb2.append('+');
        sb2.append(this.f5602c);
        return sb2.toString();
    }

    C1712k(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f5600a = z10;
        this.f5601b = i10;
        this.f5602c = i11;
        this.f5603d = i12;
        this.f5604e = i13;
        this.f5605f = i14;
        this.f5606g = i15;
        this.f5607h = i16;
    }
}
