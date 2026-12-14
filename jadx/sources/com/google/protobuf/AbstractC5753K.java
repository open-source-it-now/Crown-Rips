package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.K */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5753K {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC5751I f22225a = m24563c();

    /* JADX INFO: renamed from: b */
    private static final InterfaceC5751I f22226b = new C5752J();

    /* JADX INFO: renamed from: a */
    static InterfaceC5751I m24561a() {
        return f22225a;
    }

    /* JADX INFO: renamed from: b */
    static InterfaceC5751I m24562b() {
        return f22226b;
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC5751I m24563c() {
        try {
            return (InterfaceC5751I) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
