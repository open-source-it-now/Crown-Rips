package p366e3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import p415i1.C6797P;
import p430j3.C7754a;
import p454l0.C8143a;

/* JADX INFO: renamed from: e3.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6133c extends BroadcastReceiver {

    /* JADX INFO: renamed from: c */
    private static C6133c f23247c;

    /* JADX INFO: renamed from: a */
    private final Context f23249a;

    /* JADX INFO: renamed from: b */
    public static final a f23246b = new a(null);

    /* JADX INFO: renamed from: d */
    private static final String f23248d = "com.parse.bolts.measurement_event";

    /* JADX INFO: renamed from: e3.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C6133c m26239a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (C6133c.m26234a() != null) {
                return C6133c.m26234a();
            }
            C6133c c6133c = new C6133c(context, null);
            C6133c.m26235b(c6133c);
            C6133c.m26236c(c6133c);
            return C6133c.m26234a();
        }

        private a() {
        }
    }

    public /* synthetic */ C6133c(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C6133c m26234a() {
        if (C7754a.m33777c(C6133c.class)) {
            return null;
        }
        try {
            return f23247c;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6133c.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ void m26235b(C6133c c6133c) {
        if (C7754a.m33777c(C6133c.class)) {
            return;
        }
        try {
            c6133c.m26238e();
        } catch (Throwable th) {
            C7754a.m33776b(th, C6133c.class);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ void m26236c(C6133c c6133c) {
        if (C7754a.m33777c(C6133c.class)) {
            return;
        }
        try {
            f23247c = c6133c;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6133c.class);
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m26237d() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C8143a c8143aM35083b = C8143a.m35083b(this.f23249a);
            Intrinsics.checkNotNullExpressionValue(c8143aM35083b, "getInstance(applicationContext)");
            c8143aM35083b.m35087e(this);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m26238e() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C8143a c8143aM35083b = C8143a.m35083b(this.f23249a);
            Intrinsics.checkNotNullExpressionValue(c8143aM35083b, "getInstance(applicationContext)");
            c8143aM35083b.m35085c(this, new IntentFilter(f23248d));
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    public final void finalize() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            m26237d();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C6797P c6797p = new C6797P(context);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("bf_");
            sb2.append(intent != null ? intent.getStringExtra("event_name") : null);
            String string = sb2.toString();
            Bundle bundleExtra = intent != null ? intent.getBundleExtra("event_args") : null;
            Bundle bundle = new Bundle();
            Set<String> setKeySet = bundleExtra != null ? bundleExtra.keySet() : null;
            if (setKeySet != null) {
                for (String key : setKeySet) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    bundle.putString(new Regex("[ -]*$").replace(new Regex("^[ -]*").replace(new Regex("[^0-9a-zA-Z _-]").replace(key, "-"), ""), ""), (String) bundleExtra.get(key));
                }
            }
            c6797p.m29720d(string, bundle);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    private C6133c(Context context) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.f23249a = applicationContext;
    }
}
