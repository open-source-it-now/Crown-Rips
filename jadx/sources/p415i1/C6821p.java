package p415i1;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.facebook.C4335a;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.math.BigDecimal;
import java.util.Currency;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i1.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6821p {

    /* JADX INFO: renamed from: b */
    public static final a f27062b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final String f27063c = C6821p.class.getCanonicalName();

    /* JADX INFO: renamed from: a */
    private final C6825t f27064a;

    /* JADX INFO: renamed from: i1.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m29835a(Application application, String str) {
            Intrinsics.checkNotNullParameter(application, "application");
            C6825t.f27080c.m29891f(application, str);
        }

        /* JADX INFO: renamed from: b */
        public final void m29836b() {
            C6809d.m29777g(null);
        }

        /* JADX INFO: renamed from: c */
        public final String m29837c(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return C6825t.f27080c.m29895j(context);
        }

        /* JADX INFO: renamed from: d */
        public final b m29838d() {
            return C6825t.f27080c.m29896k();
        }

        /* JADX INFO: renamed from: e */
        public final String m29839e() {
            return C6809d.m29773c();
        }

        /* JADX INFO: renamed from: f */
        public final void m29840f(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            C6825t.f27080c.m29900o(context, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: g */
        public final C6821p m29841g(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new C6821p(context, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: h */
        public final void m29842h() {
            C6825t.f27080c.m29901u();
        }

        /* JADX INFO: renamed from: i */
        public final void m29843i(b flushBehavior) {
            Intrinsics.checkNotNullParameter(flushBehavior, "flushBehavior");
            C6825t.f27080c.m29902w(flushBehavior);
        }

        /* JADX INFO: renamed from: j */
        public final void m29844j(String str) {
            C6825t.f27080c.m29904y(str);
        }

        /* JADX INFO: renamed from: k */
        public final void m29845k(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
            C6805Y.m29764l(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, null, UserVerificationMethods.USER_VERIFY_ALL, null);
        }

        /* JADX INFO: renamed from: l */
        public final void m29846l(String str) {
            C6809d.m29777g(str);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: i1.p$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b {
        AUTO,
        EXPLICIT_ONLY
    }

    /* JADX INFO: renamed from: i1.p$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum c {
        IN_STOCK,
        OUT_OF_STOCK,
        PREORDER,
        AVALIABLE_FOR_ORDER,
        DISCONTINUED
    }

    /* JADX INFO: renamed from: i1.p$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum d {
        NEW,
        REFURBISHED,
        USED
    }

    public /* synthetic */ C6821p(Context context, String str, C4335a c4335a, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, c4335a);
    }

    /* JADX INFO: renamed from: a */
    public static final void m29821a() {
        f27062b.m29836b();
    }

    /* JADX INFO: renamed from: c */
    public static final String m29822c(Context context) {
        return f27062b.m29837c(context);
    }

    /* JADX INFO: renamed from: d */
    public static final String m29823d() {
        return f27062b.m29839e();
    }

    /* JADX INFO: renamed from: j */
    public static final C6821p m29824j(Context context) {
        return f27062b.m29841g(context);
    }

    /* JADX INFO: renamed from: k */
    public static final void m29825k(b bVar) {
        f27062b.m29843i(bVar);
    }

    /* JADX INFO: renamed from: l */
    public static final void m29826l(String str) {
        f27062b.m29844j(str);
    }

    /* JADX INFO: renamed from: m */
    public static final void m29827m(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        f27062b.m29845k(str, str2, str3, str4, str5, str6, str7, str8, str9, str10);
    }

    /* JADX INFO: renamed from: n */
    public static final void m29828n(String str) {
        f27062b.m29846l(str);
    }

    /* JADX INFO: renamed from: b */
    public final void m29829b() {
        this.f27064a.m29870n();
    }

    /* JADX INFO: renamed from: e */
    public final void m29830e(String str, double d10, Bundle bundle) {
        this.f27064a.m29872r(str, d10, bundle);
    }

    /* JADX INFO: renamed from: f */
    public final void m29831f(String str, Bundle bundle) {
        this.f27064a.m29873s(str, bundle);
    }

    /* JADX INFO: renamed from: g */
    public final void m29832g(String str, c cVar, d dVar, String str2, String str3, String str4, String str5, BigDecimal bigDecimal, Currency currency, String str6, String str7, String str8, Bundle bundle) {
        this.f27064a.m29878y(str, cVar, dVar, str2, str3, str4, str5, bigDecimal, currency, str6, str7, str8, bundle);
    }

    /* JADX INFO: renamed from: h */
    public final void m29833h(BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        this.f27064a.m29879z(bigDecimal, currency, bundle);
    }

    /* JADX INFO: renamed from: i */
    public final void m29834i(Bundle payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.f27064a.m29869D(payload, null);
    }

    private C6821p(Context context, String str, C4335a c4335a) {
        this.f27064a = new C6825t(context, str, c4335a);
    }
}
