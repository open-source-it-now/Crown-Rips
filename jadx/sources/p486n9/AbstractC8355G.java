package p486n9;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p449k9.C7920d;
import p449k9.C7922f;

/* JADX INFO: renamed from: n9.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8355G {
    /* JADX INFO: renamed from: a */
    public static final String m35934a(C7920d c7920d) {
        Intrinsics.checkNotNullParameter(c7920d, "<this>");
        return m35936c(c7920d.m34165h());
    }

    /* JADX INFO: renamed from: b */
    public static final String m35935b(C7922f c7922f) {
        Intrinsics.checkNotNullParameter(c7922f, "<this>");
        if (!m35938e(c7922f)) {
            String strM34183b = c7922f.m34183b();
            Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
            return strM34183b;
        }
        StringBuilder sb2 = new StringBuilder();
        String strM34183b2 = c7922f.m34183b();
        Intrinsics.checkNotNullExpressionValue(strM34183b2, "asString(...)");
        sb2.append('`' + strM34183b2);
        sb2.append('`');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static final String m35936c(List pathSegments) {
        Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
        StringBuilder sb2 = new StringBuilder();
        Iterator it = pathSegments.iterator();
        while (it.hasNext()) {
            C7922f c7922f = (C7922f) it.next();
            if (sb2.length() > 0) {
                sb2.append(".");
            }
            sb2.append(m35935b(c7922f));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static final String m35937d(String lowerRendered, String lowerPrefix, String upperRendered, String upperPrefix, String foldedPrefix) {
        Intrinsics.checkNotNullParameter(lowerRendered, "lowerRendered");
        Intrinsics.checkNotNullParameter(lowerPrefix, "lowerPrefix");
        Intrinsics.checkNotNullParameter(upperRendered, "upperRendered");
        Intrinsics.checkNotNullParameter(upperPrefix, "upperPrefix");
        Intrinsics.checkNotNullParameter(foldedPrefix, "foldedPrefix");
        if (StringsKt.m35015K(lowerRendered, lowerPrefix, false, 2, null) && StringsKt.m35015K(upperRendered, upperPrefix, false, 2, null)) {
            String strSubstring = lowerRendered.substring(lowerPrefix.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = upperRendered.substring(upperPrefix.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String str = foldedPrefix + strSubstring;
            if (Intrinsics.m34617b(strSubstring, strSubstring2)) {
                return str;
            }
            if (m35939f(strSubstring, strSubstring2)) {
                return str + '!';
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static final boolean m35938e(C7922f c7922f) {
        String strM34183b = c7922f.m34183b();
        Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
        if (AbstractC8350B.f31602a.contains(strM34183b)) {
            return true;
        }
        for (int i10 = 0; i10 < strM34183b.length(); i10++) {
            char cCharAt = strM34183b.charAt(i10);
            if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '_') {
                return true;
            }
        }
        return strM34183b.length() == 0 || !Character.isJavaIdentifierStart(strM34183b.codePointAt(0));
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m35939f(String lower, String upper) {
        Intrinsics.checkNotNullParameter(lower, "lower");
        Intrinsics.checkNotNullParameter(upper, "upper");
        if (Intrinsics.m34617b(lower, StringsKt.m35009E(upper, "?", "", false, 4, null))) {
            return true;
        }
        if (StringsKt.m35021v(upper, "?", false, 2, null)) {
            if (Intrinsics.m34617b(lower + '?', upper)) {
                return true;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('(');
        sb2.append(lower);
        sb2.append(")?");
        return Intrinsics.m34617b(sb2.toString(), upper);
    }
}
