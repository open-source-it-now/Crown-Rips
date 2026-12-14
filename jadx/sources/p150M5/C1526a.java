package p150M5;

import android.support.v4.media.session.AbstractC3267b;
import java.util.Map;
import p090H5.EnumC0865a;
import p090H5.EnumC0867c;
import p090H5.InterfaceC0871g;
import p126K5.C1224b;
import p162N5.AbstractC1710i;
import p162N5.AbstractC1711j;
import p162N5.C1706e;
import p162N5.C1712k;
import p162N5.EnumC1713l;
import p234T5.C2368b;

/* JADX INFO: renamed from: M5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1526a implements InterfaceC0871g {
    /* JADX INFO: renamed from: b */
    private static C1224b m5786b(C2368b c2368b, int i10, int i11) {
        C1224b c1224b;
        int iM9246e = c2368b.m9246e();
        int iM9245d = c2368b.m9245d();
        int iMax = Math.max(i10, iM9246e);
        int iMax2 = Math.max(i11, iM9245d);
        int iMin = Math.min(iMax / iM9246e, iMax2 / iM9245d);
        int i12 = (iMax - (iM9246e * iMin)) / 2;
        int i13 = (iMax2 - (iM9245d * iMin)) / 2;
        if (i11 < iM9245d || i10 < iM9246e) {
            c1224b = new C1224b(iM9246e, iM9245d);
            i12 = 0;
            i13 = 0;
        } else {
            c1224b = new C1224b(i10, i11);
        }
        c1224b.m4586b();
        int i14 = 0;
        while (i14 < iM9245d) {
            int i15 = i12;
            int i16 = 0;
            while (i16 < iM9246e) {
                if (c2368b.m9243b(i16, i14) == 1) {
                    c1224b.m4592j(i15, i13, iMin, iMin);
                }
                i16++;
                i15 += iMin;
            }
            i14++;
            i13 += iMin;
        }
        return c1224b;
    }

    /* JADX INFO: renamed from: c */
    private static C1224b m5787c(C1706e c1706e, C1712k c1712k, int i10, int i11) {
        int iM6648h = c1712k.m6648h();
        int iM6647g = c1712k.m6647g();
        C2368b c2368b = new C2368b(c1712k.m6650j(), c1712k.m6649i());
        int i12 = 0;
        for (int i13 = 0; i13 < iM6647g; i13++) {
            if (i13 % c1712k.f5604e == 0) {
                int i14 = 0;
                for (int i15 = 0; i15 < c1712k.m6650j(); i15++) {
                    c2368b.m9248g(i14, i12, i15 % 2 == 0);
                    i14++;
                }
                i12++;
            }
            int i16 = 0;
            for (int i17 = 0; i17 < iM6648h; i17++) {
                if (i17 % c1712k.f5603d == 0) {
                    c2368b.m9248g(i16, i12, true);
                    i16++;
                }
                c2368b.m9248g(i16, i12, c1706e.m6598e(i17, i13));
                int i18 = i16 + 1;
                int i19 = c1712k.f5603d;
                if (i17 % i19 == i19 - 1) {
                    c2368b.m9248g(i18, i12, i13 % 2 == 0);
                    i16 += 2;
                } else {
                    i16 = i18;
                }
            }
            int i20 = i12 + 1;
            int i21 = c1712k.f5604e;
            if (i13 % i21 == i21 - 1) {
                int i22 = 0;
                for (int i23 = 0; i23 < c1712k.m6650j(); i23++) {
                    c2368b.m9248g(i22, i20, true);
                    i22++;
                }
                i12 += 2;
            } else {
                i12 = i20;
            }
        }
        return m5786b(c2368b, i10, i11);
    }

    @Override // p090H5.InterfaceC0871g
    /* JADX INFO: renamed from: a */
    public C1224b mo3322a(String str, EnumC0865a enumC0865a, int i10, int i11, Map map) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (enumC0865a != EnumC0865a.DATA_MATRIX) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got ".concat(String.valueOf(enumC0865a)));
        }
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException("Requested dimensions can't be negative: " + i10 + 'x' + i11);
        }
        EnumC1713l enumC1713l = EnumC1713l.FORCE_NONE;
        if (map != null) {
            EnumC1713l enumC1713l2 = (EnumC1713l) map.get(EnumC0867c.DATA_MATRIX_SHAPE);
            if (enumC1713l2 != null) {
                enumC1713l = enumC1713l2;
            }
            AbstractC3267b.m12643a(map.get(EnumC0867c.MIN_SIZE));
            AbstractC3267b.m12643a(map.get(EnumC0867c.MAX_SIZE));
        }
        String strM6627b = AbstractC1711j.m6627b(str, enumC1713l, null, null);
        C1712k c1712kM6643l = C1712k.m6643l(strM6627b.length(), enumC1713l, null, null, true);
        C1706e c1706e = new C1706e(AbstractC1710i.m6625c(strM6627b, c1712kM6643l), c1712kM6643l.m6648h(), c1712kM6643l.m6647g());
        c1706e.m6599h();
        return m5787c(c1706e, c1712kM6643l, i10, i11);
    }
}
