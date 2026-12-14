package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3631p {

    /* JADX INFO: renamed from: a */
    private static final AbstractC3629n f14285a = new C3630o();

    /* JADX INFO: renamed from: b */
    private static final AbstractC3629n f14286b = m15514c();

    /* JADX INFO: renamed from: a */
    static AbstractC3629n m15512a() {
        AbstractC3629n abstractC3629n = f14286b;
        if (abstractC3629n != null) {
            return abstractC3629n;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    /* JADX INFO: renamed from: b */
    static AbstractC3629n m15513b() {
        return f14285a;
    }

    /* JADX INFO: renamed from: c */
    private static AbstractC3629n m15514c() {
        if (C3598U.f14121d) {
            return null;
        }
        try {
            return (AbstractC3629n) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
