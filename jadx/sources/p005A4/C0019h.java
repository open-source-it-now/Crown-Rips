package p005A4;

/* JADX INFO: renamed from: A4.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0019h extends AbstractC0025n {

    /* JADX INFO: renamed from: a */
    private final long f160a;

    C0019h(long j10) {
        this.f160a = j10;
    }

    @Override // p005A4.AbstractC0025n
    /* JADX INFO: renamed from: c */
    public long mo90c() {
        return this.f160a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof AbstractC0025n) && this.f160a == ((AbstractC0025n) obj).mo90c();
    }

    public int hashCode() {
        long j10 = this.f160a;
        return ((int) (j10 ^ (j10 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f160a + "}";
    }
}
