package p366e3;

import android.util.Log;
import com.facebook.C4322M;
import com.facebook.EnumC4334Z;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: e3.J */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6114J {

    /* JADX INFO: renamed from: e */
    public static final a f23131e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final HashMap f23132f = new HashMap();

    /* JADX INFO: renamed from: a */
    private final EnumC4334Z f23133a;

    /* JADX INFO: renamed from: b */
    private final String f23134b;

    /* JADX INFO: renamed from: c */
    private StringBuilder f23135c;

    /* JADX INFO: renamed from: d */
    private int f23136d;

    /* JADX INFO: renamed from: e3.J$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: f */
        private final synchronized String m25946f(String str) {
            String strE;
            strE = str;
            for (Map.Entry entry : C6114J.f23132f.entrySet()) {
                strE = StringsKt.m35009E(strE, (String) entry.getKey(), (String) entry.getValue(), false, 4, null);
            }
            return strE;
        }

        /* JADX INFO: renamed from: a */
        public final void m25947a(EnumC4334Z behavior, int i10, String tag, String string) {
            Intrinsics.checkNotNullParameter(behavior, "behavior");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(string, "string");
            if (C4322M.m18981L(behavior)) {
                String strM25946f = m25946f(string);
                if (!StringsKt.m35015K(tag, "FacebookSDK.", false, 2, null)) {
                    tag = "FacebookSDK." + tag;
                }
                Log.println(i10, tag, strM25946f);
                if (behavior == EnumC4334Z.DEVELOPER_ERRORS) {
                    new Exception().printStackTrace();
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m25948b(EnumC4334Z behavior, String tag, String string) {
            Intrinsics.checkNotNullParameter(behavior, "behavior");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(string, "string");
            m25947a(behavior, 3, tag, string);
        }

        /* JADX INFO: renamed from: c */
        public final void m25949c(EnumC4334Z behavior, String tag, String format, Object... args) {
            Intrinsics.checkNotNullParameter(behavior, "behavior");
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(args, "args");
            if (C4322M.m18981L(behavior)) {
                C8014J c8014j = C8014J.f30729a;
                Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
                String str = String.format(format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                m25947a(behavior, 3, tag, str);
            }
        }

        /* JADX INFO: renamed from: d */
        public final synchronized void m25950d(String accessToken) {
            Intrinsics.checkNotNullParameter(accessToken, "accessToken");
            if (!C4322M.m18981L(EnumC4334Z.INCLUDE_ACCESS_TOKENS)) {
                m25951e(accessToken, "ACCESS_TOKEN_REMOVED");
            }
        }

        /* JADX INFO: renamed from: e */
        public final synchronized void m25951e(String original, String replace) {
            Intrinsics.checkNotNullParameter(original, "original");
            Intrinsics.checkNotNullParameter(replace, "replace");
            C6114J.f23132f.put(original, replace);
        }

        private a() {
        }
    }

    public C6114J(EnumC4334Z behavior, String tag) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.f23136d = 3;
        this.f23133a = behavior;
        this.f23134b = "FacebookSDK." + C6125V.m26150n(tag, "tag");
        this.f23135c = new StringBuilder();
    }

    /* JADX INFO: renamed from: g */
    private final boolean m25940g() {
        return C4322M.m18981L(this.f23133a);
    }

    /* JADX INFO: renamed from: b */
    public final void m25941b(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        if (m25940g()) {
            this.f23135c.append(string);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m25942c(String format, Object... args) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        if (m25940g()) {
            StringBuilder sb2 = this.f23135c;
            C8014J c8014j = C8014J.f30729a;
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            String str = String.format(format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            sb2.append(str);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m25943d(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        m25942c("  %s:\t%s\n", key, value);
    }

    /* JADX INFO: renamed from: e */
    public final void m25944e() {
        String string = this.f23135c.toString();
        Intrinsics.checkNotNullExpressionValue(string, "contents.toString()");
        m25945f(string);
        this.f23135c = new StringBuilder();
    }

    /* JADX INFO: renamed from: f */
    public final void m25945f(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        f23131e.m25947a(this.f23133a, this.f23136d, this.f23134b, string);
    }
}
