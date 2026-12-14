package p174O5;

import java.util.Map;
import p090H5.EnumC0865a;
import p090H5.EnumC0867c;
import p090H5.InterfaceC0871g;
import p126K5.C1224b;

/* JADX INFO: renamed from: O5.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1808n implements InterfaceC0871g {
    /* JADX INFO: renamed from: b */
    protected static int m7028b(boolean[] zArr, int i10, int[] iArr, boolean z10) {
        int i11 = 0;
        for (int i12 : iArr) {
            int i13 = 0;
            while (i13 < i12) {
                zArr[i10] = z10;
                i13++;
                i10++;
            }
            i11 += i12;
            z10 = !z10;
        }
        return i11;
    }

    /* JADX INFO: renamed from: e */
    private static C1224b m7029e(boolean[] zArr, int i10, int i11, int i12) {
        int length = zArr.length;
        int i13 = i12 + length;
        int iMax = Math.max(i10, i13);
        int iMax2 = Math.max(1, i11);
        int i14 = iMax / i13;
        int i15 = (iMax - (length * i14)) / 2;
        C1224b c1224b = new C1224b(iMax, iMax2);
        int i16 = 0;
        while (i16 < length) {
            if (zArr[i16]) {
                c1224b.m4592j(i15, 0, i14, iMax2);
            }
            i16++;
            i15 += i14;
        }
        return c1224b;
    }

    @Override // p090H5.InterfaceC0871g
    /* JADX INFO: renamed from: a */
    public C1224b mo3322a(String str, EnumC0865a enumC0865a, int i10, int i11, Map map) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i10 + 'x' + i11);
        }
        int iMo7030d = mo7030d();
        if (map != null) {
            EnumC0867c enumC0867c = EnumC0867c.MARGIN;
            if (map.containsKey(enumC0867c)) {
                iMo7030d = Integer.parseInt(map.get(enumC0867c).toString());
            }
        }
        return m7029e(mo7020c(str), i10, i11, iMo7030d);
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean[] mo7020c(String str);

    /* JADX INFO: renamed from: d */
    public int mo7030d() {
        return 10;
    }
}
