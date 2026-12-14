package p146M1;

import android.graphics.Bitmap;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p098I1.AbstractC0915b;
import p098I1.AbstractC0924k;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: M1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1460a implements Cloneable, Closeable {

    /* JADX INFO: renamed from: f */
    private static int f4711f;

    /* JADX INFO: renamed from: a */
    protected boolean f4714a = false;

    /* JADX INFO: renamed from: b */
    protected final C1468i f4715b;

    /* JADX INFO: renamed from: c */
    protected final c f4716c;

    /* JADX INFO: renamed from: d */
    protected final Throwable f4717d;

    /* JADX INFO: renamed from: e */
    private static Class f4710e = AbstractC1460a.class;

    /* JADX INFO: renamed from: i */
    private static final InterfaceC1467h f4712i = new a();

    /* JADX INFO: renamed from: n */
    private static final c f4713n = new b();

    /* JADX INFO: renamed from: M1.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC1467h {
        a() {
        }

        @Override // p146M1.InterfaceC1467h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4003a(Closeable closeable) {
            try {
                AbstractC0915b.m3480a(closeable, true);
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: M1.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements c {
        b() {
        }

        @Override // p146M1.AbstractC1460a.c
        /* JADX INFO: renamed from: a */
        public void mo5398a(C1468i c1468i, Throwable th) {
            Object objM5410f = c1468i.m5410f();
            AbstractC1026a.m3942D(AbstractC1460a.f4710e, "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(c1468i)), objM5410f == null ? null : objM5410f.getClass().getName());
        }

        @Override // p146M1.AbstractC1460a.c
        /* JADX INFO: renamed from: b */
        public boolean mo5399b() {
            return false;
        }
    }

    /* JADX INFO: renamed from: M1.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo5398a(C1468i c1468i, Throwable th);

        /* JADX INFO: renamed from: b */
        boolean mo5399b();
    }

    protected AbstractC1460a(C1468i c1468i, c cVar, Throwable th) {
        this.f4715b = (C1468i) AbstractC0924k.m3502g(c1468i);
        c1468i.m5408b();
        this.f4716c = cVar;
        this.f4717d = th;
    }

    /* JADX INFO: renamed from: A */
    public static void m5381A(Iterable iterable) {
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                m5390v((AbstractC1460a) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: C0 */
    public static AbstractC1460a m5382C0(Closeable closeable) {
        return m5385f1(closeable, f4712i);
    }

    /* JADX INFO: renamed from: Y0 */
    public static AbstractC1460a m5383Y0(Closeable closeable, c cVar) {
        if (closeable == null) {
            return null;
        }
        return m5387k1(closeable, f4712i, cVar, cVar.mo5399b() ? new Throwable() : null);
    }

    /* JADX INFO: renamed from: f1 */
    public static AbstractC1460a m5385f1(Object obj, InterfaceC1467h interfaceC1467h) {
        return m5386g1(obj, interfaceC1467h, f4713n);
    }

    /* JADX INFO: renamed from: g1 */
    public static AbstractC1460a m5386g1(Object obj, InterfaceC1467h interfaceC1467h, c cVar) {
        if (obj == null) {
            return null;
        }
        return m5387k1(obj, interfaceC1467h, cVar, cVar.mo5399b() ? new Throwable() : null);
    }

    /* JADX INFO: renamed from: k1 */
    public static AbstractC1460a m5387k1(Object obj, InterfaceC1467h interfaceC1467h, c cVar, Throwable th) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Bitmap) || (obj instanceof InterfaceC1463d)) {
            int i10 = f4711f;
            if (i10 == 1) {
                return new C1462c(obj, interfaceC1467h, cVar, th);
            }
            if (i10 == 2) {
                return new C1466g(obj, interfaceC1467h, cVar, th);
            }
            if (i10 == 3) {
                return new C1464e(obj);
            }
        }
        return new C1461b(obj, interfaceC1467h, cVar, th);
    }

    /* JADX INFO: renamed from: o */
    public static AbstractC1460a m5388o(AbstractC1460a abstractC1460a) {
        if (abstractC1460a != null) {
            return abstractC1460a.mo5396j();
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static List m5389p(Collection collection) {
        if (collection == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(m5388o((AbstractC1460a) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: v */
    public static void m5390v(AbstractC1460a abstractC1460a) {
        if (abstractC1460a != null) {
            abstractC1460a.close();
        }
    }

    /* JADX INFO: renamed from: x0 */
    public static boolean m5391x0(AbstractC1460a abstractC1460a) {
        return abstractC1460a != null && abstractC1460a.mo5394U();
    }

    /* JADX INFO: renamed from: B */
    public synchronized Object m5392B() {
        AbstractC0924k.m3504i(!this.f4714a);
        return AbstractC0924k.m3502g(this.f4715b.m5410f());
    }

    /* JADX INFO: renamed from: F */
    public int m5393F() {
        if (mo5394U()) {
            return System.identityHashCode(this.f4715b.m5410f());
        }
        return 0;
    }

    /* JADX INFO: renamed from: U */
    public synchronized boolean mo5394U() {
        return !this.f4714a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                if (this.f4714a) {
                    return;
                }
                this.f4714a = true;
                this.f4715b.m5409d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract AbstractC1460a clone();

    /* JADX INFO: renamed from: j */
    public synchronized AbstractC1460a mo5396j() {
        if (!mo5394U()) {
            return null;
        }
        return clone();
    }

    protected AbstractC1460a(Object obj, InterfaceC1467h interfaceC1467h, c cVar, Throwable th, boolean z10) {
        this.f4715b = new C1468i(obj, interfaceC1467h, z10);
        this.f4716c = cVar;
        this.f4717d = th;
    }
}
