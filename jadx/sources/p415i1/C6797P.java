package p415i1;

import android.content.Context;
import android.os.Bundle;
import com.facebook.C4322M;
import com.facebook.C4335a;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i1.P */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6797P {

    /* JADX INFO: renamed from: b */
    public static final a f26979b = new a(null);

    /* JADX INFO: renamed from: a */
    private final C6825t f26980a;

    /* JADX INFO: renamed from: i1.P$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C6797P m29727a(Context context, String str) {
            return new C6797P(context, str);
        }

        /* JADX INFO: renamed from: b */
        public final C6797P m29728b(String activityName, String str, C4335a c4335a) {
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            return new C6797P(activityName, str, c4335a);
        }

        /* JADX INFO: renamed from: c */
        public final Executor m29729c() {
            return C6825t.f27080c.m29894i();
        }

        /* JADX INFO: renamed from: d */
        public final C6821p.b m29730d() {
            return C6825t.f27080c.m29896k();
        }

        /* JADX INFO: renamed from: e */
        public final String m29731e() {
            return C6825t.f27080c.m29899n();
        }

        /* JADX INFO: renamed from: f */
        public final void m29732f(Map ud) {
            Intrinsics.checkNotNullParameter(ud, "ud");
            C6805Y.m29761i(ud);
        }

        private a() {
        }
    }

    public C6797P(C6825t loggerImpl) {
        Intrinsics.checkNotNullParameter(loggerImpl, "loggerImpl");
        this.f26980a = loggerImpl;
    }

    /* JADX INFO: renamed from: a */
    public final void m29717a() {
        this.f26980a.m29870n();
    }

    /* JADX INFO: renamed from: b */
    public final void m29718b(Bundle parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        if (((parameters.getInt("previous") & 2) != 0) || C4322M.m19018q()) {
            this.f26980a.m29876w("fb_sdk_settings_changed", null, parameters);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m29719c(String str, double d10, Bundle bundle) {
        if (C4322M.m19018q()) {
            this.f26980a.m29872r(str, d10, bundle);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m29720d(String str, Bundle bundle) {
        if (C4322M.m19018q()) {
            this.f26980a.m29873s(str, bundle);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m29721e(String str, String str2) {
        this.f26980a.m29875v(str, str2);
    }

    /* JADX INFO: renamed from: f */
    public final void m29722f(String str) {
        if (C4322M.m19018q()) {
            this.f26980a.m29876w(str, null, null);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m29723g(String str, Bundle bundle) {
        if (C4322M.m19018q()) {
            this.f26980a.m29876w(str, null, bundle);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m29724h(String str, Double d10, Bundle bundle) {
        if (C4322M.m19018q()) {
            this.f26980a.m29876w(str, d10, bundle);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m29725i(String str, BigDecimal bigDecimal, Currency currency, Bundle bundle, C6798Q c6798q) {
        if (C4322M.m19018q()) {
            this.f26980a.m29877x(str, bigDecimal, currency, bundle, c6798q);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m29726j(BigDecimal bigDecimal, Currency currency, Bundle bundle, C6798Q c6798q) {
        if (C4322M.m19018q()) {
            this.f26980a.m29868C(bigDecimal, currency, bundle, c6798q);
        }
    }

    public C6797P(Context context) {
        this(new C6825t(context, (String) null, (C4335a) null));
    }

    public C6797P(Context context, String str) {
        this(new C6825t(context, str, (C4335a) null));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6797P(String activityName, String str, C4335a c4335a) {
        this(new C6825t(activityName, str, c4335a));
        Intrinsics.checkNotNullParameter(activityName, "activityName");
    }
}
