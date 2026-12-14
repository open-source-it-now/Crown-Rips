package io.sentry.util;

import io.sentry.InterfaceC7411e0;

/* JADX INFO: renamed from: io.sentry.util.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7694p {

    /* JADX INFO: renamed from: b */
    private final a f29840b;

    /* JADX INFO: renamed from: a */
    private volatile Object f29839a = null;

    /* JADX INFO: renamed from: c */
    private final C7678a f29841c = new C7678a();

    /* JADX INFO: renamed from: io.sentry.util.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        Object mo30661a();
    }

    public C7694p(a aVar) {
        this.f29840b = aVar;
    }

    /* JADX INFO: renamed from: a */
    public Object m33419a() {
        if (this.f29839a == null) {
            InterfaceC7411e0 interfaceC7411e0M33360a = this.f29841c.m33360a();
            try {
                if (this.f29839a == null) {
                    this.f29839a = this.f29840b.mo30661a();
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
        return this.f29839a;
    }

    /* JADX INFO: renamed from: b */
    public void m33420b() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f29841c.m33360a();
        try {
            this.f29839a = null;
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

    /* JADX INFO: renamed from: c */
    public void m33421c(Object obj) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f29841c.m33360a();
        try {
            this.f29839a = obj;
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
}
