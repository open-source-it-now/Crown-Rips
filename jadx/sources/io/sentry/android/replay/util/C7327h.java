package io.sentry.android.replay.util;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.util.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7327h {

    /* JADX INFO: renamed from: a */
    private final Handler f28846a;

    public C7327h(Looper looper) {
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.f28846a = new Handler(looper);
    }

    /* JADX INFO: renamed from: a */
    public final Handler m31787a() {
        return this.f28846a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m31788b(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        return this.f28846a.post(runnable);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m31789c(Runnable runnable, long j10) {
        Handler handler = this.f28846a;
        if (runnable == null) {
            return false;
        }
        return handler.postDelayed(runnable, j10);
    }

    /* JADX INFO: renamed from: d */
    public final void m31790d(Runnable runnable) {
        Handler handler = this.f28846a;
        if (runnable == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C7327h(Looper looper, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            looper = Looper.getMainLooper();
            Intrinsics.checkNotNullExpressionValue(looper, "getMainLooper(...)");
        }
        this(looper);
    }
}
