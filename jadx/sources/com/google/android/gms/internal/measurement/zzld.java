package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzld {
    private static final ConcurrentMap zza = new ConcurrentHashMap();

    static void zza() {
        Iterator it = zza.values().iterator();
        if (it.hasNext()) {
            throw null;
        }
    }
}
