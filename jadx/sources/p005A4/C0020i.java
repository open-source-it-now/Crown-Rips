package p005A4;

/* JADX INFO: renamed from: A4.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0020i extends AbstractC0026o {

    /* JADX INFO: renamed from: a */
    private final AbstractC0026o.c f161a;

    /* JADX INFO: renamed from: b */
    private final AbstractC0026o.b f162b;

    /* JADX INFO: renamed from: A4.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC0026o.a {

        /* JADX INFO: renamed from: a */
        private AbstractC0026o.c f163a;

        /* JADX INFO: renamed from: b */
        private AbstractC0026o.b f164b;

        b() {
        }

        @Override // p005A4.AbstractC0026o.a
        /* JADX INFO: renamed from: a */
        public AbstractC0026o mo93a() {
            return new C0020i(this.f163a, this.f164b);
        }

        @Override // p005A4.AbstractC0026o.a
        /* JADX INFO: renamed from: b */
        public AbstractC0026o.a mo94b(AbstractC0026o.b bVar) {
            this.f164b = bVar;
            return this;
        }

        @Override // p005A4.AbstractC0026o.a
        /* JADX INFO: renamed from: c */
        public AbstractC0026o.a mo95c(AbstractC0026o.c cVar) {
            this.f163a = cVar;
            return this;
        }
    }

    @Override // p005A4.AbstractC0026o
    /* JADX INFO: renamed from: b */
    public AbstractC0026o.b mo91b() {
        return this.f162b;
    }

    @Override // p005A4.AbstractC0026o
    /* JADX INFO: renamed from: c */
    public AbstractC0026o.c mo92c() {
        return this.f161a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0026o) {
            AbstractC0026o abstractC0026o = (AbstractC0026o) obj;
            AbstractC0026o.c cVar = this.f161a;
            if (cVar != null ? cVar.equals(abstractC0026o.mo92c()) : abstractC0026o.mo92c() == null) {
                AbstractC0026o.b bVar = this.f162b;
                if (bVar != null ? bVar.equals(abstractC0026o.mo91b()) : abstractC0026o.mo91b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        AbstractC0026o.c cVar = this.f161a;
        int iHashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        AbstractC0026o.b bVar = this.f162b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f161a + ", mobileSubtype=" + this.f162b + "}";
    }

    private C0020i(AbstractC0026o.c cVar, AbstractC0026o.b bVar) {
        this.f161a = cVar;
        this.f162b = bVar;
    }
}
