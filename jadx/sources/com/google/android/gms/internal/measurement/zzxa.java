package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.InterfaceC5487j;
import com.google.common.util.concurrent.InterfaceC5488k;
import java.util.HashMap;
import java.util.Random;
import kotlin.jvm.internal.C8009E;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzxa {
    static {
        Math.abs(new Random().nextInt());
        new HashMap();
    }

    public static final Runnable zza(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        return new zzwz(new C8009E(), zzvy.zzb(false), runnable);
    }

    public static final InterfaceC5487j zzb(InterfaceC5487j asyncCallable) {
        Intrinsics.checkNotNullParameter(asyncCallable, "asyncCallable");
        return new zzwx(zzvy.zzb(false), asyncCallable);
    }

    public static final InterfaceC5488k zzc(InterfaceC5488k asyncFunction) {
        Intrinsics.checkNotNullParameter(asyncFunction, "asyncFunction");
        return new zzwy(zzvy.zzb(false), asyncFunction);
    }
}
