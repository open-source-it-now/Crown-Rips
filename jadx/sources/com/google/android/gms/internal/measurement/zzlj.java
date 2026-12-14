package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Collections;
import p546s5.AbstractC8982k;
import p546s5.AbstractC8985n;
import p546s5.AbstractC8991t;
import p546s5.InterfaceC8990s;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzlj {
    private Context zza;
    private InterfaceC8990s zzb;
    private InterfaceC8990s zzc;
    private InterfaceC8990s zzd;
    private InterfaceC8990s zze;
    private InterfaceC8990s zzf;

    private zzlj() {
        throw null;
    }

    public final zzlj zza(Context context) {
        this.zza = context;
        return this;
    }

    public final zzlk zzb() {
        AbstractC8985n.m38504j(this.zza);
        if (this.zzb == null) {
            this.zzb = zzlk.zzf;
        }
        if (this.zzc == null) {
            final Context context = this.zza;
            int i10 = zzlk.zza;
            this.zzc = AbstractC8991t.m38540a(new InterfaceC8990s() { // from class: com.google.android.gms.internal.measurement.zzln
                @Override // p546s5.InterfaceC8990s
                public final /* synthetic */ Object get() {
                    int i11 = zzlk.zza;
                    return new zzmn(zzjx.zza(context));
                }
            });
        }
        if (this.zzd == null) {
            this.zzd = new InterfaceC8990s() { // from class: com.google.android.gms.internal.measurement.zzli
                @Override // p546s5.InterfaceC8990s
                public final /* synthetic */ Object get() {
                    return this.zza.zzc();
                }
            };
        }
        if (this.zze == null) {
            Context context2 = this.zza;
            int i11 = zzlk.zza;
            final ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, zzrx.zza(context2).zza(), new zzsd());
            this.zze = AbstractC8991t.m38540a(new InterfaceC8990s() { // from class: com.google.android.gms.internal.measurement.zzlm
                @Override // p546s5.InterfaceC8990s
                public final /* synthetic */ Object get() {
                    int i12 = zzlk.zza;
                    return new zzru(arrayList);
                }
            });
        }
        if (this.zzf == null) {
            this.zzf = new InterfaceC8990s() { // from class: com.google.android.gms.internal.measurement.zzlh
                @Override // p546s5.InterfaceC8990s
                public final /* synthetic */ Object get() {
                    return this.zza.zzd();
                }
            };
        }
        return new zzlk(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, null);
    }

    final /* synthetic */ AbstractC8982k zzc() {
        return AbstractC8982k.m38488d(new zzqi(this.zzb, 10));
    }

    final /* synthetic */ AbstractC8982k zzd() {
        Context context = this.zza;
        int i10 = zzlk.zza;
        try {
            return AbstractC8982k.m38488d(context.getPackageManager().getApplicationInfo("com.google.android.gms", 0));
        } catch (PackageManager.NameNotFoundException unused) {
            return AbstractC8982k.m38487a();
        }
    }

    /* synthetic */ zzlj(byte[] bArr) {
    }
}
