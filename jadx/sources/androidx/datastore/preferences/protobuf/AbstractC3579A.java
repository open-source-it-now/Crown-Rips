package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3579A {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC3640y f14073a = m14799c();

    /* JADX INFO: renamed from: b */
    private static final InterfaceC3640y f14074b = new C3641z();

    /* JADX INFO: renamed from: a */
    static InterfaceC3640y m14797a() {
        return f14073a;
    }

    /* JADX INFO: renamed from: b */
    static InterfaceC3640y m14798b() {
        return f14074b;
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC3640y m14799c() {
        if (C3598U.f14121d) {
            return null;
        }
        try {
            return (InterfaceC3640y) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
