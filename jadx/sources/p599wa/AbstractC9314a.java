package p599wa;

import java.security.AccessController;
import java.security.PrivilegedAction;

/* JADX INFO: renamed from: wa.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9314a {

    /* JADX INFO: renamed from: wa.a$a */
    static class a implements PrivilegedAction {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f34933a;

        a(String str) {
            this.f34933a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                return ClassLoader.getSystemClassLoader().loadClass(this.f34933a);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Class m39853a(Class cls, String str) {
        try {
            ClassLoader classLoader = cls.getClassLoader();
            return classLoader != null ? classLoader.loadClass(str) : (Class) AccessController.doPrivileged(new a(str));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
