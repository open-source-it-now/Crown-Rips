package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.common.collect.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5447j implements Map, Serializable {

    /* JADX INFO: renamed from: d */
    static final Map.Entry[] f21649d = new Map.Entry[0];

    /* JADX INFO: renamed from: a */
    private transient AbstractC5448k f21650a;

    /* JADX INFO: renamed from: b */
    private transient AbstractC5448k f21651b;

    /* JADX INFO: renamed from: c */
    private transient AbstractC5445h f21652c;

    /* JADX INFO: renamed from: com.google.common.collect.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a {

        /* JADX INFO: renamed from: a */
        Comparator f21653a;

        /* JADX INFO: renamed from: b */
        Object[] f21654b;

        /* JADX INFO: renamed from: c */
        int f21655c;

        /* JADX INFO: renamed from: d */
        boolean f21656d;

        /* JADX INFO: renamed from: e */
        C9584a f21657e;

        /* JADX INFO: renamed from: com.google.common.collect.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9584a {

            /* JADX INFO: renamed from: a */
            private final Object f21658a;

            /* JADX INFO: renamed from: b */
            private final Object f21659b;

            /* JADX INFO: renamed from: c */
            private final Object f21660c;

            C9584a(Object obj, Object obj2, Object obj3) {
                this.f21658a = obj;
                this.f21659b = obj2;
                this.f21660c = obj3;
            }

            /* JADX INFO: renamed from: a */
            IllegalArgumentException m23968a() {
                String strValueOf = String.valueOf(this.f21658a);
                String strValueOf2 = String.valueOf(this.f21659b);
                String strValueOf3 = String.valueOf(this.f21658a);
                String strValueOf4 = String.valueOf(this.f21660c);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 39 + strValueOf2.length() + strValueOf3.length() + strValueOf4.length());
                sb2.append("Multiple entries with same key: ");
                sb2.append(strValueOf);
                sb2.append("=");
                sb2.append(strValueOf2);
                sb2.append(" and ");
                sb2.append(strValueOf3);
                sb2.append("=");
                sb2.append(strValueOf4);
                return new IllegalArgumentException(sb2.toString());
            }
        }

        public a() {
            this(4);
        }

        /* JADX INFO: renamed from: a */
        private AbstractC5447j m23958a(boolean z10) {
            Object[] objArrM23960e;
            C9584a c9584a;
            C9584a c9584a2;
            if (z10 && (c9584a2 = this.f21657e) != null) {
                throw c9584a2.m23968a();
            }
            int length = this.f21655c;
            if (this.f21653a == null) {
                objArrM23960e = this.f21654b;
            } else {
                if (this.f21656d) {
                    this.f21654b = Arrays.copyOf(this.f21654b, length * 2);
                }
                objArrM23960e = this.f21654b;
                if (!z10) {
                    objArrM23960e = m23960e(objArrM23960e, this.f21655c);
                    if (objArrM23960e.length < this.f21654b.length) {
                        length = objArrM23960e.length >>> 1;
                    }
                }
                m23961j(objArrM23960e, length, this.f21653a);
            }
            this.f21656d = true;
            C5461x c5461xM24041o = C5461x.m24041o(length, objArrM23960e, this);
            if (!z10 || (c9584a = this.f21657e) == null) {
                return c5461xM24041o;
            }
            throw c9584a.m23968a();
        }

        /* JADX INFO: renamed from: d */
        private void m23959d(int i10) {
            int i11 = i10 * 2;
            Object[] objArr = this.f21654b;
            if (i11 > objArr.length) {
                this.f21654b = Arrays.copyOf(objArr, AbstractC5445h.b.m23917c(objArr.length, i11));
                this.f21656d = false;
            }
        }

        /* JADX INFO: renamed from: e */
        private Object[] m23960e(Object[] objArr, int i10) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                Object obj = objArr[i11 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i11);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i10 - bitSet.cardinality()) * 2];
            int i12 = 0;
            int i13 = 0;
            while (i12 < i10 * 2) {
                if (bitSet.get(i12 >>> 1)) {
                    i12 += 2;
                } else {
                    int i14 = i13 + 1;
                    int i15 = i12 + 1;
                    Object obj2 = objArr[i12];
                    Objects.requireNonNull(obj2);
                    objArr2[i13] = obj2;
                    i13 += 2;
                    i12 += 2;
                    Object obj3 = objArr[i15];
                    Objects.requireNonNull(obj3);
                    objArr2[i14] = obj3;
                }
            }
            return objArr2;
        }

        /* JADX INFO: renamed from: j */
        static void m23961j(Object[] objArr, int i10, Comparator comparator) {
            Map.Entry[] entryArr = new Map.Entry[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = i11 * 2;
                Object obj = objArr[i12];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i12 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i11] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i10, AbstractC5458u.m24035a(comparator).m24037c(AbstractC5455r.m24026e()));
            for (int i13 = 0; i13 < i10; i13++) {
                int i14 = i13 * 2;
                objArr[i14] = entryArr[i13].getKey();
                objArr[i14 + 1] = entryArr[i13].getValue();
            }
        }

        /* JADX INFO: renamed from: b */
        public AbstractC5447j m23962b() {
            return m23958a(false);
        }

        /* JADX INFO: renamed from: c */
        public AbstractC5447j m23963c() {
            return m23958a(true);
        }

        /* JADX INFO: renamed from: f */
        public a m23964f(Object obj, Object obj2) {
            m23959d(this.f21655c + 1);
            AbstractC5440c.m23903a(obj, obj2);
            Object[] objArr = this.f21654b;
            int i10 = this.f21655c;
            objArr[i10 * 2] = obj;
            objArr[(i10 * 2) + 1] = obj2;
            this.f21655c = i10 + 1;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public a m23965g(Map.Entry entry) {
            return m23964f(entry.getKey(), entry.getValue());
        }

        /* JADX INFO: renamed from: h */
        public a m23966h(Iterable iterable) {
            if (iterable instanceof Collection) {
                m23959d(this.f21655c + ((Collection) iterable).size());
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                m23965g((Map.Entry) it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: i */
        public a m23967i(Map map) {
            return m23966h(map.entrySet());
        }

        a(int i10) {
            this.f21654b = new Object[i10 * 2];
            this.f21655c = 0;
            this.f21656d = false;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        private final Object f21661a;

        /* JADX INFO: renamed from: b */
        private final Object f21662b;

        b(AbstractC5447j abstractC5447j) {
            Object[] objArr = new Object[abstractC5447j.size()];
            Object[] objArr2 = new Object[abstractC5447j.size()];
            AbstractC5436F it = abstractC5447j.entrySet().iterator();
            int i10 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                objArr[i10] = entry.getKey();
                objArr2[i10] = entry.getValue();
                i10++;
            }
            this.f21661a = objArr;
            this.f21662b = objArr2;
        }

        /* JADX INFO: renamed from: a */
        final Object m23969a() {
            Object[] objArr = (Object[]) this.f21661a;
            Object[] objArr2 = (Object[]) this.f21662b;
            a aVarM23970b = m23970b(objArr.length);
            for (int i10 = 0; i10 < objArr.length; i10++) {
                aVarM23970b.m23964f(objArr[i10], objArr2[i10]);
            }
            return aVarM23970b.m23963c();
        }

        /* JADX INFO: renamed from: b */
        a m23970b(int i10) {
            return new a(i10);
        }

        final Object readResolve() {
            Object obj = this.f21661a;
            if (!(obj instanceof AbstractC5448k)) {
                return m23969a();
            }
            AbstractC5448k abstractC5448k = (AbstractC5448k) obj;
            AbstractC5445h abstractC5445h = (AbstractC5445h) this.f21662b;
            a aVarM23970b = m23970b(abstractC5448k.size());
            AbstractC5436F it = abstractC5448k.iterator();
            AbstractC5436F it2 = abstractC5445h.iterator();
            while (it.hasNext()) {
                aVarM23970b.m23964f(it.next(), it2.next());
            }
            return aVarM23970b.m23963c();
        }
    }

    AbstractC5447j() {
    }

    /* JADX INFO: renamed from: a */
    public static a m23946a() {
        return new a();
    }

    /* JADX INFO: renamed from: c */
    public static a m23947c(int i10) {
        AbstractC5440c.m23904b(i10, "expectedSize");
        return new a(i10);
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC5447j m23948i() {
        return C5461x.f21685n;
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC5447j m23949j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        AbstractC5440c.m23903a(obj, obj2);
        AbstractC5440c.m23903a(obj3, obj4);
        AbstractC5440c.m23903a(obj5, obj6);
        AbstractC5440c.m23903a(obj7, obj8);
        return C5461x.m24040n(4, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8});
    }

    /* JADX INFO: renamed from: k */
    public static AbstractC5447j m23950k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        AbstractC5440c.m23903a(obj, obj2);
        AbstractC5440c.m23903a(obj3, obj4);
        AbstractC5440c.m23903a(obj5, obj6);
        AbstractC5440c.m23903a(obj7, obj8);
        AbstractC5440c.m23903a(obj9, obj10);
        return C5461x.m24040n(5, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10});
    }

    /* JADX INFO: renamed from: l */
    public static AbstractC5447j m23951l(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14) {
        AbstractC5440c.m23903a(obj, obj2);
        AbstractC5440c.m23903a(obj3, obj4);
        AbstractC5440c.m23903a(obj5, obj6);
        AbstractC5440c.m23903a(obj7, obj8);
        AbstractC5440c.m23903a(obj9, obj10);
        AbstractC5440c.m23903a(obj11, obj12);
        AbstractC5440c.m23903a(obj13, obj14);
        return C5461x.m24040n(7, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14});
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    /* JADX INFO: renamed from: d */
    abstract AbstractC5448k mo23952d();

    /* JADX INFO: renamed from: e */
    abstract AbstractC5448k mo23953e();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return AbstractC5455r.m24023b(this, obj);
    }

    /* JADX INFO: renamed from: f */
    abstract AbstractC5445h mo23954f();

    @Override // java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public AbstractC5448k entrySet() {
        AbstractC5448k abstractC5448k = this.f21650a;
        if (abstractC5448k != null) {
            return abstractC5448k;
        }
        AbstractC5448k abstractC5448kMo23952d = mo23952d();
        this.f21650a = abstractC5448kMo23952d;
        return abstractC5448kMo23952d;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public AbstractC5448k keySet() {
        AbstractC5448k abstractC5448k = this.f21651b;
        if (abstractC5448k != null) {
            return abstractC5448k;
        }
        AbstractC5448k abstractC5448kMo23953e = mo23953e();
        this.f21651b = abstractC5448kMo23953e;
        return abstractC5448kMo23953e;
    }

    @Override // java.util.Map
    public int hashCode() {
        return AbstractC5431A.m23893b(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public AbstractC5445h values() {
        AbstractC5445h abstractC5445h = this.f21652c;
        if (abstractC5445h != null) {
            return abstractC5445h;
        }
        AbstractC5445h abstractC5445hMo23954f = mo23954f();
        this.f21652c = abstractC5445hMo23954f;
        return abstractC5445hMo23954f;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return AbstractC5455r.m24025d(this);
    }

    Object writeReplace() {
        return new b(this);
    }
}
