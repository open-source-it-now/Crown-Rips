package com.facebook.soloader;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class Api18TraceUtils {
    Api18TraceUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static void m22076a(String str, String str2, String str3) {
        String str4 = str + str2 + str3;
        if (str4.length() > 127 && str2 != null) {
            str4 = str + str2.substring(0, (127 - str.length()) - str3.length()) + str3;
        }
        Trace.beginSection(str4);
    }

    /* JADX INFO: renamed from: b */
    public static void m22077b() {
        Trace.endSection();
    }
}
