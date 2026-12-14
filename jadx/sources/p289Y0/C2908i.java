package p289Y0;

import p144M.C1452c;

/* JADX INFO: renamed from: Y0.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2908i {

    /* JADX INFO: renamed from: a */
    Object f10426a;

    /* JADX INFO: renamed from: b */
    Object f10427b;

    /* JADX INFO: renamed from: a */
    private static boolean m11374a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m11375b(Object obj, Object obj2) {
        this.f10426a = obj;
        this.f10427b = obj2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1452c)) {
            return false;
        }
        C1452c c1452c = (C1452c) obj;
        return m11374a(c1452c.f4707a, this.f10426a) && m11374a(c1452c.f4708b, this.f10427b);
    }

    public int hashCode() {
        Object obj = this.f10426a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f10427b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f10426a + " " + this.f10427b + "}";
    }
}
