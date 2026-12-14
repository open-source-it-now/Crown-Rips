package p030C5;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: C5.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0318g extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: n */
    private static final Comparator f1232n = new a();

    /* JADX INFO: renamed from: a */
    Comparator f1233a;

    /* JADX INFO: renamed from: b */
    e f1234b;

    /* JADX INFO: renamed from: c */
    int f1235c;

    /* JADX INFO: renamed from: d */
    int f1236d;

    /* JADX INFO: renamed from: e */
    final e f1237e;

    /* JADX INFO: renamed from: f */
    private b f1238f;

    /* JADX INFO: renamed from: i */
    private c f1239i;

    /* JADX INFO: renamed from: C5.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* JADX INFO: renamed from: C5.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractSet {

        /* JADX INFO: renamed from: C5.g$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a extends d {
            a() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return m1215b();
            }
        }

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C0318g.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && C0318g.this.m1209d((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e eVarM1209d;
            if (!(obj instanceof Map.Entry) || (eVarM1209d = C0318g.this.m1209d((Map.Entry) obj)) == null) {
                return false;
            }
            C0318g.this.m1211g(eVarM1209d, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C0318g.this.f1235c;
        }
    }

    /* JADX INFO: renamed from: C5.g$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class c extends AbstractSet {

        /* JADX INFO: renamed from: C5.g$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a extends d {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public Object next() {
                return m1215b().f1253f;
            }
        }

        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C0318g.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C0318g.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return C0318g.this.m1212h(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C0318g.this.f1235c;
        }
    }

    /* JADX INFO: renamed from: C5.g$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private abstract class d implements Iterator {

        /* JADX INFO: renamed from: a */
        e f1244a;

        /* JADX INFO: renamed from: b */
        e f1245b = null;

        /* JADX INFO: renamed from: c */
        int f1246c;

        d() {
            this.f1244a = C0318g.this.f1237e.f1251d;
            this.f1246c = C0318g.this.f1236d;
        }

        /* JADX INFO: renamed from: b */
        final e m1215b() {
            e eVar = this.f1244a;
            C0318g c0318g = C0318g.this;
            if (eVar == c0318g.f1237e) {
                throw new NoSuchElementException();
            }
            if (c0318g.f1236d != this.f1246c) {
                throw new ConcurrentModificationException();
            }
            this.f1244a = eVar.f1251d;
            this.f1245b = eVar;
            return eVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f1244a != C0318g.this.f1237e;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e eVar = this.f1245b;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            C0318g.this.m1211g(eVar, true);
            this.f1245b = null;
            this.f1246c = C0318g.this.f1236d;
        }
    }

    public C0318g() {
        this(f1232n);
    }

    /* JADX INFO: renamed from: a */
    private boolean m1203a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    private void m1204f(e eVar, boolean z10) {
        while (eVar != null) {
            e eVar2 = eVar.f1249b;
            e eVar3 = eVar.f1250c;
            int i10 = eVar2 != null ? eVar2.f1255n : 0;
            int i11 = eVar3 != null ? eVar3.f1255n : 0;
            int i12 = i10 - i11;
            if (i12 == -2) {
                e eVar4 = eVar3.f1249b;
                e eVar5 = eVar3.f1250c;
                int i13 = (eVar4 != null ? eVar4.f1255n : 0) - (eVar5 != null ? eVar5.f1255n : 0);
                if (i13 == -1 || (i13 == 0 && !z10)) {
                    m1206j(eVar);
                } else {
                    m1207k(eVar3);
                    m1206j(eVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 2) {
                e eVar6 = eVar2.f1249b;
                e eVar7 = eVar2.f1250c;
                int i14 = (eVar6 != null ? eVar6.f1255n : 0) - (eVar7 != null ? eVar7.f1255n : 0);
                if (i14 == 1 || (i14 == 0 && !z10)) {
                    m1207k(eVar);
                } else {
                    m1206j(eVar2);
                    m1207k(eVar);
                }
                if (z10) {
                    return;
                }
            } else if (i12 == 0) {
                eVar.f1255n = i10 + 1;
                if (z10) {
                    return;
                }
            } else {
                eVar.f1255n = Math.max(i10, i11) + 1;
                if (!z10) {
                    return;
                }
            }
            eVar = eVar.f1248a;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m1205i(e eVar, e eVar2) {
        e eVar3 = eVar.f1248a;
        eVar.f1248a = null;
        if (eVar2 != null) {
            eVar2.f1248a = eVar3;
        }
        if (eVar3 == null) {
            this.f1234b = eVar2;
        } else if (eVar3.f1249b == eVar) {
            eVar3.f1249b = eVar2;
        } else {
            eVar3.f1250c = eVar2;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m1206j(e eVar) {
        e eVar2 = eVar.f1249b;
        e eVar3 = eVar.f1250c;
        e eVar4 = eVar3.f1249b;
        e eVar5 = eVar3.f1250c;
        eVar.f1250c = eVar4;
        if (eVar4 != null) {
            eVar4.f1248a = eVar;
        }
        m1205i(eVar, eVar3);
        eVar3.f1249b = eVar;
        eVar.f1248a = eVar3;
        int iMax = Math.max(eVar2 != null ? eVar2.f1255n : 0, eVar4 != null ? eVar4.f1255n : 0) + 1;
        eVar.f1255n = iMax;
        eVar3.f1255n = Math.max(iMax, eVar5 != null ? eVar5.f1255n : 0) + 1;
    }

    /* JADX INFO: renamed from: k */
    private void m1207k(e eVar) {
        e eVar2 = eVar.f1249b;
        e eVar3 = eVar.f1250c;
        e eVar4 = eVar2.f1249b;
        e eVar5 = eVar2.f1250c;
        eVar.f1249b = eVar5;
        if (eVar5 != null) {
            eVar5.f1248a = eVar;
        }
        m1205i(eVar, eVar2);
        eVar2.f1250c = eVar;
        eVar.f1248a = eVar2;
        int iMax = Math.max(eVar3 != null ? eVar3.f1255n : 0, eVar5 != null ? eVar5.f1255n : 0) + 1;
        eVar.f1255n = iMax;
        eVar2.f1255n = Math.max(iMax, eVar4 != null ? eVar4.f1255n : 0) + 1;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private Object writeReplace() {
        return new LinkedHashMap(this);
    }

    /* JADX INFO: renamed from: c */
    e m1208c(Object obj, boolean z10) {
        int iCompareTo;
        e eVar;
        Comparator comparator = this.f1233a;
        e eVar2 = this.f1234b;
        if (eVar2 != null) {
            Comparable comparable = comparator == f1232n ? (Comparable) obj : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(eVar2.f1253f) : comparator.compare(obj, eVar2.f1253f);
                if (iCompareTo == 0) {
                    return eVar2;
                }
                e eVar3 = iCompareTo < 0 ? eVar2.f1249b : eVar2.f1250c;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z10) {
            return null;
        }
        e eVar4 = this.f1237e;
        if (eVar2 != null) {
            eVar = new e(eVar2, obj, eVar4, eVar4.f1252e);
            if (iCompareTo < 0) {
                eVar2.f1249b = eVar;
            } else {
                eVar2.f1250c = eVar;
            }
            m1204f(eVar2, true);
        } else {
            if (comparator == f1232n && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName() + " is not Comparable");
            }
            eVar = new e(eVar2, obj, eVar4, eVar4.f1252e);
            this.f1234b = eVar;
        }
        this.f1235c++;
        this.f1236d++;
        return eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f1234b = null;
        this.f1235c = 0;
        this.f1236d++;
        e eVar = this.f1237e;
        eVar.f1252e = eVar;
        eVar.f1251d = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m1210e(obj) != null;
    }

    /* JADX INFO: renamed from: d */
    e m1209d(Map.Entry entry) {
        e eVarM1210e = m1210e(entry.getKey());
        if (eVarM1210e == null || !m1203a(eVarM1210e.f1254i, entry.getValue())) {
            return null;
        }
        return eVarM1210e;
    }

    /* JADX INFO: renamed from: e */
    e m1210e(Object obj) {
        if (obj != null) {
            try {
                return m1208c(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        b bVar = this.f1238f;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.f1238f = bVar2;
        return bVar2;
    }

    /* JADX INFO: renamed from: g */
    void m1211g(e eVar, boolean z10) {
        int i10;
        if (z10) {
            e eVar2 = eVar.f1252e;
            eVar2.f1251d = eVar.f1251d;
            eVar.f1251d.f1252e = eVar2;
        }
        e eVar3 = eVar.f1249b;
        e eVar4 = eVar.f1250c;
        e eVar5 = eVar.f1248a;
        int i11 = 0;
        if (eVar3 == null || eVar4 == null) {
            if (eVar3 != null) {
                m1205i(eVar, eVar3);
                eVar.f1249b = null;
            } else if (eVar4 != null) {
                m1205i(eVar, eVar4);
                eVar.f1250c = null;
            } else {
                m1205i(eVar, null);
            }
            m1204f(eVar5, false);
            this.f1235c--;
            this.f1236d++;
            return;
        }
        e eVarM1217b = eVar3.f1255n > eVar4.f1255n ? eVar3.m1217b() : eVar4.m1216a();
        m1211g(eVarM1217b, false);
        e eVar6 = eVar.f1249b;
        if (eVar6 != null) {
            i10 = eVar6.f1255n;
            eVarM1217b.f1249b = eVar6;
            eVar6.f1248a = eVarM1217b;
            eVar.f1249b = null;
        } else {
            i10 = 0;
        }
        e eVar7 = eVar.f1250c;
        if (eVar7 != null) {
            i11 = eVar7.f1255n;
            eVarM1217b.f1250c = eVar7;
            eVar7.f1248a = eVarM1217b;
            eVar.f1250c = null;
        }
        eVarM1217b.f1255n = Math.max(i10, i11) + 1;
        m1205i(eVar, eVarM1217b);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        e eVarM1210e = m1210e(obj);
        if (eVarM1210e != null) {
            return eVarM1210e.f1254i;
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    e m1212h(Object obj) {
        e eVarM1210e = m1210e(obj);
        if (eVarM1210e != null) {
            m1211g(eVarM1210e, true);
        }
        return eVarM1210e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        c cVar = this.f1239i;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f1239i = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        e eVarM1208c = m1208c(obj, true);
        Object obj3 = eVarM1208c.f1254i;
        eVarM1208c.f1254i = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        e eVarM1212h = m1212h(obj);
        if (eVarM1212h != null) {
            return eVarM1212h.f1254i;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f1235c;
    }

    public C0318g(Comparator comparator) {
        this.f1235c = 0;
        this.f1236d = 0;
        this.f1237e = new e();
        this.f1233a = comparator == null ? f1232n : comparator;
    }

    /* JADX INFO: renamed from: C5.g$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class e implements Map.Entry {

        /* JADX INFO: renamed from: a */
        e f1248a;

        /* JADX INFO: renamed from: b */
        e f1249b;

        /* JADX INFO: renamed from: c */
        e f1250c;

        /* JADX INFO: renamed from: d */
        e f1251d;

        /* JADX INFO: renamed from: e */
        e f1252e;

        /* JADX INFO: renamed from: f */
        final Object f1253f;

        /* JADX INFO: renamed from: i */
        Object f1254i;

        /* JADX INFO: renamed from: n */
        int f1255n;

        e() {
            this.f1253f = null;
            this.f1252e = this;
            this.f1251d = this;
        }

        /* JADX INFO: renamed from: a */
        public e m1216a() {
            e eVar = this.f1249b;
            while (true) {
                e eVar2 = eVar;
                e eVar3 = this;
                this = eVar2;
                if (this == null) {
                    return eVar3;
                }
                eVar = this.f1249b;
            }
        }

        /* JADX INFO: renamed from: b */
        public e m1217b() {
            e eVar = this.f1250c;
            while (true) {
                e eVar2 = eVar;
                e eVar3 = this;
                this = eVar2;
                if (this == null) {
                    return eVar3;
                }
                eVar = this.f1250c;
            }
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = this.f1253f;
                if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                    Object obj3 = this.f1254i;
                    if (obj3 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (obj3.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f1253f;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f1254i;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = this.f1253f;
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.f1254i;
            return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object obj2 = this.f1254i;
            this.f1254i = obj;
            return obj2;
        }

        public String toString() {
            return this.f1253f + "=" + this.f1254i;
        }

        e(e eVar, Object obj, e eVar2, e eVar3) {
            this.f1248a = eVar;
            this.f1253f = obj;
            this.f1255n = 1;
            this.f1251d = eVar2;
            this.f1252e = eVar3;
            eVar3.f1251d = this;
            eVar2.f1252e = this;
        }
    }
}
