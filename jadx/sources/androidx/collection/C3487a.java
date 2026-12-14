package androidx.collection;

import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p515q.AbstractC8655a;

/* JADX INFO: renamed from: androidx.collection.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3487a extends C3503q implements Map {

    /* JADX INFO: renamed from: d */
    a f12993d;

    /* JADX INFO: renamed from: e */
    c f12994e;

    /* JADX INFO: renamed from: f */
    e f12995f;

    /* JADX INFO: renamed from: androidx.collection.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class a extends AbstractSet {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return C3487a.this.new d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C3487a.this.size();
        }
    }

    /* JADX INFO: renamed from: androidx.collection.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class b extends AbstractC3491e {
        b() {
            super(C3487a.this.size());
        }

        @Override // androidx.collection.AbstractC3491e
        /* JADX INFO: renamed from: d */
        protected Object mo14123d(int i10) {
            return C3487a.this.m14196g(i10);
        }

        @Override // androidx.collection.AbstractC3491e
        /* JADX INFO: renamed from: e */
        protected void mo14124e(int i10) {
            C3487a.this.m14198i(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.collection.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class d implements Iterator, Map.Entry {

        /* JADX INFO: renamed from: a */
        int f12999a;

        /* JADX INFO: renamed from: b */
        int f13000b = -1;

        /* JADX INFO: renamed from: c */
        boolean f13001c;

        d() {
            this.f12999a = C3487a.this.size() - 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f13000b++;
            this.f13001c = true;
            return this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f13001c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return AbstractC8655a.m37220c(entry.getKey(), C3487a.this.m14196g(this.f13000b)) && AbstractC8655a.m37220c(entry.getValue(), C3487a.this.m14200k(this.f13000b));
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            if (this.f13001c) {
                return C3487a.this.m14196g(this.f13000b);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            if (this.f13001c) {
                return C3487a.this.m14200k(this.f13000b);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f13000b < this.f12999a;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.f13001c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            Object objM14196g = C3487a.this.m14196g(this.f13000b);
            Object objM14200k = C3487a.this.m14200k(this.f13000b);
            return (objM14196g == null ? 0 : objM14196g.hashCode()) ^ (objM14200k != null ? objM14200k.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f13001c) {
                throw new IllegalStateException();
            }
            C3487a.this.m14198i(this.f13000b);
            this.f13000b--;
            this.f12999a--;
            this.f13001c = false;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (this.f13001c) {
                return C3487a.this.m14199j(this.f13000b, obj);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* JADX INFO: renamed from: androidx.collection.a$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class f extends AbstractC3491e {
        f() {
            super(C3487a.this.size());
        }

        @Override // androidx.collection.AbstractC3491e
        /* JADX INFO: renamed from: d */
        protected Object mo14123d(int i10) {
            return C3487a.this.m14200k(i10);
        }

        @Override // androidx.collection.AbstractC3491e
        /* JADX INFO: renamed from: e */
        protected void mo14124e(int i10) {
            C3487a.this.m14198i(i10);
        }
    }

    public C3487a() {
    }

    /* JADX INFO: renamed from: m */
    static boolean m14119m(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size() && set.containsAll(set2)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // androidx.collection.C3503q, java.util.Map
    public boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    @Override // androidx.collection.C3503q, java.util.Map
    public boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // java.util.Map
    public Set entrySet() {
        a aVar = this.f12993d;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        this.f12993d = aVar2;
        return aVar2;
    }

    @Override // androidx.collection.C3503q, java.util.Map
    public Object get(Object obj) {
        return super.get(obj);
    }

    @Override // java.util.Map
    public Set keySet() {
        c cVar = this.f12994e;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f12994e = cVar2;
        return cVar2;
    }

    /* JADX INFO: renamed from: l */
    public boolean m14120l(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public boolean m14121n(Collection collection) {
        int size = size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return size != size();
    }

    /* JADX INFO: renamed from: o */
    public boolean m14122o(Collection collection) {
        int size = size();
        for (int size2 = size() - 1; size2 >= 0; size2--) {
            if (!collection.contains(m14196g(size2))) {
                m14198i(size2);
            }
        }
        return size != size();
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        m14194c(size() + map.size());
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.collection.C3503q, java.util.Map
    public Object remove(Object obj) {
        return super.remove(obj);
    }

    @Override // java.util.Map
    public Collection values() {
        e eVar = this.f12995f;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e();
        this.f12995f = eVar2;
        return eVar2;
    }

    public C3487a(int i10) {
        super(i10);
    }

    /* JADX INFO: renamed from: androidx.collection.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class c implements Set {
        c() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            C3487a.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return C3487a.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection collection) {
            return C3487a.this.m14120l(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return C3487a.m14119m(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int size = C3487a.this.size() - 1; size >= 0; size--) {
                Object objM14196g = C3487a.this.m14196g(size);
                iHashCode += objM14196g == null ? 0 : objM14196g.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return C3487a.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return C3487a.this.new b();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iM14195e = C3487a.this.m14195e(obj);
            if (iM14195e < 0) {
                return false;
            }
            C3487a.this.m14198i(iM14195e);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection collection) {
            return C3487a.this.m14121n(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection collection) {
            return C3487a.this.m14122o(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return C3487a.this.size();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            int size = C3487a.this.size();
            Object[] objArr = new Object[size];
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = C3487a.this.m14196g(i10);
            }
            return objArr;
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            int size = size();
            if (objArr.length < size) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
            }
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = C3487a.this.m14196g(i10);
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return objArr;
        }
    }

    /* JADX INFO: renamed from: androidx.collection.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class e implements Collection {
        e() {
        }

        @Override // java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            C3487a.this.clear();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return C3487a.this.m14193a(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return C3487a.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return C3487a.this.new f();
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int iM14193a = C3487a.this.m14193a(obj);
            if (iM14193a < 0) {
                return false;
            }
            C3487a.this.m14198i(iM14193a);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection collection) {
            int size = C3487a.this.size();
            int i10 = 0;
            boolean z10 = false;
            while (i10 < size) {
                if (collection.contains(C3487a.this.m14200k(i10))) {
                    C3487a.this.m14198i(i10);
                    i10--;
                    size--;
                    z10 = true;
                }
                i10++;
            }
            return z10;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection collection) {
            int size = C3487a.this.size();
            int i10 = 0;
            boolean z10 = false;
            while (i10 < size) {
                if (!collection.contains(C3487a.this.m14200k(i10))) {
                    C3487a.this.m14198i(i10);
                    i10--;
                    size--;
                    z10 = true;
                }
                i10++;
            }
            return z10;
        }

        @Override // java.util.Collection
        public int size() {
            return C3487a.this.size();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            int size = C3487a.this.size();
            Object[] objArr = new Object[size];
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = C3487a.this.m14200k(i10);
            }
            return objArr;
        }

        @Override // java.util.Collection
        public Object[] toArray(Object[] objArr) {
            int size = size();
            if (objArr.length < size) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
            }
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = C3487a.this.m14200k(i10);
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return objArr;
        }
    }

    public C3487a(C3503q c3503q) {
        super(c3503q);
    }
}
