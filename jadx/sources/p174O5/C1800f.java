package p174O5;

import java.util.Map;
import p090H5.EnumC0865a;
import p126K5.C1224b;

/* JADX INFO: renamed from: O5.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1800f extends AbstractC1808n {
    /* JADX INFO: renamed from: f */
    private static void m7023f(int i10, int[] iArr) {
        for (int i11 = 0; i11 < 9; i11++) {
            int i12 = 1;
            if (((1 << (8 - i11)) & i10) != 0) {
                i12 = 2;
            }
            iArr[i11] = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d4  */
    /* JADX INFO: renamed from: g */
    private static String m7024g(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == 0) {
                sb2.append("%U");
            } else if (cCharAt == ' ') {
                sb2.append(cCharAt);
            } else if (cCharAt == '@') {
                sb2.append("%V");
            } else if (cCharAt == '`') {
                sb2.append("%W");
            } else if (cCharAt == '-' || cCharAt == '.') {
                sb2.append(cCharAt);
            } else if (cCharAt <= 26) {
                sb2.append('$');
                sb2.append((char) (cCharAt + '@'));
            } else if (cCharAt < ' ') {
                sb2.append('%');
                sb2.append((char) (cCharAt + '&'));
            } else if (cCharAt <= ',' || cCharAt == '/' || cCharAt == ':') {
                sb2.append('/');
                sb2.append((char) (cCharAt + ' '));
            } else if (cCharAt <= '9') {
                sb2.append(cCharAt);
            } else if (cCharAt <= '?') {
                sb2.append('%');
                sb2.append((char) (cCharAt + 11));
            } else if (cCharAt <= 'Z') {
                sb2.append(cCharAt);
            } else if (cCharAt <= '_') {
                sb2.append('%');
                sb2.append((char) (cCharAt - 16));
            } else if (cCharAt <= 'z') {
                sb2.append('+');
                sb2.append((char) (cCharAt - ' '));
            } else {
                if (cCharAt > 127) {
                    throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + str.charAt(i10) + "'");
                }
                sb2.append('%');
                sb2.append((char) (cCharAt - '+'));
            }
        }
        return sb2.toString();
    }

    @Override // p174O5.AbstractC1808n, p090H5.InterfaceC0871g
    /* JADX INFO: renamed from: a */
    public C1224b mo3322a(String str, EnumC0865a enumC0865a, int i10, int i11, Map map) {
        if (enumC0865a == EnumC0865a.CODE_39) {
            return super.mo3322a(str, enumC0865a, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_39, but got ".concat(String.valueOf(enumC0865a)));
    }

    @Override // p174O5.AbstractC1808n
    /* JADX INFO: renamed from: c */
    public boolean[] mo7020c(String str) {
        int length = str.length();
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
        }
        for (int i10 = 0; i10 < length; i10++) {
            if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i10)) < 0) {
                str = m7024g(str);
                length = str.length();
                if (length <= 80) {
                    break;
                }
                throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length + " (extended full ASCII mode)");
            }
        }
        int[] iArr = new int[9];
        int i11 = length + 25;
        for (int i12 = 0; i12 < length; i12++) {
            m7023f(AbstractC1799e.f6462a["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i12))], iArr);
            for (int i13 = 0; i13 < 9; i13++) {
                i11 += iArr[i13];
            }
        }
        boolean[] zArr = new boolean[i11];
        m7023f(148, iArr);
        int iM7028b = AbstractC1808n.m7028b(zArr, 0, iArr, true);
        int[] iArr2 = {1};
        int iM7028b2 = iM7028b + AbstractC1808n.m7028b(zArr, iM7028b, iArr2, false);
        for (int i14 = 0; i14 < length; i14++) {
            m7023f(AbstractC1799e.f6462a["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i14))], iArr);
            int iM7028b3 = iM7028b2 + AbstractC1808n.m7028b(zArr, iM7028b2, iArr, true);
            iM7028b2 = iM7028b3 + AbstractC1808n.m7028b(zArr, iM7028b3, iArr2, false);
        }
        m7023f(148, iArr);
        AbstractC1808n.m7028b(zArr, iM7028b2, iArr, true);
        return zArr;
    }
}
