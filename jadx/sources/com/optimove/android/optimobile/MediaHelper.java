package com.optimove.android.optimobile;

import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class MediaHelper {
    static URL getCompletePictureUrl(String str, String str2, int i10) {
        if (str2.startsWith("https://") || str2.startsWith("http://")) {
            return new URL(str2);
        }
        if (str == null) {
            return null;
        }
        return new URL(str + "/" + i10 + "x/" + str2);
    }
}
