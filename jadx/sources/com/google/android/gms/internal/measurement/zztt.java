package com.google.android.gms.internal.measurement;

import android.net.Uri;
import android.util.Pair;
import com.google.common.collect.AbstractC5446i;
import com.google.common.util.concurrent.AbstractC5470G;
import com.google.common.util.concurrent.AbstractC5502y;
import com.google.common.util.concurrent.InterfaceC5488k;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executor;
import p546s5.AbstractC8985n;
import p546s5.AbstractC8989r;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zztt {
    private final ConcurrentMap zza = new ConcurrentHashMap();
    private final Executor zzb;
    private final zzru zzc;
    private final InterfaceC5488k zzd;
    private final Map zze;
    private final zzvc zzf;

    zztt(Executor executor, zzru zzruVar, zzvc zzvcVar, Map map, zzvf zzvfVar) {
        this.zzb = (Executor) AbstractC8985n.m38504j(executor);
        this.zzc = (zzru) AbstractC8985n.m38504j(zzruVar);
        this.zzf = (zzvc) AbstractC8985n.m38504j(zzvcVar);
        Map map2 = (Map) AbstractC8985n.m38504j(map);
        this.zze = map2;
        AbstractC8985n.m38498d(!map2.isEmpty());
        this.zzd = zzts.zza;
    }

    public final zztp zza(zztr zztrVar) {
        zztr zztrVar2;
        ConcurrentMap concurrentMap = this.zza;
        Uri uriZza = zztrVar.zza();
        Pair pairCreate = (Pair) concurrentMap.get(uriZza);
        if (pairCreate == null) {
            Uri uriZza2 = zztrVar.zza();
            AbstractC8985n.m38501g(uriZza2.isHierarchical(), "Uri must be hierarchical: %s", uriZza2);
            String strM38539e = AbstractC8989r.m38539e(uriZza2.getLastPathSegment());
            int iLastIndexOf = strM38539e.lastIndexOf(46);
            AbstractC8985n.m38501g((iLastIndexOf == -1 ? "" : strM38539e.substring(iLastIndexOf + 1)).equals("pb"), "Uri extension must be .pb: %s", uriZza2);
            AbstractC8985n.m38499e(true, "Proto schema cannot be null");
            AbstractC8985n.m38499e(zztrVar.zzc() != null, "Handler cannot be null");
            zzuw zzuwVar = (zzuw) this.zze.get("singleproc");
            AbstractC8985n.m38501g(zzuwVar != null, "No XDataStoreVariantFactory registered for ID %s", "singleproc");
            String strM38539e2 = AbstractC8989r.m38539e(zztrVar.zza().getLastPathSegment());
            int iLastIndexOf2 = strM38539e2.lastIndexOf(46);
            if (iLastIndexOf2 != -1) {
                strM38539e2 = strM38539e2.substring(0, iLastIndexOf2);
            }
            String str = strM38539e2;
            ListenableFuture listenableFutureM24186m = AbstractC5502y.m24186m(AbstractC5502y.m24180g(zztrVar.zza()), this.zzd, AbstractC5470G.m24063a());
            Executor executor = this.zzb;
            zzru zzruVar = this.zzc;
            zzti zztiVar = zzti.ALLOWED;
            zztrVar2 = zztrVar;
            zztp zztpVar = new zztp(zzuwVar.zzb(zztrVar2, str, executor, zzruVar, zztiVar), this.zzf, listenableFutureM24186m, false, zzuwVar.zza(zztiVar));
            AbstractC5446i abstractC5446iZzd = zztrVar2.zzd();
            if (!abstractC5446iZzd.isEmpty()) {
                zztpVar.zza(zzto.zza(abstractC5446iZzd, executor));
            }
            pairCreate = Pair.create(zztpVar, zztrVar2);
            Pair pair = (Pair) concurrentMap.putIfAbsent(uriZza, pairCreate);
            if (pair != null) {
                pairCreate = pair;
            }
        } else {
            zztrVar2 = zztrVar;
        }
        zztp zztpVar2 = (zztp) pairCreate.first;
        zztr zztrVar3 = (zztr) pairCreate.second;
        if (zztrVar2.equals(zztrVar3)) {
            return zztpVar2;
        }
        String strM38537c = AbstractC8989r.m38537c("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", zztrVar2.zzb().getClass().getSimpleName(), zztrVar2.zza());
        AbstractC8985n.m38501g(zztrVar2.zza().equals(zztrVar3.zza()), strM38537c, "uri");
        AbstractC8985n.m38501g(zztrVar2.zzb().equals(zztrVar3.zzb()), strM38537c, "schema");
        AbstractC8985n.m38501g(zztrVar2.zzc().equals(zztrVar3.zzc()), strM38537c, "handler");
        AbstractC8985n.m38501g(zztrVar2.zzd().equals(zztrVar3.zzd()), strM38537c, "migrations");
        AbstractC8985n.m38501g(zztrVar2.zze().equals(zztrVar3.zze()), strM38537c, "variantConfig");
        AbstractC8985n.m38501g(zztrVar2.zzf() == zztrVar3.zzf(), strM38537c, "useGeneratedExtensionRegistry");
        zztrVar3.zzg();
        AbstractC8985n.m38501g(true, strM38537c, "enableTracing");
        throw new IllegalArgumentException(AbstractC8989r.m38537c(strM38537c, "unknown"));
    }
}
