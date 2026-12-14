package io.sentry.android.core.internal.util;

import android.os.StrictMode;
import io.sentry.util.runtime.InterfaceC7697a;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7183h implements InterfaceC7697a {
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m31304c(Runnable runnable) {
        runnable.run();
        return null;
    }

    @Override // io.sentry.util.runtime.InterfaceC7697a
    /* JADX INFO: renamed from: a */
    public void mo31305a(final Runnable runnable) {
        mo31306b(new InterfaceC7697a.a() { // from class: io.sentry.android.core.internal.util.g
            @Override // io.sentry.util.runtime.InterfaceC7697a.a
            public final Object run() {
                return C7183h.m31304c(runnable);
            }
        });
    }

    @Override // io.sentry.util.runtime.InterfaceC7697a
    /* JADX INFO: renamed from: b */
    public Object mo31306b(InterfaceC7697a.a aVar) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        StrictMode.setThreadPolicy(StrictMode.ThreadPolicy.LAX);
        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
        try {
            return aVar.run();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
            StrictMode.setVmPolicy(vmPolicy);
        }
    }
}
