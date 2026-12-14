package p029C4;

/* JADX INFO: renamed from: C4.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0300b extends AbstractC0305g {

    /* JADX INFO: renamed from: a */
    private final AbstractC0305g.a f1179a;

    /* JADX INFO: renamed from: b */
    private final long f1180b;

    C0300b(AbstractC0305g.a aVar, long j10) {
        if (aVar == null) {
            throw new NullPointerException("Null status");
        }
        this.f1179a = aVar;
        this.f1180b = j10;
    }

    @Override // p029C4.AbstractC0305g
    /* JADX INFO: renamed from: b */
    public long mo1142b() {
        return this.f1180b;
    }

    @Override // p029C4.AbstractC0305g
    /* JADX INFO: renamed from: c */
    public AbstractC0305g.a mo1143c() {
        return this.f1179a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0305g) {
            AbstractC0305g abstractC0305g = (AbstractC0305g) obj;
            if (this.f1179a.equals(abstractC0305g.mo1143c()) && this.f1180b == abstractC0305g.mo1142b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f1179a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f1180b;
        return ((int) (j10 ^ (j10 >>> 32))) ^ iHashCode;
    }

    public String toString() {
        return "BackendResponse{status=" + this.f1179a + ", nextRequestWaitMillis=" + this.f1180b + "}";
    }
}
