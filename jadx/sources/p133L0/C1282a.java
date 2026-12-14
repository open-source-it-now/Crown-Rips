package p133L0;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.AbstractC3953m;
import p181P0.InterfaceC1894a;

/* JADX INFO: renamed from: L0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1282a extends AbstractC1284c {

    /* JADX INFO: renamed from: i */
    private static final String f4250i = AbstractC3953m.m17986f("BatteryChrgTracker");

    public C1282a(Context context, InterfaceC1894a interfaceC1894a) {
        super(context, interfaceC1894a);
    }

    /* JADX INFO: renamed from: j */
    private boolean m4823j(Intent intent) {
        int intExtra = intent.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    @Override // p133L0.AbstractC1284c
    /* JADX INFO: renamed from: g */
    public IntentFilter mo4825g() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.CHARGING");
        intentFilter.addAction("android.os.action.DISCHARGING");
        return intentFilter;
    }

    @Override // p133L0.AbstractC1284c
    /* JADX INFO: renamed from: h */
    public void mo4826h(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        byte b10 = 0;
        AbstractC3953m.m17984c().mo17987a(f4250i, String.format("Received %s", action), new Throwable[0]);
        switch (action.hashCode()) {
            case -1886648615:
                if (!action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                    b10 = -1;
                }
                break;
            case -54942926:
                b10 = !action.equals("android.os.action.DISCHARGING") ? (byte) -1 : (byte) 1;
                break;
            case 948344062:
                b10 = !action.equals("android.os.action.CHARGING") ? (byte) -1 : (byte) 2;
                break;
            case 1019184907:
                b10 = !action.equals("android.intent.action.ACTION_POWER_CONNECTED") ? (byte) -1 : (byte) 3;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                m4833d(Boolean.FALSE);
                break;
            case 1:
                m4833d(Boolean.FALSE);
                break;
            case 2:
                m4833d(Boolean.TRUE);
                break;
            case 3:
                m4833d(Boolean.TRUE);
                break;
        }
    }

    @Override // p133L0.AbstractC1285d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Boolean mo4824b() {
        Intent intentRegisterReceiver = this.f4257b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            return Boolean.valueOf(m4823j(intentRegisterReceiver));
        }
        AbstractC3953m.m17984c().mo17988b(f4250i, "getInitialState - null intent received", new Throwable[0]);
        return null;
    }
}
