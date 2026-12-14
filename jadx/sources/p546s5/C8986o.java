package p546s5;

/* JADX INFO: renamed from: s5.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8986o extends AbstractC8982k {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a */
    private final Object f33726a;

    C8986o(Object obj) {
        this.f33726a = obj;
    }

    @Override // p546s5.AbstractC8982k
    /* JADX INFO: renamed from: b */
    public Object mo38457b() {
        return this.f33726a;
    }

    @Override // p546s5.AbstractC8982k
    /* JADX INFO: renamed from: c */
    public boolean mo38458c() {
        return true;
    }

    @Override // p546s5.AbstractC8982k
    /* JADX INFO: renamed from: e */
    public Object mo38459e(InterfaceC8990s interfaceC8990s) {
        AbstractC8985n.m38504j(interfaceC8990s);
        return this.f33726a;
    }

    @Override // p546s5.AbstractC8982k
    public boolean equals(Object obj) {
        if (obj instanceof C8986o) {
            return this.f33726a.equals(((C8986o) obj).f33726a);
        }
        return false;
    }

    @Override // p546s5.AbstractC8982k
    /* JADX INFO: renamed from: f */
    public Object mo38460f() {
        return this.f33726a;
    }

    @Override // p546s5.AbstractC8982k
    public int hashCode() {
        return this.f33726a.hashCode() + 1502476572;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f33726a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 13);
        sb2.append("Optional.of(");
        sb2.append(strValueOf);
        sb2.append(")");
        return sb2.toString();
    }
}
