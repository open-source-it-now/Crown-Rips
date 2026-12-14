package p632z4;

/* JADX INFO: renamed from: z4.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9486c {

    /* JADX INFO: renamed from: a */
    private final String f35485a;

    private C9486c(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f35485a = str;
    }

    /* JADX INFO: renamed from: b */
    public static C9486c m40342b(String str) {
        return new C9486c(str);
    }

    /* JADX INFO: renamed from: a */
    public String m40343a() {
        return this.f35485a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C9486c) {
            return this.f35485a.equals(((C9486c) obj).f35485a);
        }
        return false;
    }

    public int hashCode() {
        return this.f35485a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f35485a + "\"}";
    }
}
