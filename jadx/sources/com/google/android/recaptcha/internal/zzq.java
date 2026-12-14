package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import p462l8.AbstractC8202g;
import p497o8.InterfaceC8486c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzq {
    private final Lazy zza;

    public zzq() {
        int i10 = zzby.zza;
        this.zza = AbstractC8202g.m35228a(zzp.zza);
    }

    private final zzi zzf() {
        return (zzi) this.zza.getValue();
    }

    public final zzzd zza() {
        zzzc zzzcVarZzf = zzzd.zzf();
        for (zzg zzgVar : zzf().zza()) {
            zzzcVarZzf.zzh(zzzd.zzi());
        }
        return (zzzd) zzzcVarZzf.zzk();
    }

    public final Object zzb(String str, long j10, InterfaceC8486c interfaceC8486c) {
        return new zzhf(31, new zzl(this, str, j10, null), null);
    }

    public final Object zzc(long j10, zzxn zzxnVar, InterfaceC8486c interfaceC8486c) {
        return new zzhf(30, new zzo(this, j10, zzxnVar, null), null);
    }

    public final List zzd() {
        return zzf().zza();
    }

    public final void zze(zzyg zzygVar) {
        Iterator it = zzf().zza().iterator();
        while (it.hasNext()) {
            ((zzg) it.next()).zzh(zzygVar);
        }
    }
}
