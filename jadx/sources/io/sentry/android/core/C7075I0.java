package io.sentry.android.core;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: io.sentry.android.core.I0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7075I0 {

    /* JADX INFO: renamed from: a */
    private final Handler f27921a;

    C7075I0() {
        this(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: a */
    public Thread m30953a() {
        return this.f27921a.getLooper().getThread();
    }

    /* JADX INFO: renamed from: b */
    public void m30954b(Runnable runnable) {
        this.f27921a.post(runnable);
    }

    C7075I0(Looper looper) {
        this.f27921a = new Handler(looper);
    }
}
