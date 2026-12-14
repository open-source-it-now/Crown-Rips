package com.google.android.gms.internal.measurement;

import android.app.ActivityManager;
import android.util.Log;
import p546s5.InterfaceC8990s;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzqh implements InterfaceC8990s {
    static final /* synthetic */ zzqh zza = new zzqh();

    private /* synthetic */ zzqh() {
    }

    @Override // p546s5.InterfaceC8990s
    public final /* synthetic */ Object get() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        boolean z10 = false;
        try {
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            int i10 = runningAppProcessInfo.importance;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 17);
            sb2.append("Memory state is: ");
            sb2.append(i10);
            Log.i("PhenotypeProcessReaper", sb2.toString());
            if (runningAppProcessInfo.importance >= 400) {
                z10 = true;
            }
        } catch (RuntimeException e10) {
            Log.w("PhenotypeProcessReaper", "Failed to retrieve memory state, not killing process.", e10);
        }
        return new Boolean(z10);
    }
}
