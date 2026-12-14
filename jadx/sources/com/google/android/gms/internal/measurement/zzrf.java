package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import com.google.common.collect.AbstractC5446i;
import com.google.common.util.concurrent.AbstractC5496s;
import com.google.common.util.concurrent.AbstractC5502y;
import com.google.common.util.concurrent.InterfaceC5488k;
import com.google.common.util.concurrent.InterfaceScheduledExecutorServiceC5469F;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import p546s5.AbstractC8985n;
import p546s5.AbstractC8991t;
import p546s5.InterfaceC8976e;
import p546s5.InterfaceC8990s;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzrf {
    private static final Object zza = new Object();
    private static final Object zzb = new Object();
    private final Context zzc;
    private final InterfaceC8990s zzd;
    private final InterfaceC8990s zze;
    private final InterfaceC8990s zzf;
    private final InterfaceC8990s zzg;
    private final InterfaceC8990s zzh;
    private final Uri zzi;
    private volatile zzni zzj;
    private final Uri zzk;
    private volatile zznk zzl;

    public zzrf(Context context, final InterfaceC8990s interfaceC8990s, InterfaceC8990s interfaceC8990s2, InterfaceC8990s interfaceC8990s3) {
        this.zzc = context;
        this.zze = interfaceC8990s;
        this.zzd = interfaceC8990s3;
        this.zzf = interfaceC8990s2;
        zzrz zzrzVarZza = zzsa.zza(context);
        zzrzVarZza.zzb("phenotype_storage_info");
        zzrzVarZza.zzc("storage-info.pb");
        this.zzi = zzrzVarZza.zzd();
        zzrz zzrzVarZza2 = zzsa.zza(context);
        zzrzVarZza2.zzb("phenotype_storage_info");
        zzrzVarZza2.zzc("device-encrypted-storage-info.pb");
        if (zzky.zza()) {
            zzrzVarZza2.zza();
        }
        this.zzk = zzrzVarZza2.zzd();
        this.zzg = AbstractC8991t.m38540a(new InterfaceC8990s() { // from class: com.google.android.gms.internal.measurement.zzre
            @Override // p546s5.InterfaceC8990s
            public final /* synthetic */ Object get() {
                return this.zza.zzd();
            }
        });
        this.zzh = AbstractC8991t.m38540a(new InterfaceC8990s() { // from class: com.google.android.gms.internal.measurement.zzqy
            @Override // p546s5.InterfaceC8990s
            public final /* synthetic */ Object get() {
                return ((InterfaceScheduledExecutorServiceC5469F) AbstractC8985n.m38504j((InterfaceScheduledExecutorServiceC5469F) interfaceC8990s.get())).schedule((Callable) zzrd.zza, 10000L, TimeUnit.MILLISECONDS);
            }
        });
    }

    private final zzni zzg() {
        zzni zzniVarZzp;
        zzni zzniVar = this.zzj;
        if (zzniVar != null) {
            return zzniVar;
        }
        synchronized (zza) {
            try {
                zzniVarZzp = this.zzj;
                if (zzniVarZzp == null) {
                    zzniVarZzp = zzni.zzp();
                    if (zzky.zzc(this.zzc)) {
                        zzss zzssVarZzb = zzss.zzb(zzniVarZzp);
                        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().build());
                        try {
                            try {
                                zzni zzniVar2 = (zzni) ((zzru) this.zzf.get()).zza(this.zzi, zzssVarZzb);
                                StrictMode.setThreadPolicy(threadPolicy);
                                zzniVarZzp = zzniVar2;
                            } catch (Throwable th) {
                                StrictMode.setThreadPolicy(threadPolicy);
                                throw th;
                            }
                        } catch (IOException unused) {
                            StrictMode.setThreadPolicy(threadPolicy);
                        }
                        this.zzj = zzniVarZzp;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zzniVarZzp;
    }

    public final ListenableFuture zza() {
        if (zzky.zzb(this.zzc) || zzg().zze() + TimeUnit.HOURS.toMillis(24L) >= System.currentTimeMillis()) {
            return AbstractC5502y.m24181h();
        }
        return AbstractC5496s.m24168o(AbstractC5502y.m24182i((ListenableFuture) this.zzh.get())).m24171q(new InterfaceC5488k() { // from class: com.google.android.gms.internal.measurement.zzrc
            @Override // com.google.common.util.concurrent.InterfaceC5488k
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return this.zza.zzf((Void) obj);
            }
        }, (InterfaceScheduledExecutorServiceC5469F) AbstractC8985n.m38504j((InterfaceScheduledExecutorServiceC5469F) this.zze.get()));
    }

    public final boolean zzb(boolean z10, zzabz zzabzVar) {
        zzni zzniVarZzg = zzg();
        return zzniVarZzg.zzc() && zzniVarZzg.zzi().contains(zzabzVar);
    }

    public final zzqn zzc(boolean z10) {
        zzni zzniVarZzg = zzg();
        return new zzqn(zzniVarZzg.zzc(), AbstractC5446i.m23931t(zzniVarZzg.zzi()), zzniVarZzg.zzb(), zzniVarZzg.zzd(), (zzniVarZzg.zzj() && zzniVarZzg.zzk().zzb() == ((long) Build.VERSION.SDK_INT)) ? zzniVarZzg.zzk().zza() : "", AbstractC5446i.m23931t(zzniVarZzg.zzf()), AbstractC5446i.m23931t(zzniVarZzg.zzh()), zzniVarZzg.zza(), zzniVarZzg.zzm(), zzniVarZzg.zzl(), zzniVarZzg.zzn());
    }

    final /* synthetic */ ListenableFuture zzd() {
        InterfaceScheduledExecutorServiceC5469F interfaceScheduledExecutorServiceC5469F = (InterfaceScheduledExecutorServiceC5469F) AbstractC8985n.m38504j((InterfaceScheduledExecutorServiceC5469F) this.zze.get());
        final AbstractC5496s abstractC5496sM24170p = AbstractC5496s.m24168o(((zzmj) AbstractC8985n.m38504j((zzmj) this.zzd.get())).zzd()).m24169n(zzmk.class, zzqz.zza, interfaceScheduledExecutorServiceC5469F).m24170p(new InterfaceC8976e() { // from class: com.google.android.gms.internal.measurement.zzra
            @Override // p546s5.InterfaceC8976e
            public final /* synthetic */ Object apply(Object obj) {
                this.zza.zze((zzno) obj);
                return null;
            }
        }, interfaceScheduledExecutorServiceC5469F);
        abstractC5496sM24170p.addListener(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzrb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                try {
                    AbstractC5502y.m24177d(abstractC5496sM24170p);
                } catch (Exception e10) {
                    if (Log.isLoggable("StorageInfoHandler", 3)) {
                        Log.d("StorageInfoHandler", "Failed to get storage info from GMS", e10);
                    }
                }
            }
        }, interfaceScheduledExecutorServiceC5469F);
        return abstractC5496sM24170p;
    }

    final /* synthetic */ Void zze(zzno zznoVar) {
        zzse zzseVar = new zzse();
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskWrites().build());
        try {
            try {
                synchronized (zza) {
                    zzru zzruVar = (zzru) this.zzf.get();
                    Uri uri = this.zzi;
                    zzsv zzsvVarZzb = zzsv.zzb(zznoVar.zza());
                    zzsvVarZzb.zzc(zzseVar);
                    zzruVar.zza(uri, zzsvVarZzb);
                    this.zzj = zznoVar.zza();
                }
                synchronized (zzb) {
                    zzru zzruVar2 = (zzru) this.zzf.get();
                    Uri uri2 = this.zzk;
                    zzsv zzsvVarZzb2 = zzsv.zzb(zznoVar.zzb());
                    zzsvVarZzb2.zzc(zzseVar);
                    zzruVar2.zza(uri2, zzsvVarZzb2);
                    this.zzl = zznoVar.zzb();
                }
                StrictMode.setThreadPolicy(threadPolicy);
                return null;
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicy);
            throw th;
        }
    }

    final /* synthetic */ ListenableFuture zzf(Void r10) {
        return AbstractC5502y.m24182i((ListenableFuture) this.zzg.get());
    }
}
