package p575ub;

/* JADX INFO: renamed from: ub.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9175f {
    /* JADX INFO: renamed from: a */
    public static boolean m39392a(Object obj, Object obj2) {
        if (obj != obj2) {
            return (obj == null || obj2 == null || !obj.equals(obj2)) ? false : true;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static int m39393b(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}
