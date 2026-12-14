package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3634s implements InterfaceC3587I {

    /* JADX INFO: renamed from: a */
    private static final C3634s f14360a = new C3634s();

    private C3634s() {
    }

    /* JADX INFO: renamed from: c */
    public static C3634s m15541c() {
        return f14360a;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3587I
    /* JADX INFO: renamed from: a */
    public InterfaceC3586H mo14806a(Class cls) {
        if (!AbstractC3635t.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (InterfaceC3586H) AbstractC3635t.m15551u(cls.asSubclass(AbstractC3635t.class)).m15561j();
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3587I
    /* JADX INFO: renamed from: b */
    public boolean mo14807b(Class cls) {
        return AbstractC3635t.class.isAssignableFrom(cls);
    }
}
