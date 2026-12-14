package io.sentry.android.core;

import android.content.Context;
import io.sentry.InterfaceC7527p0;

/* JADX INFO: renamed from: io.sentry.android.core.U */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7105U {
    /* JADX INFO: renamed from: a */
    public static InterfaceC7527p0 m31037a(Context context, C7133e0 c7133e0) {
        return c7133e0.m31140d() >= 30 ? new AnrV2Integration(context) : new AnrIntegration(context);
    }
}
