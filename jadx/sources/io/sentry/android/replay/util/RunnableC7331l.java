package io.sentry.android.replay.util;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.util.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC7331l implements Runnable {

    /* JADX INFO: renamed from: a */
    private final String f28851a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ Runnable f28852b;

    public RunnableC7331l(String taskName, Runnable delegate) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f28851a = taskName;
        this.f28852b = delegate;
    }

    /* JADX INFO: renamed from: a */
    public final String m31797a() {
        return this.f28851a;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f28852b.run();
    }
}
