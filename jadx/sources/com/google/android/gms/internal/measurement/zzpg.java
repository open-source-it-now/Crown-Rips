package com.google.android.gms.internal.measurement;

import android.os.StrictMode;
import android.util.Log;
import com.google.common.collect.AbstractC5448k;
import com.google.common.util.concurrent.AbstractC5502y;
import com.google.common.util.concurrent.InterfaceC5488k;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p546s5.AbstractC8985n;
import p546s5.AbstractC8989r;
import p546s5.InterfaceC8976e;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzpg {
    public static final /* synthetic */ int zzb = 0;
    private volatile zzqs zzd;
    private final zzlk zze;
    private final String zzf;
    private final String zzg;
    private final boolean zzh;
    private final AbstractC5448k zzi;
    private final zzps zzj;
    private final zzqt zzk;
    private static final zzpe zzc = new zzpe(null);
    static final zzon zza = new zzon(zzox.zza, false, false, false, false, AbstractC5448k.m23976t());

    /* synthetic */ zzpg(zzlk zzlkVar, zzon zzonVar, String str, byte[] bArr) {
        this.zze = zzlkVar;
        String strZza = zzonVar.zza(zzlkVar.zzc());
        this.zzf = strZza;
        this.zzg = "";
        this.zzh = zzonVar.zzb();
        this.zzi = zzonVar.zzc();
        this.zzd = null;
        this.zzj = new zzps();
        this.zzk = new zzqt(zzlkVar, strZza, "", false);
    }

    public static zzpe zzd() {
        return zzc;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a4 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:5:0x0005, B:7:0x0009, B:9:0x0013, B:28:0x009a, B:30:0x009e, B:32:0x00a4, B:12:0x001e, B:14:0x002b, B:16:0x0033, B:18:0x003d, B:21:0x0054, B:23:0x0079, B:24:0x0085, B:26:0x008d, B:34:0x00a8, B:35:0x00ab, B:36:0x00ac, B:8:0x000d), top: B:41:0x0005, inners: #1 }] */
    private final zzqs zzq() {
        zzqs zzqsVarZzb;
        zzqs zzqsVar = this.zzd;
        if (zzqsVar != null) {
            return zzqsVar;
        }
        synchronized (this) {
            try {
                zzqsVarZzb = this.zzd;
                if (zzqsVarZzb == null) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
                    try {
                        zzqs zzqsVarZza = this.zzk.zza();
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                        if (!zzqsVarZza.zzk()) {
                            zzlk zzlkVar = this.zze;
                            zzlkVar.zzd().zza();
                            if (this.zzh || this.zzk.zzb() || !zzqsVarZza.zzd().isEmpty()) {
                                zzlkVar.zzg().execute(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzoy
                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        this.zza.zzf();
                                    }
                                });
                                zzlkVar.zzk().zza(zzqsVarZza.zze(), this.zzi, this.zzf);
                                if (!this.zzg.equals("")) {
                                    zzlkVar.zzg().execute(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzoq
                                        @Override // java.lang.Runnable
                                        public final /* synthetic */ void run() {
                                            this.zza.zzh();
                                        }
                                    });
                                }
                                if (this.zzk.zzb()) {
                                    zzlkVar.zzg().execute(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzor
                                        @Override // java.lang.Runnable
                                        public final /* synthetic */ void run() {
                                            this.zza.zzi();
                                        }
                                    });
                                }
                            } else {
                                zzlkVar.zzg().execute(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzop
                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        this.zza.zzg();
                                    }
                                });
                                zzqsVarZzb = zzqs.zzb(zzqv.zzi(), zzqsVarZza);
                            }
                            if (this.zzh || !zzqsVarZzb.zzj()) {
                                this.zzd = zzqsVarZzb;
                            }
                        }
                        zzqsVarZzb = zzqsVarZza;
                        if (this.zzh) {
                            this.zzd = zzqsVarZzb;
                        } else {
                            this.zzd = zzqsVarZzb;
                        }
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zzqsVarZzb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzr, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void zzg() {
        final zzqt zzqtVar = this.zzk;
        final ListenableFuture listenableFutureZzd = zzqtVar.zzd(this.zzg);
        InterfaceC5488k interfaceC5488k = new InterfaceC5488k() { // from class: com.google.android.gms.internal.measurement.zzpf
            @Override // com.google.common.util.concurrent.InterfaceC5488k
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return zzqtVar.zzc((zzqv) obj);
            }
        };
        zzlk zzlkVar = this.zze;
        AbstractC5502y.m24186m(listenableFutureZzd, interfaceC5488k, zzlkVar.zzg()).addListener(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzov
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzm(listenableFutureZzd);
            }
        }, zzlkVar.zzg());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0036 A[Catch: CancellationException | ExecutionException -> 0x001d, CancellationException | ExecutionException -> 0x001d, TryCatch #1 {CancellationException | ExecutionException -> 0x001d, blocks: (B:2:0x0000, B:4:0x0018, B:15:0x0028, B:15:0x0028, B:17:0x0036, B:17:0x0036, B:19:0x003e, B:19:0x003e, B:25:0x004c, B:25:0x004c, B:27:0x0050, B:27:0x0050, B:9:0x001f, B:30:0x006e, B:30:0x006e), top: B:36:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x003e A[Catch: CancellationException | ExecutionException -> 0x001d, CancellationException | ExecutionException -> 0x001d, TRY_LEAVE, TryCatch #1 {CancellationException | ExecutionException -> 0x001d, blocks: (B:2:0x0000, B:4:0x0018, B:15:0x0028, B:15:0x0028, B:17:0x0036, B:17:0x0036, B:19:0x003e, B:19:0x003e, B:25:0x004c, B:25:0x004c, B:27:0x0050, B:27:0x0050, B:9:0x001f, B:30:0x006e, B:30:0x006e), top: B:36:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: zzs, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void zzm(ListenableFuture listenableFuture) {
        zzqs zzqsVar;
        zzqm zzqmVarZzj;
        try {
            zzqv zzqvVar = (zzqv) AbstractC5502y.m24177d(listenableFuture);
            zzqs zzqsVarZza = zzqs.zza(zzqvVar, new zzqr(6, 2));
            boolean z10 = this.zzh;
            AbstractC8985n.m38504j(zzqsVarZza);
            if (z10 || (zzqsVar = this.zzd) == null) {
                synchronized (this) {
                    if (!z10) {
                        zzqsVar = this.zzd;
                        if (zzqsVar != null) {
                            if (!zzqsVar.zzf().equals(zzqsVarZza.zzf())) {
                                zzqmVarZzj = this.zze.zzj();
                                if (zzqmVarZzj != null) {
                                    zzqmVarZzj.zza();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    this.zzd = zzqsVarZza;
                    this.zzj.zzb();
                }
            } else if (!zzqsVar.zzf().equals(zzqsVarZza.zzf())) {
                zzqmVarZzj = this.zze.zzj();
                if (zzqmVarZzj != null) {
                    zzqmVarZzj.zza();
                    return;
                }
                return;
            }
            if (this.zzh) {
                zzlk zzlkVar = this.zze;
                AbstractC5502y.m24175b(zzlkVar.zzh().zzb(zzqvVar.zza()), Throwable.class, new InterfaceC8976e() { // from class: com.google.android.gms.internal.measurement.zzow
                    @Override // p546s5.InterfaceC8976e
                    public final /* synthetic */ Object apply(Object obj) {
                        this.zza.zzn((Throwable) obj);
                        return null;
                    }
                }, zzlkVar.zzg());
            }
        } catch (CancellationException | ExecutionException e10) {
            if (e10.getCause() instanceof SecurityException) {
                return;
            }
            String str = this.zzf;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 64);
            sb2.append("Unable to update local snapshot for ");
            sb2.append(str);
            sb2.append(", may result in stale flags.");
            Log.w("FlagStore", sb2.toString(), e10);
        }
    }

    final Object zza(String str, boolean z10) {
        return zzq().zzf().get(str);
    }

    final String zzb() {
        return this.zzf;
    }

    final zzps zzc() {
        return this.zzj;
    }

    final /* synthetic */ ListenableFuture zzf() {
        ListenableFuture listenableFutureZzb;
        zzqs zzqsVarZzq = zzq();
        String strZzd = zzqsVarZzq.zzd();
        zzlk zzlkVar = this.zze;
        zzqn zzqnVarZzc = zzlkVar.zzd().zzc(false);
        if (zzqnVarZzc.zze()) {
            if (AbstractC8989r.m38536b(strZzd) && !zzqnVarZzc.zzd()) {
                return AbstractC5502y.m24181h();
            }
            zzmb zzmbVarZzb = zzme.zzb();
            zzmbVarZzb.zzb(zzqsVarZzq.zzi());
            if (!AbstractC8989r.m38536b(strZzd)) {
                zzmbVarZzb.zza(strZzd);
            }
            if (zzqnVarZzc.zzd()) {
                zzmbVarZzb.zzc(this.zzf);
            }
            listenableFutureZzb = zzlkVar.zzh().zzc((zzme) zzmbVarZzb.zzbd());
        } else {
            if (AbstractC8989r.m38536b(strZzd)) {
                return AbstractC5502y.m24181h();
            }
            listenableFutureZzb = zzlkVar.zzh().zzb(strZzd);
        }
        return AbstractC5502y.m24176c(listenableFutureZzb, zzmk.class, new InterfaceC5488k() { // from class: com.google.android.gms.internal.measurement.zzos
            @Override // com.google.common.util.concurrent.InterfaceC5488k
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return this.zza.zzj((zzmk) obj);
            }
        }, zzlkVar.zzg());
    }

    final /* synthetic */ void zzh() {
        zzlk zzlkVar = this.zze;
        final ListenableFuture listenableFutureZza = zzpu.zza(zzlkVar, this.zzf, this.zzg);
        listenableFutureZza.addListener(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzot
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzk(listenableFutureZza);
            }
        }, zzlkVar.zzg());
    }

    final /* synthetic */ void zzi() {
        this.zze.zzf().zza(zzabz.FILE, this.zzh, zzou.zza);
    }

    final /* synthetic */ ListenableFuture zzj(zzmk zzmkVar) {
        int iZza = zzmkVar.zza();
        if ((iZza == 29501 || iZza == 29537 || iZza == 29538 || iZza == 29539 || iZza == 29540 || iZza == 29541 || iZza == 29542 || iZza == 29543 || iZza == 29544) && !this.zzk.zzb()) {
            zzg();
        }
        return AbstractC5502y.m24181h();
    }

    final /* synthetic */ void zzk(ListenableFuture listenableFuture) {
        try {
            AbstractC5502y.m24177d(listenableFuture);
        } catch (Exception e10) {
            String str = this.zzf;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 73);
            sb2.append("Failed to store account on flag read for: ");
            sb2.append(str);
            sb2.append(" which may lead to stale flags.");
            Log.w("FlagStore", sb2.toString(), e10);
        }
    }

    final /* synthetic */ Void zzn(Throwable th) {
        Log.w("FlagStore", "Failed to commit to updated flags for ".concat(String.valueOf(this.zzf)), th);
        return null;
    }

    final /* synthetic */ boolean zzo() {
        if (!this.zzh) {
            return true;
        }
        zzqs zzqsVar = this.zzd;
        if (zzqsVar == null) {
            return false;
        }
        if (!zzqsVar.zzh() && !zzqsVar.zzg() && !this.zzk.zzb()) {
            return false;
        }
        synchronized (this) {
            try {
                zzqs zzqsVar2 = this.zzd;
                if (zzqsVar2 != null && (zzqsVar2.zzh() || zzqsVar2.zzg() || this.zzk.zzb())) {
                    this.zzd = null;
                    this.zzj.zzb();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return false;
    }

    final /* synthetic */ String zzp() {
        return this.zzf;
    }
}
