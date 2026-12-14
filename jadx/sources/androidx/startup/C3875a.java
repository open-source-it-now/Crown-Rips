package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p602x0.AbstractC9320b;
import p602x0.C9321c;
import p602x0.InterfaceC9319a;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: androidx.startup.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3875a {

    /* JADX INFO: renamed from: d */
    private static volatile C3875a f15643d;

    /* JADX INFO: renamed from: e */
    private static final Object f15644e = new Object();

    /* JADX INFO: renamed from: c */
    final Context f15647c;

    /* JADX INFO: renamed from: b */
    final Set f15646b = new HashSet();

    /* JADX INFO: renamed from: a */
    final Map f15645a = new HashMap();

    C3875a(Context context) {
        this.f15647c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: d */
    private Object m17456d(Class cls, Set set) {
        Object objMo15608b;
        if (AbstractC9476a.m40301e()) {
            try {
                AbstractC9476a.m40298b(cls.getSimpleName());
            } catch (Throwable th) {
                AbstractC9476a.m40300d();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f15645a.containsKey(cls)) {
            objMo15608b = this.f15645a.get(cls);
        } else {
            set.add(cls);
            try {
                InterfaceC9319a interfaceC9319a = (InterfaceC9319a) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listMo15607a = interfaceC9319a.mo15607a();
                if (!listMo15607a.isEmpty()) {
                    for (Class cls2 : listMo15607a) {
                        if (!this.f15645a.containsKey(cls2)) {
                            m17456d(cls2, set);
                        }
                    }
                }
                objMo15608b = interfaceC9319a.mo15608b(this.f15647c);
                set.remove(cls);
                this.f15645a.put(cls, objMo15608b);
            } catch (Throwable th2) {
                throw new C9321c(th2);
            }
        }
        AbstractC9476a.m40300d();
        return objMo15608b;
    }

    /* JADX INFO: renamed from: e */
    public static C3875a m17457e(Context context) {
        if (f15643d == null) {
            synchronized (f15644e) {
                try {
                    if (f15643d == null) {
                        f15643d = new C3875a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f15643d;
    }

    /* JADX INFO: renamed from: a */
    void m17458a() {
        try {
            try {
                AbstractC9476a.m40298b("Startup");
                m17459b(this.f15647c.getPackageManager().getProviderInfo(new ComponentName(this.f15647c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
                AbstractC9476a.m40300d();
            } catch (PackageManager.NameNotFoundException e10) {
                throw new C9321c(e10);
            }
        } catch (Throwable th) {
            AbstractC9476a.m40300d();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    void m17459b(Bundle bundle) {
        String string = this.f15647c.getString(AbstractC9320b.f34953a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (InterfaceC9319a.class.isAssignableFrom(cls)) {
                            this.f15646b.add(cls);
                        }
                    }
                }
                Iterator it = this.f15646b.iterator();
                while (it.hasNext()) {
                    m17456d((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e10) {
                throw new C9321c(e10);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    Object m17460c(Class cls) {
        Object objM17456d;
        synchronized (f15644e) {
            try {
                objM17456d = this.f15645a.get(cls);
                if (objM17456d == null) {
                    objM17456d = m17456d(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objM17456d;
    }

    /* JADX INFO: renamed from: f */
    public Object m17461f(Class cls) {
        return m17460c(cls);
    }

    /* JADX INFO: renamed from: g */
    public boolean m17462g(Class cls) {
        return this.f15646b.contains(cls);
    }
}
