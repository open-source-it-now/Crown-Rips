package io.sentry.android.core;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import io.sentry.AbstractC7487l;
import io.sentry.C6950H;
import io.sentry.C7410e;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7046a0;
import io.sentry.InterfaceC7411e0;
import io.sentry.InterfaceC7527p0;
import io.sentry.InterfaceC7529p2;
import io.sentry.android.core.internal.util.C7180e;
import io.sentry.util.AbstractC7691n;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7678a;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class NetworkBreadcrumbsIntegration implements InterfaceC7527p0, Closeable {

    /* JADX INFO: renamed from: a */
    private final Context f27959a;

    /* JADX INFO: renamed from: b */
    private final C7133e0 f27960b;

    /* JADX INFO: renamed from: c */
    private final C7678a f27961c = new C7678a();

    /* JADX INFO: renamed from: d */
    private C7725w3 f27962d;

    /* JADX INFO: renamed from: e */
    volatile C7087b f27963e;

    /* JADX INFO: renamed from: io.sentry.android.core.NetworkBreadcrumbsIntegration$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C7086a {

        /* JADX INFO: renamed from: a */
        final int f27964a;

        /* JADX INFO: renamed from: b */
        final int f27965b;

        /* JADX INFO: renamed from: c */
        final int f27966c;

        /* JADX INFO: renamed from: d */
        private long f27967d;

        /* JADX INFO: renamed from: e */
        final boolean f27968e;

        /* JADX INFO: renamed from: f */
        final String f27969f;

        C7086a(NetworkCapabilities networkCapabilities, C7133e0 c7133e0, long j10) {
            AbstractC7706w.m33458c(networkCapabilities, "NetworkCapabilities is required");
            AbstractC7706w.m33458c(c7133e0, "BuildInfoProvider is required");
            this.f27964a = networkCapabilities.getLinkDownstreamBandwidthKbps();
            this.f27965b = networkCapabilities.getLinkUpstreamBandwidthKbps();
            int signalStrength = c7133e0.m31140d() >= 29 ? networkCapabilities.getSignalStrength() : 0;
            this.f27966c = signalStrength > -100 ? signalStrength : 0;
            this.f27968e = networkCapabilities.hasTransport(4);
            String strM31272N1 = C7180e.m31272N1(networkCapabilities);
            this.f27969f = strM31272N1 == null ? "" : strM31272N1;
            this.f27967d = j10;
        }

        /* JADX INFO: renamed from: a */
        boolean m30997a(C7086a c7086a) {
            int iAbs = Math.abs(this.f27966c - c7086a.f27966c);
            int iAbs2 = Math.abs(this.f27964a - c7086a.f27964a);
            int iAbs3 = Math.abs(this.f27965b - c7086a.f27965b);
            boolean z10 = AbstractC7487l.m32415l((double) Math.abs(this.f27967d - c7086a.f27967d)) < 5000.0d;
            return this.f27968e == c7086a.f27968e && this.f27969f.equals(c7086a.f27969f) && (z10 || iAbs <= 5) && (z10 || (((double) iAbs2) > Math.max(1000.0d, ((double) Math.abs(this.f27964a)) * 0.1d) ? 1 : (((double) iAbs2) == Math.max(1000.0d, ((double) Math.abs(this.f27964a)) * 0.1d) ? 0 : -1)) <= 0) && (z10 || (((double) iAbs3) > Math.max(1000.0d, ((double) Math.abs(this.f27965b)) * 0.1d) ? 1 : (((double) iAbs3) == Math.max(1000.0d, ((double) Math.abs(this.f27965b)) * 0.1d) ? 0 : -1)) <= 0);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.NetworkBreadcrumbsIntegration$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C7087b extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a */
        final InterfaceC7046a0 f27970a;

        /* JADX INFO: renamed from: b */
        final C7133e0 f27971b;

        /* JADX INFO: renamed from: c */
        NetworkCapabilities f27972c = null;

        /* JADX INFO: renamed from: d */
        long f27973d = 0;

        /* JADX INFO: renamed from: e */
        final InterfaceC7529p2 f27974e;

        C7087b(InterfaceC7046a0 interfaceC7046a0, C7133e0 c7133e0, InterfaceC7529p2 interfaceC7529p2) {
            this.f27970a = (InterfaceC7046a0) AbstractC7706w.m33458c(interfaceC7046a0, "Scopes are required");
            this.f27971b = (C7133e0) AbstractC7706w.m33458c(c7133e0, "BuildInfoProvider is required");
            this.f27974e = (InterfaceC7529p2) AbstractC7706w.m33458c(interfaceC7529p2, "SentryDateProvider is required");
        }

        /* JADX INFO: renamed from: a */
        private C7410e m30998a(String str) {
            C7410e c7410e = new C7410e();
            c7410e.m32103C("system");
            c7410e.m32115w("network.event");
            c7410e.m32116x("action", str);
            c7410e.m32117y(EnumC7422f3.INFO);
            return c7410e;
        }

        /* JADX INFO: renamed from: b */
        private C7086a m30999b(NetworkCapabilities networkCapabilities, NetworkCapabilities networkCapabilities2, long j10, long j11) {
            if (networkCapabilities == null) {
                return new C7086a(networkCapabilities2, this.f27971b, j11);
            }
            C7086a c7086a = new C7086a(networkCapabilities, this.f27971b, j10);
            C7086a c7086a2 = new C7086a(networkCapabilities2, this.f27971b, j11);
            if (c7086a.m30997a(c7086a2)) {
                return null;
            }
            return c7086a2;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            this.f27970a.mo30552c(m30998a("NETWORK_AVAILABLE"));
            this.f27972c = null;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            long jMo31898f = this.f27974e.now().mo31898f();
            C7086a c7086aM30999b = m30999b(this.f27972c, networkCapabilities, this.f27973d, jMo31898f);
            if (c7086aM30999b == null) {
                return;
            }
            this.f27972c = networkCapabilities;
            this.f27973d = jMo31898f;
            C7410e c7410eM30998a = m30998a("NETWORK_CAPABILITIES_CHANGED");
            c7410eM30998a.m32116x("download_bandwidth", Integer.valueOf(c7086aM30999b.f27964a));
            c7410eM30998a.m32116x("upload_bandwidth", Integer.valueOf(c7086aM30999b.f27965b));
            c7410eM30998a.m32116x("vpn_active", Boolean.valueOf(c7086aM30999b.f27968e));
            c7410eM30998a.m32116x("network_type", c7086aM30999b.f27969f);
            int i10 = c7086aM30999b.f27966c;
            if (i10 != 0) {
                c7410eM30998a.m32116x("signal_strength", Integer.valueOf(i10));
            }
            C6950H c6950h = new C6950H();
            c6950h.m30447k("android:networkCapabilities", c7086aM30999b);
            this.f27970a.mo30555f(c7410eM30998a, c6950h);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            this.f27970a.mo30552c(m30998a("NETWORK_LOST"));
            this.f27972c = null;
        }
    }

    public NetworkBreadcrumbsIntegration(Context context, C7133e0 c7133e0) {
        this.f27959a = (Context) AbstractC7706w.m33458c(AbstractC7205k0.m31348g(context), "Context is required");
        this.f27960b = (C7133e0) AbstractC7706w.m33458c(c7133e0, "BuildInfoProvider is required");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27961c.m33360a();
        try {
            C7087b c7087b = this.f27963e;
            this.f27963e = null;
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            if (c7087b != null) {
                C7180e.m31278T1(c7087b);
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

    @Override // io.sentry.InterfaceC7527p0
    /* JADX INFO: renamed from: i */
    public void mo30671i(InterfaceC7046a0 interfaceC7046a0, C7725w3 c7725w3) {
        AbstractC7706w.m33458c(interfaceC7046a0, "Scopes are required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) AbstractC7706w.m33458c(c7725w3 instanceof SentryAndroidOptions ? (SentryAndroidOptions) c7725w3 : null, "SentryAndroidOptions is required");
        this.f27962d = c7725w3;
        ILogger logger = c7725w3.getLogger();
        EnumC7422f3 enumC7422f3 = EnumC7422f3.DEBUG;
        logger.mo30530c(enumC7422f3, "NetworkBreadcrumbsIntegration enabled: %s", Boolean.valueOf(sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()));
        if (sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()) {
            if (this.f27960b.m31140d() < 24) {
                c7725w3.getLogger().mo30530c(enumC7422f3, "NetworkCallbacks need Android N+.", new Object[0]);
                return;
            }
            InterfaceC7411e0 interfaceC7411e0M33360a = this.f27961c.m33360a();
            try {
                this.f27963e = new C7087b(interfaceC7046a0, this.f27960b, c7725w3.getDateProvider());
                if (C7180e.m31267I1(this.f27959a, c7725w3.getLogger(), this.f27960b, this.f27963e)) {
                    c7725w3.getLogger().mo30530c(enumC7422f3, "NetworkBreadcrumbsIntegration installed.", new Object[0]);
                    AbstractC7691n.m33412a("NetworkBreadcrumbs");
                } else {
                    c7725w3.getLogger().mo30530c(enumC7422f3, "NetworkBreadcrumbsIntegration not installed.", new Object[0]);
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
}
