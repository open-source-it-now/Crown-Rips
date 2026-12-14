package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzxj extends zzsn implements zztt {
    private static final zzxj zzb;
    private static volatile zzua zzd;
    private int zze;
    private String zzf = "";

    static {
        zzxj zzxjVar = new zzxj();
        zzb = zzxjVar;
        zzsn.zzI(zzxj.class, zzxjVar);
    }

    private zzxj() {
    }

    public static zzxi zzf() {
        return (zzxi) zzb.zzq();
    }

    static /* synthetic */ void zzi(zzxj zzxjVar, String str) {
        zzxjVar.zze |= 1;
        zzxjVar.zzf = str;
    }

    @Override // com.google.android.recaptcha.internal.zzsn
    protected final Object zzh(int i10, Object obj, Object obj2) {
        zzua zzsiVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzsn.zzF(zzb, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ለ\u0000", new Object[]{"zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzxj();
        }
        zzyc zzycVar = null;
        if (i11 == 4) {
            return new zzxi(zzycVar);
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
        synchronized (zzxj.class) {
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
