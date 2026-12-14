package p005A4;

/* JADX INFO: renamed from: A4.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0016e extends AbstractC0022k {

    /* JADX INFO: renamed from: a */
    private final AbstractC0022k.b f128a;

    /* JADX INFO: renamed from: b */
    private final AbstractC0012a f129b;

    /* JADX INFO: renamed from: A4.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC0022k.a {

        /* JADX INFO: renamed from: a */
        private AbstractC0022k.b f130a;

        /* JADX INFO: renamed from: b */
        private AbstractC0012a f131b;

        b() {
        }

        @Override // p005A4.AbstractC0022k.a
        /* JADX INFO: renamed from: a */
        public AbstractC0022k mo57a() {
            return new C0016e(this.f130a, this.f131b);
        }

        @Override // p005A4.AbstractC0022k.a
        /* JADX INFO: renamed from: b */
        public AbstractC0022k.a mo58b(AbstractC0012a abstractC0012a) {
            this.f131b = abstractC0012a;
            return this;
        }

        @Override // p005A4.AbstractC0022k.a
        /* JADX INFO: renamed from: c */
        public AbstractC0022k.a mo59c(AbstractC0022k.b bVar) {
            this.f130a = bVar;
            return this;
        }
    }

    @Override // p005A4.AbstractC0022k
    /* JADX INFO: renamed from: b */
    public AbstractC0012a mo55b() {
        return this.f129b;
    }

    @Override // p005A4.AbstractC0022k
    /* JADX INFO: renamed from: c */
    public AbstractC0022k.b mo56c() {
        return this.f128a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0022k) {
            AbstractC0022k abstractC0022k = (AbstractC0022k) obj;
            AbstractC0022k.b bVar = this.f128a;
            if (bVar != null ? bVar.equals(abstractC0022k.mo56c()) : abstractC0022k.mo56c() == null) {
                AbstractC0012a abstractC0012a = this.f129b;
                if (abstractC0012a != null ? abstractC0012a.equals(abstractC0022k.mo55b()) : abstractC0022k.mo55b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        AbstractC0022k.b bVar = this.f128a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        AbstractC0012a abstractC0012a = this.f129b;
        return iHashCode ^ (abstractC0012a != null ? abstractC0012a.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f128a + ", androidClientInfo=" + this.f129b + "}";
    }

    private C0016e(AbstractC0022k.b bVar, AbstractC0012a abstractC0012a) {
        this.f128a = bVar;
        this.f129b = abstractC0012a;
    }
}
