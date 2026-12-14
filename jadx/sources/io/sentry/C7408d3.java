package io.sentry;

import io.sentry.protocol.C7575y;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7678a;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: io.sentry.d3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7408d3 {

    /* JADX INFO: renamed from: c */
    private static volatile C7408d3 f29070c;

    /* JADX INFO: renamed from: d */
    private static final C7678a f29071d = new C7678a();

    /* JADX INFO: renamed from: e */
    private static volatile Boolean f29072e = null;

    /* JADX INFO: renamed from: f */
    private static final C7678a f29073f = new C7678a();

    /* JADX INFO: renamed from: a */
    private final Set f29074a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b */
    private final Set f29075b = new CopyOnWriteArraySet();

    private C7408d3() {
    }

    /* JADX INFO: renamed from: d */
    public static C7408d3 m32082d() {
        if (f29070c == null) {
            InterfaceC7411e0 interfaceC7411e0M33360a = f29071d.m33360a();
            try {
                if (f29070c == null) {
                    f29070c = new C7408d3();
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
        return f29070c;
    }

    /* JADX INFO: renamed from: a */
    public void m32083a(String str) {
        AbstractC7706w.m33458c(str, "integration is required.");
        this.f29074a.add(str);
    }

    /* JADX INFO: renamed from: b */
    public void m32084b(String str, String str2) {
        AbstractC7706w.m33458c(str, "name is required.");
        AbstractC7706w.m33458c(str2, "version is required.");
        this.f29075b.add(new C7575y(str, str2));
        InterfaceC7411e0 interfaceC7411e0M33360a = f29073f.m33360a();
        try {
            f29072e = null;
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
    public boolean m32085c(ILogger iLogger) {
        Boolean bool = f29072e;
        if (bool != null) {
            return bool.booleanValue();
        }
        InterfaceC7411e0 interfaceC7411e0M33360a = f29073f.m33360a();
        try {
            boolean z10 = false;
            for (C7575y c7575y : this.f29075b) {
                if (c7575y.m32953a().startsWith("maven:io.sentry:") && !"8.31.0".equalsIgnoreCase(c7575y.m32954b())) {
                    iLogger.mo30530c(EnumC7422f3.ERROR, "The Sentry SDK has been configured with mixed versions. Expected %s to match core SDK version %s but was %s", c7575y.m32953a(), "8.31.0", c7575y.m32954b());
                    z10 = true;
                }
            }
            if (z10) {
                EnumC7422f3 enumC7422f3 = EnumC7422f3.ERROR;
                iLogger.mo30530c(enumC7422f3, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
                iLogger.mo30530c(enumC7422f3, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
                iLogger.mo30530c(enumC7422f3, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
                iLogger.mo30530c(enumC7422f3, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
            }
            f29072e = Boolean.valueOf(z10);
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return z10;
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

    /* JADX INFO: renamed from: e */
    public Set m32086e() {
        return this.f29074a;
    }

    /* JADX INFO: renamed from: f */
    public Set m32087f() {
        return this.f29075b;
    }
}
