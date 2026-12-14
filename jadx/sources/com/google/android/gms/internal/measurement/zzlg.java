package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import androidx.collection.C3487a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzlg {
    public static final /* synthetic */ int zza = 0;
    private static final C3487a zzb = new C3487a();

    public static synchronized Uri zza(String str) {
        C3487a c3487a = zzb;
        Uri uri = (Uri) c3487a.get("com.google.android.gms.measurement");
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
        c3487a.put("com.google.android.gms.measurement", uri2);
        return uri2;
    }

    public static String zzb(Context context, String str, boolean z10) {
        if (str.contains("#")) {
            throw new IllegalArgumentException("The passed in package cannot already have a subpackage: ".concat(str));
        }
        String packageName = context.getPackageName();
        StringBuilder sb2 = new StringBuilder(str.length() + 1 + String.valueOf(packageName).length());
        sb2.append(str);
        sb2.append("#");
        sb2.append(packageName);
        return sb2.toString();
    }
}
