package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.AbstractC3953m;
import p073G0.C0769i;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static final String f16115a = AbstractC3953m.m17986f("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC3953m.m17984c().mo17987a(f16115a, String.format("Received intent %s", intent), new Throwable[0]);
        try {
            C0769i.m3042o(context).m3062x(goAsync());
        } catch (IllegalStateException e10) {
            AbstractC3953m.m17984c().mo17988b(f16115a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e10);
        }
    }
}
