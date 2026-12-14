package com.google.android.gms.internal.measurement;

import androidx.lifecycle.AbstractC3749j;
import com.google.common.util.concurrent.AbstractC5470G;
import com.google.common.util.concurrent.AbstractC5502y;
import com.google.common.util.concurrent.C5475L;
import com.google.common.util.concurrent.InterfaceC5487j;
import com.google.common.util.concurrent.InterfaceC5488k;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzvm {
    private final zzvg zza;
    private final AtomicLong zzb = new AtomicLong(zzi(Integer.MIN_VALUE, Integer.MIN_VALUE));
    private final AtomicReference zzc = new AtomicReference(null);
    private final AtomicReference zzd = new AtomicReference(null);
    private final Executor zze = AbstractC5470G.m24065c(AbstractC5470G.m24063a());
    private final C5475L zzf;

    public zzvm(InterfaceC5487j interfaceC5487j, Executor executor) {
        C5475L c5475lM24081n = C5475L.m24081n();
        this.zzf = c5475lM24081n;
        zzvg zzvgVar = new zzvg(interfaceC5487j, executor);
        this.zza = zzvgVar;
        c5475lM24081n.addListener(zzvgVar, AbstractC5470G.m24063a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public final ListenableFuture zzd(int i10) {
        AtomicReference atomicReference;
        zzvl zzvlVar;
        Executor executorZzb;
        AtomicLong atomicLong = this.zzb;
        if (((int) (atomicLong.get() >>> 32)) > i10) {
            return AbstractC5502y.m24178e();
        }
        zzvl zzvlVar2 = new zzvl(i10);
        do {
            atomicReference = this.zzc;
            zzvlVar = (zzvl) atomicReference.get();
            if (zzvlVar != null && zzvlVar.zza() > i10) {
                return AbstractC5502y.m24178e();
            }
        } while (!AbstractC3749j.m16272a(atomicReference, zzvlVar, zzvlVar2));
        if (((int) (atomicLong.get() >>> 32)) > i10) {
            zzvlVar2.cancel(true);
            AbstractC3749j.m16272a(atomicReference, zzvlVar2, null);
            return zzvlVar2;
        }
        zzvg zzvgVar = this.zza;
        InterfaceC5487j interfaceC5487jZza = zzvgVar.zza();
        if (interfaceC5487jZza == null || (executorZzb = zzvgVar.zzb()) == null) {
            zzvlVar2.setFuture(this.zzf);
            return zzvlVar2;
        }
        zzvlVar2.setFuture(AbstractC5502y.m24184k(zzxa.zzb(interfaceC5487jZza), executorZzb));
        return zzvlVar2;
    }

    private static long zzi(int i10, int i11) {
        return (((long) i11) & 4294967295L) | (i10 << 32);
    }

    public final ListenableFuture zza() {
        AtomicLong atomicLong;
        long j10;
        final int i10;
        C5475L c5475l = this.zzf;
        if (c5475l.isDone()) {
            return c5475l;
        }
        do {
            atomicLong = this.zzb;
            j10 = atomicLong.get();
            i10 = (int) (j10 >>> 32);
        } while (!atomicLong.compareAndSet(j10, zzi(i10, ((int) j10) + 1)));
        AtomicReference atomicReference = this.zzd;
        final C5475L c5475lM24081n = C5475L.m24081n();
        ListenableFuture listenableFuture = (ListenableFuture) atomicReference.getAndSet(c5475lM24081n);
        c5475lM24081n.setFuture(listenableFuture == null ? AbstractC5502y.m24184k(zzxa.zzb(new InterfaceC5487j() { // from class: com.google.android.gms.internal.measurement.zzvi
            @Override // com.google.common.util.concurrent.InterfaceC5487j
            public final /* synthetic */ ListenableFuture call() {
                return this.zza.zzd(i10);
            }
        }), AbstractC5470G.m24063a()) : AbstractC5502y.m24176c(listenableFuture, Throwable.class, zzxa.zzc(new InterfaceC5488k() { // from class: com.google.android.gms.internal.measurement.zzvh
            @Override // com.google.common.util.concurrent.InterfaceC5488k
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return this.zza.zzc(i10, (Throwable) obj);
            }
        }), this.zze));
        final zzvk zzvkVar = new zzvk(this, i10, null);
        c5475lM24081n.addListener(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzvj
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzb(c5475lM24081n, zzvkVar);
            }
        }, AbstractC5470G.m24063a());
        return zzvkVar;
    }

    final /* synthetic */ void zzb(C5475L c5475l, zzvk zzvkVar) {
        try {
            Object objM24177d = AbstractC5502y.m24177d(c5475l);
            C5475L c5475l2 = this.zzf;
            c5475l2.set(objM24177d);
            zzvkVar.setFuture(c5475l2);
        } catch (Throwable unused) {
            zzvkVar.setFuture(c5475l);
        }
    }

    final /* synthetic */ ListenableFuture zzc(int i10, Throwable th) {
        return zzd(i10);
    }

    final /* synthetic */ boolean zze() {
        AtomicLong atomicLong;
        long j10;
        int i10;
        int i11;
        boolean z10;
        do {
            atomicLong = this.zzb;
            j10 = atomicLong.get();
            i10 = (int) j10;
            long j11 = j10 >>> 32;
            if (i10 == Integer.MIN_VALUE) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 13);
                sb2.append("Refcount is: ");
                sb2.append(j10);
                throw new AssertionError(sb2.toString());
            }
            i11 = (int) j11;
            z10 = i10 == -2147483647;
            if (z10) {
                i11++;
            }
        } while (!atomicLong.compareAndSet(j10, zzi(i11, i10 - 1)));
        return z10;
    }

    final /* synthetic */ zzvg zzf() {
        return this.zza;
    }

    final /* synthetic */ AtomicReference zzg() {
        return this.zzc;
    }
}
