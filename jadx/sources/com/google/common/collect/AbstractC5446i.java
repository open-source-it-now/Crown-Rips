package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.collect.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5446i extends AbstractC5445h implements List, RandomAccess {

    /* JADX INFO: renamed from: b */
    private static final AbstractC5437G f21642b = new b(C5460w.f21682e, 0);

    /* JADX INFO: renamed from: com.google.common.collect.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC5445h.a {
        public a() {
            this(4);
        }

        @Override // com.google.common.collect.AbstractC5445h.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a mo23918a(Object obj) {
            super.m23914d(obj);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public a m23941i(Object... objArr) {
            super.m23915e(objArr);
            return this;
        }

        /* JADX INFO: renamed from: j */
        public a m23942j(Iterator it) {
            super.m23919b(it);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public AbstractC5446i m23943k() {
            this.f21641c = true;
            return AbstractC5446i.m23926l(this.f21639a, this.f21640b);
        }

        a(int i10) {
            super(i10);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b extends AbstractC5438a {

        /* JADX INFO: renamed from: c */
        private final AbstractC5446i f21643c;

        b(AbstractC5446i abstractC5446i, int i10) {
            super(abstractC5446i.size(), i10);
            this.f21643c = abstractC5446i;
        }

        @Override // com.google.common.collect.AbstractC5438a
        /* JADX INFO: renamed from: b */
        protected Object mo23902b(int i10) {
            return this.f21643c.get(i10);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c extends AbstractC5446i {

        /* JADX INFO: renamed from: c */
        private final transient AbstractC5446i f21644c;

        c(AbstractC5446i abstractC5446i) {
            this.f21644c = abstractC5446i;
        }

        /* JADX INFO: renamed from: K */
        private int m23944K(int i10) {
            return (size() - 1) - i10;
        }

        /* JADX INFO: renamed from: L */
        private int m23945L(int i10) {
            return size() - i10;
        }

        @Override // com.google.common.collect.AbstractC5446i
        /* JADX INFO: renamed from: H */
        public AbstractC5446i mo23935H() {
            return this.f21644c;
        }

        @Override // com.google.common.collect.AbstractC5446i, java.util.List
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public AbstractC5446i subList(int i10, int i11) {
            AbstractC8985n.m38509o(i10, i11, size());
            return this.f21644c.subList(m23945L(i11), m23945L(i10)).mo23935H();
        }

        @Override // com.google.common.collect.AbstractC5446i, com.google.common.collect.AbstractC5445h, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f21644c.contains(obj);
        }

        @Override // com.google.common.collect.AbstractC5445h
        /* JADX INFO: renamed from: g */
        boolean mo23898g() {
            return this.f21644c.mo23898g();
        }

        @Override // java.util.List
        public Object get(int i10) {
            AbstractC8985n.m38502h(i10, size());
            return this.f21644c.get(m23944K(i10));
        }

        @Override // com.google.common.collect.AbstractC5446i, java.util.List
        public int indexOf(Object obj) {
            int iLastIndexOf = this.f21644c.lastIndexOf(obj);
            if (iLastIndexOf >= 0) {
                return m23944K(iLastIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.AbstractC5446i, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.AbstractC5446i, java.util.List
        public int lastIndexOf(Object obj) {
            int iIndexOf = this.f21644c.indexOf(obj);
            if (iIndexOf >= 0) {
                return m23944K(iIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.AbstractC5446i, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f21644c.size();
        }

        @Override // com.google.common.collect.AbstractC5446i, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return super.listIterator(i10);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.i$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class d implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        final Object[] f21645a;

        d(Object[] objArr) {
            this.f21645a = objArr;
        }

        Object readResolve() {
            return AbstractC5446i.m23933w(this.f21645a);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.i$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class e extends AbstractC5446i {

        /* JADX INFO: renamed from: c */
        final transient int f21646c;

        /* JADX INFO: renamed from: d */
        final transient int f21647d;

        e(int i10, int i11) {
            this.f21646c = i10;
            this.f21647d = i11;
        }

        @Override // com.google.common.collect.AbstractC5446i, java.util.List
        /* JADX INFO: renamed from: I */
        public AbstractC5446i subList(int i10, int i11) {
            AbstractC8985n.m38509o(i10, i11, this.f21647d);
            AbstractC5446i abstractC5446i = AbstractC5446i.this;
            int i12 = this.f21646c;
            return abstractC5446i.subList(i10 + i12, i11 + i12);
        }

        @Override // com.google.common.collect.AbstractC5445h
        /* JADX INFO: renamed from: d */
        Object[] mo23910d() {
            return AbstractC5446i.this.mo23910d();
        }

        @Override // com.google.common.collect.AbstractC5445h
        /* JADX INFO: renamed from: e */
        int mo23911e() {
            return AbstractC5446i.this.mo23912f() + this.f21646c + this.f21647d;
        }

        @Override // com.google.common.collect.AbstractC5445h
        /* JADX INFO: renamed from: f */
        int mo23912f() {
            return AbstractC5446i.this.mo23912f() + this.f21646c;
        }

        @Override // com.google.common.collect.AbstractC5445h
        /* JADX INFO: renamed from: g */
        boolean mo23898g() {
            return true;
        }

        @Override // java.util.List
        public Object get(int i10) {
            AbstractC8985n.m38502h(i10, this.f21647d);
            return AbstractC5446i.this.get(i10 + this.f21646c);
        }

        @Override // com.google.common.collect.AbstractC5446i, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.AbstractC5446i, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f21647d;
        }

        @Override // com.google.common.collect.AbstractC5446i, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return super.listIterator(i10);
        }
    }

    AbstractC5446i() {
    }

    /* JADX INFO: renamed from: A */
    public static AbstractC5446i m23920A(Object obj) {
        return m23929r(obj);
    }

    /* JADX INFO: renamed from: C */
    public static AbstractC5446i m23921C(Object obj, Object obj2) {
        return m23929r(obj, obj2);
    }

    /* JADX INFO: renamed from: D */
    public static AbstractC5446i m23922D(Object obj, Object obj2, Object obj3) {
        return m23929r(obj, obj2, obj3);
    }

    /* JADX INFO: renamed from: E */
    public static AbstractC5446i m23923E(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return m23929r(obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    /* JADX INFO: renamed from: G */
    public static AbstractC5446i m23924G(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        AbstractC8985n.m38499e(objArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr2 = new Object[objArr.length + 12];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        return m23929r(objArr2);
    }

    /* JADX INFO: renamed from: k */
    static AbstractC5446i m23925k(Object[] objArr) {
        return m23926l(objArr, objArr.length);
    }

    /* JADX INFO: renamed from: l */
    static AbstractC5446i m23926l(Object[] objArr, int i10) {
        return i10 == 0 ? m23934z() : new C5460w(objArr, i10);
    }

    /* JADX INFO: renamed from: m */
    public static a m23927m() {
        return new a();
    }

    /* JADX INFO: renamed from: n */
    public static a m23928n(int i10) {
        AbstractC5440c.m23904b(i10, "expectedSize");
        return new a(i10);
    }

    /* JADX INFO: renamed from: r */
    private static AbstractC5446i m23929r(Object... objArr) {
        return m23925k(AbstractC5457t.m24032b(objArr));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    /* JADX INFO: renamed from: s */
    public static AbstractC5446i m23930s(Iterable iterable) {
        AbstractC8985n.m38504j(iterable);
        return iterable instanceof Collection ? m23931t((Collection) iterable) : m23932u(iterable.iterator());
    }

    /* JADX INFO: renamed from: t */
    public static AbstractC5446i m23931t(Collection collection) {
        if (!(collection instanceof AbstractC5445h)) {
            return m23929r(collection.toArray());
        }
        AbstractC5446i abstractC5446iMo23896a = ((AbstractC5445h) collection).mo23896a();
        return abstractC5446iMo23896a.mo23898g() ? m23925k(abstractC5446iMo23896a.toArray()) : abstractC5446iMo23896a;
    }

    /* JADX INFO: renamed from: u */
    public static AbstractC5446i m23932u(Iterator it) {
        if (!it.hasNext()) {
            return m23934z();
        }
        Object next = it.next();
        return !it.hasNext() ? m23920A(next) : new a().mo23918a(next).m23942j(it).m23943k();
    }

    /* JADX INFO: renamed from: w */
    public static AbstractC5446i m23933w(Object[] objArr) {
        return objArr.length == 0 ? m23934z() : m23929r((Object[]) objArr.clone());
    }

    /* JADX INFO: renamed from: z */
    public static AbstractC5446i m23934z() {
        return C5460w.f21682e;
    }

    /* JADX INFO: renamed from: H */
    public AbstractC5446i mo23935H() {
        return size() <= 1 ? this : new c(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: I */
    public AbstractC5446i subList(int i10, int i11) {
        AbstractC8985n.m38509o(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        return i12 == 0 ? m23934z() : m23937J(i10, i11);
    }

    /* JADX INFO: renamed from: J */
    AbstractC5446i m23937J(int i10, int i11) {
        return new e(i10, i11 - i10);
    }

    @Override // java.util.List
    public final void add(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: b */
    int mo23897b(Object[] objArr, int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i10 + i11] = get(i11);
        }
        return i10 + size;
    }

    @Override // com.google.common.collect.AbstractC5445h, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return AbstractC5453p.m24012a(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i10 = 1;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = ~(~((i10 * 31) + get(i11).hashCode()));
        }
        return i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public AbstractC5436F iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return AbstractC5453p.m24013b(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return AbstractC5453p.m24015d(this, obj);
    }

    @Override // java.util.List
    public final Object remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractC5445h
    Object writeReplace() {
        return new d(toArray());
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public AbstractC5437G listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public AbstractC5437G listIterator(int i10) {
        AbstractC8985n.m38507m(i10, size());
        return isEmpty() ? f21642b : new b(this, i10);
    }

    @Override // com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: a */
    public final AbstractC5446i mo23896a() {
        return this;
    }
}
