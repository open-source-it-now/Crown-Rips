package io.sentry.android.core;

import android.content.Context;
import android.os.Build;
import io.sentry.AbstractC7487l;
import io.sentry.C6997Q1;
import io.sentry.C7712v1;
import io.sentry.C7723w1;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7405d0;
import io.sentry.InterfaceC7411e0;
import io.sentry.InterfaceC7477j0;
import io.sentry.InterfaceC7483k0;
import io.sentry.android.core.internal.util.C7175E;
import io.sentry.android.core.internal.util.C7188m;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7678a;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.sentry.android.core.P */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7090P implements InterfaceC7483k0 {

    /* JADX INFO: renamed from: a */
    private final Context f27978a;

    /* JADX INFO: renamed from: b */
    private final ILogger f27979b;

    /* JADX INFO: renamed from: c */
    private final String f27980c;

    /* JADX INFO: renamed from: d */
    private final boolean f27981d;

    /* JADX INFO: renamed from: e */
    private final int f27982e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC7405d0 f27983f;

    /* JADX INFO: renamed from: g */
    private final C7133e0 f27984g;

    /* JADX INFO: renamed from: h */
    private boolean f27985h;

    /* JADX INFO: renamed from: i */
    private final AtomicBoolean f27986i;

    /* JADX INFO: renamed from: j */
    private final C7175E f27987j;

    /* JADX INFO: renamed from: k */
    private volatile C7723w1 f27988k;

    /* JADX INFO: renamed from: l */
    private volatile C7082M f27989l;

    /* JADX INFO: renamed from: m */
    private long f27990m;

    /* JADX INFO: renamed from: n */
    private long f27991n;

    /* JADX INFO: renamed from: o */
    private Date f27992o;

    /* JADX INFO: renamed from: p */
    private final C7678a f27993p;

    public C7090P(Context context, SentryAndroidOptions sentryAndroidOptions, C7133e0 c7133e0, C7175E c7175e) {
        this(context, c7133e0, c7175e, sentryAndroidOptions.getLogger(), sentryAndroidOptions.getProfilingTracesDirPath(), sentryAndroidOptions.isProfilingEnabled(), sentryAndroidOptions.getProfilingTracesHz(), sentryAndroidOptions.getExecutorService());
    }

    /* JADX INFO: renamed from: d */
    private void m31001d() {
        if (this.f27985h) {
            return;
        }
        this.f27985h = true;
        if (!this.f27981d) {
            this.f27979b.mo30530c(EnumC7422f3.INFO, "Profiling is disabled in options.", new Object[0]);
            return;
        }
        String str = this.f27980c;
        if (str == null) {
            this.f27979b.mo30530c(EnumC7422f3.WARNING, "Disabling profiling because no profiling traces dir path is defined in options.", new Object[0]);
            return;
        }
        int i10 = this.f27982e;
        if (i10 <= 0) {
            this.f27979b.mo30530c(EnumC7422f3.WARNING, "Disabling profiling because trace rate is set to %d", Integer.valueOf(i10));
        } else {
            this.f27989l = new C7082M(str, ((int) TimeUnit.SECONDS.toMicros(1L)) / this.f27982e, this.f27987j, this.f27983f, this.f27979b);
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m31002e() {
        C7082M.c cVarM30986j;
        if (this.f27989l == null || (cVarM30986j = this.f27989l.m30986j()) == null) {
            return false;
        }
        this.f27990m = cVarM30986j.f27947a;
        this.f27991n = cVarM30986j.f27948b;
        this.f27992o = cVarM30986j.f27949c;
        return true;
    }

    /* JADX INFO: renamed from: f */
    private C7712v1 m31003f(String str, String str2, String str3, boolean z10, List list, C7725w3 c7725w3) {
        if (this.f27984g.m31140d() < 22 || this.f27989l == null) {
            return null;
        }
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27993p.m33360a();
        try {
            C7723w1 c7723w1 = this.f27988k;
            if (c7723w1 == null || !c7723w1.m33597h().equals(str2)) {
                this.f27979b.mo30530c(EnumC7422f3.INFO, "Transaction %s (%s) finished, but was not currently being profiled. Skipping", str, str3);
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
                return null;
            }
            this.f27988k = null;
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            this.f27979b.mo30530c(EnumC7422f3.DEBUG, "Transaction %s (%s) finished.", str, str3);
            C7082M.b bVarM30984g = this.f27989l.m30984g(false, list);
            this.f27986i.set(false);
            if (bVarM30984g == null) {
                return null;
            }
            long j10 = bVarM30984g.f27942a - this.f27990m;
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(c7723w1);
            c7723w1.m33600k(Long.valueOf(bVarM30984g.f27942a), Long.valueOf(this.f27990m), Long.valueOf(bVarM30984g.f27943b), Long.valueOf(this.f27991n));
            Long lM31470s = c7725w3 instanceof SentryAndroidOptions ? C7235u0.m31456k(this.f27978a, (SentryAndroidOptions) c7725w3).m31470s() : null;
            String string = lM31470s != null ? Long.toString(lM31470s.longValue()) : "0";
            String[] strArr = Build.SUPPORTED_ABIS;
            return new C7712v1(bVarM30984g.f27944c, this.f27992o, arrayList, str, str2, str3, Long.toString(j10), this.f27984g.m31140d(), (strArr == null || strArr.length <= 0) ? "" : strArr[0], new Callable() { // from class: io.sentry.android.core.O
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return C7188m.m31317a().m31319c();
                }
            }, this.f27984g.m31138b(), this.f27984g.m31139c(), this.f27984g.m31141e(), this.f27984g.m31142f(), string, c7725w3.getProguardUuid(), c7725w3.getRelease(), c7725w3.getEnvironment(), (bVarM30984g.f27946e || z10) ? "timeout" : "normal", bVarM30984g.f27945d);
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a == null) {
                throw th;
            }
            try {
                interfaceC7411e0M33360a.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // io.sentry.InterfaceC7483k0
    /* JADX INFO: renamed from: a */
    public C7712v1 mo31004a(InterfaceC7477j0 interfaceC7477j0, List list, C7725w3 c7725w3) {
        return m31003f(interfaceC7477j0.getName(), interfaceC7477j0.mo30517n().toString(), interfaceC7477j0.mo30519p().m30652p().toString(), false, list, c7725w3);
    }

    @Override // io.sentry.InterfaceC7483k0
    /* JADX INFO: renamed from: b */
    public void mo31005b(InterfaceC7477j0 interfaceC7477j0) {
        if (this.f27986i.get() && this.f27988k == null) {
            InterfaceC7411e0 interfaceC7411e0M33360a = this.f27993p.m33360a();
            try {
                if (this.f27986i.get() && this.f27988k == null) {
                    this.f27988k = new C7723w1(interfaceC7477j0, Long.valueOf(this.f27990m), Long.valueOf(this.f27991n));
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

    @Override // io.sentry.InterfaceC7483k0
    public void close() {
        C7090P c7090p;
        C7723w1 c7723w1 = this.f27988k;
        if (c7723w1 != null) {
            c7090p = this;
            c7090p.m31003f(c7723w1.m33598i(), c7723w1.m33597h(), c7723w1.m33599j(), true, null, C6997Q1.m30636z().mo30559j());
        } else {
            c7090p = this;
        }
        c7090p.f27986i.set(false);
        if (c7090p.f27989l != null) {
            c7090p.f27989l.m30983f();
        }
    }

    @Override // io.sentry.InterfaceC7483k0
    public boolean isRunning() {
        return this.f27986i.get();
    }

    @Override // io.sentry.InterfaceC7483k0
    public void start() {
        if (this.f27984g.m31140d() >= 22 && !this.f27986i.getAndSet(true)) {
            m31001d();
            if (m31002e()) {
                this.f27979b.mo30530c(EnumC7422f3.DEBUG, "Profiler started.", new Object[0]);
                return;
            }
            if (this.f27989l != null && this.f27989l.m30985h()) {
                this.f27979b.mo30530c(EnumC7422f3.WARNING, "A profile is already running. This profile will be ignored.", new Object[0]);
                return;
            }
            InterfaceC7411e0 interfaceC7411e0M33360a = this.f27993p.m33360a();
            try {
                this.f27988k = null;
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
                this.f27986i.set(false);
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

    public C7090P(Context context, C7133e0 c7133e0, C7175E c7175e, ILogger iLogger, String str, boolean z10, int i10, InterfaceC7405d0 interfaceC7405d0) {
        this.f27985h = false;
        this.f27986i = new AtomicBoolean(false);
        this.f27989l = null;
        this.f27993p = new C7678a();
        this.f27978a = (Context) AbstractC7706w.m33458c(AbstractC7205k0.m31348g(context), "The application context is required");
        this.f27979b = (ILogger) AbstractC7706w.m33458c(iLogger, "ILogger is required");
        this.f27987j = (C7175E) AbstractC7706w.m33458c(c7175e, "SentryFrameMetricsCollector is required");
        this.f27984g = (C7133e0) AbstractC7706w.m33458c(c7133e0, "The BuildInfoProvider is required.");
        this.f27980c = str;
        this.f27981d = z10;
        this.f27982e = i10;
        this.f27983f = (InterfaceC7405d0) AbstractC7706w.m33458c(interfaceC7405d0, "The ISentryExecutorService is required.");
        this.f27992o = AbstractC7487l.m32407d();
    }
}
