package io.sentry.android.core.performance;

import android.view.Window;
import io.sentry.android.core.internal.gestures.AbstractWindowCallbackC7152j;

/* JADX INFO: renamed from: io.sentry.android.core.performance.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7225j extends AbstractWindowCallbackC7152j {

    /* JADX INFO: renamed from: b */
    private final Runnable f28406b;

    public C7225j(Window.Callback callback, Runnable runnable) {
        super(callback);
        this.f28406b = runnable;
    }

    @Override // io.sentry.android.core.internal.gestures.AbstractWindowCallbackC7152j, android.view.Window.Callback
    public void onContentChanged() {
        super.onContentChanged();
        this.f28406b.run();
    }
}
