package p133L0;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.AbstractC3953m;
import com.google.firebase.analytics.FirebaseAnalytics;
import p181P0.InterfaceC1894a;

/* JADX INFO: renamed from: L0.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1283b extends AbstractC1284c {

    /* JADX INFO: renamed from: i */
    private static final String f4251i = AbstractC3953m.m17986f("BatteryNotLowTracker");

    public C1283b(Context context, InterfaceC1894a interfaceC1894a) {
        super(context, interfaceC1894a);
    }

    @Override // p133L0.AbstractC1284c
    /* JADX INFO: renamed from: g */
    public IntentFilter mo4825g() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        return intentFilter;
    }

    @Override // p133L0.AbstractC1284c
    /* JADX INFO: renamed from: h */
    public void mo4826h(Context context, Intent intent) {
        if (intent.getAction() == null) {
            return;
        }
        AbstractC3953m.m17984c().mo17987a(f4251i, String.format("Received %s", intent.getAction()), new Throwable[0]);
        String action = intent.getAction();
        action.getClass();
        if (action.equals("android.intent.action.BATTERY_OKAY")) {
            m4833d(Boolean.TRUE);
        } else if (action.equals("android.intent.action.BATTERY_LOW")) {
            m4833d(Boolean.FALSE);
        }
    }

    @Override // p133L0.AbstractC1285d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Boolean mo4824b() {
        Intent intentRegisterReceiver = this.f4257b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            return Boolean.valueOf(intentRegisterReceiver.getIntExtra("status", -1) == 1 || ((float) intentRegisterReceiver.getIntExtra(FirebaseAnalytics.Param.LEVEL, -1)) / ((float) intentRegisterReceiver.getIntExtra("scale", -1)) > 0.15f);
        }
        AbstractC3953m.m17984c().mo17988b(f4251i, "getInitialState - null intent received", new Throwable[0]);
        return null;
    }
}
