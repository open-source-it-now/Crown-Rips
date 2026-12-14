package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5743A {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC5797y f22199a = m24487c();

    /* JADX INFO: renamed from: b */
    private static final InterfaceC5797y f22200b = new C5798z();

    /* JADX INFO: renamed from: a */
    static InterfaceC5797y m24485a() {
        return f22199a;
    }

    /* JADX INFO: renamed from: b */
    static InterfaceC5797y m24486b() {
        return f22200b;
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC5797y m24487c() {
        try {
            return (InterfaceC5797y) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
