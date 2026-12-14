package io.sentry;

import io.sentry.util.C7678a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.H */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6950H {

    /* JADX INFO: renamed from: h */
    private static final Map f27598h;

    /* JADX INFO: renamed from: a */
    private final Map f27599a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final List f27600b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final C7678a f27601c = new C7678a();

    /* JADX INFO: renamed from: d */
    private C7346b f27602d = null;

    /* JADX INFO: renamed from: e */
    private C7346b f27603e = null;

    /* JADX INFO: renamed from: f */
    private C7346b f27604f = null;

    /* JADX INFO: renamed from: g */
    private C6917A1 f27605g = null;

    static {
        HashMap map = new HashMap();
        f27598h = map;
        map.put("boolean", Boolean.class);
        map.put("char", Character.class);
        map.put("byte", Byte.class);
        map.put("short", Short.class);
        map.put("int", Integer.class);
        map.put("long", Long.class);
        map.put("float", Float.class);
        map.put("double", Double.class);
    }

    /* JADX INFO: renamed from: j */
    private boolean m30437j(Object obj, Class cls) {
        Class cls2 = (Class) f27598h.get(cls.getCanonicalName());
        return obj != null && cls.isPrimitive() && cls2 != null && cls2.isInstance(obj);
    }

    /* JADX INFO: renamed from: a */
    public void m30438a(List list) {
        if (list != null) {
            this.f27600b.addAll(list);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m30439b() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27601c.m33360a();
        try {
            Iterator it = this.f27599a.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (entry.getKey() == null || !((String) entry.getKey()).startsWith("sentry:")) {
                    it.remove();
                }
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public Object m30440c(String str) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27601c.m33360a();
        try {
            Object obj = this.f27599a.get(str);
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return obj;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public Object m30441d(String str, Class cls) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27601c.m33360a();
        try {
            Object obj = this.f27599a.get(str);
            if (cls.isInstance(obj)) {
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                    return obj;
                }
            } else {
                if (!m30437j(obj, cls)) {
                    if (interfaceC7411e0M33360a != null) {
                        interfaceC7411e0M33360a.close();
                    }
                    return null;
                }
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
            }
            return obj;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public List m30442e() {
        return new ArrayList(this.f27600b);
    }

    /* JADX INFO: renamed from: f */
    public C6917A1 m30443f() {
        return this.f27605g;
    }

    /* JADX INFO: renamed from: g */
    public C7346b m30444g() {
        return this.f27602d;
    }

    /* JADX INFO: renamed from: h */
    public C7346b m30445h() {
        return this.f27604f;
    }

    /* JADX INFO: renamed from: i */
    public C7346b m30446i() {
        return this.f27603e;
    }

    /* JADX INFO: renamed from: k */
    public void m30447k(String str, Object obj) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27601c.m33360a();
        try {
            this.f27599a.put(str, obj);
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    public void m30448l(C6917A1 c6917a1) {
        this.f27605g = c6917a1;
    }

    /* JADX INFO: renamed from: m */
    public void m30449m(C7346b c7346b) {
        this.f27602d = c7346b;
    }

    /* JADX INFO: renamed from: n */
    public void m30450n(C7346b c7346b) {
        this.f27604f = c7346b;
    }

    /* JADX INFO: renamed from: o */
    public void m30451o(C7346b c7346b) {
        this.f27603e = c7346b;
    }
}
