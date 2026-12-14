package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5774d {

    /* JADX INFO: renamed from: a */
    private static boolean f22286a;

    /* JADX INFO: renamed from: b */
    private static final Class f22287b = m24751a("libcore.io.Memory");

    /* JADX INFO: renamed from: c */
    private static final boolean f22288c;

    static {
        f22288c = (f22286a || m24751a("org.robolectric.Robolectric") == null) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    private static Class m24751a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    static Class m24752b() {
        return f22287b;
    }

    /* JADX INFO: renamed from: c */
    static boolean m24753c() {
        if (f22286a) {
            return true;
        }
        return (f22287b == null || f22288c) ? false : true;
    }
}
