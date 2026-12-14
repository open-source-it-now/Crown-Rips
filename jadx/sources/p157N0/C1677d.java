package p157N0;

/* JADX INFO: renamed from: N0.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1677d {

    /* JADX INFO: renamed from: a */
    public String f5491a;

    /* JADX INFO: renamed from: b */
    public Long f5492b;

    public C1677d(String str, boolean z10) {
        this(str, z10 ? 1L : 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1677d)) {
            return false;
        }
        C1677d c1677d = (C1677d) obj;
        if (!this.f5491a.equals(c1677d.f5491a)) {
            return false;
        }
        Long l10 = this.f5492b;
        if (l10 != null) {
            return l10.equals(c1677d.f5492b);
        }
        return c1677d.f5492b == null;
    }

    public int hashCode() {
        int iHashCode = this.f5491a.hashCode() * 31;
        Long l10 = this.f5492b;
        return iHashCode + (l10 != null ? l10.hashCode() : 0);
    }

    public C1677d(String str, long j10) {
        this.f5491a = str;
        this.f5492b = Long.valueOf(j10);
    }
}
