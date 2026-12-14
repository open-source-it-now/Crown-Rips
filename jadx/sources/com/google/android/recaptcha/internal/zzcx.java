package com.google.android.recaptcha.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C8008D;
import kotlin.ranges.AbstractC8056f;
import p190P9.AbstractC1987c1;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcx {
    public static final zzcx zza = new zzcx();

    private zzcx() {
    }

    public static final Object zzc(long j10, int i10, long j11, long j12, double d10, Function1 function1, InterfaceC8486c interfaceC8486c) {
        return AbstractC1987c1.m7712c(j10, new zzcw(20, 100L, 1000L, 2.0d, function1, null), interfaceC8486c);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:38|24|(0)(1:27)) */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0099, code lost:
    
        r13 = r3;
        r3 = r12;
        r12 = r9;
        r8 = r7;
        r7 = r11;
        r1 = r10;
        r10 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c0, code lost:
    
        if (p190P9.AbstractC1977Z.m7689a(r14, r1) != r2) goto L18;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00c0 -> B:18:0x004c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(int i10, long j10, long j11, double d10, Function1 function1, InterfaceC8486c interfaceC8486c) {
        zzcu zzcuVar;
        C8008D c8008d;
        zzcu zzcuVar2;
        int i11;
        int i12;
        long j12;
        double d11;
        Function1 function2;
        Function1 function3;
        C8008D c8008d2;
        long j13;
        double d12;
        int i13;
        int i14;
        if (interfaceC8486c instanceof zzcu) {
            zzcuVar = (zzcu) interfaceC8486c;
            int i15 = zzcuVar.zzh;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                zzcuVar.zzh = i15 - Integer.MIN_VALUE;
            } else {
                zzcuVar = new zzcu(this, interfaceC8486c);
            }
        } else {
            zzcuVar = new zzcu(this, interfaceC8486c);
        }
        Object obj = zzcuVar.zzf;
        Object objE = AbstractC8638b.m37196e();
        int i16 = zzcuVar.zzh;
        if (i16 != 0) {
            if (i16 == 1) {
                i14 = zzcuVar.zze;
                i13 = zzcuVar.zzd;
                d12 = zzcuVar.zzb;
                j13 = zzcuVar.zza;
                c8008d2 = zzcuVar.zzi;
                function3 = (Function1) zzcuVar.zzc;
                try {
                    AbstractC8209n.m35242b(obj);
                    return obj;
                } catch (Exception unused) {
                }
            } else {
                if (i16 != 2) {
                    if (i16 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC8209n.m35242b(obj);
                    return obj;
                }
                i14 = zzcuVar.zze;
                i13 = zzcuVar.zzd;
                d12 = zzcuVar.zzb;
                j13 = zzcuVar.zza;
                c8008d2 = zzcuVar.zzi;
                function3 = (Function1) zzcuVar.zzc;
                AbstractC8209n.m35242b(obj);
                long j14 = j13;
                zzcuVar2 = zzcuVar;
                j12 = j14;
                i11 = i13;
                int i17 = i14;
                function2 = function3;
                C8008D c8008d3 = c8008d2;
                i12 = i17 + 1;
                d11 = d12;
                c8008d = c8008d3;
            }
            long jH = AbstractC8056f.m34713h((long) (c8008d2.f30724a * d12), j13);
            c8008d2.f30724a = jH;
            zzcuVar.zzc = function3;
            zzcuVar.zzi = c8008d2;
            zzcuVar.zza = j13;
            zzcuVar.zzb = d12;
            zzcuVar.zzd = i13;
            zzcuVar.zze = i14;
            zzcuVar.zzh = 2;
        } else {
            AbstractC8209n.m35242b(obj);
            C8008D c8008d4 = new C8008D();
            c8008d4.f30724a = j10;
            c8008d = c8008d4;
            zzcuVar2 = zzcuVar;
            i11 = i10 - 1;
            i12 = 0;
            j12 = j11;
            d11 = d10;
            function2 = function1;
        }
        if (i12 < i11) {
            zzcuVar2.zzc = function2;
            zzcuVar2.zzi = c8008d;
            zzcuVar2.zza = j12;
            zzcuVar2.zzb = d11;
            zzcuVar2.zzd = i11;
            zzcuVar2.zze = i12;
            zzcuVar2.zzh = 1;
            Object objInvoke = function2.invoke(zzcuVar2);
            if (objInvoke != objE) {
                return objInvoke;
            }
        } else {
            zzcuVar2.zzc = null;
            zzcuVar2.zzi = null;
            zzcuVar2.zzh = 3;
            Object objInvoke2 = function2.invoke(zzcuVar2);
            if (objInvoke2 != objE) {
                return objInvoke2;
            }
        }
        return objE;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(2:4|(1:6)(1:7))(1:7)|8|(3:(1:(2:12|13)(2:14|15))(4:16|35|17|18)|28|(1:30)(1:34))(1:21)|37|22|(1:33)(1:25)) */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0082, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0083, code lost:
    
        r14 = r12;
        r12 = r1;
        r1 = r14;
        r14 = r10;
        r10 = r8;
        r8 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ac, code lost:
    
        if (p190P9.AbstractC1977Z.m7689a(r6, r1) != r2) goto L13;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00ac -> B:13:0x003d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Function1 function1, long j10, long j11, double d10, Function1 function2, InterfaceC8486c interfaceC8486c) throws Exception {
        zzcv zzcvVar;
        long jH;
        long j12;
        double d11;
        Function1 function3;
        zzcv zzcvVar2;
        Function1 function4;
        Function1 function5;
        long j13;
        double d12;
        Exception e10;
        if (interfaceC8486c instanceof zzcv) {
            zzcvVar = (zzcv) interfaceC8486c;
            int i10 = zzcvVar.zzh;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzcvVar.zzh = i10 - Integer.MIN_VALUE;
            } else {
                zzcvVar = new zzcv(this, interfaceC8486c);
            }
        } else {
            zzcvVar = new zzcv(this, interfaceC8486c);
        }
        Object obj = zzcvVar.zzf;
        Object objE = AbstractC8638b.m37196e();
        int i11 = zzcvVar.zzh;
        if (i11 != 0) {
            if (i11 == 1) {
                jH = zzcvVar.zzd;
                d12 = zzcvVar.zze;
                j13 = zzcvVar.zzc;
                function3 = (Function1) zzcvVar.zzb;
                function5 = (Function1) zzcvVar.zza;
                try {
                    AbstractC8209n.m35242b(obj);
                    return obj;
                } catch (Exception e11) {
                    e10 = e11;
                }
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jH = zzcvVar.zzd;
                d12 = zzcvVar.zze;
                j13 = zzcvVar.zzc;
                function3 = (Function1) zzcvVar.zzb;
                function5 = (Function1) zzcvVar.zza;
                AbstractC8209n.m35242b(obj);
                Function1 function6 = function5;
                zzcvVar2 = zzcvVar;
                function4 = function6;
                long j14 = j13;
                d11 = d12;
                j12 = j14;
            }
            if (!((Boolean) function5.invoke(e10)).booleanValue()) {
                throw e10;
            }
            jH = AbstractC8056f.m34713h((long) (jH * d12), j13);
            zzcvVar.zza = function5;
            zzcvVar.zzb = function3;
            zzcvVar.zzc = j13;
            zzcvVar.zze = d12;
            zzcvVar.zzd = jH;
            zzcvVar.zzh = 2;
        } else {
            AbstractC8209n.m35242b(obj);
            jH = j10;
            j12 = j11;
            d11 = d10;
            function3 = function2;
            zzcvVar2 = zzcvVar;
            function4 = function1;
        }
        zzcvVar2.zza = function4;
        zzcvVar2.zzb = function3;
        zzcvVar2.zzc = j12;
        zzcvVar2.zze = d11;
        zzcvVar2.zzd = jH;
        zzcvVar2.zzh = 1;
        Object objInvoke = function3.invoke(zzcvVar2);
        return objInvoke == objE ? objE : objInvoke;
    }
}
