package p005A4;

import java.util.List;

/* JADX INFO: renamed from: A4.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0015d extends AbstractC0021j {

    /* JADX INFO: renamed from: a */
    private final List f127a;

    C0015d(List list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.f127a = list;
    }

    @Override // p005A4.AbstractC0021j
    /* JADX INFO: renamed from: c */
    public List mo54c() {
        return this.f127a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0021j) {
            return this.f127a.equals(((AbstractC0021j) obj).mo54c());
        }
        return false;
    }

    public int hashCode() {
        return this.f127a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f127a + "}";
    }
}
