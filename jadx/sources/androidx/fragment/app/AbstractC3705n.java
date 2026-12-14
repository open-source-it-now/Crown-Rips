package androidx.fragment.app;

import androidx.collection.C3503q;

/* JADX INFO: renamed from: androidx.fragment.app.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3705n {

    /* JADX INFO: renamed from: a */
    private static final C3503q f14741a = new C3503q();

    /* JADX INFO: renamed from: b */
    static boolean m15979b(ClassLoader classLoader, String str) {
        try {
            return Fragment.class.isAssignableFrom(m15980c(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private static Class m15980c(ClassLoader classLoader, String str) throws ClassNotFoundException {
        C3503q c3503q = f14741a;
        C3503q c3503q2 = (C3503q) c3503q.get(classLoader);
        if (c3503q2 == null) {
            c3503q2 = new C3503q();
            c3503q.put(classLoader, c3503q2);
        }
        Class cls = (Class) c3503q2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        c3503q2.put(str, cls2);
        return cls2;
    }

    /* JADX INFO: renamed from: d */
    public static Class m15981d(ClassLoader classLoader, String str) {
        try {
            return m15980c(classLoader, str);
        } catch (ClassCastException e10) {
            throw new Fragment.C3681l("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e10);
        } catch (ClassNotFoundException e11) {
            throw new Fragment.C3681l("Unable to instantiate fragment " + str + ": make sure class name exists", e11);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract Fragment mo15982a(ClassLoader classLoader, String str);
}
