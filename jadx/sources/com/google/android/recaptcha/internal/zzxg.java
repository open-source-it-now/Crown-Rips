package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzxg extends zzsn implements zztt {
    private static final zzxg zzb;
    private static volatile zzua zzd;
    private int zze;
    private zzxe zzf;
    private zzxe zzg;

    static {
        zzxg zzxgVar = new zzxg();
        zzb = zzxgVar;
        zzsn.zzI(zzxg.class, zzxgVar);
    }

    private zzxg() {
    }

    public static zzxg zzj(byte[] bArr) {
        return (zzxg) zzsn.zzx(zzb, bArr);
    }

    public final zzxe zzf() {
        zzxe zzxeVar = this.zzf;
        return zzxeVar == null ? zzxe.zzg() : zzxeVar;
    }

    public final zzxe zzg() {
        zzxe zzxeVar = this.zzg;
        return zzxeVar == null ? zzxe.zzg() : zzxeVar;
    }

    @Override // com.google.android.recaptcha.internal.zzsn
    protected final Object zzh(int i10, Object obj, Object obj2) {
        zzua zzsiVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzsn.zzF(zzb, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzxg();
        }
        zzxh zzxhVar = null;
        if (i11 == 4) {
            return new zzxf(zzxhVar);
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
        synchronized (zzxg.class) {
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
