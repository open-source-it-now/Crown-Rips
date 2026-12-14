package p047Da;

import java.util.HashMap;
import java.util.Map;
import p011Aa.AbstractC0089b;
import p575ub.AbstractC9174e;

/* JADX INFO: renamed from: Da.f */
/* JADX INFO: loaded from: classes.dex */
class C0498f {

    /* JADX INFO: renamed from: a */
    private final int f1624a;

    /* JADX INFO: renamed from: b */
    private final int f1625b;

    /* JADX INFO: renamed from: c */
    private final int f1626c;

    /* JADX INFO: renamed from: d */
    private final Map f1627d;

    C0498f(int i10) {
        HashMap map = new HashMap();
        this.f1627d = map;
        if (((-65535) & i10) != 1) {
            throw new IllegalArgumentException();
        }
        this.f1624a = i10;
        int i11 = (i10 + 63) >>> 6;
        this.f1625b = i11;
        this.f1626c = i11 * 2;
        m2004b(map, i10);
    }

    /* JADX INFO: renamed from: a */
    private static int m2003a(int i10, int i11, int i12) {
        int i13 = 1;
        while (i12 >= 32) {
            i13 = (int) ((((4294967295L & ((long) (i11 * i13))) * ((long) i10)) + ((long) i13)) >>> 32);
            i12 -= 32;
        }
        if (i12 <= 0) {
            return i13;
        }
        return (int) ((((4294967295L & ((long) ((i11 * i13) & ((-1) >>> (-i12))))) * ((long) i10)) + ((long) i13)) >>> i12);
    }

    /* JADX INFO: renamed from: b */
    private static void m2004b(Map map, int i10) {
        int i11;
        int i12 = i10 - 2;
        int iM39390a = 32 - AbstractC9174e.m39390a(i12);
        int iM356a = AbstractC0089b.m356a(-i10);
        for (int i13 = 1; i13 < iM39390a; i13++) {
            int i14 = 1 << (i13 - 1);
            if (i14 >= 64 && !map.containsKey(AbstractC9174e.m39391b(i14))) {
                map.put(AbstractC9174e.m39391b(i14), AbstractC9174e.m39391b(m2003a(i10, iM356a, i14)));
            }
            int i15 = 1 << i13;
            if ((i12 & i15) != 0 && (i11 = (i15 - 1) & i12) >= 64 && !map.containsKey(AbstractC9174e.m39391b(i11))) {
                map.put(AbstractC9174e.m39391b(i11), AbstractC9174e.m39391b(m2003a(i10, iM356a, i11)));
            }
        }
    }
}
