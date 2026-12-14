package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzux extends zzuv {
    zzux() {
    }

    @Override // com.google.android.recaptcha.internal.zzuv
    final /* bridge */ /* synthetic */ Object zza(Object obj) {
        zzsn zzsnVar = (zzsn) obj;
        zzuw zzuwVar = zzsnVar.zzc;
        if (zzuwVar != zzuw.zzc()) {
            return zzuwVar;
        }
        zzuw zzuwVarZzf = zzuw.zzf();
        zzsnVar.zzc = zzuwVarZzf;
        return zzuwVarZzf;
    }

    @Override // com.google.android.recaptcha.internal.zzuv
    final /* synthetic */ Object zzb() {
        return zzuw.zzf();
    }

    @Override // com.google.android.recaptcha.internal.zzuv
    final /* synthetic */ Object zzc(Object obj) {
        zzuw zzuwVar = (zzuw) obj;
        zzuwVar.zzh();
        return zzuwVar;
    }

    @Override // com.google.android.recaptcha.internal.zzuv
    final /* bridge */ /* synthetic */ void zzd(Object obj, int i10, int i11) {
        ((zzuw) obj).zzj((i10 << 3) | 5, Integer.valueOf(i11));
    }

    @Override // com.google.android.recaptcha.internal.zzuv
    final /* bridge */ /* synthetic */ void zze(Object obj, int i10, long j10) {
        ((zzuw) obj).zzj((i10 << 3) | 1, Long.valueOf(j10));
    }

    @Override // com.google.android.recaptcha.internal.zzuv
    final /* bridge */ /* synthetic */ void zzf(Object obj, int i10, Object obj2) {
        ((zzuw) obj).zzj((i10 << 3) | 3, (zzuw) obj2);
    }

    @Override // com.google.android.recaptcha.internal.zzuv
    final /* bridge */ /* synthetic */ void zzg(Object obj, int i10, zzqm zzqmVar) {
        ((zzuw) obj).zzj((i10 << 3) | 2, zzqmVar);
    }

    @Override // com.google.android.recaptcha.internal.zzuv
    final /* bridge */ /* synthetic */ void zzh(Object obj, int i10, long j10) {
        ((zzuw) obj).zzj(i10 << 3, Long.valueOf(j10));
    }

    @Override // com.google.android.recaptcha.internal.zzuv
    final void zzi(Object obj) {
        ((zzsn) obj).zzc.zzh();
    }

    @Override // com.google.android.recaptcha.internal.zzuv
    final /* synthetic */ void zzj(Object obj, Object obj2) {
        ((zzsn) obj).zzc = (zzuw) obj2;
    }
}
