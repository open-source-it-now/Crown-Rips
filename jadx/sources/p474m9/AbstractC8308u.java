package p474m9;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: m9.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC8308u extends AbstractMap {

    /* JADX INFO: renamed from: a */
    private final int f31455a;

    /* JADX INFO: renamed from: b */
    private List f31456b;

    /* JADX INFO: renamed from: c */
    private Map f31457c;

    /* JADX INFO: renamed from: d */
    private boolean f31458d;

    /* JADX INFO: renamed from: e */
    private volatile e f31459e;

    /* JADX INFO: renamed from: m9.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8308u {
        a(int i10) {
            super(i10, null);
        }

        @Override // p474m9.AbstractC8308u
        /* JADX INFO: renamed from: n */
        public void mo35782n() {
            if (!m35781m()) {
                for (int i10 = 0; i10 < m35779j(); i10++) {
                    Map.Entry entryM35778i = m35778i(i10);
                    if (((C8295h.b) entryM35778i.getKey()).mo35689g()) {
                        entryM35778i.setValue(Collections.unmodifiableList((List) entryM35778i.getValue()));
                    }
                }
                for (Map.Entry entry : m35780k()) {
                    if (((C8295h.b) entry.getKey()).mo35689g()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.mo35782n();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.m35783p((C8295h.b) obj, obj2);
        }
    }

    /* JADX INFO: renamed from: m9.u$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b {

        /* JADX INFO: renamed from: a */
        private static final Iterator f31460a = new a();

        /* JADX INFO: renamed from: b */
        private static final Iterable f31461b = new C9627b();

        /* JADX INFO: renamed from: m9.u$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a implements Iterator {
            a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: renamed from: m9.u$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class C9627b implements Iterable {
            C9627b() {
            }

            @Override // java.lang.Iterable
            public Iterator iterator() {
                return b.f31460a;
            }
        }

        /* JADX INFO: renamed from: b */
        static Iterable m35785b() {
            return f31461b;
        }
    }

    /* JADX INFO: renamed from: m9.u$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class c implements Comparable, Map.Entry {

        /* JADX INFO: renamed from: a */
        private final Comparable f31462a;

        /* JADX INFO: renamed from: b */
        private Object f31463b;

        c(AbstractC8308u abstractC8308u, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        /* JADX INFO: renamed from: b */
        private boolean m35786b(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return getKey().compareTo(cVar.getKey());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Comparable getKey() {
            return this.f31462a;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return m35786b(this.f31462a, entry.getKey()) && m35786b(this.f31463b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f31463b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f31462a;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f31463b;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            AbstractC8308u.this.m35773g();
            Object obj2 = this.f31463b;
            this.f31463b = obj;
            return obj2;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f31462a);
            String strValueOf2 = String.valueOf(this.f31463b);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
            sb2.append(strValueOf);
            sb2.append("=");
            sb2.append(strValueOf2);
            return sb2.toString();
        }

        c(Comparable comparable, Object obj) {
            this.f31462a = comparable;
            this.f31463b = obj;
        }
    }

    /* JADX INFO: renamed from: m9.u$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class e extends AbstractSet {
        private e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            AbstractC8308u.this.m35783p((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            AbstractC8308u.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = AbstractC8308u.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new d(AbstractC8308u.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            AbstractC8308u.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return AbstractC8308u.this.size();
        }

        /* synthetic */ e(AbstractC8308u abstractC8308u, a aVar) {
            this();
        }
    }

    /* synthetic */ AbstractC8308u(int i10, a aVar) {
        this(i10);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    private int m35772f(Comparable comparable) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f31456b.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = comparable.compareTo(((c) this.f31456b.get(i12)).getKey());
                if (iCompareTo < 0) {
                    i13 = i12 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i12;
                    }
                    i10 = i12 + 1;
                }
            }
            i11 = i10 + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((c) this.f31456b.get(i13)).getKey());
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = comparable.compareTo(((c) this.f31456b.get(i12)).getKey());
                    if (iCompareTo < 0) {
                        i13 = i12 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i12;
                        }
                        i10 = i12 + 1;
                    }
                }
                i11 = i10 + 1;
            }
        }
        return -i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m35773g() {
        if (this.f31458d) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: h */
    private void m35774h() {
        m35773g();
        if (!this.f31456b.isEmpty() || (this.f31456b instanceof ArrayList)) {
            return;
        }
        this.f31456b = new ArrayList(this.f31455a);
    }

    /* JADX INFO: renamed from: l */
    private SortedMap m35775l() {
        m35773g();
        if (this.f31457c.isEmpty() && !(this.f31457c instanceof TreeMap)) {
            this.f31457c = new TreeMap();
        }
        return (SortedMap) this.f31457c;
    }

    /* JADX INFO: renamed from: o */
    static AbstractC8308u m35776o(int i10) {
        return new a(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public Object m35777q(int i10) {
        m35773g();
        Object value = ((c) this.f31456b.remove(i10)).getValue();
        if (!this.f31457c.isEmpty()) {
            Iterator it = m35775l().entrySet().iterator();
            this.f31456b.add(new c(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m35773g();
        if (!this.f31456b.isEmpty()) {
            this.f31456b.clear();
        }
        if (this.f31457c.isEmpty()) {
            return;
        }
        this.f31457c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m35772f(comparable) >= 0 || this.f31457c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f31459e == null) {
            this.f31459e = new e(this, null);
        }
        return this.f31459e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM35772f = m35772f(comparable);
        return iM35772f >= 0 ? ((c) this.f31456b.get(iM35772f)).getValue() : this.f31457c.get(comparable);
    }

    /* JADX INFO: renamed from: i */
    public Map.Entry m35778i(int i10) {
        return (Map.Entry) this.f31456b.get(i10);
    }

    /* JADX INFO: renamed from: j */
    public int m35779j() {
        return this.f31456b.size();
    }

    /* JADX INFO: renamed from: k */
    public Iterable m35780k() {
        return this.f31457c.isEmpty() ? b.m35785b() : this.f31457c.entrySet();
    }

    /* JADX INFO: renamed from: m */
    public boolean m35781m() {
        return this.f31458d;
    }

    /* JADX INFO: renamed from: n */
    public void mo35782n() {
        if (this.f31458d) {
            return;
        }
        this.f31457c = this.f31457c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f31457c);
        this.f31458d = true;
    }

    /* JADX INFO: renamed from: p */
    public Object m35783p(Comparable comparable, Object obj) {
        m35773g();
        int iM35772f = m35772f(comparable);
        if (iM35772f >= 0) {
            return ((c) this.f31456b.get(iM35772f)).setValue(obj);
        }
        m35774h();
        int i10 = -(iM35772f + 1);
        if (i10 >= this.f31455a) {
            return m35775l().put(comparable, obj);
        }
        int size = this.f31456b.size();
        int i11 = this.f31455a;
        if (size == i11) {
            c cVar = (c) this.f31456b.remove(i11 - 1);
            m35775l().put(cVar.getKey(), cVar.getValue());
        }
        this.f31456b.add(i10, new c(comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        m35773g();
        Comparable comparable = (Comparable) obj;
        int iM35772f = m35772f(comparable);
        if (iM35772f >= 0) {
            return m35777q(iM35772f);
        }
        if (this.f31457c.isEmpty()) {
            return null;
        }
        return this.f31457c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f31456b.size() + this.f31457c.size();
    }

    /* JADX INFO: renamed from: m9.u$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class d implements Iterator {

        /* JADX INFO: renamed from: a */
        private int f31465a;

        /* JADX INFO: renamed from: b */
        private boolean f31466b;

        /* JADX INFO: renamed from: c */
        private Iterator f31467c;

        private d() {
            this.f31465a = -1;
        }

        /* JADX INFO: renamed from: b */
        private Iterator m35789b() {
            if (this.f31467c == null) {
                this.f31467c = AbstractC8308u.this.f31457c.entrySet().iterator();
            }
            return this.f31467c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.f31466b = true;
            int i10 = this.f31465a + 1;
            this.f31465a = i10;
            return i10 < AbstractC8308u.this.f31456b.size() ? (Map.Entry) AbstractC8308u.this.f31456b.get(this.f31465a) : (Map.Entry) m35789b().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f31465a + 1 < AbstractC8308u.this.f31456b.size() || m35789b().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f31466b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f31466b = false;
            AbstractC8308u.this.m35773g();
            if (this.f31465a >= AbstractC8308u.this.f31456b.size()) {
                m35789b().remove();
                return;
            }
            AbstractC8308u abstractC8308u = AbstractC8308u.this;
            int i10 = this.f31465a;
            this.f31465a = i10 - 1;
            abstractC8308u.m35777q(i10);
        }

        /* synthetic */ d(AbstractC8308u abstractC8308u, a aVar) {
            this();
        }
    }

    private AbstractC8308u(int i10) {
        this.f31455a = i10;
        this.f31456b = Collections.EMPTY_LIST;
        this.f31457c = Collections.EMPTY_MAP;
    }
}
