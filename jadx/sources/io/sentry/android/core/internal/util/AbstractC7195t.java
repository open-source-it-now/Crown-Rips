package io.sentry.android.core.internal.util;

import android.content.Context;
import android.os.Process;
import io.sentry.util.AbstractC7706w;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7195t {
    /* JADX INFO: renamed from: a */
    public static boolean m31328a(Context context, String str) {
        AbstractC7706w.m33458c(context, "The application context is required.");
        return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }
}
