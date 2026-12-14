package p249U8;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p130K9.AbstractC1272a;
import p449k9.C7922f;

/* JADX INFO: renamed from: U8.N */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2533N {
    /* JADX INFO: renamed from: a */
    public static final List m9845a(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String strM34183b = name.m34183b();
        Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
        if (C2527H.m9820c(strM34183b)) {
            return CollectionsKt.m34531q(m9846b(name));
        }
        return C2527H.m9821d(strM34183b) ? m9850f(name) : C2550j.f9109a.m9944b(name);
    }

    /* JADX INFO: renamed from: b */
    public static final C7922f m9846b(C7922f methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        C7922f c7922fM9849e = m9849e(methodName, "get", false, null, 12, null);
        return c7922fM9849e == null ? m9849e(methodName, "is", false, null, 8, null) : c7922fM9849e;
    }

    /* JADX INFO: renamed from: c */
    public static final C7922f m9847c(C7922f methodName, boolean z10) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        return m9849e(methodName, "set", false, z10 ? "is" : null, 4, null);
    }

    /* JADX INFO: renamed from: d */
    private static final C7922f m9848d(C7922f c7922f, String str, boolean z10, String str2) {
        if (c7922f.m34186h()) {
            return null;
        }
        String strM34185d = c7922f.m34185d();
        Intrinsics.checkNotNullExpressionValue(strM34185d, "getIdentifier(...)");
        if (!StringsKt.m35015K(strM34185d, str, false, 2, null) || strM34185d.length() == str.length()) {
            return null;
        }
        char cCharAt = strM34185d.charAt(str.length());
        if ('a' <= cCharAt && cCharAt < '{') {
            return null;
        }
        if (str2 != null) {
            return C7922f.m34180f(str2 + StringsKt.m34915z0(strM34185d, str));
        }
        if (!z10) {
            return c7922f;
        }
        String strM4783c = AbstractC1272a.m4783c(StringsKt.m34915z0(strM34185d, str), true);
        if (C7922f.m34181j(strM4783c)) {
            return C7922f.m34180f(strM4783c);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    static /* synthetic */ C7922f m9849e(C7922f c7922f, String str, boolean z10, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        return m9848d(c7922f, str, z10, str2);
    }

    /* JADX INFO: renamed from: f */
    public static final List m9850f(C7922f methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        return CollectionsKt.m34532r(m9847c(methodName, false), m9847c(methodName, true));
    }
}
