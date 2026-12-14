package com.google.android.recaptcha.internal;

import com.google.android.play.core.integrity.StandardIntegrityException;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8009E;
import p190P9.InterfaceC1956O;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzbd extends AbstractC8004m implements Function2 {
    long zza;
    boolean zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    final /* synthetic */ C8009E zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbd(zzbo zzboVar, C8009E c8009e, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzd = zzboVar;
        this.zze = c8009e;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        return new zzbd(this.zzd, this.zze, interfaceC8486c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbd) create((InterfaceC1956O) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r8 != r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0075, code lost:
    
        if (p190P9.AbstractC1977Z.m7689a(r4, r7) != r0) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007a, code lost:
    
        return r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0042 -> B:13:0x0024). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0075 -> B:6:0x0013). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        long j10;
        boolean z10;
        boolean z11;
        int errorCode;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zzc;
        if (i10 != 0) {
            if (i10 != 1) {
                z11 = this.zzb;
                j10 = this.zza;
                AbstractC8209n.m35242b(obj);
                z10 = z11;
                j10 += j10;
            } else {
                j10 = this.zza;
                try {
                    AbstractC8209n.m35242b(obj);
                } catch (Exception e10) {
                    this.zze.f30725a = e10;
                    z11 = (e10 instanceof StandardIntegrityException) && ((errorCode = ((StandardIntegrityException) e10).getErrorCode()) == -100 || errorCode == -18 || errorCode == -12 || errorCode == -8 || errorCode == -3);
                    if (!z11) {
                        throw e10;
                    }
                    this.zza = j10;
                    this.zzb = true;
                    this.zzc = 2;
                }
            }
            zzbo zzboVar = this.zzd;
            zzboVar.zzf().mo7848A((StandardIntegrityManager.StandardIntegrityTokenProvider) obj);
            zzboVar.zzc = zzbp.zzc;
            z10 = false;
        } else {
            AbstractC8209n.m35242b(obj);
            j10 = 1000;
            z10 = true;
        }
        if (!z10) {
            return Unit.f30640a;
        }
        zzbo zzboVar2 = this.zzd;
        this.zza = j10;
        this.zzc = 1;
        obj = zzboVar2.zzl(this);
    }
}
