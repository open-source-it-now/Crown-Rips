package com.google.android.gms.internal.auth;

import android.net.Uri;
import androidx.collection.C3503q;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzci {
    private final C3503q zza;

    zzci(C3503q c3503q) {
        this.zza = c3503q;
    }

    public final String zza(Uri uri, String str, String str2, String str3) {
        C3503q c3503q;
        if (uri != null) {
            c3503q = (C3503q) this.zza.get(uri.toString());
        } else {
            c3503q = null;
        }
        if (c3503q == null) {
            return null;
        }
        return (String) c3503q.get("".concat(str3));
    }
}
