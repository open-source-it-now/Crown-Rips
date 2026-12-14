package p445k5;

/* JADX INFO: renamed from: k5.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7879g {

    /* JADX INFO: renamed from: a */
    private C7886n f30421a;

    /* synthetic */ C7879g(AbstractC7878f abstractC7878f) {
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC7877e m34082a() {
        C7886n c7886n = this.f30421a;
        if (c7886n != null) {
            return new C7872C(c7886n, null);
        }
        throw new IllegalStateException(String.valueOf(C7886n.class.getCanonicalName()).concat(" must be set"));
    }

    /* JADX INFO: renamed from: b */
    public final C7879g m34083b(C7886n c7886n) {
        this.f30421a = c7886n;
        return this;
    }
}
