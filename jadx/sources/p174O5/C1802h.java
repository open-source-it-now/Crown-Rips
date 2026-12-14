package p174O5;

import java.util.Map;
import p090H5.EnumC0865a;
import p126K5.C1224b;

/* JADX INFO: renamed from: O5.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1802h extends AbstractC1808n {
    /* JADX INFO: renamed from: f */
    private static int m7025f(boolean[] zArr, int i10, int[] iArr) {
        int length = iArr.length;
        int i11 = 0;
        while (i11 < length) {
            int i12 = i10 + 1;
            zArr[i10] = iArr[i11] != 0;
            i11++;
            i10 = i12;
        }
        return 9;
    }

    /* JADX INFO: renamed from: g */
    private static int m7026g(String str, int i10) {
        int iIndexOf = 0;
        int i11 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i11;
            i11++;
            if (i11 > i10) {
                i11 = 1;
            }
        }
        return iIndexOf % 47;
    }

    /* JADX INFO: renamed from: h */
    private static void m7027h(int i10, int[] iArr) {
        for (int i11 = 0; i11 < 9; i11++) {
            int i12 = 1;
            if (((1 << (8 - i11)) & i10) == 0) {
                i12 = 0;
            }
            iArr[i11] = i12;
        }
    }

    @Override // p174O5.AbstractC1808n, p090H5.InterfaceC0871g
    /* JADX INFO: renamed from: a */
    public C1224b mo3322a(String str, EnumC0865a enumC0865a, int i10, int i11, Map map) {
        if (enumC0865a == EnumC0865a.CODE_93) {
            return super.mo3322a(str, enumC0865a, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_93, but got ".concat(String.valueOf(enumC0865a)));
    }

    @Override // p174O5.AbstractC1808n
    /* JADX INFO: renamed from: c */
    public boolean[] mo7020c(String str) {
        int length = str.length();
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
        }
        int[] iArr = new int[9];
        int length2 = ((str.length() + 4) * 9) + 1;
        m7027h(AbstractC1801g.f6464b[47], iArr);
        boolean[] zArr = new boolean[length2];
        int iM7025f = m7025f(zArr, 0, iArr);
        for (int i10 = 0; i10 < length; i10++) {
            m7027h(AbstractC1801g.f6464b["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(i10))], iArr);
            iM7025f += m7025f(zArr, iM7025f, iArr);
        }
        int iM7026g = m7026g(str, 20);
        int[] iArr2 = AbstractC1801g.f6464b;
        m7027h(iArr2[iM7026g], iArr);
        int iM7025f2 = iM7025f + m7025f(zArr, iM7025f, iArr);
        m7027h(iArr2[m7026g(str + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(iM7026g), 15)], iArr);
        int iM7025f3 = iM7025f2 + m7025f(zArr, iM7025f2, iArr);
        m7027h(iArr2[47], iArr);
        zArr[iM7025f3 + m7025f(zArr, iM7025f3, iArr)] = true;
        return zArr;
    }
}
