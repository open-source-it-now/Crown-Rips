package p041D4;

/* JADX INFO: renamed from: D4.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0441c implements InterfaceC0440b {

    /* JADX INFO: renamed from: b */
    private static final C0441c f1526b = new C0441c(null);

    /* JADX INFO: renamed from: a */
    private final Object f1527a;

    private C0441c(Object obj) {
        this.f1527a = obj;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC0440b m1703a(Object obj) {
        return new C0441c(AbstractC0442d.m1706c(obj, "instance cannot be null"));
    }

    @Override // javax.inject.Provider
    public Object get() {
        return this.f1527a;
    }
}
