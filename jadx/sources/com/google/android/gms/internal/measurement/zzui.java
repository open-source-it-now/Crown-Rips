package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.util.concurrent.AbstractC5470G;
import com.google.common.util.concurrent.AbstractC5502y;
import com.google.common.util.concurrent.C5495r;
import com.google.common.util.concurrent.InterfaceC5487j;
import com.google.common.util.concurrent.InterfaceC5488k;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p546s5.AbstractC8982k;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzui implements zzuv {
    private final String zza;
    private final ListenableFuture zzb;
    private final zztv zzc;
    private final Executor zzd;
    private final zzru zze;
    private final AbstractC8982k zzf;
    private final zzwb zzg;
    private final Object zzh = new Object();
    private final C5495r zzi = C5495r.m24161d();
    private ListenableFuture zzj = null;

    zzui(String str, ListenableFuture listenableFuture, zztv zztvVar, Executor executor, zzru zzruVar, AbstractC8982k abstractC8982k, zzwb zzwbVar) {
        this.zza = str;
        this.zzb = AbstractC5502y.m24182i(listenableFuture);
        this.zzc = zztvVar;
        this.zzd = AbstractC5470G.m24065c(executor);
        this.zze = zzruVar;
        this.zzf = abstractC8982k;
        this.zzg = zzwbVar;
    }

    public static zzuw zza() {
        return zztx.zza;
    }

    private final Object zzm(Uri uri) throws IOException {
        try {
            try {
                zzwb zzwbVar = this.zzg;
                String str = this.zza;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 5);
                sb2.append("Read ");
                sb2.append(str);
                zzwi zzwiVarZza = zzwbVar.zza(sb2.toString(), zzxd.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
                try {
                    InputStream inputStream = (InputStream) this.zze.zza(uri, zzst.zzb());
                    try {
                        zztv zztvVar = this.zzc;
                        zzafc zzafcVar = (zzafc) ((zzve) zztvVar).zzb().zzcj().zza(inputStream, ((zzve) zztvVar).zzc());
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        zzwiVarZza.close();
                        return zzafcVar;
                    } catch (Throwable th) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        zzwiVarZza.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (FileNotFoundException e10) {
                if (this.zze.zzc(uri)) {
                    throw e10;
                }
                return this.zzc.zza();
            }
        } catch (IOException e11) {
            throw zzux.zza(this.zze, uri, e11, this.zza);
        }
    }

    private final void zzn(Uri uri, Object obj) throws IOException {
        Uri uriZza = zzuz.zza(uri, ".tmp");
        try {
            zzwb zzwbVar = this.zzg;
            String str = this.zza;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 6);
            sb2.append("Write ");
            sb2.append(str);
            zzwi zzwiVarZza = zzwbVar.zza(sb2.toString(), zzxd.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
            try {
                zzse zzseVar = new zzse();
                try {
                    zzru zzruVar = this.zze;
                    zzsw zzswVarZzb = zzsw.zzb();
                    zzswVarZzb.zzc(zzseVar);
                    OutputStream outputStream = (OutputStream) zzruVar.zza(uriZza, zzswVarZzb);
                    try {
                        ((zzafc) obj).zzce(outputStream);
                        zzseVar.zzc();
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        zzwiVarZza.close();
                        this.zze.zzd(uriZza, uri);
                    } catch (Throwable th) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e10) {
                    throw zzux.zza(this.zze, uri, e10, this.zza);
                }
            } catch (Throwable th3) {
                try {
                    zzwiVarZza.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException e11) {
            zzru zzruVar2 = this.zze;
            if (zzruVar2.zzc(uriZza)) {
                try {
                    zzruVar2.zzb(uriZza);
                } catch (IOException e12) {
                    e11.addSuppressed(e12);
                }
            }
            throw e11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001c A[Catch: all -> 0x0013, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000d, B:13:0x0016, B:14:0x0018, B:16:0x001c, B:17:0x0033, B:18:0x0035), top: B:25:0x0003, inners: #0 }] */
    @Override // com.google.android.gms.internal.measurement.zzuv
    public final ListenableFuture zzb(final InterfaceC5488k interfaceC5488k, final Executor executor, zzuu zzuuVar) {
        final ListenableFuture listenableFuture;
        synchronized (this.zzh) {
            ListenableFuture listenableFuture2 = this.zzj;
            if (listenableFuture2 == null || !listenableFuture2.isDone()) {
                if (this.zzj == null) {
                    this.zzj = AbstractC5502y.m24182i(this.zzi.m24162e(zzxa.zzb(new InterfaceC5487j() { // from class: com.google.android.gms.internal.measurement.zzub
                        @Override // com.google.common.util.concurrent.InterfaceC5487j
                        public final /* synthetic */ ListenableFuture call() {
                            return this.zza.zzf();
                        }
                    }), this.zzd));
                }
                listenableFuture = this.zzj;
            } else {
                try {
                    AbstractC5502y.m24177d(this.zzj);
                } catch (ExecutionException unused) {
                    this.zzj = null;
                }
                if (this.zzj == null) {
                    this.zzj = AbstractC5502y.m24182i(this.zzi.m24162e(zzxa.zzb(new InterfaceC5487j() { // from class: com.google.android.gms.internal.measurement.zzub
                        @Override // com.google.common.util.concurrent.InterfaceC5487j
                        public final /* synthetic */ ListenableFuture call() {
                            return this.zza.zzf();
                        }
                    }), this.zzd));
                }
                listenableFuture = this.zzj;
            }
            throw th;
        }
        return this.zzi.m24162e(zzxa.zzb(new InterfaceC5487j() { // from class: com.google.android.gms.internal.measurement.zztz
            @Override // com.google.common.util.concurrent.InterfaceC5487j
            public final /* synthetic */ ListenableFuture call() {
                final zzui zzuiVar = this.zza;
                final ListenableFuture listenableFutureM24186m = AbstractC5502y.m24186m(listenableFuture, new InterfaceC5488k() { // from class: com.google.android.gms.internal.measurement.zzua
                    @Override // com.google.common.util.concurrent.InterfaceC5488k
                    public final /* synthetic */ ListenableFuture apply(Object obj) {
                        return zzuiVar.zze(obj);
                    }
                }, AbstractC5470G.m24063a());
                final ListenableFuture listenableFutureM24186m2 = AbstractC5502y.m24186m(listenableFutureM24186m, interfaceC5488k, executor);
                return AbstractC5502y.m24186m(listenableFutureM24186m2, zzxa.zzc(new InterfaceC5488k() { // from class: com.google.android.gms.internal.measurement.zzuc
                    @Override // com.google.common.util.concurrent.InterfaceC5488k
                    public final /* synthetic */ ListenableFuture apply(Object obj) {
                        return zzuiVar.zzg(listenableFutureM24186m, listenableFutureM24186m2, obj);
                    }
                }), AbstractC5470G.m24063a());
            }
        }), AbstractC5470G.m24063a());
    }

    @Override // com.google.android.gms.internal.measurement.zzuv
    public final String zzc() {
        return this.zza;
    }

    final /* synthetic */ ListenableFuture zzd() {
        return AbstractC5502y.m24182i(AbstractC5502y.m24186m(this.zzb, zzxa.zzc(new InterfaceC5488k() { // from class: com.google.android.gms.internal.measurement.zzug
            @Override // com.google.common.util.concurrent.InterfaceC5488k
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return this.zza.zzk((Uri) obj);
            }
        }), this.zzd));
    }

    final /* synthetic */ ListenableFuture zze(Object obj) {
        ListenableFuture listenableFuture;
        synchronized (this.zzh) {
            listenableFuture = this.zzj;
        }
        return listenableFuture;
    }

    final /* synthetic */ ListenableFuture zzf() {
        try {
            return AbstractC5502y.m24180g(zzm((Uri) AbstractC5502y.m24177d(this.zzb)));
        } catch (IOException e10) {
            zzty zztyVar = new zzty(this, null);
            AbstractC8982k abstractC8982k = this.zzf;
            if (abstractC8982k.mo38458c()) {
                return ((e10 instanceof zzsg) || (e10.getCause() instanceof zzsg)) ? AbstractC5502y.m24179f(e10) : AbstractC5502y.m24186m(((zztf) abstractC8982k.mo38457b()).zza(e10, zztyVar), zzxa.zzc(new InterfaceC5488k() { // from class: com.google.android.gms.internal.measurement.zzue
                    @Override // com.google.common.util.concurrent.InterfaceC5488k
                    public final /* synthetic */ ListenableFuture apply(Object obj) {
                        return this.zza.zzi((Void) obj);
                    }
                }), this.zzd);
            }
            return AbstractC5502y.m24179f(e10);
        }
    }

    final /* synthetic */ ListenableFuture zzg(ListenableFuture listenableFuture, final ListenableFuture listenableFuture2, Object obj) {
        if (AbstractC5502y.m24177d(listenableFuture).equals(AbstractC5502y.m24177d(listenableFuture2))) {
            return AbstractC5502y.m24180g(obj);
        }
        ListenableFuture listenableFutureM24186m = AbstractC5502y.m24186m(listenableFuture2, zzxa.zzc(new InterfaceC5488k() { // from class: com.google.android.gms.internal.measurement.zzud
            @Override // com.google.common.util.concurrent.InterfaceC5488k
            public final /* synthetic */ ListenableFuture apply(Object obj2) {
                return this.zza.zzh(listenableFuture2, obj2);
            }
        }), this.zzd);
        synchronized (this.zzh) {
        }
        return listenableFutureM24186m;
    }

    final /* synthetic */ ListenableFuture zzh(ListenableFuture listenableFuture, Object obj) throws IOException {
        zzn((Uri) AbstractC5502y.m24177d(this.zzb), obj);
        synchronized (this.zzh) {
            this.zzj = listenableFuture;
        }
        return AbstractC5502y.m24180g(obj);
    }

    final /* synthetic */ ListenableFuture zzi(Void r10) {
        return AbstractC5502y.m24180g(zzm((Uri) AbstractC5502y.m24177d(this.zzb)));
    }

    final /* synthetic */ ListenableFuture zzj(Object obj) throws IOException {
        zzn((Uri) AbstractC5502y.m24177d(this.zzb), obj);
        return AbstractC5502y.m24181h();
    }

    final /* synthetic */ ListenableFuture zzk(Uri uri) {
        Uri uriZza = zzuz.zza(uri, ".bak");
        try {
            zzru zzruVar = this.zze;
            if (zzruVar.zzc(uriZza)) {
                zzruVar.zzd(uriZza, uri);
            }
            return AbstractC5502y.m24181h();
        } catch (IOException e10) {
            return AbstractC5502y.m24179f(e10);
        }
    }

    final /* synthetic */ ListenableFuture zzl(ListenableFuture listenableFuture) {
        return AbstractC5502y.m24186m(listenableFuture, zzxa.zzc(new InterfaceC5488k() { // from class: com.google.android.gms.internal.measurement.zzuf
            @Override // com.google.common.util.concurrent.InterfaceC5488k
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return this.zza.zzj(obj);
            }
        }), this.zzd);
    }
}
