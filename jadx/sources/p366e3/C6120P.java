package p366e3;

import com.facebook.C4322M;
import java.util.Arrays;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e3.P */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6120P {

    /* JADX INFO: renamed from: a */
    public static final C6120P f23172a = new C6120P();

    /* JADX INFO: renamed from: b */
    private static final String f23173b = C6120P.class.getName();

    private C6120P() {
    }

    /* JADX INFO: renamed from: a */
    public static final String m26031a() {
        return "v16.0";
    }

    /* JADX INFO: renamed from: b */
    public static final String m26032b() {
        C8014J c8014j = C8014J.f30729a;
        String str = String.format("m.%s", Arrays.copyOf(new Object[]{C4322M.m19023v()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return str;
    }

    /* JADX INFO: renamed from: c */
    public static final String m26033c() {
        return "CONNECTION_FAILURE";
    }

    /* JADX INFO: renamed from: d */
    public static final Collection m26034d() {
        return CollectionsKt.m34530p("service_disabled", "AndroidAuthKillSwitchException");
    }

    /* JADX INFO: renamed from: e */
    public static final Collection m26035e() {
        return CollectionsKt.m34530p("access_denied", "OAuthAccessDeniedException");
    }

    /* JADX INFO: renamed from: f */
    public static final String m26036f() {
        C8014J c8014j = C8014J.f30729a;
        String str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{C4322M.m19023v()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return str;
    }

    /* JADX INFO: renamed from: g */
    public static final String m26037g() {
        C8014J c8014j = C8014J.f30729a;
        String str = String.format("%s", Arrays.copyOf(new Object[]{C4322M.m19024w()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return str;
    }

    /* JADX INFO: renamed from: h */
    public static final String m26038h() {
        C8014J c8014j = C8014J.f30729a;
        String str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{C4322M.m19026y()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return str;
    }

    /* JADX INFO: renamed from: i */
    public static final String m26039i(String subdomain) {
        Intrinsics.checkNotNullParameter(subdomain, "subdomain");
        C8014J c8014j = C8014J.f30729a;
        String str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{subdomain}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return str;
    }

    /* JADX INFO: renamed from: j */
    public static final String m26040j() {
        C8014J c8014j = C8014J.f30729a;
        String str = String.format("https://graph-video.%s", Arrays.copyOf(new Object[]{C4322M.m19026y()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return str;
    }

    /* JADX INFO: renamed from: k */
    public static final String m26041k() {
        C8014J c8014j = C8014J.f30729a;
        String str = String.format("m.%s", Arrays.copyOf(new Object[]{C4322M.m19027z()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return str;
    }
}
