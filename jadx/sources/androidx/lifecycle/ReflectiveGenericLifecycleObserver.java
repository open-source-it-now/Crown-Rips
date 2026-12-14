package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
class ReflectiveGenericLifecycleObserver implements InterfaceC3748i {

    /* JADX INFO: renamed from: a */
    private final Object f14916a;

    /* JADX INFO: renamed from: b */
    private final C3741b.a f14917b;

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.f14916a = obj;
        this.f14917b = C3741b.f14922c.m16253c(obj.getClass());
    }

    @Override // androidx.lifecycle.InterfaceC3748i
    /* JADX INFO: renamed from: a */
    public void mo6378a(InterfaceC3752m interfaceC3752m, AbstractC3745f.a aVar) {
        this.f14917b.m16256a(interfaceC3752m, aVar, this.f14916a);
    }
}
