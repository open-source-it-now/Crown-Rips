package p122K1;

import java.util.Locale;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: K1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1179a {

    /* JADX INFO: renamed from: a */
    public static final C1179a f3815a = new C1179a();

    /* JADX INFO: renamed from: b */
    public static final Map f3816b = AbstractC7944L.m34336l(AbstractC8213r.m35247a("mkv", "video/x-matroska"), AbstractC8213r.m35247a("glb", "model/gltf-binary"));

    private C1179a() {
    }

    /* JADX INFO: renamed from: a */
    private final String m4407a(String str) {
        int iI0 = StringsKt.m34898i0(str, '.', 0, false, 6, null);
        if (iI0 < 0 || iI0 == str.length() - 1) {
            return null;
        }
        String strSubstring = str.substring(iI0 + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: b */
    public static final String m4408b(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String strM4407a = f3815a.m4407a(path);
        if (strM4407a == null) {
            return null;
        }
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = strM4407a.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase == null) {
            return null;
        }
        String strM4410a = AbstractC1180b.m4410a(lowerCase);
        return strM4410a == null ? (String) f3816b.get(lowerCase) : strM4410a;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m4409c(String str) {
        if (str != null) {
            return StringsKt.m35015K(str, "video/", false, 2, null);
        }
        return false;
    }
}
