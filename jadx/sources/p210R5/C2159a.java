package p210R5;

import java.util.Map;
import p090H5.EnumC0865a;
import p090H5.EnumC0867c;
import p090H5.InterfaceC0871g;
import p126K5.C1224b;
import p222S5.EnumC2305a;
import p234T5.AbstractC2369c;
import p234T5.C2368b;
import p234T5.C2372f;

/* JADX INFO: renamed from: R5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2159a implements InterfaceC0871g {
    /* JADX INFO: renamed from: b */
    private static C1224b m8226b(C2372f c2372f, int i10, int i11, int i12) {
        C2368b c2368bM9299a = c2372f.m9299a();
        if (c2368bM9299a == null) {
            throw new IllegalStateException();
        }
        int iM9246e = c2368bM9299a.m9246e();
        int iM9245d = c2368bM9299a.m9245d();
        int i13 = i12 << 1;
        int i14 = iM9246e + i13;
        int i15 = i13 + iM9245d;
        int iMax = Math.max(i10, i14);
        int iMax2 = Math.max(i11, i15);
        int iMin = Math.min(iMax / i14, iMax2 / i15);
        int i16 = (iMax - (iM9246e * iMin)) / 2;
        int i17 = (iMax2 - (iM9245d * iMin)) / 2;
        C1224b c1224b = new C1224b(iMax, iMax2);
        int i18 = 0;
        while (i18 < iM9245d) {
            int i19 = 0;
            int i20 = i16;
            while (i19 < iM9246e) {
                if (c2368bM9299a.m9243b(i19, i18) == 1) {
                    c1224b.m4592j(i20, i17, iMin, iMin);
                }
                i19++;
                i20 += iMin;
            }
            i18++;
            i17 += iMin;
        }
        return c1224b;
    }

    @Override // p090H5.InterfaceC0871g
    /* JADX INFO: renamed from: a */
    public C1224b mo3322a(String str, EnumC0865a enumC0865a, int i10, int i11, Map map) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (enumC0865a != EnumC0865a.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got ".concat(String.valueOf(enumC0865a)));
        }
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i10 + 'x' + i11);
        }
        EnumC2305a enumC2305aValueOf = EnumC2305a.L;
        int i12 = 4;
        if (map != null) {
            EnumC0867c enumC0867c = EnumC0867c.ERROR_CORRECTION;
            if (map.containsKey(enumC0867c)) {
                enumC2305aValueOf = EnumC2305a.valueOf(map.get(enumC0867c).toString());
            }
            EnumC0867c enumC0867c2 = EnumC0867c.MARGIN;
            if (map.containsKey(enumC0867c2)) {
                i12 = Integer.parseInt(map.get(enumC0867c2).toString());
            }
        }
        return m8226b(AbstractC2369c.m9262n(str, enumC2305aValueOf, map), i10, i11, i12);
    }
}
