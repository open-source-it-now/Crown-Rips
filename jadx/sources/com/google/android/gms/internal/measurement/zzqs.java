package com.google.android.gms.internal.measurement;

import com.google.common.collect.AbstractC5447j;
import com.google.common.collect.AbstractC5448k;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class zzqs {
    private final boolean zza = true;
    private final String zzb;
    private final zzacr zzc;
    private final AbstractC5447j zzd;
    private final zzqr zze;

    private zzqs(zznd zzndVar, zzqr zzqrVar) {
        zzndVar.zzi();
        this.zzb = zzndVar.zzd();
        this.zzc = zzndVar.zzg();
        zzndVar.zze();
        zzndVar.zzf();
        Map mapZzh = zzndVar.zzh();
        if (mapZzh != null) {
            AbstractC5448k.m23974m(mapZzh.keySet());
        } else {
            AbstractC5448k.m23976t();
        }
        zzmw zzmwVarZzc = zzndVar.zzc();
        AbstractC5447j.a aVarM23947c = AbstractC5447j.m23947c(zzmwVarZzc.zzf() + 3);
        zzmwVarZzc.zzc(aVarM23947c);
        aVarM23947c.m23964f("__phenotype_server_token", zzndVar.zze()).m23964f("__phenotype_snapshot_token", zzndVar.zzd()).m23964f("__phenotype_configuration_version", Long.valueOf(zzndVar.zzf()));
        this.zzd = aVarM23947c.m23962b();
        this.zze = zzqrVar;
    }

    static zzqs zza(zzqv zzqvVar, zzqr zzqrVar) {
        return new zzqs(zzqvVar, zzqrVar);
    }

    static zzqs zzb(zzqv zzqvVar, zzqs zzqsVar) {
        return new zzqs(zzqvVar, zzqsVar.zze);
    }

    static zzqs zzc(zznd zzndVar, zzqr zzqrVar) {
        return new zzqs(zzndVar, zzqrVar);
    }

    final String zzd() {
        return this.zzb;
    }

    final zzacr zze() {
        return this.zzc;
    }

    final AbstractC5447j zzf() {
        return this.zzd;
    }

    public final boolean zzg() {
        return this.zze.zzc() == 3;
    }

    public final boolean zzh() {
        return this.zza;
    }

    final zzmd zzi() {
        return this.zze.zza();
    }

    public final boolean zzj() {
        return this.zze.zzb() == 17;
    }

    public final boolean zzk() {
        int iZzb = this.zze.zzb() - 2;
        return iZzb == 15 || iZzb == 16;
    }

    private zzqs(zzqv zzqvVar, zzqr zzqrVar) {
        zzqv.zzi().equals(zzqvVar);
        this.zzb = zzqvVar.zza();
        this.zzc = zzqvVar.zzb();
        zzqvVar.zzc();
        zzqvVar.zzd();
        AbstractC5448k.m23976t();
        AbstractC5447j.a aVarM23947c = AbstractC5447j.m23947c(zzqvVar.zzf() + 3);
        for (zzqx zzqxVar : zzqvVar.zze()) {
            int iZzp = zzqxVar.zzp();
            int i10 = iZzp - 1;
            if (iZzp == 0) {
                throw null;
            }
            if (i10 == 0) {
                aVarM23947c.m23964f(zzqxVar.zza(), Long.valueOf(zzqxVar.zzb()));
            } else if (i10 == 1) {
                aVarM23947c.m23964f(zzqxVar.zza(), Boolean.valueOf(zzqxVar.zzc()));
            } else if (i10 == 2) {
                aVarM23947c.m23964f(zzqxVar.zza(), Double.valueOf(zzqxVar.zzd()));
            } else if (i10 == 3) {
                aVarM23947c.m23964f(zzqxVar.zza(), zzqxVar.zze());
            } else if (i10 == 4) {
                aVarM23947c.m23964f(zzqxVar.zza(), zzqxVar.zzf().zzm());
            }
        }
        aVarM23947c.m23964f("__phenotype_server_token", zzqvVar.zzc());
        aVarM23947c.m23964f("__phenotype_snapshot_token", zzqvVar.zza());
        aVarM23947c.m23964f("__phenotype_configuration_version", Long.valueOf(zzqvVar.zzd()));
        this.zzd = aVarM23947c.m23962b();
        this.zze = zzqrVar;
    }
}
