package kotlin.text;

import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Arrays;
import kotlin.collections.AbstractC7961d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p462l8.C8199d;
import p462l8.C8217v;

/* JADX INFO: renamed from: kotlin.text.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8112c {

    /* JADX INFO: renamed from: a */
    private static final int[] f30888a;

    /* JADX INFO: renamed from: b */
    private static final int[] f30889b;

    /* JADX INFO: renamed from: c */
    private static final int[] f30890c;

    /* JADX INFO: renamed from: d */
    private static final long[] f30891d;

    static {
        int[] iArr = new int[UserVerificationMethods.USER_VERIFY_HANDPRINT];
        int i10 = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            iArr[i11] = "0123456789abcdef".charAt(i11 & 15) | ("0123456789abcdef".charAt(i11 >> 4) << '\b');
        }
        f30888a = iArr;
        int[] iArr2 = new int[UserVerificationMethods.USER_VERIFY_HANDPRINT];
        for (int i12 = 0; i12 < 256; i12++) {
            iArr2[i12] = "0123456789ABCDEF".charAt(i12 & 15) | ("0123456789ABCDEF".charAt(i12 >> 4) << '\b');
        }
        f30889b = iArr2;
        int[] iArr3 = new int[UserVerificationMethods.USER_VERIFY_HANDPRINT];
        for (int i13 = 0; i13 < 256; i13++) {
            iArr3[i13] = -1;
        }
        int i14 = 0;
        int i15 = 0;
        while (i14 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i14)] = i15;
            i14++;
            i15++;
        }
        int i16 = 0;
        int i17 = 0;
        while (i16 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i16)] = i17;
            i16++;
            i17++;
        }
        f30890c = iArr3;
        long[] jArr = new long[UserVerificationMethods.USER_VERIFY_HANDPRINT];
        for (int i18 = 0; i18 < 256; i18++) {
            jArr[i18] = -1;
        }
        int i19 = 0;
        int i20 = 0;
        while (i19 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i19)] = i20;
            i19++;
            i20++;
        }
        int i21 = 0;
        while (i10 < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i10)] = i21;
            i10++;
            i21++;
        }
        f30891d = jArr;
    }

    /* JADX INFO: renamed from: A */
    private static final long m34924A(long j10, long j11, int i10) {
        if (j10 <= 0 || j11 <= 0) {
            return 0L;
        }
        long j12 = i10;
        return (j10 + j12) / (j11 + j12);
    }

    /* JADX INFO: renamed from: a */
    private static final long m34925a(long j10, int i10, int i11) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long j11 = i10;
        return (j10 * j11) + (((long) i11) * (j11 - 1));
    }

    /* JADX INFO: renamed from: b */
    private static final int m34926b(long j10) {
        if (0 <= j10 && j10 <= 2147483647L) {
            return (int) j10;
        }
        throw new IllegalArgumentException("The resulting string length is too big: " + ((Object) C8217v.m35264e(C8217v.m35261b(j10))));
    }

    /* JADX INFO: renamed from: c */
    private static final int m34927c(String str, int i10, int i11) {
        if (str.charAt(i10) == '\r') {
            int i12 = i10 + 1;
            return (i12 >= i11 || str.charAt(i12) != '\n') ? i12 : i10 + 2;
        }
        if (str.charAt(i10) == '\n') {
            return i10 + 1;
        }
        throw new NumberFormatException("Expected a new line at index " + i10 + ", but was " + str.charAt(i10));
    }

    /* JADX INFO: renamed from: d */
    private static final int m34928d(byte[] bArr, int i10, String str, String str2, int[] iArr, char[] cArr, int i11) {
        return m34943s(str2, cArr, m34929e(bArr, i10, iArr, cArr, m34943s(str, cArr, i11)));
    }

    /* JADX INFO: renamed from: e */
    private static final int m34929e(byte[] bArr, int i10, int[] iArr, char[] cArr, int i11) {
        int i12 = iArr[bArr[i10] & 255];
        cArr[i11] = (char) (i12 >> 8);
        cArr[i11 + 1] = (char) (i12 & JfifUtil.MARKER_FIRST_BYTE);
        return i11 + 2;
    }

    /* JADX INFO: renamed from: f */
    private static final int m34930f(int i10, int i11, int i12, int i13) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long j10 = i11;
        return m34926b((((long) i10) * (((((long) i12) + 2) + ((long) i13)) + j10)) - j10);
    }

    /* JADX INFO: renamed from: g */
    public static final int m34931g(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i17 = i10 - 1;
        int i18 = i17 / i11;
        int i19 = (i11 - 1) / i12;
        int i20 = i10 % i11;
        if (i20 != 0) {
            i11 = i20;
        }
        int i21 = (i19 * i18) + ((i11 - 1) / i12);
        return m34926b(((long) i18) + (((long) i21) * ((long) i13)) + (((long) ((i17 - i18) - i21)) * ((long) i14)) + (((long) i10) * (((long) i15) + 2 + ((long) i16))));
    }

    /* JADX INFO: renamed from: h */
    private static final byte[] m34932h(String str, int i10, int i11, C8113d c8113d) {
        byte[] bArrM34934j;
        AbstractC7961d.f30682a.m34382a(i10, i11, str.length());
        if (i10 == i11) {
            return new byte[0];
        }
        C8113d.a aVarM34952b = c8113d.m34952b();
        return (!aVarM34952b.m34963j() || (bArrM34934j = m34934j(str, i10, i11, aVarM34952b)) == null) ? m34937m(str, i10, i11, aVarM34952b) : bArrM34934j;
    }

    /* JADX INFO: renamed from: i */
    public static final byte[] m34933i(String str, C8113d format) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return m34932h(str, 0, str.length(), format);
    }

    /* JADX INFO: renamed from: j */
    private static final byte[] m34934j(String str, int i10, int i11, C8113d.a aVar) {
        return aVar.m34964k() ? m34936l(str, i10, i11, aVar) : m34935k(str, i10, i11, aVar);
    }

    /* JADX INFO: renamed from: k */
    private static final byte[] m34935k(String str, int i10, int i11, C8113d.a aVar) {
        String strM34956c = aVar.m34956c();
        String strM34958e = aVar.m34958e();
        String strM34957d = aVar.m34957d();
        long length = strM34957d.length();
        long length2 = ((long) strM34956c.length()) + 2 + ((long) strM34958e.length()) + length;
        long j10 = i11 - i10;
        int i12 = (int) ((j10 + length) / length2);
        if ((((long) i12) * length2) - length != j10) {
            return null;
        }
        boolean zM34962i = aVar.m34962i();
        byte[] bArr = new byte[i12];
        if (strM34956c.length() != 0) {
            int length3 = strM34956c.length();
            for (int i13 = 0; i13 < length3; i13++) {
                if (!C8110a.m34917d(strM34956c.charAt(i13), str.charAt(i10 + i13), zM34962i)) {
                    m34942r(str, i10, i11, strM34956c, "byte prefix");
                }
            }
            i10 += strM34956c.length();
        }
        String str2 = strM34958e + strM34957d + strM34956c;
        int i14 = i12 - 1;
        for (int i15 = 0; i15 < i14; i15++) {
            bArr[i15] = m34938n(str, i10);
            i10 += 2;
            if (str2.length() != 0) {
                int length4 = str2.length();
                for (int i16 = 0; i16 < length4; i16++) {
                    if (!C8110a.m34917d(str2.charAt(i16), str.charAt(i10 + i16), zM34962i)) {
                        m34942r(str, i10, i11, str2, "byte suffix + byte separator + byte prefix");
                    }
                }
                i10 += str2.length();
            }
        }
        bArr[i14] = m34938n(str, i10);
        int i17 = i10 + 2;
        if (strM34958e.length() == 0) {
            return bArr;
        }
        int length5 = strM34958e.length();
        for (int i18 = 0; i18 < length5; i18++) {
            if (!C8110a.m34917d(strM34958e.charAt(i18), str.charAt(i17 + i18), zM34962i)) {
                m34942r(str, i17, i11, strM34958e, "byte suffix");
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: l */
    private static final byte[] m34936l(String str, int i10, int i11, C8113d.a aVar) {
        int length = aVar.m34957d().length();
        if (length > 1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i12 = i11 - i10;
        int i13 = 2;
        if (length == 0) {
            if ((i12 & 1) != 0) {
                return null;
            }
            int i14 = i12 >> 1;
            byte[] bArr = new byte[i14];
            int i15 = 0;
            for (int i16 = 0; i16 < i14; i16++) {
                bArr[i16] = m34938n(str, i15);
                i15 += 2;
            }
            return bArr;
        }
        if (i12 % 3 != 2) {
            return null;
        }
        int i17 = (i12 / 3) + 1;
        byte[] bArr2 = new byte[i17];
        char cCharAt = aVar.m34957d().charAt(0);
        bArr2[0] = m34938n(str, 0);
        for (int i18 = 1; i18 < i17; i18++) {
            if (str.charAt(i13) != cCharAt) {
                String strM34957d = aVar.m34957d();
                boolean zM34962i = aVar.m34962i();
                if (strM34957d.length() != 0) {
                    int length2 = strM34957d.length();
                    for (int i19 = 0; i19 < length2; i19++) {
                        if (!C8110a.m34917d(strM34957d.charAt(i19), str.charAt(i13 + i19), zM34962i)) {
                            m34942r(str, i13, i11, strM34957d, "byte separator");
                        }
                    }
                    strM34957d.length();
                }
            }
            bArr2[i18] = m34938n(str, i13 + 1);
            i13 += 3;
        }
        return bArr2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:45:0x010d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0110  */
    /* JADX WARN: Code duplicated, block: B:48:0x0117  */
    /* JADX WARN: Code duplicated, block: B:50:0x0129  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x012e A[SYNTHETIC] */
    /* JADX INFO: renamed from: m */
    private static final byte[] m34937m(String str, int i10, int i11, C8113d.a aVar) {
        int i12;
        int i13;
        int i14;
        int length;
        int i15;
        int i16;
        int length2;
        int i17;
        int iM34960g = aVar.m34960g();
        int iM34959f = aVar.m34959f();
        String strM34956c = aVar.m34956c();
        String strM34958e = aVar.m34958e();
        String strM34957d = aVar.m34957d();
        String strM34961h = aVar.m34961h();
        boolean zM34962i = aVar.m34962i();
        int iM34939o = m34939o(i11 - i10, iM34960g, iM34959f, strM34961h.length(), strM34957d.length(), strM34956c.length(), strM34958e.length());
        byte[] bArr = new byte[iM34939o];
        int length3 = i10;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        while (length3 < i11) {
            if (i19 == iM34960g) {
                length3 = m34927c(str, length3, i11);
                i12 = iM34960g;
                i13 = iM34959f;
                i19 = 0;
            } else {
                if (i20 != iM34959f) {
                    i12 = iM34960g;
                    i13 = iM34959f;
                    if (i20 != 0 && strM34957d.length() != 0) {
                        int length4 = strM34957d.length();
                        int i21 = 0;
                        while (i21 < length4) {
                            int i22 = length4;
                            if (!C8110a.m34917d(strM34957d.charAt(i21), str.charAt(length3 + i21), zM34962i)) {
                                m34942r(str, length3, i11, strM34957d, "byte separator");
                            }
                            i21++;
                            length4 = i22;
                        }
                        length3 += strM34957d.length();
                    }
                } else if (strM34961h.length() == 0) {
                    i12 = iM34960g;
                    i13 = iM34959f;
                } else {
                    int length5 = strM34961h.length();
                    int i23 = 0;
                    while (i23 < length5) {
                        int i24 = iM34960g;
                        int i25 = iM34959f;
                        if (!C8110a.m34917d(strM34961h.charAt(i23), str.charAt(length3 + i23), zM34962i)) {
                            m34942r(str, length3, i11, strM34961h, "group separator");
                        }
                        i23++;
                        iM34960g = i24;
                        iM34959f = i25;
                    }
                    i12 = iM34960g;
                    i13 = iM34959f;
                    length3 += strM34961h.length();
                }
                i19++;
                i20++;
                if (strM34956c.length() != 0) {
                    length2 = strM34956c.length();
                    i17 = 0;
                    while (i17 < length2) {
                        int i26 = length2;
                        if (!C8110a.m34917d(strM34956c.charAt(i17), str.charAt(length3 + i17), zM34962i)) {
                            m34942r(str, length3, i11, strM34956c, "byte prefix");
                        }
                        i17++;
                        length2 = i26;
                    }
                    length3 += strM34956c.length();
                }
                if (i11 - 2 < length3) {
                    m34941q(str, length3, i11, "exactly", 2);
                }
                i14 = i18 + 1;
                bArr[i18] = m34938n(str, length3);
                length3 += 2;
                if (strM34958e.length() == 0) {
                    i16 = i14;
                } else {
                    length = strM34958e.length();
                    i15 = 0;
                    while (i15 < length) {
                        int i27 = i14;
                        if (!C8110a.m34917d(strM34958e.charAt(i15), str.charAt(length3 + i15), zM34962i)) {
                            m34942r(str, length3, i11, strM34958e, "byte suffix");
                        }
                        i15++;
                        i14 = i27;
                    }
                    i16 = i14;
                    length3 += strM34958e.length();
                }
                i18 = i16;
                iM34960g = i12;
                iM34959f = i13;
            }
            i20 = 0;
            i19++;
            i20++;
            if (strM34956c.length() != 0) {
                length2 = strM34956c.length();
                i17 = 0;
                while (i17 < length2) {
                    int i28 = length2;
                    if (!C8110a.m34917d(strM34956c.charAt(i17), str.charAt(length3 + i17), zM34962i)) {
                        m34942r(str, length3, i11, strM34956c, "byte prefix");
                    }
                    i17++;
                    length2 = i28;
                }
                length3 += strM34956c.length();
            }
            if (i11 - 2 < length3) {
                m34941q(str, length3, i11, "exactly", 2);
            }
            i14 = i18 + 1;
            bArr[i18] = m34938n(str, length3);
            length3 += 2;
            if (strM34958e.length() == 0) {
                i16 = i14;
            } else {
                length = strM34958e.length();
                i15 = 0;
                while (i15 < length) {
                    int i29 = i14;
                    if (!C8110a.m34917d(strM34958e.charAt(i15), str.charAt(length3 + i15), zM34962i)) {
                        m34942r(str, length3, i11, strM34958e, "byte suffix");
                    }
                    i15++;
                    i14 = i29;
                }
                i16 = i14;
                length3 += strM34958e.length();
            }
            i18 = i16;
            iM34960g = i12;
            iM34959f = i13;
        }
        if (i18 == iM34939o) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i18);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: n */
    private static final byte m34938n(String str, int i10) {
        int[] iArr;
        int i11;
        int i12;
        char cCharAt = str.charAt(i10);
        if ((cCharAt >>> '\b') != 0 || (i11 = (iArr = f30890c)[cCharAt]) < 0) {
            m34940p(str, i10);
            throw new C8199d();
        }
        int i13 = i10 + 1;
        char cCharAt2 = str.charAt(i13);
        if ((cCharAt2 >>> '\b') == 0 && (i12 = iArr[cCharAt2]) >= 0) {
            return (byte) ((i11 << 4) | i12);
        }
        m34940p(str, i13);
        throw new C8199d();
    }

    /* JADX INFO: renamed from: o */
    public static final int m34939o(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        long jM34925a;
        if (i10 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long j10 = ((long) i15) + 2 + ((long) i16);
        long jM34925a2 = m34925a(j10, i12, i14);
        if (i11 <= i12) {
            jM34925a = m34925a(j10, i11, i14);
        } else {
            jM34925a = m34925a(jM34925a2, i11 / i12, i13);
            int i17 = i11 % i12;
            if (i17 != 0) {
                jM34925a = jM34925a + ((long) i13) + m34925a(j10, i17, i14);
            }
        }
        long j11 = i10;
        long jM34924A = m34924A(j11, jM34925a, 1);
        long j12 = j11 - ((jM34925a + 1) * jM34924A);
        long jM34924A2 = m34924A(j12, jM34925a2, i13);
        long j13 = j12 - ((jM34925a2 + ((long) i13)) * jM34924A2);
        long jM34924A3 = m34924A(j13, j10, i14);
        return (int) ((jM34924A * ((long) i11)) + (jM34924A2 * ((long) i12)) + jM34924A3 + ((long) (j13 - ((j10 + ((long) i14)) * jM34924A3) > 0 ? 1 : 0)));
    }

    /* JADX INFO: renamed from: p */
    private static final Void m34940p(String str, int i10) {
        throw new NumberFormatException("Expected a hexadecimal digit at index " + i10 + ", but was " + str.charAt(i10));
    }

    /* JADX INFO: renamed from: q */
    private static final void m34941q(String str, int i10, int i11, String str2, int i12) {
        Intrinsics.m34620e(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i10, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        throw new NumberFormatException("Expected " + str2 + ' ' + i12 + " hexadecimal digits at index " + i10 + ", but was \"" + strSubstring + "\" of length " + (i11 - i10));
    }

    /* JADX INFO: renamed from: r */
    private static final void m34942r(String str, int i10, int i11, String str2, String str3) {
        int iG = AbstractC8056f.m34712g(str2.length() + i10, i11);
        Intrinsics.m34620e(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i10, iG);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        throw new NumberFormatException("Expected " + str3 + " \"" + str2 + "\" at index " + i10 + ", but was " + strSubstring);
    }

    /* JADX INFO: renamed from: s */
    private static final int m34943s(String str, char[] cArr, int i10) {
        int length = str.length();
        if (length != 0) {
            if (length != 1) {
                int length2 = str.length();
                Intrinsics.m34620e(str, "null cannot be cast to non-null type java.lang.String");
                str.getChars(0, length2, cArr, i10);
            } else {
                cArr[i10] = str.charAt(0);
            }
        }
        return i10 + str.length();
    }

    /* JADX INFO: renamed from: t */
    public static final String m34944t(byte[] bArr, int i10, int i11, C8113d format) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        AbstractC7961d.f30682a.m34382a(i10, i11, bArr.length);
        if (i10 == i11) {
            return "";
        }
        int[] iArr = format.m34953c() ? f30889b : f30888a;
        C8113d.a aVarM34952b = format.m34952b();
        return aVarM34952b.m34963j() ? m34947w(bArr, i10, i11, aVarM34952b, iArr) : m34950z(bArr, i10, i11, aVarM34952b, iArr);
    }

    /* JADX INFO: renamed from: u */
    public static final String m34945u(byte[] bArr, C8113d format) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return m34944t(bArr, 0, bArr.length, format);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ String m34946v(byte[] bArr, C8113d c8113d, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c8113d = C8113d.f30892d.m34966a();
        }
        return m34945u(bArr, c8113d);
    }

    /* JADX INFO: renamed from: w */
    private static final String m34947w(byte[] bArr, int i10, int i11, C8113d.a aVar, int[] iArr) {
        return aVar.m34964k() ? m34949y(bArr, i10, i11, aVar, iArr) : m34948x(bArr, i10, i11, aVar, iArr);
    }

    /* JADX INFO: renamed from: x */
    private static final String m34948x(byte[] bArr, int i10, int i11, C8113d.a aVar, int[] iArr) {
        String strM34956c = aVar.m34956c();
        String strM34958e = aVar.m34958e();
        String strM34957d = aVar.m34957d();
        char[] cArr = new char[m34930f(i11 - i10, strM34957d.length(), strM34956c.length(), strM34958e.length())];
        int iM34928d = m34928d(bArr, i10, strM34956c, strM34958e, iArr, cArr, 0);
        for (int i12 = i10 + 1; i12 < i11; i12++) {
            iM34928d = m34928d(bArr, i12, strM34956c, strM34958e, iArr, cArr, m34943s(strM34957d, cArr, iM34928d));
        }
        return C8130u.m35016q(cArr);
    }

    /* JADX INFO: renamed from: y */
    private static final String m34949y(byte[] bArr, int i10, int i11, C8113d.a aVar, int[] iArr) {
        int length = aVar.m34957d().length();
        if (length > 1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i12 = i11 - i10;
        int iM34929e = 0;
        if (length == 0) {
            char[] cArr = new char[m34926b(((long) i12) * 2)];
            while (i10 < i11) {
                iM34929e = m34929e(bArr, i10, iArr, cArr, iM34929e);
                i10++;
            }
            return C8130u.m35016q(cArr);
        }
        char[] cArr2 = new char[m34926b((((long) i12) * 3) - 1)];
        char cCharAt = aVar.m34957d().charAt(0);
        int iM34929e2 = m34929e(bArr, i10, iArr, cArr2, 0);
        for (int i13 = i10 + 1; i13 < i11; i13++) {
            cArr2[iM34929e2] = cCharAt;
            iM34929e2 = m34929e(bArr, i13, iArr, cArr2, iM34929e2 + 1);
        }
        return C8130u.m35016q(cArr2);
    }

    /* JADX INFO: renamed from: z */
    private static final String m34950z(byte[] bArr, int i10, int i11, C8113d.a aVar, int[] iArr) {
        int i12;
        int i13;
        int iM34960g = aVar.m34960g();
        int iM34959f = aVar.m34959f();
        String strM34956c = aVar.m34956c();
        String strM34958e = aVar.m34958e();
        String strM34957d = aVar.m34957d();
        String strM34961h = aVar.m34961h();
        int iM34931g = m34931g(i11 - i10, iM34960g, iM34959f, strM34961h.length(), strM34957d.length(), strM34956c.length(), strM34958e.length());
        char[] cArr = new char[iM34931g];
        int i14 = i10;
        int iM34943s = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < i11) {
            if (i15 == iM34960g) {
                cArr[iM34943s] = '\n';
                iM34943s++;
                i12 = 0;
                i13 = 0;
            } else if (i16 == iM34959f) {
                iM34943s = m34943s(strM34961h, cArr, iM34943s);
                i12 = i15;
                i13 = 0;
            } else {
                i12 = i15;
                i13 = i16;
            }
            if (i13 != 0) {
                iM34943s = m34943s(strM34957d, cArr, iM34943s);
            }
            String str = strM34956c;
            int iM34928d = m34928d(bArr, i14, str, strM34958e, iArr, cArr, iM34943s);
            i14++;
            i16 = i13 + 1;
            iM34943s = iM34928d;
            strM34956c = str;
            i15 = i12 + 1;
        }
        if (iM34943s == iM34931g) {
            return C8130u.m35016q(cArr);
        }
        throw new IllegalStateException("Check failed.");
    }
}
