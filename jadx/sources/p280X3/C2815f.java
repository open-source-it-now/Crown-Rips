package p280X3;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.facebook.react.modules.systeminfo.C4764a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: X3.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2815f {

    /* JADX INFO: renamed from: f */
    private static String f10094f;

    /* JADX INFO: renamed from: a */
    private final Context f10097a;

    /* JADX INFO: renamed from: b */
    private final SharedPreferences f10098b;

    /* JADX INFO: renamed from: c */
    private final String f10099c;

    /* JADX INFO: renamed from: d */
    private static final a f10092d = new a(null);

    /* JADX INFO: renamed from: e */
    private static final String f10093e = C2815f.class.getSimpleName();

    /* JADX INFO: renamed from: g */
    private static final Map f10095g = new LinkedHashMap();

    /* JADX INFO: renamed from: h */
    private static Function1 f10096h = new Function1() { // from class: X3.e
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return C2815f.m11010b((Map) obj);
        }
    };

    /* JADX INFO: renamed from: X3.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C2815f(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.f10097a = appContext;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(appContext);
        Intrinsics.checkNotNullExpressionValue(defaultSharedPreferences, "getDefaultSharedPreferences(...)");
        this.f10098b = defaultSharedPreferences;
        String packageName = appContext.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        this.f10099c = packageName;
        m11014f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Map m11010b(Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX INFO: renamed from: c */
    public final Map m11011c() {
        return f10095g;
    }

    /* JADX INFO: renamed from: d */
    public String m11012d() {
        String str = f10094f;
        if (str != null) {
            return str;
        }
        String string = this.f10098b.getString("debug_http_host", null);
        if (string != null && string.length() != 0) {
            return string;
        }
        String strM20712i = C4764a.m20712i(this.f10097a);
        if (Intrinsics.m34617b(strM20712i, "localhost")) {
            AbstractC1026a.m3944F(f10093e, "You seem to be running on device. Run '" + C4764a.m20706b(this.f10097a) + "' to forward the debug server's port to the device.");
        }
        f10094f = strM20712i;
        return strM20712i;
    }

    /* JADX INFO: renamed from: e */
    public final String m11013e() {
        return this.f10099c;
    }

    /* JADX INFO: renamed from: f */
    public void m11014f() {
        f10094f = null;
    }

    /* JADX INFO: renamed from: g */
    public void m11015g(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (host.length() == 0) {
            f10094f = null;
        } else {
            f10094f = host;
        }
    }

    /* JADX INFO: renamed from: h */
    public final Map m11016h(Map options) {
        Intrinsics.checkNotNullParameter(options, "options");
        return (Map) f10096h.invoke(options);
    }
}
