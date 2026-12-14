package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AbstractC5470G;
import java.util.concurrent.Executors;
import p546s5.InterfaceC8990s;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzlp implements InterfaceC8990s {
    static final /* synthetic */ zzlp zza = new zzlp();

    private /* synthetic */ zzlp() {
    }

    @Override // p546s5.InterfaceC8990s
    public final /* synthetic */ Object get() {
        int i10 = zzlk.zza;
        return AbstractC5470G.m24064b(Executors.newSingleThreadScheduledExecutor(zzlo.zza));
    }
}
