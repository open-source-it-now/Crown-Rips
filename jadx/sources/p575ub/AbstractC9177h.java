package p575ub;

import java.security.AccessControlException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Security;
import java.util.Map;

/* JADX INFO: renamed from: ub.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9177h {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f34422a = new ThreadLocal();

    /* JADX INFO: renamed from: ub.h$a */
    static class a implements PrivilegedAction {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f34423a;

        a(String str) {
            this.f34423a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return Security.getProperty(this.f34423a);
        }
    }

    /* JADX INFO: renamed from: ub.h$b */
    static class b implements PrivilegedAction {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f34424a;

        b(String str) {
            this.f34424a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return System.getProperty(this.f34424a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m39406a(String str) {
        String str2;
        String str3 = (String) AccessController.doPrivileged(new a(str));
        if (str3 != null) {
            return str3;
        }
        Map map = (Map) f34422a.get();
        return (map == null || (str2 = (String) map.get(str)) == null) ? (String) AccessController.doPrivileged(new b(str)) : str2;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m39407b(String str) {
        try {
            return m39408c(m39406a(str));
        } catch (AccessControlException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m39408c(String str) {
        if (str == null || str.length() != 4) {
            return false;
        }
        return (str.charAt(0) == 't' || str.charAt(0) == 'T') && (str.charAt(1) == 'r' || str.charAt(1) == 'R') && ((str.charAt(2) == 'u' || str.charAt(2) == 'U') && (str.charAt(3) == 'e' || str.charAt(3) == 'E'));
    }
}
