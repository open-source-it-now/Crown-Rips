package p449k9;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: renamed from: k9.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7923g {

    /* JADX INFO: renamed from: a */
    public static final C7923g f30513a = new C7923g();

    /* JADX INFO: renamed from: b */
    private static final Regex f30514b = new Regex("[^\\p{L}\\p{Digit}]");

    /* JADX INFO: renamed from: c */
    private static final String f30515c = "$context_receiver";

    private C7923g() {
    }

    /* JADX INFO: renamed from: a */
    public static final C7922f m34187a(int i10) {
        C7922f c7922fM34180f = C7922f.m34180f(f30515c + '_' + i10);
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        return c7922fM34180f;
    }

    /* JADX INFO: renamed from: b */
    public static final String m34188b(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return f30514b.replace(name, "_");
    }
}
