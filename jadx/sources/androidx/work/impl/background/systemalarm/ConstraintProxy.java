package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.AbstractC3953m;
import androidx.work.C3924c;
import androidx.work.EnumC3954n;
import java.util.Iterator;
import java.util.List;
import p157N0.C1689p;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class ConstraintProxy extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static final String f16109a = AbstractC3953m.m17986f("ConstraintProxy");

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class BatteryChargingProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class BatteryNotLowProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class NetworkStateProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class StorageNotLowProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    ConstraintProxy() {
    }

    /* JADX INFO: renamed from: a */
    static void m17886a(Context context, List list) {
        Iterator it = list.iterator();
        boolean zM17814f = false;
        boolean zM17815g = false;
        boolean zM17817i = false;
        boolean z10 = false;
        while (it.hasNext()) {
            C3924c c3924c = ((C1689p) it.next()).f5528j;
            zM17814f |= c3924c.m17814f();
            zM17815g |= c3924c.m17815g();
            zM17817i |= c3924c.m17817i();
            z10 |= c3924c.m17810b() != EnumC3954n.NOT_REQUIRED;
            if (zM17814f && zM17815g && zM17817i && z10) {
                break;
            }
        }
        context.sendBroadcast(ConstraintProxyUpdateReceiver.m17887a(context, zM17814f, zM17815g, zM17817i, z10));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC3953m.m17984c().mo17987a(f16109a, String.format("onReceive : %s", intent), new Throwable[0]);
        context.startService(C3937b.m17894a(context));
    }
}
