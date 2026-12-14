package io.sentry.android.core.internal.util;

import io.sentry.protocol.C7552e;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7190o {
    /* JADX INFO: renamed from: a */
    public static C7552e.b m31321a(int i10) {
        if (i10 == 1) {
            return C7552e.b.PORTRAIT;
        }
        if (i10 != 2) {
            return null;
        }
        return C7552e.b.LANDSCAPE;
    }
}
