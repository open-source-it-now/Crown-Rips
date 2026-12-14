package io.sentry.android.core;

import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import io.sentry.AbstractC7431g2;
import io.sentry.C6974L3;
import io.sentry.C7489l1;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6947G1;
import io.sentry.InterfaceC7035Y;
import io.sentry.InterfaceC7046a0;
import io.sentry.InterfaceC7411e0;
import io.sentry.InterfaceC7527p0;
import io.sentry.android.core.performance.C7223h;
import io.sentry.android.core.performance.C7224i;
import io.sentry.android.fragment.FragmentLifecycleIntegration;
import io.sentry.android.timber.SentryTimberIntegration;
import io.sentry.util.C7678a;
import io.sentry.util.C7699s;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.sentry.android.core.S0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7096S0 {

    /* JADX INFO: renamed from: a */
    private static final long f28003a = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: b */
    protected static final C7678a f28004b = new C7678a();

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m31009b(AtomicBoolean atomicBoolean, InterfaceC7035Y interfaceC7035Y) {
        C6974L3 c6974l3Mo30422u = interfaceC7035Y.mo30422u();
        if (c6974l3Mo30422u == null || c6974l3Mo30422u.m30583k() == null) {
            return;
        }
        atomicBoolean.set(true);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m31010c(ILogger iLogger, Context context, AbstractC7431g2.a aVar, SentryAndroidOptions sentryAndroidOptions) {
        C7699s c7699s = new C7699s();
        boolean zM33425d = c7699s.m33425d("timber.log.Timber", sentryAndroidOptions);
        boolean z10 = true;
        if (!c7699s.m33425d("androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks", sentryAndroidOptions) || !c7699s.m33425d("io.sentry.android.fragment.FragmentLifecycleIntegration", sentryAndroidOptions)) {
            z10 = false;
        }
        boolean z11 = zM33425d && c7699s.m33425d("io.sentry.android.timber.SentryTimberIntegration", sentryAndroidOptions);
        boolean zM33425d2 = c7699s.m33425d("io.sentry.android.replay.ReplayIntegration", sentryAndroidOptions);
        boolean zM33425d3 = c7699s.m33425d("io.sentry.android.distribution.DistributionIntegration", sentryAndroidOptions);
        C7133e0 c7133e0 = new C7133e0(iLogger);
        C7699s c7699s2 = new C7699s();
        C7140i c7140i = new C7140i(c7699s2, sentryAndroidOptions);
        AbstractC7078K.m30973j(sentryAndroidOptions, context, iLogger, c7133e0);
        AbstractC7078K.m30972i(context, sentryAndroidOptions, c7133e0, c7699s2, c7140i, z10, z11, zM33425d2, zM33425d3);
        boolean z12 = z11;
        boolean z13 = z10;
        try {
            aVar.mo31006a(sentryAndroidOptions);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30529b(EnumC7422f3.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", th);
        }
        C7223h c7223hM31405q = C7223h.m31405q();
        if (sentryAndroidOptions.isEnablePerformanceV2() && c7133e0.m31140d() >= 24) {
            C7224i c7224iM31412l = c7223hM31405q.m31412l();
            if (c7224iM31412l.m31436m()) {
                c7224iM31412l.m31441r(Process.getStartUptimeMillis());
            }
        }
        if (context.getApplicationContext() instanceof Application) {
            c7223hM31405q.m31421v((Application) context.getApplicationContext());
        }
        C7224i c7224iM31417r = c7223hM31405q.m31417r();
        if (c7224iM31417r.m31436m()) {
            c7224iM31417r.m31441r(f28003a);
        }
        AbstractC7078K.m30971h(sentryAndroidOptions, context, c7133e0, c7699s2, c7140i, zM33425d2);
        m31011d(sentryAndroidOptions, z13, z12);
    }

    /* JADX INFO: renamed from: d */
    private static void m31011d(C7725w3 c7725w3, boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (InterfaceC7527p0 interfaceC7527p0 : c7725w3.getIntegrations()) {
            if (z10 && (interfaceC7527p0 instanceof FragmentLifecycleIntegration)) {
                arrayList2.add(interfaceC7527p0);
            }
            if (z11 && (interfaceC7527p0 instanceof SentryTimberIntegration)) {
                arrayList.add(interfaceC7527p0);
            }
            if (interfaceC7527p0 instanceof SystemEventsBreadcrumbsIntegration) {
                arrayList3.add(interfaceC7527p0);
            }
        }
        if (arrayList2.size() > 1) {
            for (int i10 = 0; i10 < arrayList2.size() - 1; i10++) {
                c7725w3.getIntegrations().remove((InterfaceC7527p0) arrayList2.get(i10));
            }
        }
        if (arrayList.size() > 1) {
            for (int i11 = 0; i11 < arrayList.size() - 1; i11++) {
                c7725w3.getIntegrations().remove((InterfaceC7527p0) arrayList.get(i11));
            }
        }
        if (arrayList3.size() > 1) {
            for (int i12 = 0; i12 < arrayList3.size() - 1; i12++) {
                c7725w3.getIntegrations().remove((InterfaceC7527p0) arrayList3.get(i12));
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m31012e(Context context, ILogger iLogger) {
        m31013f(context, iLogger, new AbstractC7431g2.a() { // from class: io.sentry.android.core.P0
            @Override // io.sentry.AbstractC7431g2.a
            /* JADX INFO: renamed from: a */
            public final void mo31006a(C7725w3 c7725w3) {
                AbstractC7096S0.m31008a((SentryAndroidOptions) c7725w3);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public static void m31013f(final Context context, final ILogger iLogger, final AbstractC7431g2.a aVar) {
        try {
            InterfaceC7411e0 interfaceC7411e0M33360a = f28004b.m33360a();
            try {
                AbstractC7431g2.m32218w(C7489l1.m32420a(SentryAndroidOptions.class), new AbstractC7431g2.a() { // from class: io.sentry.android.core.Q0
                    @Override // io.sentry.AbstractC7431g2.a
                    /* JADX INFO: renamed from: a */
                    public final void mo31006a(C7725w3 c7725w3) {
                        AbstractC7096S0.m31010c(iLogger, context, aVar, (SentryAndroidOptions) c7725w3);
                    }
                }, true);
                InterfaceC7046a0 interfaceC7046a0M32213r = AbstractC7431g2.m32213r();
                if (AbstractC7205k0.m31360s()) {
                    if (interfaceC7046a0M32213r.mo30559j().isEnableAutoSessionTracking()) {
                        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        interfaceC7046a0M32213r.m30830o(new InterfaceC6947G1() { // from class: io.sentry.android.core.R0
                            @Override // io.sentry.InterfaceC6947G1
                            /* JADX INFO: renamed from: a */
                            public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                                AbstractC7096S0.m31009b(atomicBoolean, interfaceC7035Y);
                            }
                        });
                        if (!atomicBoolean.get()) {
                            interfaceC7046a0M32213r.mo30562n();
                        }
                    }
                    interfaceC7046a0M32213r.mo30559j().getReplayController().start();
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
        } catch (IllegalAccessException e10) {
            iLogger.mo30529b(EnumC7422f3.FATAL, "Fatal error during SentryAndroid.init(...)", e10);
            throw new RuntimeException("Failed to initialize Sentry's SDK", e10);
        } catch (InstantiationException e11) {
            iLogger.mo30529b(EnumC7422f3.FATAL, "Fatal error during SentryAndroid.init(...)", e11);
            throw new RuntimeException("Failed to initialize Sentry's SDK", e11);
        } catch (NoSuchMethodException e12) {
            iLogger.mo30529b(EnumC7422f3.FATAL, "Fatal error during SentryAndroid.init(...)", e12);
            throw new RuntimeException("Failed to initialize Sentry's SDK", e12);
        } catch (InvocationTargetException e13) {
            iLogger.mo30529b(EnumC7422f3.FATAL, "Fatal error during SentryAndroid.init(...)", e13);
            throw new RuntimeException("Failed to initialize Sentry's SDK", e13);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m31014g(Context context, AbstractC7431g2.a aVar) {
        m31013f(context, new C7245z(), aVar);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m31008a(SentryAndroidOptions sentryAndroidOptions) {
    }
}
