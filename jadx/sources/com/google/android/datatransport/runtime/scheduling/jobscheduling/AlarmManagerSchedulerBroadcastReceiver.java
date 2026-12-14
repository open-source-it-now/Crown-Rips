package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import p017B4.AbstractC0165o;
import p017B4.C0170t;
import p149M4.AbstractC1525a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i10 = intent.getExtras().getInt("attemptNumber");
        C0170t.m695f(context);
        AbstractC0165o.a aVarMo656d = AbstractC0165o.m683a().mo654b(queryParameter).mo656d(AbstractC1525a.m5785b(iIntValue));
        if (queryParameter2 != null) {
            aVarMo656d.mo655c(Base64.decode(queryParameter2, 0));
        }
        C0170t.m693c().m696e().m3574m(aVarMo656d.mo653a(), i10, new Runnable() { // from class: I4.a
            @Override // java.lang.Runnable
            public final void run() {
                AlarmManagerSchedulerBroadcastReceiver.m22326a();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m22326a() {
    }
}
