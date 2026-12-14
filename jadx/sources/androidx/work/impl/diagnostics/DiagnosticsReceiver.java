package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.AbstractC3953m;
import androidx.work.AbstractC3964x;
import androidx.work.C3955o;
import androidx.work.impl.workers.DiagnosticsWorker;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static final String f16158a = AbstractC3953m.m17986f("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        AbstractC3953m.m17984c().mo17987a(f16158a, "Requesting diagnostics", new Throwable[0]);
        try {
            AbstractC3964x.m18001g(context).m18003b(C3955o.m17992d(DiagnosticsWorker.class));
        } catch (IllegalStateException e10) {
            AbstractC3953m.m17984c().mo17988b(f16158a, "WorkManager is not initialized", e10);
        }
    }
}
