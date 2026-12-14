package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zztk implements zzuh {
    private static final zztq zza = new zzti();
    private final zztq zzb;

    public zztk() {
        zzsg zzsgVarZza = zzsg.zza();
        int i10 = zzuc.zza;
        zztj zztjVar = new zztj(zzsgVarZza, zza);
        byte[] bArr = zzsv.zzb;
        this.zzb = zztjVar;
    }

    @Override // com.google.android.recaptcha.internal.zzuh
    public final zzug zza(Class cls) {
        int i10 = zzui.zza;
        if (!zzsn.class.isAssignableFrom(cls)) {
            int i11 = zzuc.zza;
        }
        zztp zztpVarZzb = this.zzb.zzb(cls);
        if (zztpVarZzb.zzb()) {
            int i12 = zzuc.zza;
            return zztw.zzc(zzui.zzm(), zzsb.zza(), zztpVarZzb.zza());
        }
        int i13 = zzuc.zza;
        return zztv.zzm(cls, zztpVarZzb, zztz.zza(), zztg.zza(), zzui.zzm(), zztpVarZzb.zzc() + (-1) != 1 ? zzsb.zza() : null, zzto.zza());
    }
}
