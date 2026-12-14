package p015B2;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: B2.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0133d {

    /* JADX INFO: renamed from: a */
    private static Object f502a;

    /* JADX INFO: renamed from: b */
    private static Object f503b;

    /* JADX INFO: renamed from: B2.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {
        private a() {
        }
    }

    /* JADX INFO: renamed from: B2.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b {
        private b() {
        }
    }

    static {
        f502a = new b();
        f503b = new a();
    }

    /* JADX INFO: renamed from: a */
    public static Object m537a(Object obj, String str) {
        HashMap map = (HashMap) obj;
        if (!map.containsKey(str)) {
            return m540d();
        }
        Object obj2 = map.get(str);
        return obj2 == null ? m538b() : obj2;
    }

    /* JADX INFO: renamed from: b */
    public static Object m538b() {
        return f503b;
    }

    /* JADX INFO: renamed from: c */
    public static void m539c(Object obj, String str, Object obj2) {
        ((HashMap) obj).put(str, obj2);
    }

    /* JADX INFO: renamed from: d */
    public static Object m540d() {
        return f502a;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m541e(Object obj) {
        return ((Boolean) obj).booleanValue();
    }

    /* JADX INFO: renamed from: f */
    public static double m542f(Object obj) {
        return ((Double) obj).doubleValue();
    }

    /* JADX INFO: renamed from: g */
    public static Map m543g(Object obj) {
        return (HashMap) obj;
    }

    /* JADX INFO: renamed from: h */
    public static String m544h(Object obj) {
        return (String) obj;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m545i(Object obj) {
        return obj instanceof Boolean;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m546j(Object obj) {
        return obj instanceof a;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m547k(Object obj) {
        return obj instanceof Double;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m548l(Object obj) {
        return obj instanceof HashMap;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m549m(Object obj) {
        return obj instanceof String;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m550n(Object obj) {
        return obj instanceof b;
    }

    /* JADX INFO: renamed from: o */
    public static Object m551o(boolean z10) {
        return Boolean.valueOf(z10);
    }

    /* JADX INFO: renamed from: p */
    public static Object m552p(double d10) {
        return Double.valueOf(d10);
    }

    /* JADX INFO: renamed from: q */
    public static Object m553q() {
        return new HashMap();
    }

    /* JADX INFO: renamed from: r */
    public static Object m554r(String str) {
        return str;
    }
}
