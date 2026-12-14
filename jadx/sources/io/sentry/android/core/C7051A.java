package io.sentry.android.core;

import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC7356c0;
import io.sentry.logger.C7498g;

/* JADX INFO: renamed from: io.sentry.android.core.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7051A extends C7498g implements AppState.InterfaceC7058a {

    /* JADX INFO: renamed from: io.sentry.android.core.A$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7051A.this.mo32422b(5000L);
        }
    }

    public C7051A(C7725w3 c7725w3, InterfaceC7356c0 interfaceC7356c0) {
        super(c7725w3, interfaceC7356c0);
        AppState.m30917p().m30921i(this);
    }

    @Override // io.sentry.logger.C7498g, io.sentry.logger.InterfaceC7494c
    /* JADX INFO: renamed from: a */
    public void mo30850a(boolean z10) {
        AppState.m30917p().m30919B(this);
        super.mo30850a(z10);
    }

    @Override // io.sentry.android.core.AppState.InterfaceC7058a
    /* JADX INFO: renamed from: g */
    public void mo30852g() {
        try {
            this.f29236a.getExecutorService().submit(new a());
        } catch (Throwable th) {
            this.f29236a.getLogger().mo30528a(EnumC7422f3.ERROR, th, "Failed to submit log flush in onBackground()", new Object[0]);
        }
    }

    @Override // io.sentry.android.core.AppState.InterfaceC7058a
    /* JADX INFO: renamed from: c */
    public void mo30851c() {
    }
}
