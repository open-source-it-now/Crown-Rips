package p146M1;

import java.util.IdentityHashMap;
import java.util.Map;
import p098I1.AbstractC0924k;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: M1.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1468i {

    /* JADX INFO: renamed from: d */
    private static final Map f4721d = new IdentityHashMap();

    /* JADX INFO: renamed from: a */
    private Object f4722a;

    /* JADX INFO: renamed from: b */
    private int f4723b = 1;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1467h f4724c;

    /* JADX INFO: renamed from: M1.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends RuntimeException {
        public a() {
            super("Null shared reference");
        }
    }

    public C1468i(Object obj, InterfaceC1467h interfaceC1467h, boolean z10) {
        this.f4722a = AbstractC0924k.m3502g(obj);
        this.f4724c = interfaceC1467h;
        if (z10) {
            m5403a(obj);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m5403a(Object obj) {
        Map map = f4721d;
        synchronized (map) {
            try {
                Integer num = (Integer) map.get(obj);
                if (num == null) {
                    map.put(obj, 1);
                } else {
                    map.put(obj, Integer.valueOf(num.intValue() + 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized int m5404c() {
        int i10;
        m5405e();
        AbstractC0924k.m3497b(Boolean.valueOf(this.f4723b > 0));
        i10 = this.f4723b - 1;
        this.f4723b = i10;
        return i10;
    }

    /* JADX INFO: renamed from: e */
    private void m5405e() {
        if (!m5406h(this)) {
            throw new a();
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m5406h(C1468i c1468i) {
        return c1468i != null && c1468i.m5411g();
    }

    /* JADX INFO: renamed from: i */
    private static void m5407i(Object obj) {
        Map map = f4721d;
        synchronized (map) {
            try {
                Integer num = (Integer) map.get(obj);
                if (num == null) {
                    AbstractC1026a.m3949K("SharedReference", "No entry in sLiveObjects for value of type %s", obj.getClass());
                } else if (num.intValue() == 1) {
                    map.remove(obj);
                } else {
                    map.put(obj, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m5408b() {
        m5405e();
        this.f4723b++;
    }

    /* JADX INFO: renamed from: d */
    public void m5409d() {
        Object obj;
        if (m5404c() == 0) {
            synchronized (this) {
                obj = this.f4722a;
                this.f4722a = null;
            }
            if (obj != null) {
                InterfaceC1467h interfaceC1467h = this.f4724c;
                if (interfaceC1467h != null) {
                    interfaceC1467h.mo4003a(obj);
                }
                m5407i(obj);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public synchronized Object m5410f() {
        return this.f4722a;
    }

    /* JADX INFO: renamed from: g */
    public synchronized boolean m5411g() {
        return this.f4723b > 0;
    }
}
