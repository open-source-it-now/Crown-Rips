package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5781i {

    /* JADX INFO: renamed from: a */
    static final Class f22364a = m24904c();

    /* JADX INFO: renamed from: a */
    public static C5782j m24902a() {
        C5782j c5782jM24903b = m24903b("getEmptyRegistry");
        return c5782jM24903b != null ? c5782jM24903b : C5782j.f22367d;
    }

    /* JADX INFO: renamed from: b */
    private static final C5782j m24903b(String str) {
        Class cls = f22364a;
        if (cls == null) {
            return null;
        }
        try {
            return (C5782j) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    static Class m24904c() {
        try {
            return Class.forName("com.google.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
