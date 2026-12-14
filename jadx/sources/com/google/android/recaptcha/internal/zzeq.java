package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaClient;
import com.google.android.recaptcha.RecaptchaTasksClient;
import kotlin.Lazy;
import kotlin.text.Regex;
import p190P9.AbstractC2007k;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzeq implements RecaptchaClient, RecaptchaTasksClient {
    private static final Regex zza = new Regex("^[a-zA-Z0-9/_]{1,100}$");
    private final zzdw zzb;
    private final String zzc;
    private final zzhh zzd;
    private final Lazy zze;

    public zzeq(zzdw zzdwVar, String str, zzhh zzhhVar) {
        this.zzb = zzdwVar;
        this.zzc = str;
        this.zzd = zzhhVar;
        int i10 = zzby.zza;
        this.zze = AbstractC8202g.m35228a(zzep.zza);
    }

    public static final /* synthetic */ void zzd(zzeq zzeqVar, long j10, RecaptchaAction recaptchaAction) throws zzcg {
        zzcg zzcgVar = !zza.m34834d(recaptchaAction.getAction()) ? new zzcg(zzce.zzg, zzcd.zzh, null, null, 12, null) : null;
        if (j10 < 5000) {
            zzcgVar = new zzcg(zzce.zzb, zzcd.zzI, null, null, 12, null);
        }
        if (zzcgVar != null) {
            throw zzcgVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zze(RecaptchaAction recaptchaAction, long j10, InterfaceC8486c interfaceC8486c) {
        zzek zzekVar;
        if (interfaceC8486c instanceof zzek) {
            zzekVar = (zzek) interfaceC8486c;
            int i10 = zzekVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzekVar.zzc = i10 - Integer.MIN_VALUE;
            } else {
                zzekVar = new zzek(this, interfaceC8486c);
            }
        } else {
            zzekVar = new zzek(this, interfaceC8486c);
        }
        Object objInvoke = zzekVar.zza;
        Object objE = AbstractC8638b.m37196e();
        int i11 = zzekVar.zzc;
        if (i11 == 0) {
            AbstractC8209n.m35242b(objInvoke);
            zzhh zzhhVar = this.zzd;
            zzem zzemVar = new zzem(this, j10, recaptchaAction, null);
            zzekVar.zzc = 1;
            objInvoke = zzemVar.invoke(zzhhVar, zzekVar);
            if (objInvoke == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(objInvoke);
        }
        return ((C8208m) objInvoke).m35240i();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.RecaptchaClient
    /* JADX INFO: renamed from: execute-0E7RQCE */
    public final Object mo40396execute0E7RQCE(RecaptchaAction recaptchaAction, long j10, InterfaceC8486c interfaceC8486c) {
        zzei zzeiVar;
        if (interfaceC8486c instanceof zzei) {
            zzeiVar = (zzei) interfaceC8486c;
            int i10 = zzeiVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzeiVar.zzc = i10 - Integer.MIN_VALUE;
            } else {
                zzeiVar = new zzei(this, interfaceC8486c);
            }
        } else {
            zzeiVar = new zzei(this, interfaceC8486c);
        }
        Object obj = zzeiVar.zza;
        Object objE = AbstractC8638b.m37196e();
        int i11 = zzeiVar.zzc;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            return ((C8208m) obj).m35240i();
        }
        AbstractC8209n.m35242b(obj);
        zzeiVar.zzc = 1;
        Object objZze = zze(recaptchaAction, j10, zzeiVar);
        return objZze == objE ? objE : objZze;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.RecaptchaClient
    /* JADX INFO: renamed from: execute-gIAlu-s */
    public final Object mo40397executegIAlus(RecaptchaAction recaptchaAction, InterfaceC8486c interfaceC8486c) {
        zzej zzejVar;
        if (interfaceC8486c instanceof zzej) {
            zzejVar = (zzej) interfaceC8486c;
            int i10 = zzejVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzejVar.zzc = i10 - Integer.MIN_VALUE;
            } else {
                zzejVar = new zzej(this, interfaceC8486c);
            }
        } else {
            zzejVar = new zzej(this, interfaceC8486c);
        }
        Object obj = zzejVar.zza;
        Object objE = AbstractC8638b.m37196e();
        int i11 = zzejVar.zzc;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            return ((C8208m) obj).m35240i();
        }
        AbstractC8209n.m35242b(obj);
        zzejVar.zzc = 1;
        Object objMo40396execute0E7RQCE = mo40396execute0E7RQCE(recaptchaAction, 10000L, zzejVar);
        return objMo40396execute0E7RQCE == objE ? objE : objMo40396execute0E7RQCE;
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    public final Task<String> executeTask(RecaptchaAction recaptchaAction) {
        return zzbv.zza(AbstractC2007k.m7753b(((zzcr) this.zze.getValue()).zzb(), null, null, new zzen(this, recaptchaAction, 10000L, null), 3, null));
    }

    public final String zzc() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    public final Task<String> executeTask(RecaptchaAction recaptchaAction, long j10) {
        return zzbv.zza(AbstractC2007k.m7753b(((zzcr) this.zze.getValue()).zzb(), null, null, new zzen(this, recaptchaAction, j10, null), 3, null));
    }
}
