package com.google.android.recaptcha.internal;

import java.util.TimerTask;
import p190P9.AbstractC2007k;
import p462l8.AbstractC8202g;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgu extends TimerTask {
    final /* synthetic */ zzgz zza;

    public zzgu(zzgz zzgzVar) {
        this.zza = zzgzVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            int i10 = zzby.zza;
            AbstractC2007k.m7755d(((zzcr) AbstractC8202g.m35228a(zzgw.zza).getValue()).zza(), null, null, new zzgv(this.zza, null), 3, null);
        } catch (Exception unused) {
        }
    }
}
