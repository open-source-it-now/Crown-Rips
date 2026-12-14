package kotlin.text;

import java.util.Comparator;
import kotlin.collections.AbstractC7961d;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: kotlin.text.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8130u extends StringsKt__StringNumberConversionsKt {
    /* JADX INFO: renamed from: A */
    public static String m35005A(CharSequence charSequence, int i10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i10 + '.').toString());
        }
        if (i10 == 0) {
            return "";
        }
        int i11 = 1;
        if (i10 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                cArr[i12] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb2 = new StringBuilder(charSequence.length() * i10);
        if (1 <= i10) {
            while (true) {
                sb2.append(charSequence);
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        }
        String string = sb2.toString();
        Intrinsics.m34619d(string);
        return string;
    }

    /* JADX INFO: renamed from: B */
    public static final String m35006B(String str, char c10, char c11, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (!z10) {
            String strReplace = str.replace(c10, c11);
            Intrinsics.checkNotNullExpressionValue(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (C8110a.m34917d(cCharAt, c10, z10)) {
                cCharAt = c11;
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: C */
    public static final String m35007C(String str, String oldValue, String newValue, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        int i10 = 0;
        int iM34882Z = StringsKt__StringsKt.m34882Z(str, oldValue, 0, z10);
        if (iM34882Z < 0) {
            return str;
        }
        int length = oldValue.length();
        int iC = AbstractC8056f.m34708c(length, 1);
        int length2 = (str.length() - length) + newValue.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        do {
            sb2.append((CharSequence) str, i10, iM34882Z);
            sb2.append(newValue);
            i10 = iM34882Z + length;
            if (iM34882Z >= str.length()) {
                break;
            }
            iM34882Z = StringsKt__StringsKt.m34882Z(str, oldValue, iM34882Z + iC, z10);
        } while (iM34882Z > 0);
        sb2.append((CharSequence) str, i10, str.length());
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ String m35008D(String str, char c10, char c11, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return m35006B(str, c10, c11, z10);
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ String m35009E(String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return m35007C(str, str2, str3, z10);
    }

    /* JADX INFO: renamed from: F */
    public static final String m35010F(String str, String oldValue, String newValue, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        int iM34890d0 = StringsKt__StringsKt.m34890d0(str, oldValue, 0, z10, 2, null);
        return iM34890d0 < 0 ? str : StringsKt__StringsKt.m34846D0(str, iM34890d0, oldValue.length() + iM34890d0, newValue).toString();
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ String m35011G(String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return m35010F(str, str2, str3, z10);
    }

    /* JADX INFO: renamed from: H */
    public static boolean m35012H(String str, String prefix, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return !z10 ? str.startsWith(prefix, i10) : m35024y(str, i10, prefix, 0, prefix.length(), z10);
    }

    /* JADX INFO: renamed from: I */
    public static boolean m35013I(String str, String prefix, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return !z10 ? str.startsWith(prefix) : m35024y(str, 0, prefix, 0, prefix.length(), z10);
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ boolean m35014J(String str, String str2, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return m35012H(str, str2, i10, z10);
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ boolean m35015K(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m35013I(str, str2, z10);
    }

    /* JADX INFO: renamed from: q */
    public static String m35016q(char[] cArr) {
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        return new String(cArr);
    }

    /* JADX INFO: renamed from: r */
    public static String m35017r(char[] cArr, int i10, int i11) {
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        AbstractC7961d.f30682a.m34382a(i10, i11, cArr.length);
        return new String(cArr, i10, i11 - i10);
    }

    /* JADX INFO: renamed from: s */
    public static String m35018s(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return new String(bArr, Charsets.UTF_8);
    }

    /* JADX INFO: renamed from: t */
    public static byte[] m35019t(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    /* JADX INFO: renamed from: u */
    public static final boolean m35020u(String str, String suffix, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return !z10 ? str.endsWith(suffix) : m35024y(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ boolean m35021v(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m35020u(str, str2, z10);
    }

    /* JADX INFO: renamed from: w */
    public static boolean m35022w(String str, String str2, boolean z10) {
        if (str == null) {
            return str2 == null;
        }
        return !z10 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* JADX INFO: renamed from: x */
    public static Comparator m35023x(C8014J c8014j) {
        Intrinsics.checkNotNullParameter(c8014j, "<this>");
        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        Intrinsics.checkNotNullExpressionValue(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        return CASE_INSENSITIVE_ORDER;
    }

    /* JADX INFO: renamed from: y */
    public static final boolean m35024y(String str, int i10, String other, int i11, int i12, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return !z10 ? str.regionMatches(i10, other, i11, i12) : str.regionMatches(z10, i10, other, i11, i12);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ boolean m35025z(String str, int i10, String str2, int i11, int i12, boolean z10, int i13, Object obj) {
        if ((i13 & 16) != 0) {
            z10 = false;
        }
        return m35024y(str, i10, str2, i11, i12, z10);
    }
}
