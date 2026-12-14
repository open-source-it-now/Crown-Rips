package p174O5;

import java.util.Map;
import p090H5.EnumC0865a;
import p126K5.C1224b;

/* JADX INFO: renamed from: O5.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1806l extends AbstractC1808n {

    /* JADX INFO: renamed from: a */
    private static final int[] f6467a = {1, 1, 1, 1};

    /* JADX INFO: renamed from: b */
    private static final int[] f6468b = {3, 1, 1};

    /* JADX INFO: renamed from: c */
    private static final int[][] f6469c = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    @Override // p174O5.AbstractC1808n, p090H5.InterfaceC0871g
    /* JADX INFO: renamed from: a */
    public C1224b mo3322a(String str, EnumC0865a enumC0865a, int i10, int i11, Map map) {
        if (enumC0865a == EnumC0865a.ITF) {
            return super.mo3322a(str, enumC0865a, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode ITF, but got ".concat(String.valueOf(enumC0865a)));
    }

    @Override // p174O5.AbstractC1808n
    /* JADX INFO: renamed from: c */
    public boolean[] mo7020c(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("The length of the input should be even");
        }
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
        }
        boolean[] zArr = new boolean[(length * 9) + 9];
        int iM7028b = AbstractC1808n.m7028b(zArr, 0, f6467a, true);
        for (int i10 = 0; i10 < length; i10 += 2) {
            int iDigit = Character.digit(str.charAt(i10), 10);
            int iDigit2 = Character.digit(str.charAt(i10 + 1), 10);
            int[] iArr = new int[10];
            for (int i11 = 0; i11 < 5; i11++) {
                int i12 = i11 * 2;
                int[][] iArr2 = f6469c;
                iArr[i12] = iArr2[iDigit][i11];
                iArr[i12 + 1] = iArr2[iDigit2][i11];
            }
            iM7028b += AbstractC1808n.m7028b(zArr, iM7028b, iArr, true);
        }
        AbstractC1808n.m7028b(zArr, iM7028b, f6468b, true);
        return zArr;
    }
}
