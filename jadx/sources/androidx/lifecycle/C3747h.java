package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3747h {

    /* JADX INFO: renamed from: a */
    public static final C3747h f14938a = new C3747h();

    /* JADX INFO: renamed from: b */
    private static final AtomicBoolean f14939b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: androidx.lifecycle.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC3742c {
        @Override // androidx.lifecycle.AbstractC3742c, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            FragmentC3762w.f14957b.m16302b(activity);
        }
    }

    private C3747h() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m16271a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (f14939b.getAndSet(true)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m34620e(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new a());
    }
}
