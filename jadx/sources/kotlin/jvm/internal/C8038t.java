package kotlin.jvm.internal;

/* JADX INFO: renamed from: kotlin.jvm.internal.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8038t implements InterfaceC8023e {

    /* JADX INFO: renamed from: a */
    private final Class f30754a;

    /* JADX INFO: renamed from: b */
    private final String f30755b;

    public C8038t(Class jClass, String moduleName) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        this.f30754a = jClass;
        this.f30755b = moduleName;
    }

    @Override // kotlin.jvm.internal.InterfaceC8023e
    /* JADX INFO: renamed from: b */
    public Class mo2717b() {
        return this.f30754a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C8038t) && Intrinsics.m34617b(mo2717b(), ((C8038t) obj).mo2717b());
    }

    public int hashCode() {
        return mo2717b().hashCode();
    }

    public String toString() {
        return mo2717b().toString() + " (Kotlin reflection is not available)";
    }
}
