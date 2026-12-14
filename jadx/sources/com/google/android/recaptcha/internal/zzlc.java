package com.google.android.recaptcha.internal;

import android.content.Context;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import p462l8.AbstractC8213r;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzlc implements zzlb {
    private final Context zza;
    private final Map zzb = AbstractC7944L.m34336l(AbstractC8213r.m35247a(2, "activity"), AbstractC8213r.m35247a(3, "phone"), AbstractC8213r.m35247a(4, "input_method"), AbstractC8213r.m35247a(5, "audio"));

    public zzlc(Context context) {
        this.zza = context;
    }

    @Override // com.google.android.recaptcha.internal.zzlb
    /* JADX INFO: renamed from: cs */
    public final /* synthetic */ Object mo23891cs(Object[] objArr) {
        return zzla.zza(this, objArr);
    }

    @Override // com.google.android.recaptcha.internal.zzlb
    public final Object zza(Object... objArr) throws zzdm {
        Object obj = objArr[0];
        if (true != (obj instanceof Integer)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num == null) {
            throw new zzdm(4, 5, null);
        }
        Object obj2 = this.zzb.get(Integer.valueOf(num.intValue()));
        if (obj2 != null) {
            return this.zza.getSystemService((String) obj2);
        }
        throw new zzdm(4, 4, null);
    }
}
