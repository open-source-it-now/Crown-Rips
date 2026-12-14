package p576v;

/* JADX INFO: renamed from: v.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C9185g extends C9184f {

    /* JADX INFO: renamed from: m */
    public int f34474m;

    public C9185g(AbstractC9194p abstractC9194p) {
        super(abstractC9194p);
        if (abstractC9194p instanceof C9190l) {
            this.f34457e = C9184f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f34457e = C9184f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // p576v.C9184f
    /* JADX INFO: renamed from: d */
    public void mo39447d(int i10) {
        if (this.f34462j) {
            return;
        }
        this.f34462j = true;
        this.f34459g = i10;
        for (InterfaceC9182d interfaceC9182d : this.f34463k) {
            interfaceC9182d.mo39425a(interfaceC9182d);
        }
    }
}
