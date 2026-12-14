package com.google.android.gms.internal.measurement;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p546s5.AbstractC8985n;
import p546s5.AbstractC8991t;
import p546s5.InterfaceC8990s;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzlw {
    public static final /* synthetic */ int zza = 0;
    private static final Object zzb = new Object();
    private static volatile zzlt zzc = null;
    private static volatile boolean zzd = false;
    private static final AtomicInteger zze;

    static {
        new AtomicReference();
        AbstractC8985n.m38505k(zzlu.zza, "BuildInfo must be non-null");
        zze = new AtomicInteger();
    }

    public static void zza(final Context context) {
        if (zzc != null || context == null) {
            return;
        }
        Object obj = zzb;
        synchronized (obj) {
            try {
                if (zzc == null) {
                    synchronized (obj) {
                        try {
                            zzlt zzltVar = zzc;
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                context = applicationContext;
                            }
                            if (zzltVar == null || zzltVar.zza() != context) {
                                if (zzltVar != null) {
                                    zzld.zza();
                                    zzma.zza();
                                }
                                zzc = new zzlc(context, AbstractC8991t.m38540a(new InterfaceC8990s() { // from class: com.google.android.gms.internal.measurement.zzlv
                                    @Override // p546s5.InterfaceC8990s
                                    public final /* synthetic */ Object get() {
                                        int i10 = zzlw.zza;
                                        return zzlf.zza(context);
                                    }
                                }));
                                zze.incrementAndGet();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
