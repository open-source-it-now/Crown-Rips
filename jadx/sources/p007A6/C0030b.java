package p007A6;

import android.support.v4.media.session.AbstractC3267b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p043D6.InterfaceC0447d;
import p043D6.InterfaceC0454k;
import p043D6.InterfaceC0455l;
import p259V6.C2676d;

/* JADX INFO: renamed from: A6.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0030b {

    /* JADX INFO: renamed from: a */
    private final Map f228a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Map f229b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final List f230c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private volatile boolean f231d = false;

    /* JADX INFO: renamed from: e */
    private WeakReference f232e = new WeakReference(null);

    public C0030b(Collection collection, Collection collection2) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            m117e((InterfaceC0447d) it.next());
        }
        Iterator it2 = collection2.iterator();
        while (it2.hasNext()) {
            AbstractC3267b.m12643a(it2.next());
            m118f(null);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m113a() {
        if (!this.f231d) {
            m115c();
            this.f231d = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public Object m114b(Class cls) {
        return this.f228a.get(cls);
    }

    /* JADX INFO: renamed from: c */
    public void m115c() {
        ArrayList arrayList = new ArrayList(this.f228a.values());
        Iterator it = this.f230c.iterator();
        while (it.hasNext()) {
            InterfaceC0454k interfaceC0454k = (InterfaceC0454k) ((WeakReference) it.next()).get();
            if (interfaceC0454k != null) {
                arrayList.add(interfaceC0454k);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((InterfaceC0454k) it2.next()).mo1738h(this);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m116d() {
        ArrayList arrayList = new ArrayList(this.f228a.values());
        Iterator it = this.f230c.iterator();
        while (it.hasNext()) {
            InterfaceC0454k interfaceC0454k = (InterfaceC0454k) ((WeakReference) it.next()).get();
            if (interfaceC0454k != null) {
                arrayList.add(interfaceC0454k);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((InterfaceC0454k) it2.next()).onDestroy();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m117e(InterfaceC0447d interfaceC0447d) {
        Iterator it = interfaceC0447d.mo1713c().iterator();
        while (it.hasNext()) {
            this.f228a.put((Class) it.next(), interfaceC0447d);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m118f(InterfaceC0455l interfaceC0455l) {
        this.f229b.put(interfaceC0455l.getName(), interfaceC0455l);
    }

    /* JADX INFO: renamed from: g */
    public void m119g(C2676d c2676d) {
        this.f232e = new WeakReference(c2676d);
    }
}
