package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzyw extends zzsn implements zztt {
    private static final zzyw zzb;
    private static volatile zzua zzd;
    private int zze = 0;
    private Object zzf;

    static {
        zzyw zzywVar = new zzyw();
        zzb = zzywVar;
        zzsn.zzI(zzyw.class, zzywVar);
    }

    private zzyw() {
    }

    static /* synthetic */ void zzM(zzyw zzywVar, float f10) {
        zzywVar.zze = 9;
        zzywVar.zzf = Float.valueOf(f10);
    }

    static /* synthetic */ void zzN(zzyw zzywVar, int i10) {
        zzywVar.zze = 4;
        zzywVar.zzf = Integer.valueOf(i10);
    }

    static /* synthetic */ void zzO(zzyw zzywVar, int i10) {
        zzywVar.zze = 5;
        zzywVar.zzf = Integer.valueOf(i10);
    }

    static /* synthetic */ void zzP(zzyw zzywVar, long j10) {
        zzywVar.zze = 7;
        zzywVar.zzf = Long.valueOf(j10);
    }

    static /* synthetic */ void zzQ(zzyw zzywVar, String str) {
        str.getClass();
        zzywVar.zze = 11;
        zzywVar.zzf = str;
    }

    public static zzyv zzf() {
        return (zzyv) zzb.zzq();
    }

    static /* synthetic */ void zzi(zzyw zzywVar, boolean z10) {
        zzywVar.zze = 1;
        zzywVar.zzf = Boolean.valueOf(z10);
    }

    static /* synthetic */ void zzj(zzyw zzywVar, zzqm zzqmVar) {
        zzywVar.zze = 2;
        zzywVar.zzf = zzqmVar;
    }

    static /* synthetic */ void zzk(zzyw zzywVar, String str) {
        str.getClass();
        zzywVar.zze = 3;
        zzywVar.zzf = str;
    }

    static /* synthetic */ void zzl(zzyw zzywVar, double d10) {
        zzywVar.zze = 10;
        zzywVar.zzf = Double.valueOf(d10);
    }

    @Override // com.google.android.recaptcha.internal.zzsn
    protected final Object zzh(int i10, Object obj, Object obj2) {
        zzua zzsiVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzsn.zzF(zzb, "\u0000\u000b\u0001\u0000\u0001\u000b\u000b\u0000\u0000\u0000\u0001:\u0000\u0002=\u0000\u0003Ȼ\u0000\u0004B\u0000\u0005B\u0000\u0006>\u0000\u0007C\u0000\b6\u0000\t4\u0000\n3\u0000\u000bȻ\u0000", new Object[]{"zzf", "zze"});
        }
        if (i11 == 3) {
            return new zzyw();
        }
        zzyy zzyyVar = null;
        if (i11 == 4) {
            return new zzyv(zzyyVar);
        }
        if (i11 == 5) {
            return zzb;
        }
        if (i11 != 6) {
            throw null;
        }
        zzua zzuaVar = zzd;
        if (zzuaVar != null) {
            return zzuaVar;
        }
        synchronized (zzyw.class) {
            try {
                zzsiVar = zzd;
                if (zzsiVar == null) {
                    zzsiVar = new zzsi(zzb);
                    zzd = zzsiVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzsiVar;
    }
}
