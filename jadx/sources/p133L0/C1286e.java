package p133L0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import androidx.work.AbstractC3953m;
import p084H.AbstractC0848a;
import p109J0.C1023b;
import p181P0.InterfaceC1894a;

/* JADX INFO: renamed from: L0.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1286e extends AbstractC1285d {

    /* JADX INFO: renamed from: j */
    static final String f4263j = AbstractC3953m.m17986f("NetworkStateTracker");

    /* JADX INFO: renamed from: g */
    private final ConnectivityManager f4264g;

    /* JADX INFO: renamed from: h */
    private b f4265h;

    /* JADX INFO: renamed from: i */
    private a f4266i;

    /* JADX INFO: renamed from: L0.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            AbstractC3953m.m17984c().mo17987a(C1286e.f4263j, "Network broadcast received", new Throwable[0]);
            C1286e c1286e = C1286e.this;
            c1286e.m4833d(c1286e.m4835g());
        }
    }

    /* JADX INFO: renamed from: L0.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class b extends ConnectivityManager.NetworkCallback {
        b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            AbstractC3953m.m17984c().mo17987a(C1286e.f4263j, String.format("Network capabilities changed: %s", networkCapabilities), new Throwable[0]);
            C1286e c1286e = C1286e.this;
            c1286e.m4833d(c1286e.m4835g());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            AbstractC3953m.m17984c().mo17987a(C1286e.f4263j, "Network connection lost", new Throwable[0]);
            C1286e c1286e = C1286e.this;
            c1286e.m4833d(c1286e.m4835g());
        }
    }

    public C1286e(Context context, InterfaceC1894a interfaceC1894a) {
        super(context, interfaceC1894a);
        this.f4264g = (ConnectivityManager) this.f4257b.getSystemService("connectivity");
        if (m4834j()) {
            this.f4265h = new b();
        } else {
            this.f4266i = new a();
        }
    }

    /* JADX INFO: renamed from: j */
    private static boolean m4834j() {
        return true;
    }

    @Override // p133L0.AbstractC1285d
    /* JADX INFO: renamed from: e */
    public void mo4829e() {
        if (!m4834j()) {
            AbstractC3953m.m17984c().mo17987a(f4263j, "Registering broadcast receiver", new Throwable[0]);
            this.f4257b.registerReceiver(this.f4266i, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            return;
        }
        try {
            AbstractC3953m.m17984c().mo17987a(f4263j, "Registering network callback", new Throwable[0]);
            this.f4264g.registerDefaultNetworkCallback(this.f4265h);
        } catch (IllegalArgumentException | SecurityException e10) {
            AbstractC3953m.m17984c().mo17988b(f4263j, "Received exception while registering network callback", e10);
        }
    }

    @Override // p133L0.AbstractC1285d
    /* JADX INFO: renamed from: f */
    public void mo4830f() {
        if (!m4834j()) {
            AbstractC3953m.m17984c().mo17987a(f4263j, "Unregistering broadcast receiver", new Throwable[0]);
            this.f4257b.unregisterReceiver(this.f4266i);
            return;
        }
        try {
            AbstractC3953m.m17984c().mo17987a(f4263j, "Unregistering network callback", new Throwable[0]);
            this.f4264g.unregisterNetworkCallback(this.f4265h);
        } catch (IllegalArgumentException | SecurityException e10) {
            AbstractC3953m.m17984c().mo17988b(f4263j, "Received exception while unregistering network callback", e10);
        }
    }

    /* JADX INFO: renamed from: g */
    C1023b m4835g() {
        NetworkInfo activeNetworkInfo = this.f4264g.getActiveNetworkInfo();
        boolean z10 = false;
        boolean z11 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean zM4837i = m4837i();
        boolean zM3291a = AbstractC0848a.m3291a(this.f4264g);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z10 = true;
        }
        return new C1023b(z11, zM4837i, zM3291a, z10);
    }

    @Override // p133L0.AbstractC1285d
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public C1023b mo4824b() {
        return m4835g();
    }

    /* JADX INFO: renamed from: i */
    boolean m4837i() {
        try {
            NetworkCapabilities networkCapabilities = this.f4264g.getNetworkCapabilities(this.f4264g.getActiveNetwork());
            return networkCapabilities != null && networkCapabilities.hasCapability(16);
        } catch (SecurityException e10) {
            AbstractC3953m.m17984c().mo17988b(f4263j, "Unable to validate active network", e10);
            return false;
        }
    }
}
