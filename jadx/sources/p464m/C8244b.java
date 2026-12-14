package p464m;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: m.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8244b implements Iterable {

    /* JADX INFO: renamed from: a */
    c f31197a;

    /* JADX INFO: renamed from: b */
    private c f31198b;

    /* JADX INFO: renamed from: c */
    private final WeakHashMap f31199c = new WeakHashMap();

    /* JADX INFO: renamed from: d */
    private int f31200d = 0;

    /* JADX INFO: renamed from: m.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends e {
        a(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // p464m.C8244b.e
        /* JADX INFO: renamed from: c */
        c mo35294c(c cVar) {
            return cVar.f31204d;
        }

        @Override // p464m.C8244b.e
        /* JADX INFO: renamed from: d */
        c mo35295d(c cVar) {
            return cVar.f31203c;
        }
    }

    /* JADX INFO: renamed from: m.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b extends e {
        b(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // p464m.C8244b.e
        /* JADX INFO: renamed from: c */
        c mo35294c(c cVar) {
            return cVar.f31203c;
        }

        @Override // p464m.C8244b.e
        /* JADX INFO: renamed from: d */
        c mo35295d(c cVar) {
            return cVar.f31204d;
        }
    }

    /* JADX INFO: renamed from: m.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c implements Map.Entry {

        /* JADX INFO: renamed from: a */
        final Object f31201a;

        /* JADX INFO: renamed from: b */
        final Object f31202b;

        /* JADX INFO: renamed from: c */
        c f31203c;

        /* JADX INFO: renamed from: d */
        c f31204d;

        c(Object obj, Object obj2) {
            this.f31201a = obj;
            this.f31202b = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f31201a.equals(cVar.f31201a) && this.f31202b.equals(cVar.f31202b);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f31201a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f31202b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f31202b.hashCode() ^ this.f31201a.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f31201a + "=" + this.f31202b;
        }
    }

    /* JADX INFO: renamed from: m.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public class d extends f implements Iterator {

        /* JADX INFO: renamed from: a */
        private c f31205a;

        /* JADX INFO: renamed from: b */
        private boolean f31206b = true;

        d() {
        }

        @Override // p464m.C8244b.f
        /* JADX INFO: renamed from: b */
        void mo35296b(c cVar) {
            c cVar2 = this.f31205a;
            if (cVar == cVar2) {
                c cVar3 = cVar2.f31204d;
                this.f31205a = cVar3;
                this.f31206b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (this.f31206b) {
                this.f31206b = false;
                this.f31205a = C8244b.this.f31197a;
            } else {
                c cVar = this.f31205a;
                this.f31205a = cVar != null ? cVar.f31203c : null;
            }
            return this.f31205a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f31206b) {
                return C8244b.this.f31197a != null;
            }
            c cVar = this.f31205a;
            return (cVar == null || cVar.f31203c == null) ? false : true;
        }
    }

    /* JADX INFO: renamed from: m.b$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class e extends f implements Iterator {

        /* JADX INFO: renamed from: a */
        c f31208a;

        /* JADX INFO: renamed from: b */
        c f31209b;

        e(c cVar, c cVar2) {
            this.f31208a = cVar2;
            this.f31209b = cVar;
        }

        /* JADX INFO: renamed from: f */
        private c m35298f() {
            c cVar = this.f31209b;
            c cVar2 = this.f31208a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return mo35295d(cVar);
        }

        @Override // p464m.C8244b.f
        /* JADX INFO: renamed from: b */
        public void mo35296b(c cVar) {
            if (this.f31208a == cVar && cVar == this.f31209b) {
                this.f31209b = null;
                this.f31208a = null;
            }
            c cVar2 = this.f31208a;
            if (cVar2 == cVar) {
                this.f31208a = mo35294c(cVar2);
            }
            if (this.f31209b == cVar) {
                this.f31209b = m35298f();
            }
        }

        /* JADX INFO: renamed from: c */
        abstract c mo35294c(c cVar);

        /* JADX INFO: renamed from: d */
        abstract c mo35295d(c cVar);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar = this.f31209b;
            this.f31209b = m35298f();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f31209b != null;
        }
    }

    /* JADX INFO: renamed from: m.b$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class f {
        /* JADX INFO: renamed from: b */
        abstract void mo35296b(c cVar);
    }

    /* JADX INFO: renamed from: a */
    public Map.Entry m35290a() {
        return this.f31197a;
    }

    /* JADX INFO: renamed from: b */
    protected c mo35286b(Object obj) {
        c cVar = this.f31197a;
        while (cVar != null && !cVar.f31201a.equals(obj)) {
            cVar = cVar.f31203c;
        }
        return cVar;
    }

    /* JADX INFO: renamed from: d */
    public d m35291d() {
        d dVar = new d();
        this.f31199c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Iterator descendingIterator() {
        b bVar = new b(this.f31198b, this.f31197a);
        this.f31199c.put(bVar, Boolean.FALSE);
        return bVar;
    }

    /* JADX INFO: renamed from: e */
    public Map.Entry m35292e() {
        return this.f31198b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8244b)) {
            return false;
        }
        C8244b c8244b = (C8244b) obj;
        if (size() != c8244b.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = c8244b.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    c m35293f(Object obj, Object obj2) {
        c cVar = new c(obj, obj2);
        this.f31200d++;
        c cVar2 = this.f31198b;
        if (cVar2 == null) {
            this.f31197a = cVar;
            this.f31198b = cVar;
            return cVar;
        }
        cVar2.f31203c = cVar;
        cVar.f31204d = cVar2;
        this.f31198b = cVar;
        return cVar;
    }

    /* JADX INFO: renamed from: g */
    public Object mo35287g(Object obj, Object obj2) {
        c cVarMo35286b = mo35286b(obj);
        if (cVarMo35286b != null) {
            return cVarMo35286b.f31202b;
        }
        m35293f(obj, obj2);
        return null;
    }

    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((Map.Entry) it.next()).hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public Object mo35288i(Object obj) {
        c cVarMo35286b = mo35286b(obj);
        if (cVarMo35286b == null) {
            return null;
        }
        this.f31200d--;
        if (!this.f31199c.isEmpty()) {
            Iterator it = this.f31199c.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).mo35296b(cVarMo35286b);
            }
        }
        c cVar = cVarMo35286b.f31204d;
        if (cVar != null) {
            cVar.f31203c = cVarMo35286b.f31203c;
        } else {
            this.f31197a = cVarMo35286b.f31203c;
        }
        c cVar2 = cVarMo35286b.f31203c;
        if (cVar2 != null) {
            cVar2.f31204d = cVar;
        } else {
            this.f31198b = cVar;
        }
        cVarMo35286b.f31203c = null;
        cVarMo35286b.f31204d = null;
        return cVarMo35286b.f31202b;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.f31197a, this.f31198b);
        this.f31199c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public int size() {
        return this.f31200d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb2.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
