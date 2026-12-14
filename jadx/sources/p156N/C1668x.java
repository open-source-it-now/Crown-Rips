package p156N;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.InterfaceC3748i;
import androidx.lifecycle.InterfaceC3752m;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: N.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1668x {

    /* JADX INFO: renamed from: a */
    private final Runnable f5456a;

    /* JADX INFO: renamed from: b */
    private final CopyOnWriteArrayList f5457b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c */
    private final Map f5458c = new HashMap();

    /* JADX INFO: renamed from: N.x$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {

        /* JADX INFO: renamed from: a */
        final AbstractC3745f f5459a;

        /* JADX INFO: renamed from: b */
        private InterfaceC3748i f5460b;

        a(AbstractC3745f abstractC3745f, InterfaceC3748i interfaceC3748i) {
            this.f5459a = abstractC3745f;
            this.f5460b = interfaceC3748i;
            abstractC3745f.mo16258a(interfaceC3748i);
        }

        /* JADX INFO: renamed from: a */
        void m6391a() {
            this.f5459a.mo16261d(this.f5460b);
            this.f5460b = null;
        }
    }

    public C1668x(Runnable runnable) {
        this.f5456a = runnable;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m6381a(C1668x c1668x, AbstractC3745f.b bVar, InterfaceC1672z interfaceC1672z, InterfaceC3752m interfaceC3752m, AbstractC3745f.a aVar) {
        c1668x.getClass();
        if (aVar == AbstractC3745f.a.m16264d(bVar)) {
            c1668x.m6383c(interfaceC1672z);
            return;
        }
        if (aVar == AbstractC3745f.a.ON_DESTROY) {
            c1668x.m6390j(interfaceC1672z);
        } else if (aVar == AbstractC3745f.a.m16263b(bVar)) {
            c1668x.f5457b.remove(interfaceC1672z);
            c1668x.f5456a.run();
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m6382b(C1668x c1668x, InterfaceC1672z interfaceC1672z, InterfaceC3752m interfaceC3752m, AbstractC3745f.a aVar) {
        c1668x.getClass();
        if (aVar == AbstractC3745f.a.ON_DESTROY) {
            c1668x.m6390j(interfaceC1672z);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m6383c(InterfaceC1672z interfaceC1672z) {
        this.f5457b.add(interfaceC1672z);
        this.f5456a.run();
    }

    /* JADX INFO: renamed from: d */
    public void m6384d(final InterfaceC1672z interfaceC1672z, InterfaceC3752m interfaceC3752m) {
        m6383c(interfaceC1672z);
        AbstractC3745f lifecycle = interfaceC3752m.getLifecycle();
        a aVar = (a) this.f5458c.remove(interfaceC1672z);
        if (aVar != null) {
            aVar.m6391a();
        }
        this.f5458c.put(interfaceC1672z, new a(lifecycle, new InterfaceC3748i() { // from class: N.w
            @Override // androidx.lifecycle.InterfaceC3748i
            /* JADX INFO: renamed from: a */
            public final void mo6378a(InterfaceC3752m interfaceC3752m2, AbstractC3745f.a aVar2) {
                C1668x.m6382b(this.f5454a, interfaceC1672z, interfaceC3752m2, aVar2);
            }
        }));
    }

    /* JADX INFO: renamed from: e */
    public void m6385e(final InterfaceC1672z interfaceC1672z, InterfaceC3752m interfaceC3752m, final AbstractC3745f.b bVar) {
        AbstractC3745f lifecycle = interfaceC3752m.getLifecycle();
        a aVar = (a) this.f5458c.remove(interfaceC1672z);
        if (aVar != null) {
            aVar.m6391a();
        }
        this.f5458c.put(interfaceC1672z, new a(lifecycle, new InterfaceC3748i() { // from class: N.v
            @Override // androidx.lifecycle.InterfaceC3748i
            /* JADX INFO: renamed from: a */
            public final void mo6378a(InterfaceC3752m interfaceC3752m2, AbstractC3745f.a aVar2) {
                C1668x.m6381a(this.f5451a, bVar, interfaceC1672z, interfaceC3752m2, aVar2);
            }
        }));
    }

    /* JADX INFO: renamed from: f */
    public void m6386f(Menu menu, MenuInflater menuInflater) {
        Iterator it = this.f5457b.iterator();
        while (it.hasNext()) {
            ((InterfaceC1672z) it.next()).mo6483c(menu, menuInflater);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m6387g(Menu menu) {
        Iterator it = this.f5457b.iterator();
        while (it.hasNext()) {
            ((InterfaceC1672z) it.next()).mo6482b(menu);
        }
    }

    /* JADX INFO: renamed from: h */
    public boolean m6388h(MenuItem menuItem) {
        Iterator it = this.f5457b.iterator();
        while (it.hasNext()) {
            if (((InterfaceC1672z) it.next()).mo6481a(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public void m6389i(Menu menu) {
        Iterator it = this.f5457b.iterator();
        while (it.hasNext()) {
            ((InterfaceC1672z) it.next()).mo6484d(menu);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m6390j(InterfaceC1672z interfaceC1672z) {
        this.f5457b.remove(interfaceC1672z);
        a aVar = (a) this.f5458c.remove(interfaceC1672z);
        if (aVar != null) {
            aVar.m6391a();
        }
        this.f5456a.run();
    }
}
