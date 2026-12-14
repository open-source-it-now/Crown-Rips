package com.google.android.recaptcha.internal;

import kotlin.coroutines.jvm.internal.AbstractC7995d;
import p497o8.InterfaceC8486c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhe extends AbstractC7995d {
    /* synthetic */ Object zza;
    final /* synthetic */ zzhf zzb;
    int zzc;
    zzgr zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzhe(zzhf zzhfVar, InterfaceC8486c interfaceC8486c) {
        super(interfaceC8486c);
        this.zzb = zzhfVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zza(null, this);
    }
}
