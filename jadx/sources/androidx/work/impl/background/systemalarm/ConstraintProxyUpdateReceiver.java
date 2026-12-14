package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.work.AbstractC3953m;
import p073G0.C0769i;
import p169O0.AbstractC1769g;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    static final String f16110a = AbstractC3953m.m17986f("ConstrntProxyUpdtRecvr");

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC3935a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Intent f16111a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f16112b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ BroadcastReceiver.PendingResult f16113c;

        RunnableC3935a(Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
            this.f16111a = intent;
            this.f16112b = context;
            this.f16113c = pendingResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean booleanExtra = this.f16111a.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra2 = this.f16111a.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                boolean booleanExtra3 = this.f16111a.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra4 = this.f16111a.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                AbstractC3953m.m17984c().mo17987a(ConstraintProxyUpdateReceiver.f16110a, String.format("Updating proxies: BatteryNotLowProxy enabled (%s), BatteryChargingProxy enabled (%s), StorageNotLowProxy (%s), NetworkStateProxy enabled (%s)", Boolean.valueOf(booleanExtra), Boolean.valueOf(booleanExtra2), Boolean.valueOf(booleanExtra3), Boolean.valueOf(booleanExtra4)), new Throwable[0]);
                AbstractC1769g.m6998a(this.f16112b, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
                AbstractC1769g.m6998a(this.f16112b, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
                AbstractC1769g.m6998a(this.f16112b, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
                AbstractC1769g.m6998a(this.f16112b, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
            } finally {
                this.f16113c.finish();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Intent m17887a(Context context, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intent intent = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
        intent.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
        intent.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z10).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z11).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z12).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z13);
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if ("androidx.work.impl.background.systemalarm.UpdateProxies".equals(action)) {
            C0769i.m3042o(context).m3059t().mo7360b(new RunnableC3935a(intent, context, goAsync()));
        } else {
            AbstractC3953m.m17984c().mo17987a(f16110a, String.format("Ignoring unknown action %s", action), new Throwable[0]);
        }
    }
}
