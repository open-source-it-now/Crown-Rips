package io.sentry.android.core;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC3752m;
import androidx.lifecycle.ProcessLifecycleOwner;
import io.sentry.C6981N0;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7411e0;
import io.sentry.android.core.internal.util.C7185j;
import io.sentry.util.C7678a;
import java.io.Closeable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class AppState implements Closeable {

    /* JADX INFO: renamed from: e */
    private static AppState f27886e = new AppState();

    /* JADX INFO: renamed from: b */
    private volatile LifecycleObserver f27888b;

    /* JADX INFO: renamed from: a */
    private final C7678a f27887a = new C7678a();

    /* JADX INFO: renamed from: c */
    private C7075I0 f27889c = new C7075I0();

    /* JADX INFO: renamed from: d */
    private volatile Boolean f27890d = null;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public final class LifecycleObserver implements DefaultLifecycleObserver {

        /* JADX INFO: renamed from: a */
        final List f27891a = new C7057a();

        /* JADX INFO: renamed from: io.sentry.android.core.AppState$LifecycleObserver$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class C7057a extends CopyOnWriteArrayList {
            C7057a() {
            }

            @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean add(InterfaceC7058a interfaceC7058a) {
                boolean zAdd = super.add(interfaceC7058a);
                if (Boolean.FALSE.equals(AppState.this.f27890d)) {
                    interfaceC7058a.mo30851c();
                    return zAdd;
                }
                if (Boolean.TRUE.equals(AppState.this.f27890d)) {
                    interfaceC7058a.mo30852g();
                }
                return zAdd;
            }
        }

        public LifecycleObserver() {
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onStart(InterfaceC3752m interfaceC3752m) {
            AppState.this.m30920U(false);
            Iterator it = this.f27891a.iterator();
            while (it.hasNext()) {
                ((InterfaceC7058a) it.next()).mo30851c();
            }
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onStop(InterfaceC3752m interfaceC3752m) {
            AppState.this.m30920U(true);
            Iterator it = this.f27891a.iterator();
            while (it.hasNext()) {
                ((InterfaceC7058a) it.next()).mo30852g();
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.AppState$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC7058a {
        /* JADX INFO: renamed from: c */
        void mo30851c();

        /* JADX INFO: renamed from: g */
        void mo30852g();
    }

    private AppState() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public void m30911F(LifecycleObserver lifecycleObserver) {
        if (lifecycleObserver != null) {
            ProcessLifecycleOwner.m16236k().getLifecycle().mo16261d(lifecycleObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m30915j(ILogger iLogger) {
        LifecycleObserver lifecycleObserver = this.f27888b;
        if (lifecycleObserver != null) {
            try {
                ProcessLifecycleOwner.m16236k().getLifecycle().mo16258a(lifecycleObserver);
            } catch (Throwable th) {
                this.f27888b = null;
                iLogger.mo30529b(EnumC7422f3.ERROR, "AppState failed to get Lifecycle and could not install lifecycle observer.", th);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    private void m30916o(final ILogger iLogger) {
        if (this.f27888b != null) {
            return;
        }
        try {
            ProcessLifecycleOwner.Companion companion = ProcessLifecycleOwner.INSTANCE;
            this.f27888b = new LifecycleObserver();
            if (C7185j.m31308e().mo31311c()) {
                m30915j(iLogger);
            } else {
                this.f27889c.m30954b(new Runnable() { // from class: io.sentry.android.core.Z
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f28089a.m30915j(iLogger);
                    }
                });
            }
        } catch (ClassNotFoundException unused) {
            iLogger.mo30530c(EnumC7422f3.WARNING, "androidx.lifecycle is not available, some features might not be properly working,e.g. Session Tracking, Network and System Events breadcrumbs, etc.", new Object[0]);
        } catch (Throwable th) {
            iLogger.mo30529b(EnumC7422f3.ERROR, "AppState could not register lifecycle observer", th);
        }
    }

    /* JADX INFO: renamed from: p */
    public static AppState m30917p() {
        return f27886e;
    }

    /* JADX INFO: renamed from: A */
    public void m30918A(C7725w3 c7725w3) {
        if (this.f27888b != null) {
            return;
        }
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27887a.m33360a();
        try {
            m30916o(c7725w3 != null ? c7725w3.getLogger() : C6981N0.m30595e());
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: B */
    public void m30919B(InterfaceC7058a interfaceC7058a) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27887a.m33360a();
        try {
            if (this.f27888b != null) {
                this.f27888b.f27891a.remove(interfaceC7058a);
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: U */
    void m30920U(boolean z10) {
        this.f27890d = Boolean.valueOf(z10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m30923x0();
    }

    /* JADX INFO: renamed from: i */
    public void m30921i(InterfaceC7058a interfaceC7058a) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27887a.m33360a();
        try {
            m30916o(C6981N0.m30595e());
            if (this.f27888b != null) {
                this.f27888b.f27891a.add(interfaceC7058a);
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: v */
    public Boolean m30922v() {
        return this.f27890d;
    }

    /* JADX INFO: renamed from: x0 */
    public void m30923x0() {
        if (this.f27888b == null) {
            return;
        }
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27887a.m33360a();
        try {
            final LifecycleObserver lifecycleObserver = this.f27888b;
            this.f27888b.f27891a.clear();
            this.f27888b = null;
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            if (C7185j.m31308e().mo31311c()) {
                m30911F(lifecycleObserver);
            } else {
                this.f27889c.m30954b(new Runnable() { // from class: io.sentry.android.core.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f28094a.m30911F(lifecycleObserver);
                    }
                });
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
