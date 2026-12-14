package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.Q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3595Q {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC3593O f14114a = m14927c();

    /* JADX INFO: renamed from: b */
    private static final InterfaceC3593O f14115b = new C3594P();

    /* JADX INFO: renamed from: a */
    static InterfaceC3593O m14925a() {
        return f14114a;
    }

    /* JADX INFO: renamed from: b */
    static InterfaceC3593O m14926b() {
        return f14115b;
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC3593O m14927c() {
        if (C3598U.f14121d) {
            return null;
        }
        try {
            return (InterfaceC3593O) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
