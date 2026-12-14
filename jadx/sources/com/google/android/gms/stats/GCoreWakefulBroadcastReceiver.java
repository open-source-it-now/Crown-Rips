package com.google.android.gms.stats;

import android.content.Context;
import android.content.Intent;
import p414i0.AbstractC6781a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class GCoreWakefulBroadcastReceiver extends AbstractC6781a {
    public static boolean completeWakefulIntent(Context context, Intent intent) {
        if (intent == null) {
            return false;
        }
        return AbstractC6781a.completeWakefulIntent(intent);
    }
}
