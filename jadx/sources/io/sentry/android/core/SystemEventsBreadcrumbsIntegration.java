package io.sentry.android.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.C6950H;
import io.sentry.C7410e;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC7046a0;
import io.sentry.InterfaceC7411e0;
import io.sentry.InterfaceC7527p0;
import io.sentry.android.core.internal.util.C7181f;
import io.sentry.android.core.internal.util.C7189n;
import io.sentry.util.AbstractC7671D;
import io.sentry.util.AbstractC7691n;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7678a;
import java.io.Closeable;
import java.util.HashMap;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class SystemEventsBreadcrumbsIntegration implements InterfaceC7527p0, Closeable, AppState.InterfaceC7058a {

    /* JADX INFO: renamed from: a */
    private final Context f28023a;

    /* JADX INFO: renamed from: b */
    volatile C7100b f28024b;

    /* JADX INFO: renamed from: c */
    private SentryAndroidOptions f28025c;

    /* JADX INFO: renamed from: d */
    private InterfaceC7046a0 f28026d;

    /* JADX INFO: renamed from: e */
    private final String[] f28027e;

    /* JADX INFO: renamed from: f */
    private volatile boolean f28028f;

    /* JADX INFO: renamed from: i */
    private volatile boolean f28029i;

    /* JADX INFO: renamed from: n */
    private volatile IntentFilter f28030n;

    /* JADX INFO: renamed from: o */
    private volatile HandlerThread f28031o;

    /* JADX INFO: renamed from: p */
    private final AtomicBoolean f28032p;

    /* JADX INFO: renamed from: q */
    private final C7678a f28033q;

    /* JADX INFO: renamed from: r */
    private C7099a f28034r;

    /* JADX INFO: renamed from: s */
    Handler f28035s;

    /* JADX INFO: renamed from: io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C7099a {

        /* JADX INFO: renamed from: a */
        private final Integer f28036a;

        /* JADX INFO: renamed from: b */
        private final Boolean f28037b;

        C7099a(Integer num, Boolean bool) {
            this.f28036a = num;
            this.f28037b = bool;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C7099a)) {
                return false;
            }
            C7099a c7099a = (C7099a) obj;
            return AbstractC7706w.m33456a(this.f28036a, c7099a.f28036a) && AbstractC7706w.m33456a(this.f28037b, c7099a.f28037b);
        }

        public int hashCode() {
            return AbstractC7706w.m33457b(this.f28036a, this.f28037b);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.SystemEventsBreadcrumbsIntegration$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class C7100b extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        private final InterfaceC7046a0 f28038a;

        /* JADX INFO: renamed from: b */
        private final SentryAndroidOptions f28039b;

        /* JADX INFO: renamed from: c */
        private final C7189n f28040c = new C7189n(C7181f.m31303b(), 60000, 0);

        /* JADX INFO: renamed from: d */
        private final char[] f28041d = new char[64];

        C7100b(InterfaceC7046a0 interfaceC7046a0, SentryAndroidOptions sentryAndroidOptions) {
            this.f28038a = interfaceC7046a0;
            this.f28039b = sentryAndroidOptions;
        }

        /* JADX INFO: renamed from: a */
        private C7410e m31033a(long j10, Intent intent, String str, C7099a c7099a) {
            Bundle extras;
            C7410e c7410e = new C7410e(j10);
            c7410e.m32103C("system");
            c7410e.m32115w("device.event");
            String strM31034b = m31034b(str);
            if (strM31034b != null) {
                c7410e.m32116x("action", strM31034b);
            }
            if (c7099a != null) {
                if (c7099a.f28036a != null) {
                    c7410e.m32116x(FirebaseAnalytics.Param.LEVEL, c7099a.f28036a);
                }
                if (c7099a.f28037b != null) {
                    c7410e.m32116x("charging", c7099a.f28037b);
                }
            } else if (this.f28039b.isEnableSystemEventBreadcrumbsExtras() && (extras = intent.getExtras()) != null && !extras.isEmpty()) {
                HashMap map = new HashMap(extras.size());
                for (String str2 : extras.keySet()) {
                    try {
                        Object obj = extras.get(str2);
                        if (obj != null) {
                            map.put(str2, obj.toString());
                        }
                    } catch (Throwable th) {
                        this.f28039b.getLogger().mo30528a(EnumC7422f3.ERROR, th, "%s key of the %s action threw an error.", str2, str);
                    }
                }
                c7410e.m32116x("extras", map);
            }
            c7410e.m32117y(EnumC7422f3.INFO);
            return c7410e;
        }

        /* JADX INFO: renamed from: b */
        String m31034b(String str) {
            if (str == null) {
                return null;
            }
            int length = str.length();
            int length2 = this.f28041d.length;
            for (int i10 = length - 1; i10 >= 0; i10--) {
                char cCharAt = str.charAt(i10);
                if (cCharAt == '.') {
                    char[] cArr = this.f28041d;
                    return new String(cArr, length2, cArr.length - length2);
                }
                if (length2 == 0) {
                    return AbstractC7671D.m33342d(str);
                }
                length2--;
                this.f28041d[length2] = cCharAt;
            }
            return str;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C7099a c7099a;
            String action = intent.getAction();
            if (!"android.intent.action.BATTERY_CHANGED".equals(action)) {
                c7099a = null;
            } else {
                if (this.f28040c.m31320a()) {
                    return;
                }
                Float fM31450e = C7235u0.m31450e(intent, this.f28039b);
                C7099a c7099a2 = new C7099a(fM31450e != null ? Integer.valueOf(fM31450e.intValue()) : null, C7235u0.m31463v(intent, this.f28039b));
                if (c7099a2.equals(SystemEventsBreadcrumbsIntegration.this.f28034r)) {
                    return;
                }
                SystemEventsBreadcrumbsIntegration.this.f28034r = c7099a2;
                c7099a = c7099a2;
            }
            C7410e c7410eM31033a = m31033a(System.currentTimeMillis(), intent, action, c7099a);
            C6950H c6950h = new C6950H();
            c6950h.m30447k("android:intent", intent);
            this.f28038a.mo30555f(c7410eM31033a, c6950h);
        }
    }

    public SystemEventsBreadcrumbsIntegration(Context context) {
        this(context, m31030v(), null);
    }

    /* JADX INFO: renamed from: A */
    private void m31023A(final InterfaceC7046a0 interfaceC7046a0, final SentryAndroidOptions sentryAndroidOptions) {
        if (sentryAndroidOptions.isEnableSystemEventBreadcrumbs() && !this.f28028f && !this.f28029i && this.f28024b == null) {
            try {
                sentryAndroidOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.Z0
                    @Override // java.lang.Runnable
                    public final void run() {
                        SystemEventsBreadcrumbsIntegration.m31026h(this.f28091a, interfaceC7046a0, sentryAndroidOptions);
                    }
                });
            } catch (Throwable unused) {
                sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.WARNING, "Failed to start SystemEventsBreadcrumbsIntegration on executor thread.", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    private void m31024B() {
        SentryAndroidOptions sentryAndroidOptions = this.f28025c;
        if (sentryAndroidOptions == null) {
            return;
        }
        try {
            sentryAndroidOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.Y0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28088a.m31025F();
                }
            });
        } catch (RejectedExecutionException unused) {
            m31025F();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public void m31025F() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28033q.m33360a();
        try {
            this.f28029i = true;
            C7100b c7100b = this.f28024b;
            this.f28024b = null;
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            if (c7100b != null) {
                this.f28023a.unregisterReceiver(c7100b);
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

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m31026h(SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration, InterfaceC7046a0 interfaceC7046a0, SentryAndroidOptions sentryAndroidOptions) {
        InterfaceC7411e0 interfaceC7411e0M33360a = systemEventsBreadcrumbsIntegration.f28033q.m33360a();
        try {
            if (!systemEventsBreadcrumbsIntegration.f28028f && !systemEventsBreadcrumbsIntegration.f28029i && systemEventsBreadcrumbsIntegration.f28024b == null) {
                systemEventsBreadcrumbsIntegration.f28024b = systemEventsBreadcrumbsIntegration.new C7100b(interfaceC7046a0, sentryAndroidOptions);
                if (systemEventsBreadcrumbsIntegration.f28030n == null) {
                    systemEventsBreadcrumbsIntegration.f28030n = new IntentFilter();
                    for (String str : systemEventsBreadcrumbsIntegration.f28027e) {
                        systemEventsBreadcrumbsIntegration.f28030n.addAction(str);
                    }
                }
                if (systemEventsBreadcrumbsIntegration.f28035s == null && systemEventsBreadcrumbsIntegration.f28031o == null) {
                    systemEventsBreadcrumbsIntegration.f28031o = new HandlerThread("SystemEventsReceiver", 10);
                    systemEventsBreadcrumbsIntegration.f28031o.start();
                }
                try {
                    Handler handler = systemEventsBreadcrumbsIntegration.f28035s;
                    if (handler == null) {
                        handler = new Handler(systemEventsBreadcrumbsIntegration.f28031o.getLooper());
                    }
                    AbstractC7205k0.m31361t(systemEventsBreadcrumbsIntegration.f28023a, sentryAndroidOptions, systemEventsBreadcrumbsIntegration.f28024b, systemEventsBreadcrumbsIntegration.f28030n, handler);
                    if (!systemEventsBreadcrumbsIntegration.f28032p.getAndSet(true)) {
                        sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.DEBUG, "SystemEventsBreadcrumbsIntegration installed.", new Object[0]);
                        AbstractC7691n.m33412a("SystemEventsBreadcrumbs");
                    }
                } catch (Throwable th) {
                    sentryAndroidOptions.setEnableSystemEventBreadcrumbs(false);
                    sentryAndroidOptions.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to initialize SystemEventsBreadcrumbsIntegration.", th);
                }
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                    return;
                }
                return;
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th2) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: v */
    private static String[] m31030v() {
        return new String[]{"android.intent.action.ACTION_SHUTDOWN", "android.intent.action.AIRPLANE_MODE", "android.intent.action.BATTERY_CHANGED", "android.intent.action.CAMERA_BUTTON", "android.intent.action.CONFIGURATION_CHANGED", "android.intent.action.DATE_CHANGED", "android.intent.action.DEVICE_STORAGE_LOW", "android.intent.action.DEVICE_STORAGE_OK", "android.intent.action.DOCK_EVENT", "android.intent.action.DREAMING_STARTED", "android.intent.action.DREAMING_STOPPED", "android.intent.action.INPUT_METHOD_CHANGED", "android.intent.action.LOCALE_CHANGED", "android.intent.action.SCREEN_OFF", "android.intent.action.SCREEN_ON", "android.intent.action.TIMEZONE_CHANGED", "android.intent.action.TIME_SET", "android.os.action.DEVICE_IDLE_MODE_CHANGED", "android.os.action.POWER_SAVE_MODE_CHANGED"};
    }

    @Override // io.sentry.android.core.AppState.InterfaceC7058a
    /* JADX INFO: renamed from: c */
    public void mo30851c() {
        if (this.f28026d == null || this.f28025c == null) {
            return;
        }
        this.f28029i = false;
        m31023A(this.f28026d, this.f28025c);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28033q.m33360a();
        try {
            this.f28028f = true;
            this.f28030n = null;
            if (this.f28031o != null) {
                this.f28031o.quit();
            }
            this.f28031o = null;
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            AppState.m30917p().m30919B(this);
            m31024B();
            SentryAndroidOptions sentryAndroidOptions = this.f28025c;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.DEBUG, "SystemEventsBreadcrumbsIntegration removed.", new Object[0]);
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

    @Override // io.sentry.android.core.AppState.InterfaceC7058a
    /* JADX INFO: renamed from: g */
    public void mo30852g() {
        m31024B();
    }

    @Override // io.sentry.InterfaceC7527p0
    /* JADX INFO: renamed from: i */
    public void mo30671i(InterfaceC7046a0 interfaceC7046a0, C7725w3 c7725w3) {
        AbstractC7706w.m33458c(interfaceC7046a0, "Scopes are required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) AbstractC7706w.m33458c(c7725w3 instanceof SentryAndroidOptions ? (SentryAndroidOptions) c7725w3 : null, "SentryAndroidOptions is required");
        this.f28025c = sentryAndroidOptions;
        this.f28026d = interfaceC7046a0;
        sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.DEBUG, "SystemEventsBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f28025c.isEnableSystemEventBreadcrumbs()));
        if (this.f28025c.isEnableSystemEventBreadcrumbs()) {
            AppState.m30917p().m30921i(this);
            if (AbstractC7205k0.m31360s()) {
                m31023A(this.f28026d, this.f28025c);
            }
        }
    }

    SystemEventsBreadcrumbsIntegration(Context context, String[] strArr, Handler handler) {
        this.f28028f = false;
        this.f28029i = false;
        this.f28030n = null;
        this.f28031o = null;
        this.f28032p = new AtomicBoolean(false);
        this.f28033q = new C7678a();
        this.f28035s = null;
        this.f28023a = AbstractC7205k0.m31348g(context);
        this.f28027e = strArr;
        this.f28035s = handler;
    }
}
