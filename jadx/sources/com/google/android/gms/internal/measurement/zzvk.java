package com.google.android.gms.internal.measurement;

import androidx.lifecycle.AbstractC3749j;
import com.google.common.util.concurrent.AbstractC5479b;
import com.google.common.util.concurrent.InterfaceC5487j;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class zzvk extends AbstractC5479b {
    private zzvm zza;
    private final int zzb;

    /* synthetic */ zzvk(zzvm zzvmVar, int i10, byte[] bArr) {
        this.zza = zzvmVar;
        this.zzb = i10;
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b
    protected final void afterDone() {
        zzvl zzvlVar;
        zzvm zzvmVar = this.zza;
        this.zza = null;
        if (zzvmVar != null && zzvmVar.zze()) {
            do {
                zzvlVar = (zzvl) zzvmVar.zzg().get();
                if (zzvlVar == null) {
                    return;
                }
                if (zzvlVar.zza() > this.zzb) {
                    return;
                } else {
                    zzvlVar.cancel(true);
                }
            } while (!AbstractC3749j.m16272a(zzvmVar.zzg(), zzvlVar, null));
        }
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b
    protected final String pendingToString() {
        InterfaceC5487j interfaceC5487jZza;
        zzvm zzvmVar = this.zza;
        if (zzvmVar == null || (interfaceC5487jZza = zzvmVar.zzf().zza()) == null) {
            return null;
        }
        String string = interfaceC5487jZza.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 11);
        sb2.append("callable=[");
        sb2.append(string);
        sb2.append("]");
        String string2 = sb2.toString();
        zzvl zzvlVar = (zzvl) this.zza.zzg().get();
        if (zzvlVar == null) {
            return string2;
        }
        int length = string2.length();
        String string3 = zzvlVar.toString();
        StringBuilder sb3 = new StringBuilder(length + 9 + string3.length() + 1);
        sb3.append(string2);
        sb3.append(", trial=[");
        sb3.append(string3);
        sb3.append("]");
        return sb3.toString();
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b
    protected final boolean setFuture(ListenableFuture listenableFuture) {
        return super.setFuture(listenableFuture);
    }
}
