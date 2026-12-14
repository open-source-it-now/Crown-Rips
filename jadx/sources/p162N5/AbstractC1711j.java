package p162N5;

import com.google.android.gms.common.api.Api;
import java.util.Arrays;
import p090H5.AbstractC0866b;

/* JADX INFO: renamed from: N5.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1711j {
    /* JADX INFO: renamed from: a */
    public static int m6626a(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        int i11 = 0;
        if (i10 < length) {
            char cCharAt = charSequence.charAt(i10);
            while (m6631f(cCharAt) && i10 < length) {
                i11++;
                i10++;
                if (i10 < length) {
                    cCharAt = charSequence.charAt(i10);
                }
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public static String m6627b(String str, EnumC1713l enumC1713l, AbstractC0866b abstractC0866b, AbstractC0866b abstractC0866b2) {
        int iM6609e = 0;
        InterfaceC1708g[] interfaceC1708gArr = {new C1702a(), new C1704c(), new C1714m(), new C1715n(), new C1707f(), new C1703b()};
        C1709h c1709h = new C1709h(str);
        c1709h.m6617n(enumC1713l);
        c1709h.m6615l(abstractC0866b, abstractC0866b2);
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            c1709h.m6621r((char) 236);
            c1709h.m6616m(2);
            c1709h.f5590d += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            c1709h.m6621r((char) 237);
            c1709h.m6616m(2);
            c1709h.f5590d += 7;
        }
        while (c1709h.m6612i()) {
            interfaceC1708gArr[iM6609e].mo6578a(c1709h);
            if (c1709h.m6609e() >= 0) {
                iM6609e = c1709h.m6609e();
                c1709h.m6613j();
            }
        }
        int iM6605a = c1709h.m6605a();
        c1709h.m6619p();
        int iM6644a = c1709h.m6611g().m6644a();
        if (iM6605a < iM6644a && iM6609e != 0 && iM6609e != 5 && iM6609e != 4) {
            c1709h.m6621r((char) 254);
        }
        StringBuilder sbM6606b = c1709h.m6606b();
        if (sbM6606b.length() < iM6644a) {
            sbM6606b.append((char) 129);
        }
        while (sbM6606b.length() < iM6644a) {
            sbM6606b.append(m6640o((char) 129, sbM6606b.length() + 1));
        }
        return c1709h.m6606b().toString();
    }

    /* JADX INFO: renamed from: c */
    private static int m6628c(float[] fArr, int[] iArr, int i10, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        for (int i11 = 0; i11 < 6; i11++) {
            int iCeil = (int) Math.ceil(fArr[i11]);
            iArr[i11] = iCeil;
            if (i10 > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i10 = iCeil;
            }
            if (i10 == iCeil) {
                bArr[i11] = (byte) (bArr[i11] + 1);
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: d */
    private static int m6629d(byte[] bArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 6; i11++) {
            i10 += bArr[i11];
        }
        return i10;
    }

    /* JADX INFO: renamed from: e */
    static void m6630e(char c10) {
        String hexString = Integer.toHexString(c10);
        throw new IllegalArgumentException("Illegal character: " + c10 + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }

    /* JADX INFO: renamed from: f */
    static boolean m6631f(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    /* JADX INFO: renamed from: g */
    static boolean m6632g(char c10) {
        return c10 >= 128 && c10 <= 255;
    }

    /* JADX INFO: renamed from: h */
    private static boolean m6633h(char c10) {
        if (c10 == ' ') {
            return true;
        }
        if (c10 < '0' || c10 > '9') {
            return c10 >= 'A' && c10 <= 'Z';
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    private static boolean m6634i(char c10) {
        return c10 >= ' ' && c10 <= '^';
    }

    /* JADX INFO: renamed from: j */
    private static boolean m6635j(char c10) {
        if (c10 == ' ') {
            return true;
        }
        if (c10 < '0' || c10 > '9') {
            return c10 >= 'a' && c10 <= 'z';
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    private static boolean m6636k(char c10) {
        if (m6638m(c10) || c10 == ' ') {
            return true;
        }
        if (c10 < '0' || c10 > '9') {
            return c10 >= 'A' && c10 <= 'Z';
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    private static boolean m6637l(char c10) {
        return false;
    }

    /* JADX INFO: renamed from: m */
    private static boolean m6638m(char c10) {
        return c10 == '\r' || c10 == '*' || c10 == '>';
    }

    /* JADX INFO: renamed from: n */
    static int m6639n(CharSequence charSequence, int i10, int i11) {
        float[] fArr;
        float f10;
        if (i10 >= charSequence.length()) {
            return i11;
        }
        float f11 = 2.0f;
        float f12 = 1.0f;
        int i12 = 5;
        if (i11 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[6];
            fArr[0] = 1.0f;
            fArr[1] = 2.0f;
            fArr[2] = 2.0f;
            fArr[3] = 2.0f;
            fArr[4] = 2.0f;
            fArr[5] = 2.25f;
            fArr[i11] = 0.0f;
        }
        int i13 = 0;
        while (true) {
            int i14 = i10 + i13;
            if (i14 == charSequence.length()) {
                byte[] bArr = new byte[6];
                int[] iArr = new int[6];
                int iM6628c = m6628c(fArr, iArr, Api.BaseClientBuilder.API_PRIORITY_OTHER, bArr);
                int iM6629d = m6629d(bArr);
                if (iArr[0] == iM6628c) {
                    return 0;
                }
                if (iM6629d == 1 && bArr[i12] > 0) {
                    return i12;
                }
                if (iM6629d == 1 && bArr[4] > 0) {
                    return 4;
                }
                if (iM6629d != 1 || bArr[2] <= 0) {
                    return (iM6629d != 1 || bArr[3] <= 0) ? 1 : 3;
                }
                return 2;
            }
            char cCharAt = charSequence.charAt(i14);
            i13++;
            if (m6631f(cCharAt)) {
                fArr[0] = fArr[0] + 0.5f;
                f10 = f12;
            } else if (m6632g(cCharAt)) {
                f10 = f12;
                float fCeil = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil;
                fArr[0] = fCeil + f11;
            } else {
                f10 = f12;
                float fCeil2 = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil2;
                fArr[0] = fCeil2 + f10;
            }
            if (m6633h(cCharAt)) {
                fArr[1] = fArr[1] + 0.6666667f;
            } else if (m6632g(cCharAt)) {
                fArr[1] = fArr[1] + 2.6666667f;
            } else {
                fArr[1] = fArr[1] + 1.3333334f;
            }
            if (m6635j(cCharAt)) {
                fArr[2] = fArr[2] + 0.6666667f;
            } else if (m6632g(cCharAt)) {
                fArr[2] = fArr[2] + 2.6666667f;
            } else {
                fArr[2] = fArr[2] + 1.3333334f;
            }
            if (m6636k(cCharAt)) {
                fArr[3] = fArr[3] + 0.6666667f;
            } else if (m6632g(cCharAt)) {
                fArr[3] = fArr[3] + 4.3333335f;
            } else {
                fArr[3] = fArr[3] + 3.3333333f;
            }
            if (m6634i(cCharAt)) {
                fArr[4] = fArr[4] + 0.75f;
            } else if (m6632g(cCharAt)) {
                fArr[4] = fArr[4] + 4.25f;
            } else {
                fArr[4] = fArr[4] + 3.25f;
            }
            if (m6637l(cCharAt)) {
                fArr[i12] = fArr[i12] + 4.0f;
            } else {
                fArr[i12] = fArr[i12] + f10;
            }
            if (i13 >= 4) {
                int[] iArr2 = new int[6];
                byte[] bArr2 = new byte[6];
                m6628c(fArr, iArr2, Api.BaseClientBuilder.API_PRIORITY_OTHER, bArr2);
                int iM6629d2 = m6629d(bArr2);
                int i15 = iArr2[0];
                int i16 = iArr2[i12];
                if (i15 < i16 && i15 < iArr2[1] && i15 < iArr2[2] && i15 < iArr2[3] && i15 < iArr2[4]) {
                    return 0;
                }
                if (i16 >= i15) {
                    byte b10 = bArr2[1];
                    byte b11 = bArr2[2];
                    byte b12 = bArr2[3];
                    byte b13 = bArr2[4];
                    if (b10 + b11 + b12 + b13 != 0) {
                        if (iM6629d2 == 1 && b13 > 0) {
                            return 4;
                        }
                        if (iM6629d2 == 1 && b11 > 0) {
                            return 2;
                        }
                        if (iM6629d2 == 1 && b12 > 0) {
                            return 3;
                        }
                        int i17 = iArr2[1];
                        if (i17 + 1 < i15 && i17 + 1 < i16 && i17 + 1 < iArr2[4] && i17 + 1 < iArr2[2]) {
                            int i18 = iArr2[3];
                            if (i17 < i18) {
                                return 1;
                            }
                            if (i17 == i18) {
                                for (int i19 = i10 + i13 + 1; i19 < charSequence.length(); i19++) {
                                    char cCharAt2 = charSequence.charAt(i19);
                                    if (m6638m(cCharAt2)) {
                                        return 3;
                                    }
                                    if (!m6636k(cCharAt2)) {
                                        break;
                                    }
                                }
                                return 1;
                            }
                        }
                    }
                }
                return i12;
            }
            f12 = f10;
            i12 = i12;
            f11 = 2.0f;
        }
    }

    /* JADX INFO: renamed from: o */
    private static char m6640o(char c10, int i10) {
        int i11 = c10 + ((i10 * 149) % 253) + 1;
        if (i11 > 254) {
            i11 -= 254;
        }
        return (char) i11;
    }
}
