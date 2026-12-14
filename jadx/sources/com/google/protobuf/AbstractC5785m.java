package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5785m {

    /* JADX INFO: renamed from: a */
    private static final AbstractC5783k f22371a = new C5784l();

    /* JADX INFO: renamed from: b */
    private static final AbstractC5783k f22372b = m24917c();

    /* JADX INFO: renamed from: a */
    static AbstractC5783k m24915a() {
        AbstractC5783k abstractC5783k = f22372b;
        if (abstractC5783k != null) {
            return abstractC5783k;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    /* JADX INFO: renamed from: b */
    static AbstractC5783k m24916b() {
        return f22371a;
    }

    /* JADX INFO: renamed from: c */
    private static AbstractC5783k m24917c() {
        try {
            return (AbstractC5783k) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
