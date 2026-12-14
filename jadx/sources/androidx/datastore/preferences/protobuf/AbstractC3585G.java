package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3585G {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC3583E f14088a = m14836c();

    /* JADX INFO: renamed from: b */
    private static final InterfaceC3583E f14089b = new C3584F();

    /* JADX INFO: renamed from: a */
    static InterfaceC3583E m14834a() {
        return f14088a;
    }

    /* JADX INFO: renamed from: b */
    static InterfaceC3583E m14835b() {
        return f14089b;
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC3583E m14836c() {
        if (C3598U.f14121d) {
            return null;
        }
        try {
            return (InterfaceC3583E) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
