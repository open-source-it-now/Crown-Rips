package p144M;

import java.util.Objects;

/* JADX INFO: renamed from: M.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1451b {
    /* JADX INFO: renamed from: a */
    public static boolean m5365a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    /* JADX INFO: renamed from: b */
    public static int m5366b(Object... objArr) {
        return Objects.hash(objArr);
    }

    /* JADX INFO: renamed from: c */
    public static Object m5367c(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: d */
    public static Object m5368d(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: e */
    public static String m5369e(Object obj, String str) {
        return obj != null ? obj.toString() : str;
    }
}
