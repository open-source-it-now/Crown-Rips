package p144M;

/* JADX INFO: renamed from: M.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1452c {

    /* JADX INFO: renamed from: a */
    public final Object f4707a;

    /* JADX INFO: renamed from: b */
    public final Object f4708b;

    public C1452c(Object obj, Object obj2) {
        this.f4707a = obj;
        this.f4708b = obj2;
    }

    /* JADX INFO: renamed from: a */
    public static C1452c m5370a(Object obj, Object obj2) {
        return new C1452c(obj, obj2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1452c)) {
            return false;
        }
        C1452c c1452c = (C1452c) obj;
        return AbstractC1451b.m5365a(c1452c.f4707a, this.f4707a) && AbstractC1451b.m5365a(c1452c.f4708b, this.f4708b);
    }

    public int hashCode() {
        Object obj = this.f4707a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f4708b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f4707a + " " + this.f4708b + "}";
    }
}
