package com.reactnativecommunity.netinfo;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import com.facebook.react.bridge.ReactApplicationContext;
import p460l6.EnumC8192a;
import p460l6.EnumC8193b;

/* JADX INFO: renamed from: com.reactnativecommunity.netinfo.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5899i extends AbstractC5893c {

    /* JADX INFO: renamed from: j */
    private final a f22577j;

    /* JADX INFO: renamed from: k */
    private Network f22578k;

    /* JADX INFO: renamed from: l */
    private NetworkCapabilities f22579l;

    /* JADX INFO: renamed from: com.reactnativecommunity.netinfo.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class a extends ConnectivityManager.NetworkCallback {
        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            C5899i.this.f22578k = network;
            C5899i.this.m25209q(250);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            C5899i.this.f22578k = network;
            C5899i.this.f22579l = networkCapabilities;
            C5899i.this.m25211s();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            if (C5899i.this.f22578k != null) {
                C5899i.this.f22578k = network;
            }
            C5899i.this.m25209q(250);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(Network network, int i10) {
            C5899i.this.f22578k = network;
            C5899i.this.m25211s();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            C5899i.this.f22578k = null;
            C5899i.this.f22579l = null;
            C5899i.this.m25211s();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            C5899i.this.f22578k = null;
            C5899i.this.f22579l = null;
            C5899i.this.m25211s();
        }

        private a() {
        }
    }

    public C5899i(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.f22578k = null;
        this.f22579l = null;
        this.f22577j = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m25209q(int i10) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.reactnativecommunity.netinfo.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f22576a.m25210r();
            }
        }, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public /* synthetic */ void m25210r() {
        try {
            this.f22579l = m25186c().getNetworkCapabilities(this.f22578k);
            m25211s();
        } catch (SecurityException unused) {
        }
    }

    @Override // com.reactnativecommunity.netinfo.AbstractC5893c
    /* JADX INFO: renamed from: g */
    public void mo25189g() {
        try {
            this.f22578k = m25186c().getActiveNetwork();
            m25209q(0);
            m25186c().registerDefaultNetworkCallback(this.f22577j);
        } catch (SecurityException unused) {
        }
    }

    @Override // com.reactnativecommunity.netinfo.AbstractC5893c
    /* JADX INFO: renamed from: j */
    public void mo25192j() {
        try {
            m25186c().unregisterNetworkCallback(this.f22577j);
        } catch (IllegalArgumentException | SecurityException unused) {
        }
    }

    /* JADX INFO: renamed from: s */
    void m25211s() {
        NetworkInfo networkInfo;
        EnumC8193b enumC8193b = EnumC8193b.UNKNOWN;
        Network network = this.f22578k;
        NetworkCapabilities networkCapabilities = this.f22579l;
        EnumC8192a enumC8192aM35217b = null;
        boolean z10 = false;
        if (networkCapabilities != null) {
            if (networkCapabilities.hasTransport(2)) {
                enumC8193b = EnumC8193b.BLUETOOTH;
            } else if (networkCapabilities.hasTransport(0)) {
                enumC8193b = EnumC8193b.CELLULAR;
            } else if (networkCapabilities.hasTransport(3)) {
                enumC8193b = EnumC8193b.ETHERNET;
            } else if (networkCapabilities.hasTransport(1)) {
                enumC8193b = EnumC8193b.WIFI;
            } else if (networkCapabilities.hasTransport(4)) {
                enumC8193b = EnumC8193b.VPN;
            }
            if (network != null) {
                try {
                    networkInfo = m25186c().getNetworkInfo(network);
                } catch (SecurityException unused) {
                    networkInfo = null;
                }
            } else {
                networkInfo = null;
            }
            boolean z11 = networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16) && networkCapabilities.hasCapability(21);
            if (!networkCapabilities.hasTransport(4)) {
                z10 = z11;
            } else if (z11 && networkCapabilities.getLinkDownstreamBandwidthKbps() != 0) {
                z10 = true;
            }
            if (network != null && enumC8193b == EnumC8193b.CELLULAR && z10) {
                enumC8192aM35217b = EnumC8192a.m35217b(networkInfo);
            }
        } else {
            enumC8193b = EnumC8193b.NONE;
        }
        m25193k(enumC8193b, enumC8192aM35217b, z10);
    }
}
