package p133L0;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.AbstractC3953m;
import p181P0.InterfaceC1894a;

/* JADX INFO: renamed from: L0.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1287f extends AbstractC1284c {

    /* JADX INFO: renamed from: i */
    private static final String f4269i = AbstractC3953m.m17986f("StorageNotLowTracker");

    public C1287f(Context context, InterfaceC1894a interfaceC1894a) {
        super(context, interfaceC1894a);
    }

    @Override // p133L0.AbstractC1284c
    /* JADX INFO: renamed from: g */
    public IntentFilter mo4825g() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
        return intentFilter;
    }

    @Override // p133L0.AbstractC1284c
    /* JADX INFO: renamed from: h */
    public void mo4826h(Context context, Intent intent) {
        if (intent.getAction() == null) {
            return;
        }
        AbstractC3953m.m17984c().mo17987a(f4269i, String.format("Received %s", intent.getAction()), new Throwable[0]);
        String action = intent.getAction();
        action.getClass();
        if (action.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
            m4833d(Boolean.FALSE);
        } else if (action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
            m4833d(Boolean.TRUE);
        }
    }

    @Override // p133L0.AbstractC1285d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Boolean mo4824b() {
        Intent intentRegisterReceiver = this.f4257b.registerReceiver(null, mo4825g());
        if (intentRegisterReceiver == null || intentRegisterReceiver.getAction() == null) {
            return Boolean.TRUE;
        }
        String action = intentRegisterReceiver.getAction();
        action.getClass();
        if (action.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
            return Boolean.FALSE;
        }
        if (action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
            return Boolean.TRUE;
        }
        return null;
    }
}
