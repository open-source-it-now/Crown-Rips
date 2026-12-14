package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzs {
    final int zza;
    final TaskCompletionSource zzb = new TaskCompletionSource();
    final int zzc;
    final Bundle zzd;

    zzs(int i10, int i11, Bundle bundle) {
        this.zza = i10;
        this.zzc = i11;
        this.zzd = bundle;
    }

    public final String toString() {
        int i10 = this.zzc;
        int length = String.valueOf(i10).length();
        int i11 = this.zza;
        int length2 = String.valueOf(i11).length();
        boolean zZza = zza();
        StringBuilder sb2 = new StringBuilder(length + 19 + length2 + 8 + String.valueOf(zZza).length() + 1);
        sb2.append("Request { what=");
        sb2.append(i10);
        sb2.append(" id=");
        sb2.append(i11);
        sb2.append(" oneWay=");
        sb2.append(zZza);
        sb2.append("}");
        return sb2.toString();
    }

    abstract boolean zza();

    abstract void zzb(Bundle bundle);

    final void zzc(Object obj) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String string = toString();
            String strValueOf = String.valueOf(obj);
            StringBuilder sb2 = new StringBuilder(string.length() + 16 + strValueOf.length());
            sb2.append("Finishing ");
            sb2.append(string);
            sb2.append(" with ");
            sb2.append(strValueOf);
            Log.d("MessengerIpcClient", sb2.toString());
        }
        this.zzb.setResult(obj);
    }

    final void zzd(zzt zztVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String string = toString();
            String string2 = zztVar.toString();
            StringBuilder sb2 = new StringBuilder(string.length() + 14 + string2.length());
            sb2.append("Failing ");
            sb2.append(string);
            sb2.append(" with ");
            sb2.append(string2);
            Log.d("MessengerIpcClient", sb2.toString());
        }
        this.zzb.setException(zztVar);
    }
}
