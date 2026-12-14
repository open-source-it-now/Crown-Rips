package com.google.android.gms.internal.measurement;

import java.io.File;
import p546s5.AbstractC8991t;
import p546s5.InterfaceC8990s;
import p570u5.AbstractC9125g;
import p582v5.AbstractC9241a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzmz {
    private final AbstractC9241a zza = AbstractC9241a.m39651a();
    private final InterfaceC8990s zzb;
    private final InterfaceC8990s zzc;

    public zzmz(final zzacr zzacrVar, final String str, String str2) {
        this.zzb = AbstractC8991t.m38540a(new InterfaceC8990s() { // from class: com.google.android.gms.internal.measurement.zzmy
            @Override // p546s5.InterfaceC8990s
            public final /* synthetic */ Object get() {
                return this.zza.zzb(zzacrVar);
            }
        });
        final String str3 = "";
        this.zzc = AbstractC8991t.m38540a(new InterfaceC8990s(str, str3) { // from class: com.google.android.gms.internal.measurement.zzmx
            private final /* synthetic */ String zzb;
            private final /* synthetic */ String zzc = "";

            @Override // p546s5.InterfaceC8990s
            public final /* synthetic */ Object get() {
                return this.zza.zzc(this.zzb, this.zzc);
            }
        });
    }

    public final File zza() {
        String str = (String) this.zzb.get();
        String str2 = (String) this.zzc.get();
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length() + 3);
        sb2.append(str);
        sb2.append("/");
        sb2.append(str2);
        sb2.append(".pb");
        return new File(sb2.toString());
    }

    final /* synthetic */ String zzb(zzacr zzacrVar) {
        return this.zza.m39652b(zzacrVar.zzm());
    }

    final /* synthetic */ String zzc(String str, String str2) {
        return this.zza.m39652b(AbstractC9125g.m39247a().mo39246a().mo39230a(str.getBytes()).mo39235b((byte) 0).mo39230a("".getBytes()).mo39236c().mo39241a());
    }
}
