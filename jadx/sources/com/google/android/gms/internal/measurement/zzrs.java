package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.collect.AbstractC5451n;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzrs {
    private final zzsx zza;
    private final List zzb;
    private final List zzc;
    private final Uri zzd;
    private final Uri zze;

    zzrs(zzrr zzrrVar) {
        this.zza = zzrrVar.zzf();
        this.zzb = zzrrVar.zzg();
        this.zzc = zzrrVar.zzh();
        this.zzd = zzrrVar.zzi();
        this.zze = zzrrVar.zzj();
    }

    public final zzsx zza() {
        return this.zza;
    }

    public final Uri zzb() {
        return this.zze;
    }

    public final List zzc(InputStream inputStream) {
        zzrp zzrpVarZza;
        ArrayList arrayList = new ArrayList();
        arrayList.add(inputStream);
        List list = this.zzc;
        if (!list.isEmpty() && (zzrpVarZza = zzrp.zza(list, this.zzd, inputStream)) != null) {
            arrayList.add(zzrpVarZza);
        }
        Iterator it = this.zzb.iterator();
        while (it.hasNext()) {
            arrayList.add(((zztc) it.next()).zzb(this.zzd, (InputStream) AbstractC5451n.m24007a(arrayList)));
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    public final List zzd(OutputStream outputStream) {
        zzrq zzrqVarZza;
        ArrayList arrayList = new ArrayList();
        arrayList.add(outputStream);
        List list = this.zzc;
        if (!list.isEmpty() && (zzrqVarZza = zzrq.zza(list, this.zzd, outputStream)) != null) {
            arrayList.add(zzrqVarZza);
        }
        Iterator it = this.zzb.iterator();
        while (it.hasNext()) {
            arrayList.add(((zztc) it.next()).zzc(this.zzd, (OutputStream) AbstractC5451n.m24007a(arrayList)));
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    public final boolean zze() {
        return !this.zzb.isEmpty();
    }
}
