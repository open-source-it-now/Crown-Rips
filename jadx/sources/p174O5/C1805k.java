package p174O5;

import java.util.Map;
import p090H5.C0868d;
import p090H5.EnumC0865a;
import p126K5.C1224b;

/* JADX INFO: renamed from: O5.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1805k extends AbstractC1811q {
    @Override // p174O5.AbstractC1808n, p090H5.InterfaceC0871g
    /* JADX INFO: renamed from: a */
    public C1224b mo3322a(String str, EnumC0865a enumC0865a, int i10, int i11, Map map) {
        if (enumC0865a == EnumC0865a.EAN_8) {
            return super.mo3322a(str, enumC0865a, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_8, but got ".concat(String.valueOf(enumC0865a)));
    }

    @Override // p174O5.AbstractC1808n
    /* JADX INFO: renamed from: c */
    public boolean[] mo7020c(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + AbstractC1810p.m7032b(str);
            } catch (C0868d e10) {
                throw new IllegalArgumentException(e10);
            }
        } else {
            if (length != 8) {
                throw new IllegalArgumentException("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length)));
            }
            try {
                if (!AbstractC1810p.m7031a(str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (C0868d unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        }
        boolean[] zArr = new boolean[67];
        int iM7028b = AbstractC1808n.m7028b(zArr, 0, AbstractC1810p.f6471a, true);
        for (int i10 = 0; i10 <= 3; i10++) {
            iM7028b += AbstractC1808n.m7028b(zArr, iM7028b, AbstractC1810p.f6474d[Character.digit(str.charAt(i10), 10)], false);
        }
        int iM7028b2 = iM7028b + AbstractC1808n.m7028b(zArr, iM7028b, AbstractC1810p.f6472b, false);
        for (int i11 = 4; i11 <= 7; i11++) {
            iM7028b2 += AbstractC1808n.m7028b(zArr, iM7028b2, AbstractC1810p.f6474d[Character.digit(str.charAt(i11), 10)], true);
        }
        AbstractC1808n.m7028b(zArr, iM7028b2, AbstractC1810p.f6471a, true);
        return zArr;
    }
}
