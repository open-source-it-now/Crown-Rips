package p157N0;

/* JADX INFO: renamed from: N0.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1680g {

    /* JADX INFO: renamed from: a */
    public final String f5496a;

    /* JADX INFO: renamed from: b */
    public final int f5497b;

    public C1680g(String str, int i10) {
        this.f5496a = str;
        this.f5497b = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1680g)) {
            return false;
        }
        C1680g c1680g = (C1680g) obj;
        if (this.f5497b != c1680g.f5497b) {
            return false;
        }
        return this.f5496a.equals(c1680g.f5496a);
    }

    public int hashCode() {
        return (this.f5496a.hashCode() * 31) + this.f5497b;
    }
}
