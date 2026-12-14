package io.sentry.android.core;

import android.app.Activity;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC7411e0;
import io.sentry.android.core.internal.util.C7185j;
import io.sentry.protocol.C7558k;
import io.sentry.protocol.C7574x;
import io.sentry.util.C7678a;
import io.sentry.util.C7694p;
import io.sentry.util.C7699s;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.android.core.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7140i {

    /* JADX INFO: renamed from: a */
    private C7694p f28151a;

    /* JADX INFO: renamed from: b */
    private final SentryAndroidOptions f28152b;

    /* JADX INFO: renamed from: c */
    private final Map f28153c;

    /* JADX INFO: renamed from: d */
    private final Map f28154d;

    /* JADX INFO: renamed from: e */
    private final C7075I0 f28155e;

    /* JADX INFO: renamed from: f */
    protected C7678a f28156f;

    /* JADX INFO: renamed from: g */
    private final C7694p f28157g;

    /* JADX INFO: renamed from: io.sentry.android.core.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final int f28158a;

        /* JADX INFO: renamed from: b */
        private final int f28159b;

        /* JADX INFO: renamed from: c */
        private final int f28160c;

        private b(int i10, int i11, int i12) {
            this.f28158a = i10;
            this.f28159b = i11;
            this.f28160c = i12;
        }
    }

    public C7140i(C7699s c7699s, SentryAndroidOptions sentryAndroidOptions, C7075I0 c7075i0) {
        this.f28153c = new ConcurrentHashMap();
        this.f28154d = new WeakHashMap();
        this.f28156f = new C7678a();
        this.f28157g = c7699s.m33426e("androidx.core.app.FrameMetricsAggregator", sentryAndroidOptions.getLogger());
        this.f28151a = new C7694p(new C7694p.a() { // from class: io.sentry.android.core.d
            @Override // io.sentry.util.C7694p.a
            /* JADX INFO: renamed from: a */
            public final Object mo30661a() {
                return C7140i.m31148e();
            }
        });
        this.f28152b = sentryAndroidOptions;
        this.f28155e = c7075i0;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m31146c(C7140i c7140i, Runnable runnable, String str) {
        c7140i.getClass();
        try {
            runnable.run();
        } catch (Throwable unused) {
            if (str != null) {
                c7140i.f28152b.getLogger().mo30530c(EnumC7422f3.WARNING, "Failed to execute " + str, new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ FrameMetricsAggregator m31148e() {
        return new FrameMetricsAggregator();
    }

    /* JADX INFO: renamed from: g */
    private b m31149g() {
        int i10;
        int i11;
        SparseIntArray sparseIntArray;
        if (!m31154i() || !((Boolean) this.f28157g.m33419a()).booleanValue()) {
            return null;
        }
        SparseIntArray[] sparseIntArrayArrM14439b = ((FrameMetricsAggregator) this.f28151a.m33419a()).m14439b();
        int i12 = 0;
        if (sparseIntArrayArrM14439b == null || sparseIntArrayArrM14439b.length <= 0 || (sparseIntArray = sparseIntArrayArrM14439b[0]) == null) {
            i10 = 0;
            i11 = 0;
        } else {
            int i13 = 0;
            i10 = 0;
            i11 = 0;
            while (i12 < sparseIntArray.size()) {
                int iKeyAt = sparseIntArray.keyAt(i12);
                int iValueAt = sparseIntArray.valueAt(i12);
                i13 += iValueAt;
                if (iKeyAt > 700) {
                    i11 += iValueAt;
                } else if (iKeyAt > 16) {
                    i10 += iValueAt;
                }
                i12++;
            }
            i12 = i13;
        }
        return new b(i12, i10, i11);
    }

    /* JADX INFO: renamed from: h */
    private b m31150h(Activity activity) {
        b bVarM31149g;
        b bVar = (b) this.f28154d.remove(activity);
        if (bVar == null || (bVarM31149g = m31149g()) == null) {
            return null;
        }
        return new b(bVarM31149g.f28158a - bVar.f28158a, bVarM31149g.f28159b - bVar.f28159b, bVarM31149g.f28160c - bVar.f28160c);
    }

    /* JADX INFO: renamed from: j */
    private void m31151j(final Runnable runnable, final String str) {
        try {
            if (C7185j.m31308e().mo31311c()) {
                runnable.run();
            } else {
                this.f28155e.m30954b(new Runnable() { // from class: io.sentry.android.core.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        C7140i.m31146c(this.f28146a, runnable, str);
                    }
                });
            }
        } catch (Throwable unused) {
            if (str != null) {
                this.f28152b.getLogger().mo30530c(EnumC7422f3.WARNING, "Failed to execute " + str, new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m31152l(Activity activity) {
        b bVarM31149g = m31149g();
        if (bVarM31149g != null) {
            this.f28154d.put(activity, bVarM31149g);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m31153f(final Activity activity) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28156f.m33360a();
        try {
            if (!m31154i()) {
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
            } else {
                m31151j(new Runnable() { // from class: io.sentry.android.core.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((FrameMetricsAggregator) this.f28142a.f28151a.m33419a()).m14438a(activity);
                    }
                }, "FrameMetricsAggregator.add");
                m31152l(activity);
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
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

    /* JADX INFO: renamed from: i */
    public boolean m31154i() {
        return ((Boolean) this.f28157g.m33419a()).booleanValue() && this.f28152b.isEnableFramesTracking() && !this.f28152b.isEnablePerformanceV2();
    }

    /* JADX INFO: renamed from: k */
    public void m31155k(final Activity activity, C7574x c7574x) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28156f.m33360a();
        try {
            if (!m31154i()) {
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                    return;
                }
                return;
            }
            m31151j(new Runnable() { // from class: io.sentry.android.core.h
                @Override // java.lang.Runnable
                public final void run() {
                    ((FrameMetricsAggregator) this.f28149a.f28151a.m33419a()).m14440c(activity);
                }
            }, null);
            b bVarM31150h = m31150h(activity);
            if (bVarM31150h != null && (bVarM31150h.f28158a != 0 || bVarM31150h.f28159b != 0 || bVarM31150h.f28160c != 0)) {
                C7558k c7558k = new C7558k(Integer.valueOf(bVarM31150h.f28158a), DevicePublicKeyStringDef.NONE);
                C7558k c7558k2 = new C7558k(Integer.valueOf(bVarM31150h.f28159b), DevicePublicKeyStringDef.NONE);
                C7558k c7558k3 = new C7558k(Integer.valueOf(bVarM31150h.f28160c), DevicePublicKeyStringDef.NONE);
                HashMap map = new HashMap();
                map.put("frames_total", c7558k);
                map.put("frames_slow", c7558k2);
                map.put("frames_frozen", c7558k3);
                this.f28153c.put(c7574x, map);
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                    return;
                }
                return;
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

    /* JADX INFO: renamed from: m */
    public void m31156m() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28156f.m33360a();
        try {
            if (m31154i()) {
                m31151j(new Runnable() { // from class: io.sentry.android.core.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((FrameMetricsAggregator) this.f28145a.f28151a.m33419a()).m14442e();
                    }
                }, "FrameMetricsAggregator.stop");
                ((FrameMetricsAggregator) this.f28151a.m33419a()).m14441d();
            }
            this.f28153c.clear();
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

    /* JADX INFO: renamed from: n */
    public Map m31157n(C7574x c7574x) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28156f.m33360a();
        try {
            if (!m31154i()) {
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
                return null;
            }
            Map map = (Map) this.f28153c.get(c7574x);
            this.f28153c.remove(c7574x);
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return map;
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

    public C7140i(C7699s c7699s, SentryAndroidOptions sentryAndroidOptions) {
        this(c7699s, sentryAndroidOptions, new C7075I0());
    }
}
