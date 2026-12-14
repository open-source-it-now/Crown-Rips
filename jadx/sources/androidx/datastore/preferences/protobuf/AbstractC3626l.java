package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3626l {

    /* JADX INFO: renamed from: a */
    static final Class f14276a = m15499c();

    /* JADX INFO: renamed from: a */
    public static C3628m m15497a() {
        C3628m c3628mM15498b = m15498b("getEmptyRegistry");
        return c3628mM15498b != null ? c3628mM15498b : C3628m.f14281c;
    }

    /* JADX INFO: renamed from: b */
    private static final C3628m m15498b(String str) {
        Class cls = f14276a;
        if (cls == null) {
            return null;
        }
        try {
            return (C3628m) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    static Class m15499c() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
