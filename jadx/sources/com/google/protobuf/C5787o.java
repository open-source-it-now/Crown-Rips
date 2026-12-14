package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5787o implements InterfaceC5745C {

    /* JADX INFO: renamed from: a */
    private static final C5787o f22373a = new C5787o();

    private C5787o() {
    }

    /* JADX INFO: renamed from: c */
    public static C5787o m24922c() {
        return f22373a;
    }

    @Override // com.google.protobuf.InterfaceC5745C
    /* JADX INFO: renamed from: a */
    public InterfaceC5744B mo24491a(Class cls) {
        if (!AbstractC5788p.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (InterfaceC5744B) AbstractC5788p.m24928n(cls.asSubclass(AbstractC5788p.class)).m24934d();
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e10);
        }
    }

    @Override // com.google.protobuf.InterfaceC5745C
    /* JADX INFO: renamed from: b */
    public boolean mo24492b(Class cls) {
        return AbstractC5788p.class.isAssignableFrom(cls);
    }
}
