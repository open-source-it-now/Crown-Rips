package p546s5;

/* JADX INFO: renamed from: s5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8972a extends AbstractC8982k {

    /* JADX INFO: renamed from: a */
    static final C8972a f33702a = new C8972a();
    private static final long serialVersionUID = 0;

    private C8972a() {
    }

    /* JADX INFO: renamed from: g */
    static AbstractC8982k m38456g() {
        return f33702a;
    }

    private Object readResolve() {
        return f33702a;
    }

    @Override // p546s5.AbstractC8982k
    /* JADX INFO: renamed from: b */
    public Object mo38457b() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // p546s5.AbstractC8982k
    /* JADX INFO: renamed from: c */
    public boolean mo38458c() {
        return false;
    }

    @Override // p546s5.AbstractC8982k
    /* JADX INFO: renamed from: e */
    public Object mo38459e(InterfaceC8990s interfaceC8990s) {
        return AbstractC8985n.m38505k(interfaceC8990s.get(), "use Optional.orNull() instead of a Supplier that returns null");
    }

    @Override // p546s5.AbstractC8982k
    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // p546s5.AbstractC8982k
    /* JADX INFO: renamed from: f */
    public Object mo38460f() {
        return null;
    }

    @Override // p546s5.AbstractC8982k
    public int hashCode() {
        return 2040732332;
    }

    public String toString() {
        return "Optional.absent()";
    }
}
