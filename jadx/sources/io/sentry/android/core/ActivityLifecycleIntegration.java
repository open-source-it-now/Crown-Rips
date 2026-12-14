package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import io.sentry.AbstractC7523o2;
import io.sentry.C6937E1;
import io.sentry.C6945G;
import io.sentry.C7029W3;
import io.sentry.C7415e4;
import io.sentry.C7420f1;
import io.sentry.C7423f4;
import io.sentry.C7439h4;
import io.sentry.C7524o3;
import io.sentry.C7725w3;
import io.sentry.EnumC7034X3;
import io.sentry.EnumC7422f3;
import io.sentry.EnumC7521o0;
import io.sentry.InterfaceC6941F0;
import io.sentry.InterfaceC6947G1;
import io.sentry.InterfaceC7035Y;
import io.sentry.InterfaceC7046a0;
import io.sentry.InterfaceC7411e0;
import io.sentry.InterfaceC7433g4;
import io.sentry.InterfaceC7435h0;
import io.sentry.InterfaceC7477j0;
import io.sentry.InterfaceC7527p0;
import io.sentry.android.core.internal.util.AbstractC7186k;
import io.sentry.android.core.internal.util.ViewTreeObserverOnDrawListenerC7193r;
import io.sentry.android.core.performance.C7217b;
import io.sentry.android.core.performance.C7223h;
import io.sentry.android.core.performance.C7224i;
import io.sentry.protocol.EnumC7544H;
import io.sentry.util.AbstractC7675H;
import io.sentry.util.AbstractC7691n;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7678a;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class ActivityLifecycleIntegration implements InterfaceC7527p0, Closeable, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    private final Application f27840a;

    /* JADX INFO: renamed from: b */
    private final C7133e0 f27841b;

    /* JADX INFO: renamed from: c */
    private InterfaceC7046a0 f27842c;

    /* JADX INFO: renamed from: d */
    private SentryAndroidOptions f27843d;

    /* JADX INFO: renamed from: i */
    private boolean f27846i;

    /* JADX INFO: renamed from: p */
    private InterfaceC7435h0 f27849p;

    /* JADX INFO: renamed from: w */
    private final C7140i f27856w;

    /* JADX INFO: renamed from: e */
    private boolean f27844e = false;

    /* JADX INFO: renamed from: f */
    private boolean f27845f = false;

    /* JADX INFO: renamed from: n */
    private boolean f27847n = false;

    /* JADX INFO: renamed from: o */
    private C6945G f27848o = null;

    /* JADX INFO: renamed from: q */
    private final WeakHashMap f27850q = new WeakHashMap();

    /* JADX INFO: renamed from: r */
    private final WeakHashMap f27851r = new WeakHashMap();

    /* JADX INFO: renamed from: s */
    private final WeakHashMap f27852s = new WeakHashMap();

    /* JADX INFO: renamed from: t */
    private AbstractC7523o2 f27853t = new C7524o3(new Date(0), 0);

    /* JADX INFO: renamed from: u */
    private Future f27854u = null;

    /* JADX INFO: renamed from: v */
    private final WeakHashMap f27855v = new WeakHashMap();

    /* JADX INFO: renamed from: x */
    private final C7678a f27857x = new C7678a();

    /* JADX INFO: renamed from: y */
    private boolean f27858y = false;

    /* JADX INFO: renamed from: z */
    private final C7678a f27859z = new C7678a();

    public ActivityLifecycleIntegration(Application application, C7133e0 c7133e0, C7140i c7140i) {
        this.f27840a = (Application) AbstractC7706w.m33458c(application, "Application is required");
        this.f27841b = (C7133e0) AbstractC7706w.m33458c(c7133e0, "BuildInfoProvider is required");
        this.f27856w = (C7140i) AbstractC7706w.m33458c(c7140i, "ActivityFramesTracker is required");
        if (c7133e0.m31140d() >= 29) {
            this.f27846i = true;
        }
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m30855A(InterfaceC7477j0 interfaceC7477j0, InterfaceC7035Y interfaceC7035Y, InterfaceC7477j0 interfaceC7477j1) {
        if (interfaceC7477j1 == interfaceC7477j0) {
            interfaceC7035Y.mo30417p();
        }
    }

    /* JADX INFO: renamed from: H1 */
    private String m30857H1(Activity activity) {
        return activity.getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: I1 */
    private String m30858I1(boolean z10) {
        return z10 ? "Cold Start" : "Warm Start";
    }

    /* JADX INFO: renamed from: J1 */
    private String m30859J1(boolean z10) {
        return z10 ? "app.start.cold" : "app.start.warm";
    }

    /* JADX INFO: renamed from: K1 */
    private String m30860K1(InterfaceC7435h0 interfaceC7435h0) {
        String description = interfaceC7435h0.getDescription();
        if (description != null && description.endsWith(" - Deadline Exceeded")) {
            return description;
        }
        return interfaceC7435h0.getDescription() + " - Deadline Exceeded";
    }

    /* JADX INFO: renamed from: L1 */
    private String m30861L1(String str) {
        return str + " full display";
    }

    /* JADX INFO: renamed from: M1 */
    private String m30862M1(String str) {
        return str + " initial display";
    }

    /* JADX INFO: renamed from: N1 */
    private boolean m30863N1(SentryAndroidOptions sentryAndroidOptions) {
        return sentryAndroidOptions.isTracingEnabled() && sentryAndroidOptions.isEnableAutoActivityLifecycleTracing();
    }

    /* JADX INFO: renamed from: O1 */
    private boolean m30864O1(Activity activity) {
        return this.f27855v.containsKey(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P1 */
    public void m30865P1(InterfaceC7435h0 interfaceC7435h0, InterfaceC7435h0 interfaceC7435h1) {
        C7223h c7223hM31405q = C7223h.m31405q();
        C7224i c7224iM31412l = c7223hM31405q.m31412l();
        C7224i c7224iM31417r = c7223hM31405q.m31417r();
        if (c7224iM31412l.m31438o() && c7224iM31412l.m31437n()) {
            c7224iM31412l.m31444u();
        }
        if (c7224iM31417r.m31438o() && c7224iM31417r.m31437n()) {
            c7224iM31417r.m31444u();
        }
        m30871Y0();
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27859z.m33360a();
        try {
            SentryAndroidOptions sentryAndroidOptions = this.f27843d;
            if (sentryAndroidOptions == null || interfaceC7435h1 == null) {
                m30875g1(interfaceC7435h1);
                if (this.f27858y) {
                    m30875g1(interfaceC7435h0);
                }
            } else {
                AbstractC7523o2 abstractC7523o2Now = sentryAndroidOptions.getDateProvider().now();
                long millis = TimeUnit.NANOSECONDS.toMillis(abstractC7523o2Now.mo32505b(interfaceC7435h1.mo30523t()));
                Long lValueOf = Long.valueOf(millis);
                InterfaceC6941F0.a aVar = InterfaceC6941F0.a.MILLISECOND;
                interfaceC7435h1.mo30512i("time_to_initial_display", lValueOf, aVar);
                if (interfaceC7435h0 != null && this.f27858y) {
                    this.f27858y = false;
                    interfaceC7435h1.mo30512i("time_to_full_display", Long.valueOf(millis), aVar);
                    interfaceC7435h0.mo30512i("time_to_full_display", Long.valueOf(millis), aVar);
                    m30878k1(interfaceC7435h0, abstractC7523o2Now);
                }
                m30878k1(interfaceC7435h1, abstractC7523o2Now);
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

    /* JADX INFO: renamed from: Q1 */
    private void m30866Q1(C7029W3 c7029w3) {
        c7029w3.m30802g("auto.ui.activity");
    }

    /* JADX INFO: renamed from: R1 */
    private void m30867R1(Activity activity) {
        Boolean boolValueOf;
        AbstractC7523o2 abstractC7523o2;
        AbstractC7523o2 abstractC7523o3;
        final InterfaceC7477j0 interfaceC7477j0;
        final WeakReference weakReference = new WeakReference(activity);
        if (this.f27842c == null || m30864O1(activity)) {
            return;
        }
        if (!this.f27844e) {
            this.f27855v.put(activity, C7420f1.m32144u());
            if (this.f27843d.isEnableAutoTraceIdGeneration()) {
                AbstractC7675H.m33353h(this.f27842c);
                return;
            }
            return;
        }
        m30868S1();
        final String strM30857H1 = m30857H1(activity);
        C7224i c7224iM31413m = C7223h.m31405q().m31413m(this.f27843d);
        C7415e4 c7415e4 = null;
        if (AbstractC7205k0.m31360s() && c7224iM31413m.m31438o()) {
            AbstractC7523o2 abstractC7523o2M31432h = c7224iM31413m.m31432h();
            boolValueOf = Boolean.valueOf(C7223h.m31405q().m31414n() == C7223h.a.COLD);
            abstractC7523o2 = abstractC7523o2M31432h;
        } else {
            boolValueOf = null;
            abstractC7523o2 = null;
        }
        C7439h4 c7439h4 = new C7439h4();
        long deadlineTimeout = this.f27843d.getDeadlineTimeout();
        c7439h4.m32267s(deadlineTimeout <= 0 ? null : Long.valueOf(deadlineTimeout));
        if (this.f27843d.isEnableActivityLifecycleTracingAutoFinish()) {
            c7439h4.m32268t(this.f27843d.getIdleTimeout());
            c7439h4.m30804i(true);
        }
        c7439h4.m32270v(true);
        c7439h4.m32269u(new InterfaceC7433g4() { // from class: io.sentry.android.core.p
            @Override // io.sentry.InterfaceC7433g4
            /* JADX INFO: renamed from: a */
            public final void mo31373a(InterfaceC7477j0 interfaceC7477j1) {
                ActivityLifecycleIntegration.m30883v(this.f28366a, weakReference, strM30857H1, interfaceC7477j1);
            }
        });
        if (this.f27847n || abstractC7523o2 == null || boolValueOf == null) {
            abstractC7523o3 = this.f27853t;
        } else {
            C7415e4 c7415e4M31411k = C7223h.m31405q().m31411k();
            C7223h.m31405q().m31424y(null);
            c7415e4 = c7415e4M31411k;
            abstractC7523o3 = abstractC7523o2;
        }
        c7439h4.m30803h(abstractC7523o3);
        c7439h4.m32266r(c7415e4 != null);
        m30866Q1(c7439h4);
        InterfaceC7477j0 interfaceC7477j0Mo30558i = this.f27842c.mo30558i(new C7423f4(strM30857H1, EnumC7544H.COMPONENT, "ui.load", c7415e4), c7439h4);
        C7029W3 c7029w3 = new C7029W3();
        m30866Q1(c7029w3);
        if (this.f27847n || abstractC7523o2 == null || boolValueOf == null) {
            interfaceC7477j0 = interfaceC7477j0Mo30558i;
        } else {
            interfaceC7477j0 = interfaceC7477j0Mo30558i;
            this.f27849p = interfaceC7477j0.mo30515l(m30859J1(boolValueOf.booleanValue()), m30858I1(boolValueOf.booleanValue()), abstractC7523o2, EnumC7521o0.SENTRY, c7029w3);
            m30871Y0();
        }
        String strM30862M1 = m30862M1(strM30857H1);
        EnumC7521o0 enumC7521o0 = EnumC7521o0.SENTRY;
        AbstractC7523o2 abstractC7523o4 = abstractC7523o3;
        final InterfaceC7435h0 interfaceC7435h0Mo30515l = interfaceC7477j0.mo30515l("ui.load.initial_display", strM30862M1, abstractC7523o4, enumC7521o0, c7029w3);
        this.f27850q.put(activity, interfaceC7435h0Mo30515l);
        if (this.f27845f && this.f27848o != null && this.f27843d != null) {
            final InterfaceC7435h0 interfaceC7435h0Mo30515l2 = interfaceC7477j0.mo30515l("ui.load.full_display", m30861L1(strM30857H1), abstractC7523o4, enumC7521o0, c7029w3);
            try {
                this.f27851r.put(activity, interfaceC7435h0Mo30515l2);
                this.f27854u = this.f27843d.getExecutorService().mo30826c(new Runnable() { // from class: io.sentry.android.core.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f28407a.m30873f1(interfaceC7435h0Mo30515l2, interfaceC7435h0Mo30515l);
                    }
                }, 25000L);
            } catch (RejectedExecutionException e10) {
                this.f27843d.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to call the executor. Time to full display span will not be finished automatically. Did you call Sentry.close()?", e10);
            }
        }
        this.f27842c.m30830o(new InterfaceC6947G1() { // from class: io.sentry.android.core.r
            @Override // io.sentry.InterfaceC6947G1
            /* JADX INFO: renamed from: a */
            public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                this.f28410a.m30887F(interfaceC7035Y, interfaceC7477j0);
            }
        });
        this.f27855v.put(activity, interfaceC7477j0);
    }

    /* JADX INFO: renamed from: S1 */
    private void m30868S1() {
        for (Map.Entry entry : this.f27855v.entrySet()) {
            m30884v1((InterfaceC7477j0) entry.getValue(), (InterfaceC7435h0) this.f27850q.get(entry.getKey()), (InterfaceC7435h0) this.f27851r.get(entry.getKey()));
        }
    }

    /* JADX INFO: renamed from: T1 */
    private void m30869T1(Activity activity, boolean z10) {
        if (this.f27844e && z10) {
            m30884v1((InterfaceC7477j0) this.f27855v.get(activity), null, null);
        }
    }

    /* JADX INFO: renamed from: U */
    private void m30870U() {
        Future future = this.f27854u;
        if (future != null) {
            future.cancel(false);
            this.f27854u = null;
        }
    }

    /* JADX INFO: renamed from: Y0 */
    private void m30871Y0() {
        AbstractC7523o2 abstractC7523o2M31429d = C7223h.m31405q().m31413m(this.f27843d).m31429d();
        if (!this.f27844e || abstractC7523o2M31429d == null) {
            return;
        }
        m30878k1(this.f27849p, abstractC7523o2M31429d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f1 */
    public void m30873f1(InterfaceC7435h0 interfaceC7435h0, InterfaceC7435h0 interfaceC7435h1) {
        if (interfaceC7435h0 == null || interfaceC7435h0.mo30504a()) {
            return;
        }
        interfaceC7435h0.mo30516m(m30860K1(interfaceC7435h0));
        AbstractC7523o2 abstractC7523o2Mo30520q = interfaceC7435h1 != null ? interfaceC7435h1.mo30520q() : null;
        if (abstractC7523o2Mo30520q == null) {
            abstractC7523o2Mo30520q = interfaceC7435h0.mo30523t();
        }
        m30879m1(interfaceC7435h0, abstractC7523o2Mo30520q, EnumC7034X3.DEADLINE_EXCEEDED);
    }

    /* JADX INFO: renamed from: g1 */
    private void m30875g1(InterfaceC7435h0 interfaceC7435h0) {
        if (interfaceC7435h0 == null || interfaceC7435h0.mo30504a()) {
            return;
        }
        interfaceC7435h0.mo30511h();
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m30877j(ActivityLifecycleIntegration activityLifecycleIntegration, InterfaceC7035Y interfaceC7035Y, InterfaceC7477j0 interfaceC7477j0, InterfaceC7477j0 interfaceC7477j1) {
        if (interfaceC7477j1 == null) {
            activityLifecycleIntegration.getClass();
            interfaceC7035Y.mo30393O(interfaceC7477j0);
        } else {
            SentryAndroidOptions sentryAndroidOptions = activityLifecycleIntegration.f27843d;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", interfaceC7477j0.getName());
            }
        }
    }

    /* JADX INFO: renamed from: k1 */
    private void m30878k1(InterfaceC7435h0 interfaceC7435h0, AbstractC7523o2 abstractC7523o2) {
        m30879m1(interfaceC7435h0, abstractC7523o2, null);
    }

    /* JADX INFO: renamed from: m1 */
    private void m30879m1(InterfaceC7435h0 interfaceC7435h0, AbstractC7523o2 abstractC7523o2, EnumC7034X3 enumC7034X3) {
        if (interfaceC7435h0 == null || interfaceC7435h0.mo30504a()) {
            return;
        }
        if (enumC7034X3 == null) {
            enumC7034X3 = interfaceC7435h0.getStatus() != null ? interfaceC7435h0.getStatus() : EnumC7034X3.OK;
        }
        interfaceC7435h0.mo30522s(enumC7034X3, abstractC7523o2);
    }

    /* JADX INFO: renamed from: q1 */
    private void m30882q1(InterfaceC7435h0 interfaceC7435h0, EnumC7034X3 enumC7034X3) {
        if (interfaceC7435h0 == null || interfaceC7435h0.mo30504a()) {
            return;
        }
        interfaceC7435h0.mo30508e(enumC7034X3);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m30883v(ActivityLifecycleIntegration activityLifecycleIntegration, WeakReference weakReference, String str, InterfaceC7477j0 interfaceC7477j0) {
        activityLifecycleIntegration.getClass();
        Activity activity = (Activity) weakReference.get();
        if (activity != null) {
            activityLifecycleIntegration.f27856w.m31155k(activity, interfaceC7477j0.mo30517n());
            return;
        }
        SentryAndroidOptions sentryAndroidOptions = activityLifecycleIntegration.f27843d;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.WARNING, "Unable to track activity frames as the Activity %s has been destroyed.", str);
        }
    }

    /* JADX INFO: renamed from: v1 */
    private void m30884v1(final InterfaceC7477j0 interfaceC7477j0, InterfaceC7435h0 interfaceC7435h0, InterfaceC7435h0 interfaceC7435h1) {
        if (interfaceC7477j0 == null || interfaceC7477j0.mo30504a()) {
            return;
        }
        m30882q1(interfaceC7435h0, EnumC7034X3.DEADLINE_EXCEEDED);
        m30873f1(interfaceC7435h1, interfaceC7435h0);
        m30870U();
        EnumC7034X3 status = interfaceC7477j0.getStatus();
        if (status == null) {
            status = EnumC7034X3.OK;
        }
        interfaceC7477j0.mo30508e(status);
        InterfaceC7046a0 interfaceC7046a0 = this.f27842c;
        if (interfaceC7046a0 != null) {
            interfaceC7046a0.m30830o(new InterfaceC6947G1() { // from class: io.sentry.android.core.n
                @Override // io.sentry.InterfaceC6947G1
                /* JADX INFO: renamed from: a */
                public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                    this.f28359a.m30886C0(interfaceC7035Y, interfaceC7477j0);
                }
            });
        }
    }

    /* JADX INFO: renamed from: x0 */
    private void m30885x0() {
        this.f27847n = false;
        this.f27853t = new C7524o3(new Date(0L), 0L);
        this.f27852s.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: C0 */
    public void m30886C0(final InterfaceC7035Y interfaceC7035Y, final InterfaceC7477j0 interfaceC7477j0) {
        interfaceC7035Y.mo30391M(new C6937E1.c() { // from class: io.sentry.android.core.o
            @Override // io.sentry.C6937E1.c
            /* JADX INFO: renamed from: a */
            public final void mo30430a(InterfaceC7477j0 interfaceC7477j1) {
                ActivityLifecycleIntegration.m30855A(interfaceC7477j0, interfaceC7035Y, interfaceC7477j1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: F */
    public void m30887F(final InterfaceC7035Y interfaceC7035Y, final InterfaceC7477j0 interfaceC7477j0) {
        interfaceC7035Y.mo30391M(new C6937E1.c() { // from class: io.sentry.android.core.s
            @Override // io.sentry.C6937E1.c
            /* JADX INFO: renamed from: a */
            public final void mo30430a(InterfaceC7477j0 interfaceC7477j1) {
                ActivityLifecycleIntegration.m30877j(this.f28412a, interfaceC7035Y, interfaceC7477j0, interfaceC7477j1);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f27840a.unregisterActivityLifecycleCallbacks(this);
        SentryAndroidOptions sentryAndroidOptions = this.f27843d;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.DEBUG, "ActivityLifecycleIntegration removed.", new Object[0]);
        }
        this.f27856w.m31156m();
    }

    @Override // io.sentry.InterfaceC7527p0
    /* JADX INFO: renamed from: i */
    public void mo30671i(InterfaceC7046a0 interfaceC7046a0, C7725w3 c7725w3) {
        this.f27843d = (SentryAndroidOptions) AbstractC7706w.m33458c(c7725w3 instanceof SentryAndroidOptions ? (SentryAndroidOptions) c7725w3 : null, "SentryAndroidOptions is required");
        this.f27842c = (InterfaceC7046a0) AbstractC7706w.m33458c(interfaceC7046a0, "Scopes are required");
        this.f27844e = m30863N1(this.f27843d);
        this.f27848o = this.f27843d.getFullyDisplayedReporter();
        this.f27845f = this.f27843d.isEnableTimeToFullDisplayTracing();
        this.f27840a.registerActivityLifecycleCallbacks(this);
        this.f27843d.getLogger().mo30530c(EnumC7422f3.DEBUG, "ActivityLifecycleIntegration installed.", new Object[0]);
        AbstractC7691n.m33412a("ActivityLifecycle");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        C6945G c6945g;
        SentryAndroidOptions sentryAndroidOptions;
        if (!this.f27846i) {
            onActivityPreCreated(activity, bundle);
        }
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27857x.m33360a();
        try {
            if (this.f27842c != null && (sentryAndroidOptions = this.f27843d) != null && sentryAndroidOptions.isEnableScreenTracking()) {
                final String strM31315a = AbstractC7186k.m31315a(activity);
                this.f27842c.m30830o(new InterfaceC6947G1() { // from class: io.sentry.android.core.j
                    @Override // io.sentry.InterfaceC6947G1
                    /* JADX INFO: renamed from: a */
                    public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                        interfaceC7035Y.mo30379A(strM31315a);
                    }
                });
            }
            m30867R1(activity);
            final InterfaceC7435h0 interfaceC7435h0 = (InterfaceC7435h0) this.f27850q.get(activity);
            final InterfaceC7435h0 interfaceC7435h1 = (InterfaceC7435h0) this.f27851r.get(activity);
            this.f27847n = true;
            if (this.f27844e && interfaceC7435h0 != null && interfaceC7435h1 != null && (c6945g = this.f27848o) != null) {
                c6945g.m30436b(new C6945G.a() { // from class: io.sentry.android.core.k
                });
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27857x.m33360a();
        try {
            C7217b c7217b = (C7217b) this.f27852s.remove(activity);
            if (c7217b != null) {
                c7217b.m31391a();
            }
            if (this.f27844e) {
                m30882q1(this.f27849p, EnumC7034X3.CANCELLED);
                InterfaceC7435h0 interfaceC7435h0 = (InterfaceC7435h0) this.f27850q.get(activity);
                InterfaceC7435h0 interfaceC7435h1 = (InterfaceC7435h0) this.f27851r.get(activity);
                m30882q1(interfaceC7435h0, EnumC7034X3.DEADLINE_EXCEEDED);
                m30873f1(interfaceC7435h1, interfaceC7435h0);
                m30870U();
                m30869T1(activity, true);
                this.f27849p = null;
                this.f27850q.remove(activity);
                this.f27851r.remove(activity);
            }
            this.f27855v.remove(activity);
            if (this.f27855v.isEmpty() && !activity.isChangingConfigurations()) {
                m30885x0();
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27857x.m33360a();
        try {
            if (!this.f27846i) {
                onActivityPrePaused(activity);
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostCreated(Activity activity, Bundle bundle) {
        C7217b c7217b = (C7217b) this.f27852s.get(activity);
        if (c7217b != null) {
            InterfaceC7435h0 interfaceC7435h0 = this.f27849p;
            if (interfaceC7435h0 == null) {
                interfaceC7435h0 = (InterfaceC7435h0) this.f27855v.get(activity);
            }
            c7217b.m31392b(interfaceC7435h0);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        C7217b c7217b = (C7217b) this.f27852s.get(activity);
        if (c7217b != null) {
            InterfaceC7435h0 interfaceC7435h0 = this.f27849p;
            if (interfaceC7435h0 == null) {
                interfaceC7435h0 = (InterfaceC7435h0) this.f27855v.get(activity);
            }
            c7217b.m31393c(interfaceC7435h0);
            c7217b.m31394e();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        C7217b c7217b = new C7217b(activity.getClass().getName());
        this.f27852s.put(activity, c7217b);
        if (this.f27847n) {
            return;
        }
        InterfaceC7046a0 interfaceC7046a0 = this.f27842c;
        AbstractC7523o2 abstractC7523o2Now = interfaceC7046a0 != null ? interfaceC7046a0.mo30559j().getDateProvider().now() : AbstractC7241x.m31486a();
        this.f27853t = abstractC7523o2Now;
        c7217b.m31395g(abstractC7523o2Now);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPrePaused(Activity activity) {
        this.f27847n = true;
        InterfaceC7046a0 interfaceC7046a0 = this.f27842c;
        this.f27853t = interfaceC7046a0 != null ? interfaceC7046a0.mo30559j().getDateProvider().now() : AbstractC7241x.m31486a();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreStarted(Activity activity) {
        C7217b c7217b = (C7217b) this.f27852s.get(activity);
        if (c7217b != null) {
            SentryAndroidOptions sentryAndroidOptions = this.f27843d;
            c7217b.m31396h(sentryAndroidOptions != null ? sentryAndroidOptions.getDateProvider().now() : AbstractC7241x.m31486a());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27857x.m33360a();
        try {
            if (!this.f27846i) {
                onActivityPostStarted(activity);
            }
            if (this.f27844e) {
                final InterfaceC7435h0 interfaceC7435h0 = (InterfaceC7435h0) this.f27850q.get(activity);
                final InterfaceC7435h0 interfaceC7435h1 = (InterfaceC7435h0) this.f27851r.get(activity);
                if (activity.getWindow() != null) {
                    ViewTreeObserverOnDrawListenerC7193r.m31325d(activity, new Runnable() { // from class: io.sentry.android.core.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f28351a.m30865P1(interfaceC7435h1, interfaceC7435h0);
                        }
                    }, this.f27841b);
                } else {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.sentry.android.core.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f28356a.m30865P1(interfaceC7435h1, interfaceC7435h0);
                        }
                    });
                }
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27857x.m33360a();
        try {
            if (!this.f27846i) {
                onActivityPostCreated(activity, null);
                onActivityPreStarted(activity);
            }
            if (this.f27844e) {
                this.f27856w.m31153f(activity);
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
