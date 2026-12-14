package p566u1;

import android.content.Context;
import android.os.Bundle;
import com.facebook.EnumC4334Z;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6114J;
import p415i1.C6797P;
import p415i1.C6821p;
import p430j3.C7754a;

/* JADX INFO: renamed from: u1.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9112o {

    /* JADX INFO: renamed from: a */
    public static final C9112o f34264a = new C9112o();

    /* JADX INFO: renamed from: b */
    private static final String f34265b = C9112o.class.getCanonicalName();

    /* JADX INFO: renamed from: c */
    private static final long[] f34266c = {300000, 900000, 1800000, 3600000, 21600000, 43200000, 86400000, 172800000, 259200000, 604800000, 1209600000, 1814400000, 2419200000L, 5184000000L, 7776000000L, 10368000000L, 12960000000L, 15552000000L, 31536000000L};

    private C9112o() {
    }

    /* JADX INFO: renamed from: a */
    public static final int m39210a(long j10) {
        if (C7754a.m33777c(C9112o.class)) {
            return 0;
        }
        int i10 = 0;
        while (true) {
            try {
                long[] jArr = f34266c;
                if (i10 >= jArr.length || jArr[i10] >= j10) {
                    break;
                }
                i10++;
            } catch (Throwable th) {
                C7754a.m33776b(th, C9112o.class);
                return 0;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public static final void m39211b(String activityName, C9113p c9113p, String str, Context context) {
        String string;
        if (C7754a.m33777c(C9112o.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            Intrinsics.checkNotNullParameter(context, "context");
            if (c9113p == null || (string = c9113p.toString()) == null) {
                string = "Unclassified";
            }
            Bundle bundle = new Bundle();
            bundle.putString("fb_mobile_launch_source", string);
            C6797P.a aVar = C6797P.f26979b;
            C6797P c6797pM29728b = aVar.m29728b(activityName, str, null);
            c6797pM29728b.m29720d("fb_mobile_activate_app", bundle);
            if (aVar.m29730d() != C6821p.b.EXPLICIT_ONLY) {
                c6797pM29728b.m29717a();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9112o.class);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m39212c() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C6114J.a aVar = C6114J.f23131e;
            EnumC4334Z enumC4334Z = EnumC4334Z.APP_EVENTS;
            String str = f34265b;
            Intrinsics.m34619d(str);
            aVar.m25948b(enumC4334Z, str, "Clock skew detected");
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m39213d(String activityName, C9111n c9111n, String str) {
        long jLongValue;
        String string;
        if (C7754a.m33777c(C9112o.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            if (c9111n == null) {
                return;
            }
            Long lM39196b = c9111n.m39196b();
            if (lM39196b != null) {
                jLongValue = lM39196b.longValue();
            } else {
                Long lM39199e = c9111n.m39199e();
                jLongValue = 0 - (lM39199e != null ? lM39199e.longValue() : 0L);
            }
            if (jLongValue < 0) {
                f34264a.m39212c();
                jLongValue = 0;
            }
            long jM39200f = c9111n.m39200f();
            if (jM39200f < 0) {
                f34264a.m39212c();
                jM39200f = 0;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("fb_mobile_app_interruptions", c9111n.m39197c());
            C8014J c8014j = C8014J.f30729a;
            String str2 = String.format(Locale.ROOT, "session_quanta_%d", Arrays.copyOf(new Object[]{Integer.valueOf(m39210a(jLongValue))}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(locale, format, *args)");
            bundle.putString("fb_mobile_time_between_sessions", str2);
            C9113p c9113pM39201g = c9111n.m39201g();
            if (c9113pM39201g == null || (string = c9113pM39201g.toString()) == null) {
                string = "Unclassified";
            }
            bundle.putString("fb_mobile_launch_source", string);
            Long lM39199e2 = c9111n.m39199e();
            bundle.putLong("_logTime", (lM39199e2 != null ? lM39199e2.longValue() : 0L) / ((long) 1000));
            C6797P.f26979b.m29728b(activityName, str, null).m29719c("fb_mobile_deactivate_app", jM39200f / 1000, bundle);
        } catch (Throwable th) {
            C7754a.m33776b(th, C9112o.class);
        }
    }
}
