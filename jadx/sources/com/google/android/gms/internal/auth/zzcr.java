package com.google.android.gms.internal.auth;

import android.net.Uri;
import androidx.collection.C3487a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzcr {
    private static final C3487a zza = new C3487a();

    public static synchronized Uri zza(String str) {
        C3487a c3487a = zza;
        Uri uri = (Uri) c3487a.get("com.google.android.gms.auth_account");
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.auth_account"))));
        c3487a.put("com.google.android.gms.auth_account", uri2);
        return uri2;
    }
}
