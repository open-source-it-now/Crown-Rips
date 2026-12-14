package io.sentry.android.replay.util;

import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC7405d0;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.util.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7325f {
    /* JADX INFO: renamed from: b */
    public static final Future m31785b(InterfaceC7405d0 interfaceC7405d0, final C7725w3 options, final String taskName, final Runnable task) {
        Intrinsics.checkNotNullParameter(interfaceC7405d0, "<this>");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(task, "task");
        try {
            return interfaceC7405d0.submit(new Runnable() { // from class: io.sentry.android.replay.util.e
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC7325f.m31786c(task, options, taskName);
                }
            });
        } catch (Throwable th) {
            options.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to submit task " + taskName + " to executor", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m31786c(Runnable runnable, C7725w3 c7725w3, String str) {
        try {
            runnable.run();
        } catch (Throwable th) {
            c7725w3.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to execute task " + str, th);
        }
    }
}
