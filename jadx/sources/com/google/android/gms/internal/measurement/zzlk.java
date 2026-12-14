package com.google.android.gms.internal.measurement;

import android.content.Context;
import androidx.lifecycle.AbstractC3749j;
import com.google.common.util.concurrent.InterfaceScheduledExecutorServiceC5469F;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import kotlin.jvm.internal.Intrinsics;
import p546s5.AbstractC8982k;
import p546s5.AbstractC8985n;
import p546s5.AbstractC8991t;
import p546s5.InterfaceC8990s;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzlk {
    public static final /* synthetic */ int zza = 0;
    private static final Object zzb = new Object();
    private static final AtomicReference zzc = new AtomicReference();
    private static volatile zzlk zzd = null;
    private static volatile zzlk zze = null;
    private static final InterfaceC8990s zzf = AbstractC8991t.m38540a(zzlp.zza);
    private final zzoh zzg = new zzol();
    private final Context zzh;
    private final InterfaceC8990s zzi;
    private final InterfaceC8990s zzj;
    private final InterfaceC8990s zzk;
    private final InterfaceC8990s zzl;
    private final zzrf zzm;
    private final InterfaceC8990s zzn;
    private final zzqe zzo;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface zza {
        AbstractC8982k zza();
    }

    /* synthetic */ zzlk(Context context, InterfaceC8990s interfaceC8990s, InterfaceC8990s interfaceC8990s2, final InterfaceC8990s interfaceC8990s3, InterfaceC8990s interfaceC8990s4, InterfaceC8990s interfaceC8990s5, byte[] bArr) {
        Context applicationContext = context.getApplicationContext();
        AbstractC8985n.m38504j(applicationContext);
        AbstractC8985n.m38504j(interfaceC8990s);
        AbstractC8985n.m38504j(interfaceC8990s2);
        AbstractC8985n.m38504j(interfaceC8990s3);
        AbstractC8985n.m38504j(interfaceC8990s4);
        AbstractC8985n.m38504j(interfaceC8990s5);
        InterfaceC8990s interfaceC8990sM38540a = AbstractC8991t.m38540a(interfaceC8990s);
        InterfaceC8990s interfaceC8990sM38540a2 = AbstractC8991t.m38540a(interfaceC8990s2);
        InterfaceC8990s interfaceC8990sM38540a3 = AbstractC8991t.m38540a(new InterfaceC8990s() { // from class: com.google.android.gms.internal.measurement.zzlq
            @Override // p546s5.InterfaceC8990s
            public final /* synthetic */ Object get() {
                int i10 = zzlk.zza;
                return (zzqm) ((AbstractC8982k) interfaceC8990s3.get()).mo38460f();
            }
        });
        InterfaceC8990s interfaceC8990sM38540a4 = AbstractC8991t.m38540a(interfaceC8990s4);
        InterfaceC8990s interfaceC8990sM38540a5 = AbstractC8991t.m38540a(interfaceC8990s5);
        this.zzh = applicationContext;
        this.zzi = interfaceC8990sM38540a;
        this.zzj = interfaceC8990sM38540a2;
        this.zzk = interfaceC8990sM38540a3;
        this.zzl = interfaceC8990sM38540a4;
        this.zzm = new zzrf(applicationContext, interfaceC8990sM38540a, interfaceC8990sM38540a4, interfaceC8990sM38540a2);
        this.zzn = interfaceC8990sM38540a5;
        this.zzo = new zzqe(applicationContext, interfaceC8990sM38540a, interfaceC8990sM38540a3, interfaceC8990sM38540a2);
    }

    public static void zza(Context context) {
        Context applicationContext;
        if (zzc.get() != null) {
            return;
        }
        try {
            applicationContext = context.getApplicationContext();
        } catch (NullPointerException unused) {
            zzl();
            zzlz.zza(Level.WARNING, (Executor) zzf.get(), "context.getApplicationContext() yielded NullPointerException", new Object[0]);
            applicationContext = null;
        }
        if (applicationContext != null) {
            AbstractC3749j.m16272a(zzc, null, applicationContext);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zzlk zzb() {
        boolean z10;
        zzlk zzlkVar;
        zzls.zza();
        zzls.zzc();
        Context context = (Context) zzc.get();
        if (context == null) {
            zzls.zzb();
            throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
        }
        zzlk zzlkVar2 = zzd;
        if (zzlkVar2 != null) {
            return zzlkVar2;
        }
        final Context context2 = context.getApplicationContext();
        try {
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(zza.class, "singletonEntryPoint");
            Object applicationContext = context2.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            if (!(applicationContext instanceof zzagp)) {
                Class<?> cls = applicationContext.getClass();
                new StringBuilder(String.valueOf(cls).length() + 72);
                cls.toString();
                throw new IllegalStateException("Given application context does not implement GeneratedComponentManager: ".concat(String.valueOf(cls)));
            }
            try {
                Object objCast = zza.class.cast(((zzagp) applicationContext).zza());
                Intrinsics.m34619d(objCast);
                AbstractC8982k abstractC8982kZza = ((zza) objCast).zza();
                z10 = true;
                try {
                    if (abstractC8982kZza.mo38458c()) {
                        return (zzlk) abstractC8982kZza.mo38457b();
                    }
                } catch (IllegalStateException unused) {
                }
            } catch (ClassCastException e10) {
                throw new IllegalStateException("Failed to get an entry point. Did you mark your interface with @SingletonEntryPoint?", e10);
            }
        } catch (IllegalStateException unused2) {
            z10 = false;
        }
        synchronized (zzb) {
            try {
                if (zzd != null) {
                    zzlkVar = zzd;
                } else {
                    AbstractC8982k abstractC8982kM38487a = AbstractC8982k.m38487a();
                    boolean z11 = context2 instanceof zza;
                    if (z11) {
                        abstractC8982kM38487a = ((zza) context2).zza();
                    }
                    zzlkVar = (zzlk) abstractC8982kM38487a.mo38459e(new InterfaceC8990s() { // from class: com.google.android.gms.internal.measurement.zzll
                        @Override // p546s5.InterfaceC8990s
                        public final /* synthetic */ Object get() {
                            int i10 = zzlk.zza;
                            zzlj zzljVar = new zzlj(null);
                            zzljVar.zza(context2);
                            return zzljVar.zzb();
                        }
                    });
                    zzd = zzlkVar;
                    if (!z10 && !z11) {
                        zzlz.zza(Level.CONFIG, zzlkVar.zzg(), "Application doesn't implement PhenotypeApplication interface, falling back to globally set context. See go/phenotype-flag#process-stable-init for more info.", new Object[0]);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzlkVar;
    }

    public static boolean zzl() {
        zzls.zzb();
        if (zzc.get() == null) {
            zzls.zzd();
        }
        return false;
    }

    public final Context zzc() {
        return this.zzh;
    }

    public final zzrf zzd() {
        return this.zzm;
    }

    public final AbstractC8982k zze() {
        return (AbstractC8982k) this.zzn.get();
    }

    public final zzqe zzf() {
        return this.zzo;
    }

    public final InterfaceScheduledExecutorServiceC5469F zzg() {
        return (InterfaceScheduledExecutorServiceC5469F) this.zzi.get();
    }

    public final zzmj zzh() {
        return (zzmj) this.zzj.get();
    }

    public final zzru zzi() {
        return (zzru) this.zzl.get();
    }

    public final zzqm zzj() {
        return (zzqm) this.zzk.get();
    }

    public final zzoh zzk() {
        return this.zzg;
    }
}
