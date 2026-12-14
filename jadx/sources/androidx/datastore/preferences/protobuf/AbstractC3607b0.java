package androidx.datastore.preferences.protobuf;

import android.support.v4.media.session.AbstractC3267b;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3607b0 extends AbstractMap {

    /* JADX INFO: renamed from: a */
    private List f14135a;

    /* JADX INFO: renamed from: b */
    private Map f14136b;

    /* JADX INFO: renamed from: c */
    private boolean f14137c;

    /* JADX INFO: renamed from: d */
    private volatile f f14138d;

    /* JADX INFO: renamed from: e */
    private Map f14139e;

    /* JADX INFO: renamed from: f */
    private volatile c f14140f;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC3607b0 {
        a() {
            super(null);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.m15060s((Comparable) obj, obj2);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3607b0
        /* JADX INFO: renamed from: q */
        public void mo15059q() {
            if (!m15058p()) {
                if (m15055l() > 0) {
                    AbstractC3267b.m12643a(m15054k(0).getKey());
                    throw null;
                }
                Iterator it = m15057n().iterator();
                if (it.hasNext()) {
                    AbstractC3267b.m12643a(((Map.Entry) it.next()).getKey());
                    throw null;
                }
            }
            super.mo15059q();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class c extends f {
        private c() {
            super(AbstractC3607b0.this, null);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3607b0.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new b(AbstractC3607b0.this, null);
        }

        /* synthetic */ c(AbstractC3607b0 abstractC3607b0, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class d implements Map.Entry, Comparable {

        /* JADX INFO: renamed from: a */
        private final Comparable f14145a;

        /* JADX INFO: renamed from: b */
        private Object f14146b;

        d(AbstractC3607b0 abstractC3607b0, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        /* JADX INFO: renamed from: b */
        private boolean m15063b(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return getKey().compareTo(dVar.getKey());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Comparable getKey() {
            return this.f14145a;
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
            return m15063b(this.f14145a, entry.getKey()) && m15063b(this.f14146b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f14146b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f14145a;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f14146b;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            AbstractC3607b0.this.m15048h();
            Object obj2 = this.f14146b;
            this.f14146b = obj;
            return obj2;
        }

        public String toString() {
            return this.f14145a + "=" + this.f14146b;
        }

        d(Comparable comparable, Object obj) {
            this.f14145a = comparable;
            this.f14146b = obj;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class f extends AbstractSet {
        private f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            AbstractC3607b0.this.m15060s((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            AbstractC3607b0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = AbstractC3607b0.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new e(AbstractC3607b0.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            AbstractC3607b0.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return AbstractC3607b0.this.size();
        }

        /* synthetic */ f(AbstractC3607b0 abstractC3607b0, a aVar) {
            this();
        }
    }

    /* synthetic */ AbstractC3607b0(a aVar) {
        this();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    private int m15047g(Comparable comparable) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f14135a.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = comparable.compareTo(((d) this.f14135a.get(i12)).getKey());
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
            int iCompareTo2 = comparable.compareTo(((d) this.f14135a.get(i13)).getKey());
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = comparable.compareTo(((d) this.f14135a.get(i12)).getKey());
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
    /* JADX INFO: renamed from: h */
    public void m15048h() {
        if (this.f14137c) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: j */
    private void m15049j() {
        m15048h();
        if (!this.f14135a.isEmpty() || (this.f14135a instanceof ArrayList)) {
            return;
        }
        this.f14135a = new ArrayList(16);
    }

    /* JADX INFO: renamed from: o */
    private SortedMap m15050o() {
        m15048h();
        if (this.f14136b.isEmpty() && !(this.f14136b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f14136b = treeMap;
            this.f14139e = treeMap.descendingMap();
        }
        return (SortedMap) this.f14136b;
    }

    /* JADX INFO: renamed from: r */
    static AbstractC3607b0 m15051r() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public Object m15052t(int i10) {
        m15048h();
        Object value = ((d) this.f14135a.remove(i10)).getValue();
        if (!this.f14136b.isEmpty()) {
            Iterator it = m15050o().entrySet().iterator();
            this.f14135a.add(new d(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m15048h();
        if (!this.f14135a.isEmpty()) {
            this.f14135a.clear();
        }
        if (this.f14136b.isEmpty()) {
            return;
        }
        this.f14136b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m15047g(comparable) >= 0 || this.f14136b.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f14138d == null) {
            this.f14138d = new f(this, null);
        }
        return this.f14138d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC3607b0)) {
            return super.equals(obj);
        }
        AbstractC3607b0 abstractC3607b0 = (AbstractC3607b0) obj;
        int size = size();
        if (size != abstractC3607b0.size()) {
            return false;
        }
        int iM15055l = m15055l();
        if (iM15055l != abstractC3607b0.m15055l()) {
            return entrySet().equals(abstractC3607b0.entrySet());
        }
        for (int i10 = 0; i10 < iM15055l; i10++) {
            if (!m15054k(i10).equals(abstractC3607b0.m15054k(i10))) {
                return false;
            }
        }
        if (iM15055l != size) {
            return this.f14136b.equals(abstractC3607b0.f14136b);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM15047g = m15047g(comparable);
        return iM15047g >= 0 ? ((d) this.f14135a.get(iM15047g)).getValue() : this.f14136b.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iM15055l = m15055l();
        int iHashCode = 0;
        for (int i10 = 0; i10 < iM15055l; i10++) {
            iHashCode += ((d) this.f14135a.get(i10)).hashCode();
        }
        return m15056m() > 0 ? iHashCode + this.f14136b.hashCode() : iHashCode;
    }

    /* JADX INFO: renamed from: i */
    Set m15053i() {
        if (this.f14140f == null) {
            this.f14140f = new c(this, null);
        }
        return this.f14140f;
    }

    /* JADX INFO: renamed from: k */
    public Map.Entry m15054k(int i10) {
        return (Map.Entry) this.f14135a.get(i10);
    }

    /* JADX INFO: renamed from: l */
    public int m15055l() {
        return this.f14135a.size();
    }

    /* JADX INFO: renamed from: m */
    public int m15056m() {
        return this.f14136b.size();
    }

    /* JADX INFO: renamed from: n */
    public Iterable m15057n() {
        return this.f14136b.isEmpty() ? Collections.EMPTY_SET : this.f14136b.entrySet();
    }

    /* JADX INFO: renamed from: p */
    public boolean m15058p() {
        return this.f14137c;
    }

    /* JADX INFO: renamed from: q */
    public void mo15059q() {
        if (this.f14137c) {
            return;
        }
        this.f14136b = this.f14136b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f14136b);
        this.f14139e = this.f14139e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f14139e);
        this.f14137c = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        m15048h();
        Comparable comparable = (Comparable) obj;
        int iM15047g = m15047g(comparable);
        if (iM15047g >= 0) {
            return m15052t(iM15047g);
        }
        if (this.f14136b.isEmpty()) {
            return null;
        }
        return this.f14136b.remove(comparable);
    }

    /* JADX INFO: renamed from: s */
    public Object m15060s(Comparable comparable, Object obj) {
        m15048h();
        int iM15047g = m15047g(comparable);
        if (iM15047g >= 0) {
            return ((d) this.f14135a.get(iM15047g)).setValue(obj);
        }
        m15049j();
        int i10 = -(iM15047g + 1);
        if (i10 >= 16) {
            return m15050o().put(comparable, obj);
        }
        if (this.f14135a.size() == 16) {
            d dVar = (d) this.f14135a.remove(15);
            m15050o().put(dVar.getKey(), dVar.getValue());
        }
        this.f14135a.add(i10, new d(comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f14135a.size() + this.f14136b.size();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class b implements Iterator {

        /* JADX INFO: renamed from: a */
        private int f14141a;

        /* JADX INFO: renamed from: b */
        private Iterator f14142b;

        private b() {
            this.f14141a = AbstractC3607b0.this.f14135a.size();
        }

        /* JADX INFO: renamed from: b */
        private Iterator m15061b() {
            if (this.f14142b == null) {
                this.f14142b = AbstractC3607b0.this.f14139e.entrySet().iterator();
            }
            return this.f14142b;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (m15061b().hasNext()) {
                return (Map.Entry) m15061b().next();
            }
            List list = AbstractC3607b0.this.f14135a;
            int i10 = this.f14141a - 1;
            this.f14141a = i10;
            return (Map.Entry) list.get(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f14141a;
            return (i10 > 0 && i10 <= AbstractC3607b0.this.f14135a.size()) || m15061b().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(AbstractC3607b0 abstractC3607b0, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class e implements Iterator {

        /* JADX INFO: renamed from: a */
        private int f14148a;

        /* JADX INFO: renamed from: b */
        private boolean f14149b;

        /* JADX INFO: renamed from: c */
        private Iterator f14150c;

        private e() {
            this.f14148a = -1;
        }

        /* JADX INFO: renamed from: b */
        private Iterator m15066b() {
            if (this.f14150c == null) {
                this.f14150c = AbstractC3607b0.this.f14136b.entrySet().iterator();
            }
            return this.f14150c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.f14149b = true;
            int i10 = this.f14148a + 1;
            this.f14148a = i10;
            return i10 < AbstractC3607b0.this.f14135a.size() ? (Map.Entry) AbstractC3607b0.this.f14135a.get(this.f14148a) : (Map.Entry) m15066b().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f14148a + 1 < AbstractC3607b0.this.f14135a.size() || (!AbstractC3607b0.this.f14136b.isEmpty() && m15066b().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f14149b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f14149b = false;
            AbstractC3607b0.this.m15048h();
            if (this.f14148a >= AbstractC3607b0.this.f14135a.size()) {
                m15066b().remove();
                return;
            }
            AbstractC3607b0 abstractC3607b0 = AbstractC3607b0.this;
            int i10 = this.f14148a;
            this.f14148a = i10 - 1;
            abstractC3607b0.m15052t(i10);
        }

        /* synthetic */ e(AbstractC3607b0 abstractC3607b0, a aVar) {
            this();
        }
    }

    private AbstractC3607b0() {
        this.f14135a = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        this.f14136b = map;
        this.f14139e = map;
    }
}
