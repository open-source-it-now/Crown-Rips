package io.sentry;

import io.sentry.util.C7678a;
import java.io.File;

/* JADX INFO: renamed from: io.sentry.n2 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7516n2 {

    /* JADX INFO: renamed from: d */
    private static final C7516n2 f29295d = new C7516n2();

    /* JADX INFO: renamed from: a */
    private boolean f29296a;

    /* JADX INFO: renamed from: b */
    private Boolean f29297b;

    /* JADX INFO: renamed from: c */
    private final C7678a f29298c = new C7678a();

    private C7516n2() {
    }

    /* JADX INFO: renamed from: a */
    public static C7516n2 m32479a() {
        return f29295d;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x004e  */
    /* JADX INFO: renamed from: b */
    public Boolean m32480b(String str, boolean z10) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f29298c.m33360a();
        try {
            if (this.f29296a) {
                Boolean bool = this.f29297b;
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
                return bool;
            }
            if (str == null) {
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
                return null;
            }
            boolean z11 = true;
            this.f29296a = true;
            File file = new File(str, "last_crash");
            File file2 = new File(str, ".sentry-native/last_crash");
            try {
                try {
                    if (!file.exists()) {
                        if (!file2.exists()) {
                            z11 = false;
                        } else if (z10) {
                            file2.delete();
                        }
                        this.f29297b = Boolean.valueOf(z11);
                        if (interfaceC7411e0M33360a != null) {
                            interfaceC7411e0M33360a.close();
                        }
                        return this.f29297b;
                    }
                    file.delete();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
            }
            this.f29297b = Boolean.valueOf(z11);
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return this.f29297b;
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
    public void m32481c() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f29298c.m33360a();
        try {
            this.f29296a = false;
            this.f29297b = null;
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

    /* JADX INFO: renamed from: d */
    public void m32482d(boolean z10) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f29298c.m33360a();
        try {
            if (!this.f29296a) {
                this.f29297b = Boolean.valueOf(z10);
                this.f29296a = true;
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
}
