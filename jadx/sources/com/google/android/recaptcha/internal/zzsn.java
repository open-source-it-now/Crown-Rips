package com.google.android.recaptcha.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.recaptcha.internal.zzsh;
import com.google.android.recaptcha.internal.zzsn;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzsn<MessageType extends zzsn<MessageType, BuilderType>, BuilderType extends zzsh<MessageType, BuilderType>> extends zzpw<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzuw zzc = zzuw.zzc();

    protected static zzst zzA() {
        return zzth.zzf();
    }

    protected static zzsu zzB() {
        return zzud.zze();
    }

    protected static zzsu zzC(zzsu zzsuVar) {
        int size = zzsuVar.size();
        return zzsuVar.zzd(size + size);
    }

    static Object zzE(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static Object zzF(zzts zztsVar, String str, Object[] objArr) {
        return new zzue(zztsVar, str, objArr);
    }

    protected static void zzI(Class cls, zzsn zzsnVar) {
        zzsnVar.zzH();
        zzb.put(cls, zzsnVar);
    }

    private final int zzf(zzug zzugVar) {
        return zzuc.zza().zzb(getClass()).zza(this);
    }

    private static zzsn zzg(zzsn zzsnVar) throws zzsx {
        if (zzsnVar == null || zzj(zzsnVar, true)) {
            return zzsnVar;
        }
        throw new zzuu(zzsnVar).zza();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzsn zzi(zzsn zzsnVar, byte[] bArr, int i10, int i11, zzry zzryVar) throws zzsx {
        if (i11 == 0) {
            return zzsnVar;
        }
        zzsn zzsnVarZzv = zzsnVar.zzv();
        try {
            zzug zzugVarZzb = zzuc.zza().zzb(zzsnVarZzv.getClass());
            zzugVarZzb.zzi(zzsnVarZzv, bArr, 0, i11, new zzqb(zzryVar));
            zzugVarZzb.zzf(zzsnVarZzv);
            return zzsnVarZzv;
        } catch (zzsx e10) {
            if (e10.zzb()) {
                throw new zzsx(e10);
            }
            throw e10;
        } catch (zzuu e11) {
            throw e11.zza();
        } catch (IOException e12) {
            if (e12.getCause() instanceof zzsx) {
                throw ((zzsx) e12.getCause());
            }
            throw new zzsx(e12);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzsx("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zzj(zzsn zzsnVar, boolean z10) {
        byte bByteValue = ((Byte) zzsnVar.zzh(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzl = zzuc.zza().zzb(zzsnVar.getClass()).zzl(zzsnVar);
        if (z10) {
            zzsnVar.zzh(2, true != zZzl ? null : zzsnVar, null);
        }
        return zZzl;
    }

    public static zzsm zzs(zzts zztsVar, Object obj, zzts zztsVar2, zzsq zzsqVar, int i10, zzvg zzvgVar, Class cls) {
        return new zzsm(zztsVar, "", null, new zzsl(null, i10, zzvgVar, false, false), cls);
    }

    static zzsn zzu(Class cls) {
        Map map = zzb;
        zzsn zzsnVar = (zzsn) map.get(cls);
        if (zzsnVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzsnVar = (zzsn) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (zzsnVar != null) {
            return zzsnVar;
        }
        zzsn zzsnVar2 = (zzsn) ((zzsn) zzvc.zze(cls)).zzh(6, null, null);
        if (zzsnVar2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, zzsnVar2);
        return zzsnVar2;
    }

    protected static zzsn zzw(zzsn zzsnVar, InputStream inputStream) throws zzsx {
        zzqq zzqoVar;
        int i10 = zzqq.zze;
        if (inputStream == null) {
            byte[] bArr = zzsv.zzb;
            int length = bArr.length;
            zzqoVar = zzqq.zzH(bArr, 0, 0, false);
        } else {
            zzqoVar = new zzqo(inputStream, 4096, null);
        }
        int i11 = zzry.zzb;
        int i12 = zzuc.zza;
        zzry zzryVar = zzry.zza;
        zzsn zzsnVarZzv = zzsnVar.zzv();
        try {
            zzug zzugVarZzb = zzuc.zza().zzb(zzsnVarZzv.getClass());
            zzugVarZzb.zzh(zzsnVarZzv, zzqr.zzq(zzqoVar), zzryVar);
            zzugVarZzb.zzf(zzsnVarZzv);
            zzg(zzsnVarZzv);
            return zzsnVarZzv;
        } catch (zzsx e10) {
            if (e10.zzb()) {
                throw new zzsx(e10);
            }
            throw e10;
        } catch (zzuu e11) {
            throw e11.zza();
        } catch (IOException e12) {
            if (e12.getCause() instanceof zzsx) {
                throw ((zzsx) e12.getCause());
            }
            throw new zzsx(e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof zzsx) {
                throw ((zzsx) e13.getCause());
            }
            throw e13;
        }
    }

    protected static zzsn zzx(zzsn zzsnVar, byte[] bArr) throws zzsx {
        int i10 = zzry.zzb;
        int i11 = zzuc.zza;
        zzsn zzsnVarZzi = zzi(zzsnVar, bArr, 0, bArr.length, zzry.zza);
        zzg(zzsnVarZzi);
        return zzsnVarZzi;
    }

    protected static zzss zzy() {
        return zzso.zzf();
    }

    protected static zzss zzz(zzss zzssVar) {
        int size = zzssVar.size();
        return zzssVar.zzd(size + size);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzuc.zza().zzb(getClass()).zzk(this, (zzsn) obj);
    }

    public final int hashCode() {
        if (zzL()) {
            return zzn();
        }
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int iZzn = zzn();
        this.zza = iZzn;
        return iZzn;
    }

    public final String toString() {
        return zztu.zza(this, super.toString());
    }

    @Override // com.google.android.recaptcha.internal.zzts
    public final zzua zzD() {
        return (zzua) zzh(7, null, null);
    }

    protected final void zzG() {
        zzuc.zza().zzb(getClass()).zzf(this);
        zzH();
    }

    final void zzH() {
        this.zzd &= Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    final void zzJ(int i10) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    final boolean zzL() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    @Override // com.google.android.recaptcha.internal.zzpw
    final int zza(zzug zzugVar) {
        if (zzL()) {
            int iZza = zzugVar.zza(this);
            if (iZza >= 0) {
                return iZza;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iZza);
        }
        int i10 = this.zzd & Api.BaseClientBuilder.API_PRIORITY_OTHER;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iZza2 = zzugVar.zza(this);
        if (iZza2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iZza2;
            return iZza2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iZza2);
    }

    @Override // com.google.android.recaptcha.internal.zzts
    public final /* synthetic */ zztr zzaf() {
        return (zzsh) zzh(5, null, null);
    }

    @Override // com.google.android.recaptcha.internal.zzts
    public final /* synthetic */ zztr zzag() {
        zzsh zzshVar = (zzsh) zzh(5, null, null);
        zzshVar.zzh(this);
        return zzshVar;
    }

    @Override // com.google.android.recaptcha.internal.zzts
    public final void zze(zzqv zzqvVar) {
        zzuc.zza().zzb(getClass()).zzj(this, zzqw.zza(zzqvVar));
    }

    protected abstract Object zzh(int i10, Object obj, Object obj2);

    @Override // com.google.android.recaptcha.internal.zztt
    public final /* synthetic */ zzts zzm() {
        return (zzsn) zzh(6, null, null);
    }

    final int zzn() {
        return zzuc.zza().zzb(getClass()).zzb(this);
    }

    @Override // com.google.android.recaptcha.internal.zzts
    public final int zzo() {
        if (zzL()) {
            int iZzf = zzf(null);
            if (iZzf >= 0) {
                return iZzf;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iZzf);
        }
        int i10 = this.zzd & Api.BaseClientBuilder.API_PRIORITY_OTHER;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iZzf2 = zzf(null);
        if (iZzf2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iZzf2;
            return iZzf2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iZzf2);
    }

    @Override // com.google.android.recaptcha.internal.zztt
    public final boolean zzp() {
        return zzj(this, true);
    }

    protected final zzsh zzq() {
        return (zzsh) zzh(5, null, null);
    }

    public final zzsh zzr() {
        zzsh zzshVar = (zzsh) zzh(5, null, null);
        zzshVar.zzh(this);
        return zzshVar;
    }

    final zzsn zzv() {
        return (zzsn) zzh(4, null, null);
    }
}
