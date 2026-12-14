package com.facebook.soloader;

import android.util.Log;

/* JADX INFO: renamed from: com.facebook.soloader.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5065p {
    /* JADX INFO: renamed from: a */
    public static void m22181a(String str, String str2) {
        if (m22185e(str, 3)) {
            Log.d(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m22182b(String str, String str2) {
        Log.e(str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static void m22183c(String str, String str2, Throwable th) {
        Log.e(str, str2, th);
    }

    /* JADX INFO: renamed from: d */
    public static void m22184d(String str, String str2) {
        if (m22185e(str, 4)) {
            Log.i(str, str2);
        }
    }

    /* JADX INFO: renamed from: e */
    private static boolean m22185e(String str, int i10) {
        return Log.isLoggable(str, i10);
    }

    /* JADX INFO: renamed from: f */
    public static void m22186f(String str, String str2) {
        if (m22185e(str, 2)) {
            Log.v(str, str2);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m22187g(String str, String str2) {
        Log.w(str, str2);
    }

    /* JADX INFO: renamed from: h */
    public static void m22188h(String str, String str2, Throwable th) {
        Log.w(str, str2, th);
    }
}
