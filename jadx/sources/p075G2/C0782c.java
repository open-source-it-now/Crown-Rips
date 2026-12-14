package p075G2;

import android.net.Uri;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p014B1.InterfaceC0123d;
import p098I1.AbstractC0922i;
import p123K2.InterfaceC1198n;
import p146M1.AbstractC1460a;

/* JADX INFO: renamed from: G2.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0782c {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0123d f2557a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1198n f2558b;

    /* JADX INFO: renamed from: d */
    private final LinkedHashSet f2560d = new LinkedHashSet();

    /* JADX INFO: renamed from: c */
    private final InterfaceC1198n.b f2559c = new a();

    /* JADX INFO: renamed from: G2.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC1198n.b {
        a() {
        }

        @Override // p123K2.InterfaceC1198n.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3120a(InterfaceC0123d interfaceC0123d, boolean z10) {
            C0782c.this.m3119f(interfaceC0123d, z10);
        }
    }

    /* JADX INFO: renamed from: G2.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b implements InterfaceC0123d {

        /* JADX INFO: renamed from: a */
        private final InterfaceC0123d f2562a;

        /* JADX INFO: renamed from: b */
        private final int f2563b;

        public b(InterfaceC0123d interfaceC0123d, int i10) {
            this.f2562a = interfaceC0123d;
            this.f2563b = i10;
        }

        @Override // p014B1.InterfaceC0123d
        /* JADX INFO: renamed from: a */
        public boolean mo514a(Uri uri) {
            return this.f2562a.mo514a(uri);
        }

        @Override // p014B1.InterfaceC0123d
        /* JADX INFO: renamed from: b */
        public boolean mo515b() {
            return false;
        }

        @Override // p014B1.InterfaceC0123d
        /* JADX INFO: renamed from: c */
        public String mo516c() {
            return null;
        }

        @Override // p014B1.InterfaceC0123d
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f2563b == bVar.f2563b && this.f2562a.equals(bVar.f2562a)) {
                    return true;
                }
            }
            return false;
        }

        @Override // p014B1.InterfaceC0123d
        public int hashCode() {
            return (this.f2562a.hashCode() * 1013) + this.f2563b;
        }

        public String toString() {
            return AbstractC0922i.m3490b(this).m3494b("imageCacheKey", this.f2562a).m3493a("frameIndex", this.f2563b).toString();
        }
    }

    public C0782c(InterfaceC0123d interfaceC0123d, InterfaceC1198n interfaceC1198n) {
        this.f2557a = interfaceC0123d;
        this.f2558b = interfaceC1198n;
    }

    /* JADX INFO: renamed from: e */
    private b m3113e(int i10) {
        return new b(this.f2557a, i10);
    }

    /* JADX INFO: renamed from: g */
    private synchronized InterfaceC0123d m3114g() {
        InterfaceC0123d interfaceC0123d;
        Iterator it = this.f2560d.iterator();
        if (it.hasNext()) {
            interfaceC0123d = (InterfaceC0123d) it.next();
            it.remove();
        } else {
            interfaceC0123d = null;
        }
        return interfaceC0123d;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC1460a m3115a(int i10, AbstractC1460a abstractC1460a) {
        return this.f2558b.mo4478f(m3113e(i10), abstractC1460a, this.f2559c);
    }

    /* JADX INFO: renamed from: b */
    public boolean m3116b(int i10) {
        return this.f2558b.contains(m3113e(i10));
    }

    /* JADX INFO: renamed from: c */
    public AbstractC1460a m3117c(int i10) {
        return this.f2558b.get(m3113e(i10));
    }

    /* JADX INFO: renamed from: d */
    public AbstractC1460a m3118d() {
        AbstractC1460a abstractC1460aMo4477d;
        do {
            InterfaceC0123d interfaceC0123dM3114g = m3114g();
            if (interfaceC0123dM3114g == null) {
                return null;
            }
            abstractC1460aMo4477d = this.f2558b.mo4477d(interfaceC0123dM3114g);
        } while (abstractC1460aMo4477d == null);
        return abstractC1460aMo4477d;
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m3119f(InterfaceC0123d interfaceC0123d, boolean z10) {
        try {
            if (z10) {
                this.f2560d.add(interfaceC0123d);
            } else {
                this.f2560d.remove(interfaceC0123d);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
