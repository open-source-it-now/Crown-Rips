package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzeo extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzeq zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ RecaptchaAction zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzeo(zzeq zzeqVar, long j10, RecaptchaAction recaptchaAction, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzeqVar;
        this.zzc = j10;
        this.zzd = recaptchaAction;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzeo zzeoVar = new zzeo(this.zzb, this.zzc, this.zzd, interfaceC8486c);
        zzeoVar.zze = obj;
        return zzeoVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeo) create((zzgr) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x005c A[Catch: Exception -> 0x006c, zzcg -> 0x0080, TryCatch #2 {zzcg -> 0x0080, Exception -> 0x006c, blocks: (B:5:0x000b, B:16:0x0053, B:19:0x005c, B:20:0x006a, B:8:0x0013, B:13:0x0040, B:11:0x0020), top: B:28:0x0007 }] */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzgr zzgrVar;
        zzeo zzeoVar;
        String str;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    AbstractC8209n.m35242b(obj);
                } else {
                    zzgrVar = (zzgr) this.zze;
                    AbstractC8209n.m35242b(obj);
                    zzeoVar = this;
                }
                str = (String) obj;
                if (str.length() != 0) {
                    return str;
                }
                throw new zzcg(zzce.zzb, zzcd.zzaW, null, null, 12, null);
            }
            AbstractC8209n.m35242b(obj);
            zzgrVar = (zzgr) this.zze;
            zzeq zzeqVar = this.zzb;
            long j10 = this.zzc;
            RecaptchaAction recaptchaAction = this.zzd;
            zzeq.zzd(zzeqVar, j10, recaptchaAction);
            zzdw zzdwVar = zzeqVar.zzb;
            String strZzb = zzgrVar.zza().zzb();
            this.zze = zzgrVar;
            this.zza = 1;
            zzeoVar = this;
            obj = zzdwVar.zza(strZzb, recaptchaAction, j10, zzeoVar);
            if (obj != objE) {
            }
            return objE;
            zzeoVar.zze = null;
            zzeoVar.zza = 2;
            obj = ((zzhg) obj).zza(zzgrVar.zza(), zzeoVar);
            if (obj == objE) {
                return objE;
            }
            str = (String) obj;
            if (str.length() != 0) {
                return str;
            }
            throw new zzcg(zzce.zzb, zzcd.zzaW, null, null, 12, null);
        } catch (zzcg e10) {
            throw e10;
        } catch (Exception e11) {
            throw new zzcg(zzce.zzb, zzcd.zzX, e11.getMessage(), null, 8, null);
        }
    }
}
