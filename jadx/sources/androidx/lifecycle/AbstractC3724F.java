package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: androidx.lifecycle.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3724F {

    /* JADX INFO: renamed from: a */
    private final Map f14859a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Set f14860b = new LinkedHashSet();

    /* JADX INFO: renamed from: c */
    private volatile boolean f14861c = false;

    /* JADX INFO: renamed from: b */
    private static void m16185b(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    final void m16186a() {
        this.f14861c = true;
        Map map = this.f14859a;
        if (map != null) {
            synchronized (map) {
                try {
                    Iterator it = this.f14859a.values().iterator();
                    while (it.hasNext()) {
                        m16185b(it.next());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Set set = this.f14860b;
        if (set != null) {
            synchronized (set) {
                try {
                    Iterator it2 = this.f14860b.iterator();
                    while (it2.hasNext()) {
                        m16185b((Closeable) it2.next());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        mo16154d();
    }

    /* JADX INFO: renamed from: c */
    Object m16187c(String str) {
        Object obj;
        Map map = this.f14859a;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            obj = this.f14859a.get(str);
        }
        return obj;
    }

    /* JADX INFO: renamed from: e */
    Object m16188e(String str, Object obj) {
        Object obj2;
        synchronized (this.f14859a) {
            try {
                obj2 = this.f14859a.get(str);
                if (obj2 == null) {
                    this.f14859a.put(str, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj2 != null) {
            obj = obj2;
        }
        if (this.f14861c) {
            m16185b(obj);
        }
        return obj;
    }

    /* JADX INFO: renamed from: d */
    protected void mo16154d() {
    }
}
