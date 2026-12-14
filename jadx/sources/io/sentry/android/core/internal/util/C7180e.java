package io.sentry.android.core.internal.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Handler;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6975M;
import io.sentry.InterfaceC7411e0;
import io.sentry.android.core.AbstractC7205k0;
import io.sentry.android.core.AppState;
import io.sentry.android.core.C7133e0;
import io.sentry.transport.InterfaceC7651o;
import io.sentry.util.C7678a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7180e implements InterfaceC6975M, AppState.InterfaceC7058a {

    /* JADX INFO: renamed from: t */
    private static volatile ConnectivityManager f28282t;

    /* JADX INFO: renamed from: a */
    private final Context f28287a;

    /* JADX INFO: renamed from: b */
    private final C7725w3 f28288b;

    /* JADX INFO: renamed from: c */
    private final C7133e0 f28289c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC7651o f28290d;

    /* JADX INFO: renamed from: e */
    private final List f28291e;

    /* JADX INFO: renamed from: f */
    private final Handler f28292f;

    /* JADX INFO: renamed from: i */
    private final C7678a f28293i;

    /* JADX INFO: renamed from: n */
    private volatile ConnectivityManager.NetworkCallback f28294n;

    /* JADX INFO: renamed from: o */
    private volatile NetworkCapabilities f28295o;

    /* JADX INFO: renamed from: p */
    private volatile Network f28296p;

    /* JADX INFO: renamed from: q */
    private volatile long f28297q;

    /* JADX INFO: renamed from: r */
    private final AtomicBoolean f28298r;

    /* JADX INFO: renamed from: s */
    private static final C7678a f28281s = new C7678a();

    /* JADX INFO: renamed from: u */
    private static final C7678a f28283u = new C7678a();

    /* JADX INFO: renamed from: v */
    private static final List f28284v = new ArrayList();

    /* JADX INFO: renamed from: w */
    private static final int[] f28285w = {1, 0, 3, 2};

    /* JADX INFO: renamed from: x */
    private static final int[] f28286x = new int[2];

    /* JADX INFO: renamed from: io.sentry.android.core.internal.util.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends ConnectivityManager.NetworkCallback {
        a() {
        }

        /* JADX INFO: renamed from: a */
        private void m31298a() {
            C7180e.this.f28298r.set(false);
            InterfaceC7411e0 interfaceC7411e0M33360a = C7180e.this.f28293i.m33360a();
            try {
                C7180e.this.f28295o = null;
                C7180e.this.f28296p = null;
                C7180e c7180e = C7180e.this;
                c7180e.f28297q = c7180e.f28290d.mo31068a();
                C7180e.this.f28288b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Cache cleared - network lost/unavailable", new Object[0]);
                Iterator it = C7180e.this.f28291e.iterator();
                while (it.hasNext()) {
                    ((InterfaceC6975M.b) it.next()).mo30592h(InterfaceC6975M.a.DISCONNECTED);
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

        /* JADX INFO: renamed from: b */
        private boolean m31299b(NetworkCapabilities networkCapabilities, NetworkCapabilities networkCapabilities2) {
            for (int i10 : C7180e.f28286x) {
                if (i10 != 0 && networkCapabilities.hasCapability(i10) != networkCapabilities2.hasCapability(i10)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: c */
        private boolean m31300c(NetworkCapabilities networkCapabilities, NetworkCapabilities networkCapabilities2) {
            for (int i10 : C7180e.f28285w) {
                if (networkCapabilities.hasTransport(i10) != networkCapabilities2.hasTransport(i10)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        private boolean m31301d(NetworkCapabilities networkCapabilities) {
            NetworkCapabilities networkCapabilities2 = C7180e.this.f28295o;
            if ((networkCapabilities2 == null) != (networkCapabilities == null)) {
                return true;
            }
            if (networkCapabilities2 == null && networkCapabilities == null) {
                return false;
            }
            return m31299b(networkCapabilities2, networkCapabilities) || m31300c(networkCapabilities2, networkCapabilities);
        }

        /* JADX INFO: renamed from: e */
        private void m31302e(Network network, NetworkCapabilities networkCapabilities) {
            if (m31301d(networkCapabilities)) {
                C7180e.this.m31283X1(networkCapabilities);
                InterfaceC6975M.a aVarM31270L1 = C7180e.this.m31270L1();
                InterfaceC7411e0 interfaceC7411e0M33360a = C7180e.this.f28293i.m33360a();
                try {
                    Iterator it = C7180e.this.f28291e.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC6975M.b) it.next()).mo30592h(aVarM31270L1);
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

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            C7180e.this.f28296p = network;
            if (C7180e.this.f28298r.getAndSet(true)) {
                return;
            }
            InterfaceC7411e0 interfaceC7411e0M33360a = C7180e.f28283u.m33360a();
            try {
                Iterator it = C7180e.f28284v.iterator();
                while (it.hasNext()) {
                    ((ConnectivityManager.NetworkCallback) it.next()).onAvailable(network);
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

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            if (network.equals(C7180e.this.f28296p)) {
                m31302e(network, networkCapabilities);
                InterfaceC7411e0 interfaceC7411e0M33360a = C7180e.f28283u.m33360a();
                try {
                    Iterator it = C7180e.f28284v.iterator();
                    while (it.hasNext()) {
                        ((ConnectivityManager.NetworkCallback) it.next()).onCapabilitiesChanged(network, networkCapabilities);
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

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            if (network.equals(C7180e.this.f28296p)) {
                m31298a();
                InterfaceC7411e0 interfaceC7411e0M33360a = C7180e.f28283u.m33360a();
                try {
                    Iterator it = C7180e.f28284v.iterator();
                    while (it.hasNext()) {
                        ((ConnectivityManager.NetworkCallback) it.next()).onLost(network);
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

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            m31298a();
            InterfaceC7411e0 interfaceC7411e0M33360a = C7180e.f28283u.m33360a();
            try {
                Iterator it = C7180e.f28284v.iterator();
                while (it.hasNext()) {
                    ((ConnectivityManager.NetworkCallback) it.next()).onUnavailable();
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

    public C7180e(Context context, C7725w3 c7725w3, C7133e0 c7133e0, InterfaceC7651o interfaceC7651o) {
        this(context, c7725w3, c7133e0, interfaceC7651o, null);
    }

    /* JADX INFO: renamed from: I1 */
    public static boolean m31267I1(Context context, ILogger iLogger, C7133e0 c7133e0, ConnectivityManager.NetworkCallback networkCallback) {
        if (c7133e0.m31140d() < 24) {
            iLogger.mo30530c(EnumC7422f3.DEBUG, "NetworkCallbacks need Android N+.", new Object[0]);
            return false;
        }
        if (!AbstractC7195t.m31328a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            iLogger.mo30530c(EnumC7422f3.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return false;
        }
        InterfaceC7411e0 interfaceC7411e0M33360a = f28283u.m33360a();
        try {
            f28284v.add(networkCallback);
            if (interfaceC7411e0M33360a == null) {
                return true;
            }
            interfaceC7411e0M33360a.close();
            return true;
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J1 */
    public void m31268J1() {
        if (AbstractC7205k0.m31360s() && this.f28294n == null) {
            InterfaceC7411e0 interfaceC7411e0M33360a = this.f28293i.m33360a();
            try {
                if (this.f28294n != null) {
                    if (interfaceC7411e0M33360a != null) {
                        interfaceC7411e0M33360a.close();
                        return;
                    }
                    return;
                }
                a aVar = new a();
                if (m31277S1(this.f28287a, this.f28288b.getLogger(), this.f28289c, this.f28292f, aVar)) {
                    this.f28294n = aVar;
                    this.f28288b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Network callback registered successfully", new Object[0]);
                } else {
                    this.f28288b.getLogger().mo30530c(EnumC7422f3.WARNING, "Failed to register network callback", new Object[0]);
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

    /* JADX INFO: renamed from: K1 */
    private static InterfaceC6975M.a m31269K1(Context context, ConnectivityManager connectivityManager, ILogger iLogger) {
        if (!AbstractC7195t.m31328a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            iLogger.mo30530c(EnumC7422f3.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return InterfaceC6975M.a.NO_PERMISSION;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected() ? InterfaceC6975M.a.CONNECTED : InterfaceC6975M.a.DISCONNECTED;
            }
            iLogger.mo30530c(EnumC7422f3.INFO, "NetworkInfo is null, there's no active network.", new Object[0]);
            return InterfaceC6975M.a.DISCONNECTED;
        } catch (Throwable th) {
            iLogger.mo30529b(EnumC7422f3.WARNING, "Could not retrieve Connection Status", th);
            return InterfaceC6975M.a.UNKNOWN;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L1 */
    public InterfaceC6975M.a m31270L1() {
        if (this.f28295o != null) {
            return m31276R1(this.f28295o) ? InterfaceC6975M.a.CONNECTED : InterfaceC6975M.a.DISCONNECTED;
        }
        ConnectivityManager connectivityManagerM31274P1 = m31274P1(this.f28287a, this.f28288b.getLogger());
        return connectivityManagerM31274P1 != null ? m31269K1(this.f28287a, connectivityManagerM31274P1, this.f28288b.getLogger()) : InterfaceC6975M.a.UNKNOWN;
    }

    /* JADX INFO: renamed from: M1 */
    public static String m31271M1(Context context, ILogger iLogger, C7133e0 c7133e0) {
        ConnectivityManager connectivityManagerM31274P1 = m31274P1(context, iLogger);
        if (connectivityManagerM31274P1 == null) {
            return null;
        }
        boolean zHasTransport = false;
        if (!AbstractC7195t.m31328a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            iLogger.mo30530c(EnumC7422f3.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return null;
        }
        try {
            boolean zHasTransport2 = true;
            if (c7133e0.m31140d() >= 23) {
                Network activeNetwork = connectivityManagerM31274P1.getActiveNetwork();
                if (activeNetwork == null) {
                    iLogger.mo30530c(EnumC7422f3.INFO, "Network is null and cannot check network status", new Object[0]);
                    return null;
                }
                NetworkCapabilities networkCapabilities = connectivityManagerM31274P1.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities == null) {
                    iLogger.mo30530c(EnumC7422f3.INFO, "NetworkCapabilities is null and cannot check network type", new Object[0]);
                    return null;
                }
                boolean zHasTransport3 = networkCapabilities.hasTransport(3);
                zHasTransport = networkCapabilities.hasTransport(1);
                zHasTransport2 = networkCapabilities.hasTransport(0);
                zHasTransport = zHasTransport3;
            } else {
                NetworkInfo activeNetworkInfo = connectivityManagerM31274P1.getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    iLogger.mo30530c(EnumC7422f3.INFO, "NetworkInfo is null, there's no active network.", new Object[0]);
                    return null;
                }
                int type = activeNetworkInfo.getType();
                if (type == 0) {
                    zHasTransport = false;
                } else if (type != 1) {
                    if (type == 9) {
                        zHasTransport = true;
                    }
                    zHasTransport2 = zHasTransport;
                } else {
                    zHasTransport = true;
                    zHasTransport2 = false;
                }
            }
            if (zHasTransport) {
                return "ethernet";
            }
            if (zHasTransport) {
                return "wifi";
            }
            if (zHasTransport2) {
                return "cellular";
            }
            return null;
        } catch (Throwable th) {
            iLogger.mo30529b(EnumC7422f3.ERROR, "Failed to retrieve network info", th);
        }
    }

    /* JADX INFO: renamed from: N1 */
    public static String m31272N1(NetworkCapabilities networkCapabilities) {
        if (networkCapabilities.hasTransport(3)) {
            return "ethernet";
        }
        if (networkCapabilities.hasTransport(1)) {
            return "wifi";
        }
        if (networkCapabilities.hasTransport(0)) {
            return "cellular";
        }
        return null;
    }

    /* JADX INFO: renamed from: O1 */
    private String m31273O1() {
        NetworkCapabilities networkCapabilities = this.f28295o;
        return networkCapabilities != null ? m31272N1(networkCapabilities) : m31271M1(this.f28287a, this.f28288b.getLogger(), this.f28289c);
    }

    /* JADX INFO: renamed from: P1 */
    private static ConnectivityManager m31274P1(Context context, ILogger iLogger) {
        if (f28282t != null) {
            return f28282t;
        }
        InterfaceC7411e0 interfaceC7411e0M33360a = f28281s.m33360a();
        try {
            if (f28282t != null) {
                ConnectivityManager connectivityManager = f28282t;
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
                return connectivityManager;
            }
            f28282t = (ConnectivityManager) context.getSystemService("connectivity");
            if (f28282t == null) {
                iLogger.mo30530c(EnumC7422f3.INFO, "ConnectivityManager is null and cannot check network status", new Object[0]);
            }
            ConnectivityManager connectivityManager2 = f28282t;
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return connectivityManager2;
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
    private boolean m31275Q1() {
        return this.f28290d.mo31068a() - this.f28297q < 120000;
    }

    /* JADX INFO: renamed from: R1 */
    private boolean m31276R1(NetworkCapabilities networkCapabilities) {
        if (networkCapabilities == null) {
            return false;
        }
        boolean zHasCapability = networkCapabilities.hasCapability(12);
        if (this.f28289c.m31140d() >= 23) {
            zHasCapability = zHasCapability && networkCapabilities.hasCapability(16);
        }
        if (!zHasCapability) {
            return false;
        }
        for (int i10 : f28285w) {
            if (networkCapabilities.hasTransport(i10)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: S1 */
    static boolean m31277S1(Context context, ILogger iLogger, C7133e0 c7133e0, Handler handler, ConnectivityManager.NetworkCallback networkCallback) {
        if (c7133e0.m31140d() < 24) {
            iLogger.mo30530c(EnumC7422f3.DEBUG, "NetworkCallbacks need Android N+.", new Object[0]);
            return false;
        }
        ConnectivityManager connectivityManagerM31274P1 = m31274P1(context, iLogger);
        if (connectivityManagerM31274P1 == null) {
            return false;
        }
        if (!AbstractC7195t.m31328a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            iLogger.mo30530c(EnumC7422f3.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return false;
        }
        try {
            if (handler != null) {
                connectivityManagerM31274P1.registerDefaultNetworkCallback(networkCallback, handler);
                return true;
            }
            connectivityManagerM31274P1.registerDefaultNetworkCallback(networkCallback);
            return true;
        } catch (Throwable th) {
            iLogger.mo30529b(EnumC7422f3.WARNING, "registerDefaultNetworkCallback failed", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: T1 */
    public static void m31278T1(ConnectivityManager.NetworkCallback networkCallback) {
        InterfaceC7411e0 interfaceC7411e0M33360a = f28283u.m33360a();
        try {
            f28284v.remove(networkCallback);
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

    /* JADX INFO: renamed from: U1 */
    private void m31280U1(Runnable runnable) {
        try {
            this.f28288b.getExecutorService().submit(runnable);
        } catch (Throwable th) {
            this.f28288b.getLogger().mo30529b(EnumC7422f3.ERROR, "AndroidConnectionStatusProvider submit failed", th);
        }
    }

    /* JADX INFO: renamed from: V1 */
    static void m31281V1(Context context, ILogger iLogger, ConnectivityManager.NetworkCallback networkCallback) {
        ConnectivityManager connectivityManagerM31274P1 = m31274P1(context, iLogger);
        if (connectivityManagerM31274P1 == null) {
            return;
        }
        try {
            connectivityManagerM31274P1.unregisterNetworkCallback(networkCallback);
        } catch (Throwable th) {
            iLogger.mo30529b(EnumC7422f3.WARNING, "unregisterNetworkCallback failed", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W1 */
    public void m31282W1(boolean z10) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28293i.m33360a();
        if (z10) {
            try {
                this.f28291e.clear();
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
        ConnectivityManager.NetworkCallback networkCallback = this.f28294n;
        this.f28294n = null;
        if (networkCallback != null) {
            m31281V1(this.f28287a, this.f28288b.getLogger(), networkCallback);
        }
        this.f28295o = null;
        this.f28296p = null;
        this.f28297q = 0L;
        if (interfaceC7411e0M33360a != null) {
            interfaceC7411e0M33360a.close();
        }
        this.f28288b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Network callback unregistered", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X1 */
    public void m31283X1(NetworkCapabilities networkCapabilities) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28293i.m33360a();
        try {
            if (networkCapabilities != null) {
                this.f28295o = networkCapabilities;
            } else {
                if (!AbstractC7195t.m31328a(this.f28287a, "android.permission.ACCESS_NETWORK_STATE")) {
                    this.f28288b.getLogger().mo30530c(EnumC7422f3.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
                    this.f28295o = null;
                    this.f28297q = this.f28290d.mo31068a();
                    if (interfaceC7411e0M33360a != null) {
                        interfaceC7411e0M33360a.close();
                        return;
                    }
                    return;
                }
                if (this.f28289c.m31140d() < 23) {
                    this.f28295o = null;
                    this.f28297q = this.f28290d.mo31068a();
                    if (interfaceC7411e0M33360a != null) {
                        interfaceC7411e0M33360a.close();
                        return;
                    }
                    return;
                }
                ConnectivityManager connectivityManagerM31274P1 = m31274P1(this.f28287a, this.f28288b.getLogger());
                if (connectivityManagerM31274P1 != null) {
                    Network activeNetwork = connectivityManagerM31274P1.getActiveNetwork();
                    this.f28295o = activeNetwork != null ? connectivityManagerM31274P1.getNetworkCapabilities(activeNetwork) : null;
                } else {
                    this.f28295o = null;
                }
            }
            this.f28297q = this.f28290d.mo31068a();
            this.f28288b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Cache updated - Status: " + m31270L1() + ", Type: " + m31273O1(), new Object[0]);
        } catch (Throwable th) {
            try {
                this.f28288b.getLogger().mo30529b(EnumC7422f3.WARNING, "Failed to update connection status cache", th);
                this.f28295o = null;
                this.f28297q = this.f28290d.mo31068a();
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
        if (interfaceC7411e0M33360a != null) {
            interfaceC7411e0M33360a.close();
        }
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m31289j(C7180e c7180e) {
        c7180e.m31282W1(true);
        InterfaceC7411e0 interfaceC7411e0M33360a = f28283u.m33360a();
        try {
            f28284v.clear();
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            InterfaceC7411e0 interfaceC7411e0M33360a2 = f28281s.m33360a();
            try {
                f28282t = null;
                if (interfaceC7411e0M33360a2 != null) {
                    interfaceC7411e0M33360a2.close();
                }
                AppState.m30917p().m30919B(c7180e);
            } catch (Throwable th) {
                if (interfaceC7411e0M33360a2 != null) {
                    try {
                        interfaceC7411e0M33360a2.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m31292o(C7180e c7180e) {
        c7180e.m31283X1(null);
        InterfaceC6975M.a aVarM31270L1 = c7180e.m31270L1();
        if (aVarM31270L1 == InterfaceC6975M.a.DISCONNECTED) {
            c7180e.f28298r.set(false);
            InterfaceC7411e0 interfaceC7411e0M33360a = f28283u.m33360a();
            try {
                Iterator it = f28284v.iterator();
                while (it.hasNext()) {
                    ((ConnectivityManager.NetworkCallback) it.next()).onLost(null);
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
        InterfaceC7411e0 interfaceC7411e0M33360a2 = c7180e.f28293i.m33360a();
        try {
            Iterator it2 = c7180e.f28291e.iterator();
            while (it2.hasNext()) {
                ((InterfaceC6975M.b) it2.next()).mo30592h(aVarM31270L1);
            }
            if (interfaceC7411e0M33360a2 != null) {
                interfaceC7411e0M33360a2.close();
            }
            c7180e.m31268J1();
        } catch (Throwable th3) {
            if (interfaceC7411e0M33360a2 != null) {
                try {
                    interfaceC7411e0M33360a2.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    @Override // io.sentry.InterfaceC6975M
    /* JADX INFO: renamed from: O0 */
    public InterfaceC6975M.a mo30469O0() {
        if (!m31275Q1()) {
            m31283X1(null);
        }
        return m31270L1();
    }

    @Override // io.sentry.InterfaceC6975M
    /* JADX INFO: renamed from: T */
    public String mo30470T() {
        if (!m31275Q1()) {
            m31283X1(null);
        }
        return m31273O1();
    }

    @Override // io.sentry.InterfaceC6975M
    /* JADX INFO: renamed from: T0 */
    public boolean mo30471T0(InterfaceC6975M.b bVar) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28293i.m33360a();
        try {
            this.f28291e.add(bVar);
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            m31268J1();
            return this.f28294n != null;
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
    /* JADX INFO: renamed from: c */
    public void mo30851c() {
        if (this.f28294n != null) {
            return;
        }
        m31280U1(new Runnable() { // from class: io.sentry.android.core.internal.util.c
            @Override // java.lang.Runnable
            public final void run() {
                C7180e.m31292o(this.f28279a);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m31280U1(new Runnable() { // from class: io.sentry.android.core.internal.util.b
            @Override // java.lang.Runnable
            public final void run() {
                C7180e.m31289j(this.f28278a);
            }
        });
    }

    @Override // io.sentry.android.core.AppState.InterfaceC7058a
    /* JADX INFO: renamed from: g */
    public void mo30852g() {
        if (this.f28294n == null) {
            return;
        }
        m31280U1(new Runnable() { // from class: io.sentry.android.core.internal.util.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f28277a.m31282W1(false);
            }
        });
    }

    @Override // io.sentry.InterfaceC6975M
    /* JADX INFO: renamed from: o1 */
    public void mo30472o1(InterfaceC6975M.b bVar) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28293i.m33360a();
        try {
            this.f28291e.remove(bVar);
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

    public C7180e(Context context, C7725w3 c7725w3, C7133e0 c7133e0, InterfaceC7651o interfaceC7651o, Handler handler) {
        this.f28293i = new C7678a();
        this.f28297q = 0L;
        this.f28298r = new AtomicBoolean(false);
        this.f28287a = AbstractC7205k0.m31348g(context);
        this.f28288b = c7725w3;
        this.f28289c = c7133e0;
        this.f28290d = interfaceC7651o;
        this.f28292f = handler;
        this.f28291e = new ArrayList();
        int[] iArr = f28286x;
        iArr[0] = 12;
        if (c7133e0.m31140d() >= 23) {
            iArr[1] = 16;
        }
        m31280U1(new Runnable() { // from class: io.sentry.android.core.internal.util.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f28280a.m31268J1();
            }
        });
        AppState.m30917p().m30921i(this);
    }
}
