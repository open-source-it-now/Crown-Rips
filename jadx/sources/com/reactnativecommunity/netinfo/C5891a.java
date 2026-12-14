package com.reactnativecommunity.netinfo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;

/* JADX INFO: renamed from: com.reactnativecommunity.netinfo.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5891a {

    /* JADX INFO: renamed from: a */
    private final c f22554a;

    /* JADX INFO: renamed from: b */
    private final Context f22555b;

    /* JADX INFO: renamed from: c */
    private final a f22556c;

    /* JADX INFO: renamed from: d */
    private final Runnable f22557d;

    /* JADX INFO: renamed from: e */
    private Handler f22558e;

    /* JADX INFO: renamed from: f */
    private boolean f22559f = false;

    /* JADX INFO: renamed from: com.reactnativecommunity.netinfo.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo25182a(boolean z10);
    }

    /* JADX INFO: renamed from: com.reactnativecommunity.netinfo.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (C5891a.this.f22559f) {
                C5891a.this.f22555b.sendBroadcast(new Intent("com.amazon.tv.networkmonitor.CONNECTIVITY_CHECK"));
                C5891a.this.f22558e.postDelayed(C5891a.this.f22557d, 10000L);
            }
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.reactnativecommunity.netinfo.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        boolean f22561a;

        /* JADX INFO: renamed from: b */
        private Boolean f22562b;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z10;
            String action = intent == null ? null : intent.getAction();
            if ("com.amazon.tv.networkmonitor.INTERNET_DOWN".equals(action)) {
                z10 = false;
            } else if (!"com.amazon.tv.networkmonitor.INTERNET_UP".equals(action)) {
                return;
            } else {
                z10 = true;
            }
            Boolean bool = this.f22562b;
            if (bool == null || bool.booleanValue() != z10) {
                this.f22562b = Boolean.valueOf(z10);
                C5891a.this.f22556c.mo25182a(z10);
            }
        }

        private c() {
            this.f22561a = false;
        }
    }

    C5891a(Context context, a aVar) {
        this.f22554a = new c();
        this.f22557d = new b();
        this.f22555b = context;
        this.f22556c = aVar;
    }

    /* JADX INFO: renamed from: f */
    private boolean m25175f() {
        if (!Build.MANUFACTURER.equals("Amazon")) {
            return false;
        }
        String str = Build.MODEL;
        return str.startsWith("AF") || str.startsWith("KF");
    }

    /* JADX INFO: renamed from: h */
    private void m25176h() {
        if (this.f22554a.f22561a) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.amazon.tv.networkmonitor.INTERNET_DOWN");
        intentFilter.addAction("com.amazon.tv.networkmonitor.INTERNET_UP");
        AbstractC5897g.m25201a(this.f22555b, this.f22554a, intentFilter, false);
        this.f22554a.f22561a = true;
    }

    /* JADX INFO: renamed from: i */
    private void m25177i() {
        if (this.f22559f) {
            return;
        }
        Handler handler = new Handler();
        this.f22558e = handler;
        this.f22559f = true;
        handler.post(this.f22557d);
    }

    /* JADX INFO: renamed from: j */
    private void m25178j() {
        if (this.f22559f) {
            this.f22559f = false;
            this.f22558e.removeCallbacksAndMessages(null);
            this.f22558e = null;
        }
    }

    /* JADX INFO: renamed from: l */
    private void m25179l() {
        c cVar = this.f22554a;
        if (cVar.f22561a) {
            this.f22555b.unregisterReceiver(cVar);
            this.f22554a.f22561a = false;
        }
    }

    /* JADX INFO: renamed from: g */
    public void m25180g() {
        if (m25175f()) {
            m25176h();
            m25177i();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m25181k() {
        if (m25175f()) {
            m25178j();
            m25179l();
        }
    }
}
