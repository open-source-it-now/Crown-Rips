package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.AbstractC8056f;
import p462l8.C8206k;
import p497o8.InterfaceC8486c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzaj extends zzg {
    private final List zza;
    private zzqm zzb;
    private final Map zzc;

    /* JADX WARN: Multi-variable type inference failed */
    public zzaj() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzxx zzp(String str) {
        Map mapI;
        List<zzat> list = (List) this.zzc.remove(str);
        if (list != null) {
            mapI = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(list, 10)), 16));
            for (zzat zzatVar : list) {
                mapI.put(Integer.valueOf(zzatVar.zzb()), zzatVar);
            }
        } else {
            mapI = AbstractC7944L.m34333i();
        }
        zzyo zzyoVarZzr = zzr(mapI, str);
        zzxw zzxwVarZzf = zzxx.zzf();
        zzxwVarZzf.zze(str);
        zzxq zzxqVarZzf = zzxr.zzf();
        byte[] bArrZzd = zzyoVarZzr.zzd();
        zzxqVarZzf.zze(zzpp.zzh().zzi(bArrZzd, 0, bArrZzd.length));
        zzxwVarZzf.zzq(zzxqVarZzf);
        return (zzxx) zzxwVarZzf.zzk();
    }

    private final zzym zzq(zzat zzatVar) {
        zzqm zzqmVar;
        zzyk zzykVarZzf = zzym.zzf();
        zzykVarZzf.zzq(3);
        if (zzatVar instanceof zzal) {
            zzyx zzyxVarZza = ((zzal) zzatVar).zza();
            zzqm zzqmVar2 = this.zzb;
            zzqmVar = zzqmVar2 != null ? zzqmVar2 : null;
            byte[] bArrZzd = zzyxVarZza.zzd();
            zzykVarZzf.zzf(zzdn.zza(zzpp.zzh().zzi(bArrZzd, 0, bArrZzd.length), zzqmVar));
        } else {
            if (!(zzatVar instanceof zzak)) {
                throw new C8206k();
            }
            zzyt zzytVarZza = ((zzak) zzatVar).zza();
            zzqm zzqmVar3 = this.zzb;
            zzqmVar = zzqmVar3 != null ? zzqmVar3 : null;
            byte[] bArrZzd2 = zzytVarZza.zzd();
            zzykVarZzf.zze(zzdn.zza(zzpp.zzh().zzi(bArrZzd2, 0, bArrZzd2.length), zzqmVar));
        }
        return (zzym) zzykVarZzf.zzk();
    }

    private final zzyo zzr(Map map, String str) {
        zzyn zzynVarZzf = zzyo.zzf();
        zzynVarZzf.zzq(str);
        List list = this.zza;
        ArrayList<zzar> arrayList = new ArrayList();
        for (Object obj : list) {
            if (((zzar) obj).zzi()) {
                arrayList.add(obj);
            }
        }
        for (zzar zzarVar : arrayList) {
            if (!map.containsKey(Integer.valueOf(zzarVar.zza()))) {
                int iZza = zzarVar.zza();
                zzys zzysVarZzf = zzyt.zzf();
                zzysVarZzf.zzf(iZza);
                zzysVarZzf.zzr(13);
                zzysVarZzf.zzq(27);
                zzynVarZzf.zzf(zzq(new zzak(iZza, (zzyt) zzysVarZzf.zzk())));
            }
        }
        Collection collectionValues = map.values();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(collectionValues, 10));
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList2.add(zzq((zzat) it.next()));
        }
        zzynVarZzf.zze(arrayList2);
        return (zzyo) zzynVarZzf.zzk();
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final Object zza(String str, InterfaceC8486c interfaceC8486c) {
        return zzp(str);
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final Object zzb(String str, InterfaceC8486c interfaceC8486c) {
        return new zzhg(new zzag(this, str, null));
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final Object zzd(zzxn zzxnVar, InterfaceC8486c interfaceC8486c) {
        return new zzhg(new zzai(zzxnVar, this, null));
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final void zzh(zzyg zzygVar) {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            ((zzar) it.next()).zzh(zzygVar);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final int zzj() {
        return 35;
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final int zzk() {
        return 34;
    }

    public final Map zzn() {
        return this.zzc;
    }

    public /* synthetic */ zzaj(List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this.zza = CollectionsKt.m34530p(new zzav(), new zzad(), new zzx(), new zzz(), new zzba(null, null, 3, null));
        this.zzc = new LinkedHashMap();
    }
}
