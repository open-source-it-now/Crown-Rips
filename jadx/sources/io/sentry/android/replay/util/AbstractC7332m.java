package io.sentry.android.replay.util;

import io.sentry.util.C7709z;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.util.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7332m {
    /* JADX INFO: renamed from: a */
    public static final boolean m31798a(C7709z c7709z, Double d10) {
        Intrinsics.checkNotNullParameter(c7709z, "<this>");
        return d10 != null && d10.doubleValue() >= c7709z.m33466c();
    }
}
