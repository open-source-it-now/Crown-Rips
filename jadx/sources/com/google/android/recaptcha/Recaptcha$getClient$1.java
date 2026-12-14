package com.google.android.recaptcha;

import kotlin.coroutines.jvm.internal.AbstractC7995d;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class Recaptcha$getClient$1 extends AbstractC7995d {
    /* synthetic */ Object zza;
    final /* synthetic */ Recaptcha zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Recaptcha$getClient$1(Recaptcha recaptcha, InterfaceC8486c interfaceC8486c) {
        super(interfaceC8486c);
        this.zzb = recaptcha;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objM40395getClientBWLJW6A = this.zzb.m40395getClientBWLJW6A(null, null, 0L, this);
        return objM40395getClientBWLJW6A == AbstractC8638b.m37196e() ? objM40395getClientBWLJW6A : C8208m.m35232a(objM40395getClientBWLJW6A);
    }
}
