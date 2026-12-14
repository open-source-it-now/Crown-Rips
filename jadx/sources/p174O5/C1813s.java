package p174O5;

import java.util.Map;
import p090H5.C0868d;
import p090H5.EnumC0865a;
import p126K5.C1224b;

/* JADX INFO: renamed from: O5.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1813s extends AbstractC1811q {
    @Override // p174O5.AbstractC1808n, p090H5.InterfaceC0871g
    /* JADX INFO: renamed from: a */
    public C1224b mo3322a(String str, EnumC0865a enumC0865a, int i10, int i11, Map map) {
        if (enumC0865a == EnumC0865a.UPC_E) {
            return super.mo3322a(str, enumC0865a, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode UPC_E, but got ".concat(String.valueOf(enumC0865a)));
    }

    @Override // p174O5.AbstractC1808n
    /* JADX INFO: renamed from: c */
    public boolean[] mo7020c(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + AbstractC1810p.m7032b(AbstractC1812r.m7033c(str));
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
        int iDigit = Character.digit(str.charAt(0), 10);
        if (iDigit != 0 && iDigit != 1) {
            throw new IllegalArgumentException("Number system must be 0 or 1");
        }
        int i10 = AbstractC1812r.f6477g[iDigit][Character.digit(str.charAt(7), 10)];
        boolean[] zArr = new boolean[51];
        int iM7028b = AbstractC1808n.m7028b(zArr, 0, AbstractC1810p.f6471a, true);
        for (int i11 = 1; i11 <= 6; i11++) {
            int iDigit2 = Character.digit(str.charAt(i11), 10);
            if (((i10 >> (6 - i11)) & 1) == 1) {
                iDigit2 += 10;
            }
            iM7028b += AbstractC1808n.m7028b(zArr, iM7028b, AbstractC1810p.f6475e[iDigit2], false);
        }
        AbstractC1808n.m7028b(zArr, iM7028b, AbstractC1810p.f6473c, false);
        return zArr;
    }
}
