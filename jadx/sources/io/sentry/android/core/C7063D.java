package io.sentry.android.core;

import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC7356c0;
import io.sentry.metrics.C7511g;

/* JADX INFO: renamed from: io.sentry.android.core.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7063D extends C7511g implements AppState.InterfaceC7058a {

    /* JADX INFO: renamed from: io.sentry.android.core.D$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7063D.this.mo32463b(5000L);
        }
    }

    public C7063D(C7725w3 c7725w3, InterfaceC7356c0 interfaceC7356c0) {
        super(c7725w3, interfaceC7356c0);
        AppState.m30917p().m30921i(this);
    }

    @Override // io.sentry.metrics.C7511g, io.sentry.metrics.InterfaceC7507c
    /* JADX INFO: renamed from: a */
    public void mo30927a(boolean z10) {
        AppState.m30917p().m30919B(this);
        super.mo30927a(z10);
    }

    @Override // io.sentry.android.core.AppState.InterfaceC7058a
    /* JADX INFO: renamed from: g */
    public void mo30852g() {
        try {
            this.f29268a.getExecutorService().submit(new a());
        } catch (Throwable th) {
            this.f29268a.getLogger().mo30528a(EnumC7422f3.ERROR, th, "Failed to submit metrics flush in onBackground()", new Object[0]);
        }
    }

    @Override // io.sentry.android.core.AppState.InterfaceC7058a
    /* JADX INFO: renamed from: c */
    public void mo30851c() {
    }
}
