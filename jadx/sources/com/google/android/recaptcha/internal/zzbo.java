package com.google.android.recaptcha.internal;

import com.google.android.play.core.integrity.StandardIntegrityManager;
import kotlin.Lazy;
import p190P9.InterfaceC1971W;
import p190P9.InterfaceC2033x;
import p298Y9.AbstractC3063g;
import p298Y9.InterfaceC3057a;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzbo {
    public InterfaceC2033x zza;
    private final Lazy zzb;
    private zzbp zzc;
    private final Lazy zzd;
    private long zze;
    private final InterfaceC3057a zzf;
    private boolean zzg;

    public zzbo() {
        this(28800000L);
    }

    public static final /* synthetic */ zzcr zzb(zzbo zzboVar) {
        return (zzcr) zzboVar.zzb.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzl(InterfaceC8486c interfaceC8486c) {
        zzbc zzbcVar;
        if (interfaceC8486c instanceof zzbc) {
            zzbcVar = (zzbc) interfaceC8486c;
            int i10 = zzbcVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzbcVar.zzc = i10 - Integer.MIN_VALUE;
            } else {
                zzbcVar = new zzbc(this, interfaceC8486c);
            }
        } else {
            zzbcVar = new zzbc(this, interfaceC8486c);
        }
        Object obj = zzbcVar.zza;
        Object objE = AbstractC8638b.m37196e();
        int i11 = zzbcVar.zzc;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            return obj;
        }
        AbstractC8209n.m35242b(obj);
        InterfaceC1971W interfaceC1971WZza = zzdf.zza(((StandardIntegrityManager) this.zzd.getValue()).prepareIntegrityToken(StandardIntegrityManager.PrepareIntegrityTokenRequest.builder().setCloudProjectNumber(this.zze).build()));
        zzbcVar.zzc = 1;
        Object objAwait = interfaceC1971WZza.await(zzbcVar);
        return objAwait == objE ? objE : objAwait;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006a, code lost:
    
        if (r7 == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzm(String str, InterfaceC8486c interfaceC8486c) {
        zzbg zzbgVar;
        if (interfaceC8486c instanceof zzbg) {
            zzbgVar = (zzbg) interfaceC8486c;
            int i10 = zzbgVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzbgVar.zzc = i10 - Integer.MIN_VALUE;
            } else {
                zzbgVar = new zzbg(this, interfaceC8486c);
            }
        } else {
            zzbgVar = new zzbg(this, interfaceC8486c);
        }
        Object objAwait = zzbgVar.zza;
        Object objE = AbstractC8638b.m37196e();
        int i11 = zzbgVar.zzc;
        if (i11 != 0) {
            if (i11 == 1) {
                str = zzbgVar.zzd;
                AbstractC8209n.m35242b(objAwait);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(objAwait);
            }
            return ((StandardIntegrityManager.StandardIntegrityToken) objAwait).token();
        }
        AbstractC8209n.m35242b(objAwait);
        InterfaceC2033x interfaceC2033xZzf = zzf();
        zzbgVar.zzd = str;
        zzbgVar.zzc = 1;
        objAwait = interfaceC2033xZzf.await(zzbgVar);
        if (objAwait != objE) {
        }
        return objE;
        InterfaceC1971W interfaceC1971WZza = zzdf.zza(((StandardIntegrityManager.StandardIntegrityTokenProvider) objAwait).request(StandardIntegrityManager.StandardIntegrityTokenRequest.builder().setRequestHash(str).build()));
        zzbgVar.zzd = null;
        zzbgVar.zzc = 2;
        objAwait = interfaceC1971WZza.await(zzbgVar);
    }

    public final Object zze(InterfaceC8486c interfaceC8486c) {
        return new zzhg(new zzbn(this, null));
    }

    public final InterfaceC2033x zzf() {
        InterfaceC2033x interfaceC2033x = this.zza;
        if (interfaceC2033x != null) {
            return interfaceC2033x;
        }
        return null;
    }

    public final void zzj(long j10) {
        this.zze = j10;
    }

    public zzbo(long j10) {
        int i10 = zzby.zza;
        this.zzb = AbstractC8202g.m35228a(zzbk.zza);
        this.zzc = zzbp.zza;
        this.zzd = AbstractC8202g.m35228a(zzbl.zza);
        this.zzf = AbstractC3063g.m11855b(false, 1, null);
    }
}
