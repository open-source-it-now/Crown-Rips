package com.google.android.gms.internal.measurement;

import android.util.Log;
import java.io.IOException;
import java.util.Map;
import p546s5.AbstractC8982k;
import p546s5.AbstractC8985n;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class zznp implements zzom {
    private final String zza;
    private final zzph zzb;

    zznp(String str, String str2, zzph zzphVar) {
        this.zza = str2;
        this.zzb = zzphVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzom, p546s5.InterfaceC8990s
    public final Object get() {
        return AbstractC8985n.m38504j(zzb(zzlk.zzb()));
    }

    protected Object zza() {
        return null;
    }

    protected final Object zzaA(zznw zznwVar, final zzlk zzlkVar, String str) {
        zzpg zzpgVarZza;
        Object objZza;
        String strZza;
        int iZzf = zznwVar.zzf();
        if (iZzf == -1 || iZzf < zznwVar.zzg().zza()) {
            synchronized (zznwVar) {
                try {
                    int iZzf2 = zznwVar.zzf();
                    Object objZzd = null;
                    if (iZzf2 == -1) {
                        zzlk.zzl();
                        AbstractC8985n.m38504j(zzlkVar);
                        zzpgVarZza = this.zzb.zza(zzlkVar, "");
                        zznwVar.zzj(zzpgVarZza.zzc());
                    } else {
                        zzpgVarZza = null;
                    }
                    int iZza = zznwVar.zzg().zza();
                    if (iZzf2 < iZza) {
                        zzlk.zzl();
                        AbstractC8985n.m38504j(zzlkVar);
                        AbstractC8982k abstractC8982kZza = zzlf.zza(zzlkVar.zzc());
                        if (!abstractC8982kZza.mo38458c() || (strZza = ((zzle) abstractC8982kZza.mo38457b()).zza(zzlg.zza("com.google.android.gms.measurement"), null, null, this.zza)) == null) {
                            objZza = null;
                        } else {
                            try {
                                objZza = zzc(strZza);
                            } catch (IOException | IllegalArgumentException e10) {
                                Log.e("FilePhenotypeFlags", "Invalid Phenotype flag value for flag ".concat(this.zza), e10);
                                objZza = null;
                            }
                        }
                        if (zzpgVarZza == null) {
                            zzpgVarZza = this.zzb.zza(zzlkVar, "");
                        }
                        final String strZzb = zzpgVarZza.zzb();
                        if (!zzlkVar.zzc().getPackageName().equals("com.android.vending") && !strZzb.startsWith("com.google.android.gms.measurement#")) {
                            zzpx.zza(zzlkVar.zzg().submit(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzpn
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    Map mapZza = zzpp.zza(zzlkVar.zzc());
                                    String str2 = strZzb;
                                    if (mapZza.containsKey(str2)) {
                                        return;
                                    }
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 173);
                                    sb2.append("Config package ");
                                    sb2.append(str2);
                                    sb2.append(" cannot use FILE backing without declarative registration. See go/phenotype-android-integration#phenotype for more information. This will lead to stale flags.");
                                    Log.e("FilePhenotypeFlags", sb2.toString());
                                }
                            }));
                        }
                        Object objZza2 = zzpgVarZza.zza(this.zza, false);
                        if (objZza2 != null) {
                            try {
                                objZzd = zzd(objZza2);
                            } catch (IOException | ClassCastException e11) {
                                Log.e("FilePhenotypeFlags", "Invalid Phenotype flag value for flag ".concat(this.zza), e11);
                            }
                        }
                        if (true != abstractC8982kZza.mo38458c()) {
                            objZza = objZzd;
                        }
                        if (objZza == null) {
                            objZza = zza();
                        }
                        if (objZza != null) {
                            zznwVar.zzh(objZza);
                            zznwVar.zzi(iZza);
                        }
                        return objZza;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zznwVar.zze();
    }

    protected abstract Object zzb(zzlk zzlkVar);

    protected abstract Object zzc(String str);

    protected abstract Object zzd(Object obj);
}
