package com.google.android.recaptcha.internal;

import android.os.Build;
import kotlin.Unit;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzy extends AbstractC8004m implements Function2 {
    final /* synthetic */ zzz zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzy(zzz zzzVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zza = zzzVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        return new zzy(this.zza, interfaceC8486c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzy) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) {
        AbstractC8638b.m37196e();
        AbstractC8209n.m35242b(obj);
        zzyu zzyuVarZzf = zzyx.zzf();
        zzz zzzVar = this.zza;
        zzyw zzywVarZzb = zzz.zzb(zzzVar, Build.MANUFACTURER);
        zzyw zzywVarZzb2 = zzz.zzb(zzzVar, Build.MODEL);
        zzyw zzywVarZzb3 = zzz.zzb(zzzVar, Build.DEVICE);
        zzyw zzywVarZzb4 = zzz.zzb(zzzVar, Build.HARDWARE);
        zzyw zzywVarZzb5 = zzz.zzb(zzzVar, Build.FINGERPRINT);
        zzyw zzywVarZzb6 = zzz.zzb(zzzVar, Build.PRODUCT);
        zzyw zzywVarZzb7 = zzz.zzb(zzzVar, Build.BOARD);
        zzyw zzywVarZzb8 = zzz.zzb(zzzVar, Build.BRAND);
        zzyw zzywVarZzb9 = zzz.zzb(zzzVar, AbstractC7967j.m34497m0(Build.SUPPORTED_ABIS, ",", "[", "]", 0, null, null, 56, null));
        long j10 = Build.TIME;
        zzyv zzyvVarZzf = zzyw.zzf();
        zzyvVarZzf.zzv(j10);
        zzyuVarZzf.zze(CollectionsKt.m34530p(zzywVarZzb, zzywVarZzb2, zzywVarZzb3, zzywVarZzb4, zzywVarZzb5, zzywVarZzb6, zzywVarZzb7, zzywVarZzb8, zzywVarZzb9, (zzyw) zzyvVarZzf.zzk(), zzz.zzb(zzzVar, Build.ID), zzz.zzb(zzzVar, Build.BOOTLOADER), zzz.zzb(zzzVar, Build.DISPLAY), zzz.zzb(zzzVar, Build.TYPE), zzz.zzb(zzzVar, Build.TAGS)));
        return zzas.zzb(zzzVar, (zzyx) zzyuVarZzf.zzk());
    }
}
