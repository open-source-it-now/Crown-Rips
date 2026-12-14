package com.google.android.recaptcha.internal;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import p190P9.AbstractC1958P;
import p190P9.AbstractC2007k;
import p190P9.InterfaceC1956O;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzip implements zzik {
    private final InterfaceC1956O zza;
    private final zzjb zzb;
    private final zzkt zzc;
    private final Map zzd;

    public zzip(InterfaceC1956O interfaceC1956O, zzjb zzjbVar, zzkt zzktVar, Map map) {
        this.zza = interfaceC1956O;
        this.zzb = zzjbVar;
        this.zzc = zzktVar;
        this.zzd = map;
    }

    public static final /* synthetic */ void zzf(zzip zzipVar, zzzu zzzuVar, zziz zzizVar) throws zzdm {
        zzmf zzmfVarZzb = zzmf.zzb();
        int iZza = zzizVar.zza();
        zzjt zzjtVar = (zzjt) zzipVar.zzd.get(Integer.valueOf(zzzuVar.zzf()));
        if (zzjtVar == null) {
            throw new zzdm(5, 2, null);
        }
        int iZzg = zzzuVar.zzg();
        zzzt[] zzztVarArr = (zzzt[]) zzzuVar.zzj().toArray(new zzzt[0]);
        zzjtVar.zza(iZzg, zzizVar, (zzzt[]) Arrays.copyOf(zzztVarArr, zzztVarArr.length));
        if (iZza == zzizVar.zza()) {
            zzizVar.zzg(zzizVar.zza() + 1);
        }
        zzmfVarZzb.zzf();
        long jZza = zzmfVarZzb.zza(TimeUnit.MICROSECONDS);
        int i10 = zzco.zza;
        int iZzk = zzzuVar.zzk();
        if (iZzk == 1) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        zzco.zza(iZzk - 2, jZza);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzg(List list, zziz zzizVar, InterfaceC8486c interfaceC8486c) {
        Object objM7658e = AbstractC1958P.m7658e(new zzim(zzizVar, list, this, null), interfaceC8486c);
        return objM7658e == AbstractC8638b.m37196e() ? objM7658e : Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzh(Exception exc, zziz zzizVar, InterfaceC8486c interfaceC8486c) {
        Object objM7658e = AbstractC1958P.m7658e(new zzin(exc, zzizVar, this, null), interfaceC8486c);
        return objM7658e == AbstractC8638b.m37196e() ? objM7658e : Unit.f30640a;
    }

    @Override // com.google.android.recaptcha.internal.zzik
    public final void zza(String str) {
        AbstractC2007k.m7755d(this.zza, null, null, new zzio(new zziz(this.zzb), this, str, null), 3, null);
    }
}
