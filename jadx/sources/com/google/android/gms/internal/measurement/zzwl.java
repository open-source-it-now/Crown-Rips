package com.google.android.gms.internal.measurement;

import androidx.collection.C3503q;
import com.google.common.collect.AbstractC5448k;
import p546s5.AbstractC8985n;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class zzwl {
    private static final zzwj zza = zzwj.zza(Boolean.class);
    private final zzwl zzb;
    private final C3503q zzc;
    private boolean zzd = false;

    /* synthetic */ zzwl(zzwl zzwlVar, C3503q c3503q, byte[] bArr) {
        if (zzwlVar != null) {
            AbstractC8985n.m38498d(zzwlVar.zzd);
        }
        this.zzb = zzwlVar;
        this.zzc = c3503q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static zzwl zza(zzwl zzwlVar, zzwl zzwlVar2) {
        if (zzwlVar.zzc()) {
            return zzwlVar2;
        }
        if (zzwlVar2.zzc()) {
            return zzwlVar;
        }
        AbstractC5448k<zzwl> abstractC5448kM23978w = AbstractC5448k.m23978w(zzwlVar, zzwlVar2);
        if (abstractC5448kM23978w.isEmpty()) {
            return zzwk.zza;
        }
        if (abstractC5448kM23978w.size() == 1) {
            return (zzwl) abstractC5448kM23978w.iterator().next();
        }
        int size = 0;
        for (zzwl zzwlVar3 : abstractC5448kM23978w) {
            do {
                size += zzwlVar3.zzc.size();
                zzwlVar3 = zzwlVar3.zzb;
            } while (zzwlVar3 != null);
        }
        if (size == 0) {
            return zzwk.zza;
        }
        C3503q c3503q = new C3503q(size);
        for (zzwl zzwlVar4 : abstractC5448kM23978w) {
            do {
                int i10 = 0;
                while (true) {
                    C3503q c3503q2 = zzwlVar4.zzc;
                    if (i10 >= c3503q2.size()) {
                        break;
                    }
                    AbstractC8985n.m38501g(c3503q.put((zzwj) c3503q2.m14196g(i10), c3503q2.m14200k(i10)) == null, "Duplicate bindings: %s", c3503q2.m14196g(i10));
                    i10++;
                }
                zzwlVar4 = zzwlVar4.zzb;
            } while (zzwlVar4 != null);
        }
        return new zzwk(null, c3503q, 0 == true ? 1 : 0).zzb();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SpanExtras<");
        for (zzwl zzwlVar = this; zzwlVar != null; zzwlVar = zzwlVar.zzb) {
            for (int i10 = 0; i10 < zzwlVar.zzc.size(); i10++) {
                sb2.append("[");
                sb2.append(this.zzc.m14200k(i10));
                sb2.append("], ");
            }
        }
        sb2.append(">");
        return sb2.toString();
    }

    final zzwl zzb() {
        if (this.zzd) {
            throw new IllegalStateException("Already frozen");
        }
        this.zzd = true;
        zzwl zzwlVar = this.zzb;
        return (zzwlVar == null || !this.zzc.isEmpty()) ? this : zzwlVar;
    }

    public final boolean zzc() {
        return this == zzwk.zza;
    }

    final boolean zzd(zzwj zzwjVar) {
        if (this.zzc.containsKey(zzwjVar)) {
            return true;
        }
        zzwl zzwlVar = this.zzb;
        return zzwlVar != null && zzwlVar.zzd(zzwjVar);
    }

    final boolean zze() {
        return this.zzd;
    }

    final /* synthetic */ C3503q zzg() {
        return this.zzc;
    }

    final /* synthetic */ boolean zzh() {
        return this.zzd;
    }
}
