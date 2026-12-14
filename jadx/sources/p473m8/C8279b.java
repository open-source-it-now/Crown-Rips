package p473m8;

import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.collections.AbstractC7961d;
import kotlin.collections.AbstractC7963f;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9409a;
import p623y8.InterfaceC9412d;

/* JADX INFO: renamed from: m8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8279b extends AbstractC7963f implements List, RandomAccess, Serializable, InterfaceC9412d {

    /* JADX INFO: renamed from: d */
    private static final b f31316d = new b(null);

    /* JADX INFO: renamed from: e */
    private static final C8279b f31317e;

    /* JADX INFO: renamed from: a */
    private Object[] f31318a;

    /* JADX INFO: renamed from: b */
    private int f31319b;

    /* JADX INFO: renamed from: c */
    private boolean f31320c;

    /* JADX INFO: renamed from: m8.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC7963f implements List, RandomAccess, Serializable, InterfaceC9412d {

        /* JADX INFO: renamed from: a */
        private Object[] f31321a;

        /* JADX INFO: renamed from: b */
        private final int f31322b;

        /* JADX INFO: renamed from: c */
        private int f31323c;

        /* JADX INFO: renamed from: d */
        private final a f31324d;

        /* JADX INFO: renamed from: e */
        private final C8279b f31325e;

        /* JADX INFO: renamed from: m8.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private static final class C9625a implements ListIterator, InterfaceC9409a {

            /* JADX INFO: renamed from: a */
            private final a f31326a;

            /* JADX INFO: renamed from: b */
            private int f31327b;

            /* JADX INFO: renamed from: c */
            private int f31328c;

            /* JADX INFO: renamed from: d */
            private int f31329d;

            public C9625a(a list, int i10) {
                Intrinsics.checkNotNullParameter(list, "list");
                this.f31326a = list;
                this.f31327b = i10;
                this.f31328c = -1;
                this.f31329d = ((AbstractList) list).modCount;
            }

            /* JADX INFO: renamed from: d */
            private final void m35425d() {
                if (((AbstractList) this.f31326a.f31325e).modCount != this.f31329d) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                m35425d();
                a aVar = this.f31326a;
                int i10 = this.f31327b;
                this.f31327b = i10 + 1;
                aVar.add(i10, obj);
                this.f31328c = -1;
                this.f31329d = ((AbstractList) this.f31326a).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f31327b < this.f31326a.f31323c;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f31327b > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public Object next() {
                m35425d();
                if (this.f31327b >= this.f31326a.f31323c) {
                    throw new NoSuchElementException();
                }
                int i10 = this.f31327b;
                this.f31327b = i10 + 1;
                this.f31328c = i10;
                return this.f31326a.f31321a[this.f31326a.f31322b + this.f31328c];
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f31327b;
            }

            @Override // java.util.ListIterator
            public Object previous() {
                m35425d();
                int i10 = this.f31327b;
                if (i10 <= 0) {
                    throw new NoSuchElementException();
                }
                int i11 = i10 - 1;
                this.f31327b = i11;
                this.f31328c = i11;
                return this.f31326a.f31321a[this.f31326a.f31322b + this.f31328c];
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.f31327b - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                m35425d();
                int i10 = this.f31328c;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                this.f31326a.mo34350d(i10);
                this.f31327b = this.f31328c;
                this.f31328c = -1;
                this.f31329d = ((AbstractList) this.f31326a).modCount;
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                m35425d();
                int i10 = this.f31328c;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.f31326a.set(i10, obj);
            }
        }

        public a(Object[] backing, int i10, int i11, a aVar, C8279b root) {
            Intrinsics.checkNotNullParameter(backing, "backing");
            Intrinsics.checkNotNullParameter(root, "root");
            this.f31321a = backing;
            this.f31322b = i10;
            this.f31323c = i11;
            this.f31324d = aVar;
            this.f31325e = root;
            ((AbstractList) this).modCount = ((AbstractList) root).modCount;
        }

        /* JADX INFO: renamed from: l */
        private final void m35415l(int i10, Collection collection, int i11) {
            m35421u();
            a aVar = this.f31324d;
            if (aVar != null) {
                aVar.m35415l(i10, collection, i11);
            } else {
                this.f31325e.m35403s(i10, collection, i11);
            }
            this.f31321a = this.f31325e.f31318a;
            this.f31323c += i11;
        }

        /* JADX INFO: renamed from: m */
        private final void m35416m(int i10, Object obj) {
            m35421u();
            a aVar = this.f31324d;
            if (aVar != null) {
                aVar.m35416m(i10, obj);
            } else {
                this.f31325e.m35404t(i10, obj);
            }
            this.f31321a = this.f31325e.f31318a;
            this.f31323c++;
        }

        /* JADX INFO: renamed from: n */
        private final void m35417n() {
            if (((AbstractList) this.f31325e).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        /* JADX INFO: renamed from: r */
        private final void m35418r() {
            if (m35420t()) {
                throw new UnsupportedOperationException();
            }
        }

        private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Deserialization is supported via proxy only");
        }

        /* JADX INFO: renamed from: s */
        private final boolean m35419s(List list) {
            return AbstractC8280c.m35434h(this.f31321a, this.f31322b, this.f31323c, list);
        }

        /* JADX INFO: renamed from: t */
        private final boolean m35420t() {
            return this.f31325e.f31320c;
        }

        /* JADX INFO: renamed from: u */
        private final void m35421u() {
            ((AbstractList) this).modCount++;
        }

        /* JADX INFO: renamed from: w */
        private final Object m35422w(int i10) {
            m35421u();
            a aVar = this.f31324d;
            Object objM35422w = aVar != null ? aVar.m35422w(i10) : this.f31325e.m35391D(i10);
            this.f31323c--;
            return objM35422w;
        }

        private final Object writeReplace() throws NotSerializableException {
            if (m35420t()) {
                return new C8285h(this, 0);
            }
            throw new NotSerializableException("The list cannot be serialized while it is being built.");
        }

        /* JADX INFO: renamed from: x */
        private final void m35423x(int i10, int i11) {
            if (i11 > 0) {
                m35421u();
            }
            a aVar = this.f31324d;
            if (aVar != null) {
                aVar.m35423x(i10, i11);
            } else {
                this.f31325e.m35392E(i10, i11);
            }
            this.f31323c -= i11;
        }

        /* JADX INFO: renamed from: y */
        private final int m35424y(int i10, int i11, Collection collection, boolean z10) {
            a aVar = this.f31324d;
            int iM35424y = aVar != null ? aVar.m35424y(i10, i11, collection, z10) : this.f31325e.m35393G(i10, i11, collection, z10);
            if (iM35424y > 0) {
                m35421u();
            }
            this.f31323c -= iM35424y;
            return iM35424y;
        }

        @Override // kotlin.collections.AbstractC7963f
        /* JADX INFO: renamed from: a */
        public int mo34349a() {
            m35417n();
            return this.f31323c;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(Object obj) {
            m35418r();
            m35417n();
            m35416m(this.f31322b + this.f31323c, obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            m35418r();
            m35417n();
            int size = elements.size();
            m35415l(this.f31322b + this.f31323c, elements, size);
            return size > 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            m35418r();
            m35417n();
            m35423x(this.f31322b, this.f31323c);
        }

        @Override // kotlin.collections.AbstractC7963f
        /* JADX INFO: renamed from: d */
        public Object mo34350d(int i10) {
            m35418r();
            m35417n();
            AbstractC7961d.f30682a.m34383b(i10, this.f31323c);
            return m35422w(this.f31322b + i10);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            m35417n();
            if (obj != this) {
                return (obj instanceof List) && m35419s((List) obj);
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i10) {
            m35417n();
            AbstractC7961d.f30682a.m34383b(i10, this.f31323c);
            return this.f31321a[this.f31322b + i10];
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            m35417n();
            return AbstractC8280c.m35435i(this.f31321a, this.f31322b, this.f31323c);
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            m35417n();
            for (int i10 = 0; i10 < this.f31323c; i10++) {
                if (Intrinsics.m34617b(this.f31321a[this.f31322b + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            m35417n();
            return this.f31323c == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            m35417n();
            for (int i10 = this.f31323c - 1; i10 >= 0; i10--) {
                if (Intrinsics.m34617b(this.f31321a[this.f31322b + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            m35418r();
            m35417n();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                mo34350d(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(Collection elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            m35418r();
            m35417n();
            return m35424y(this.f31322b, this.f31323c, elements, false) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(Collection elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            m35418r();
            m35417n();
            return m35424y(this.f31322b, this.f31323c, elements, true) > 0;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int i10, Object obj) {
            m35418r();
            m35417n();
            AbstractC7961d.f30682a.m34383b(i10, this.f31323c);
            Object[] objArr = this.f31321a;
            int i11 = this.f31322b;
            Object obj2 = objArr[i11 + i10];
            objArr[i11 + i10] = obj;
            return obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i10, int i11) {
            AbstractC7961d.f30682a.m34385d(i10, i11, this.f31323c);
            return new a(this.f31321a, this.f31322b + i10, i11 - i10, this, this.f31325e);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray(Object[] array) {
            Intrinsics.checkNotNullParameter(array, "array");
            m35417n();
            int length = array.length;
            int i10 = this.f31323c;
            if (length >= i10) {
                Object[] objArr = this.f31321a;
                int i11 = this.f31322b;
                AbstractC7967j.m34412h(objArr, array, 0, i11, i10 + i11);
                return CollectionsKt.m34521g(this.f31323c, array);
            }
            Object[] objArr2 = this.f31321a;
            int i12 = this.f31322b;
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, i12, i10 + i12, array.getClass());
            Intrinsics.checkNotNullExpressionValue(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            m35417n();
            return AbstractC8280c.m35436j(this.f31321a, this.f31322b, this.f31323c, this);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i10) {
            m35417n();
            AbstractC7961d.f30682a.m34384c(i10, this.f31323c);
            return new C9625a(this, i10);
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i10, Object obj) {
            m35418r();
            m35417n();
            AbstractC7961d.f30682a.m34384c(i10, this.f31323c);
            m35416m(this.f31322b + i10, obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i10, Collection elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            m35418r();
            m35417n();
            AbstractC7961d.f30682a.m34384c(i10, this.f31323c);
            int size = elements.size();
            m35415l(this.f31322b + i10, elements, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray() {
            m35417n();
            Object[] objArr = this.f31321a;
            int i10 = this.f31322b;
            return AbstractC7967j.m34417m(objArr, i10, this.f31323c + i10);
        }
    }

    /* JADX INFO: renamed from: m8.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: m8.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c implements ListIterator, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        private final C8279b f31330a;

        /* JADX INFO: renamed from: b */
        private int f31331b;

        /* JADX INFO: renamed from: c */
        private int f31332c;

        /* JADX INFO: renamed from: d */
        private int f31333d;

        public c(C8279b list, int i10) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.f31330a = list;
            this.f31331b = i10;
            this.f31332c = -1;
            this.f31333d = ((AbstractList) list).modCount;
        }

        /* JADX INFO: renamed from: d */
        private final void m35426d() {
            if (((AbstractList) this.f31330a).modCount != this.f31333d) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            m35426d();
            C8279b c8279b = this.f31330a;
            int i10 = this.f31331b;
            this.f31331b = i10 + 1;
            c8279b.add(i10, obj);
            this.f31332c = -1;
            this.f31333d = ((AbstractList) this.f31330a).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f31331b < this.f31330a.f31319b;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f31331b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            m35426d();
            if (this.f31331b >= this.f31330a.f31319b) {
                throw new NoSuchElementException();
            }
            int i10 = this.f31331b;
            this.f31331b = i10 + 1;
            this.f31332c = i10;
            return this.f31330a.f31318a[this.f31332c];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f31331b;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            m35426d();
            int i10 = this.f31331b;
            if (i10 <= 0) {
                throw new NoSuchElementException();
            }
            int i11 = i10 - 1;
            this.f31331b = i11;
            this.f31332c = i11;
            return this.f31330a.f31318a[this.f31332c];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f31331b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            m35426d();
            int i10 = this.f31332c;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            this.f31330a.mo34350d(i10);
            this.f31331b = this.f31332c;
            this.f31332c = -1;
            this.f31333d = ((AbstractList) this.f31330a).modCount;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            m35426d();
            int i10 = this.f31332c;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.f31330a.set(i10, obj);
        }
    }

    static {
        C8279b c8279b = new C8279b(0);
        c8279b.f31320c = true;
        f31317e = c8279b;
    }

    public C8279b() {
        this(0, 1, null);
    }

    /* JADX INFO: renamed from: A */
    private final void m35389A(int i10, int i11) {
        m35408z(i11);
        Object[] objArr = this.f31318a;
        AbstractC7967j.m34412h(objArr, objArr, i10 + i11, i10, this.f31319b);
        this.f31319b += i11;
    }

    /* JADX INFO: renamed from: C */
    private final void m35390C() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public final Object m35391D(int i10) {
        m35390C();
        Object[] objArr = this.f31318a;
        Object obj = objArr[i10];
        AbstractC7967j.m34412h(objArr, objArr, i10, i10 + 1, this.f31319b);
        AbstractC8280c.m35432f(this.f31318a, this.f31319b - 1);
        this.f31319b--;
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public final void m35392E(int i10, int i11) {
        if (i11 > 0) {
            m35390C();
        }
        Object[] objArr = this.f31318a;
        AbstractC7967j.m34412h(objArr, objArr, i10, i10 + i11, this.f31319b);
        Object[] objArr2 = this.f31318a;
        int i12 = this.f31319b;
        AbstractC8280c.m35433g(objArr2, i12 - i11, i12);
        this.f31319b -= i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final int m35393G(int i10, int i11, Collection collection, boolean z10) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i10 + i12;
            if (collection.contains(this.f31318a[i14]) == z10) {
                Object[] objArr = this.f31318a;
                i12++;
                objArr[i13 + i10] = objArr[i14];
                i13++;
            } else {
                i12++;
            }
        }
        int i15 = i11 - i13;
        Object[] objArr2 = this.f31318a;
        AbstractC7967j.m34412h(objArr2, objArr2, i10 + i13, i11 + i10, this.f31319b);
        Object[] objArr3 = this.f31318a;
        int i16 = this.f31319b;
        AbstractC8280c.m35433g(objArr3, i16 - i15, i16);
        if (i15 > 0) {
            m35390C();
        }
        this.f31319b -= i15;
        return i15;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final void m35403s(int i10, Collection collection, int i11) {
        m35390C();
        m35389A(i10, i11);
        Iterator it = collection.iterator();
        for (int i12 = 0; i12 < i11; i12++) {
            this.f31318a[i10 + i12] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public final void m35404t(int i10, Object obj) {
        m35390C();
        m35389A(i10, 1);
        this.f31318a[i10] = obj;
    }

    /* JADX INFO: renamed from: w */
    private final void m35405w() {
        if (this.f31320c) {
            throw new UnsupportedOperationException();
        }
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.f31320c) {
            return new C8285h(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    /* JADX INFO: renamed from: x */
    private final boolean m35406x(List list) {
        return AbstractC8280c.m35434h(this.f31318a, 0, this.f31319b, list);
    }

    /* JADX INFO: renamed from: y */
    private final void m35407y(int i10) {
        if (i10 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f31318a;
        if (i10 > objArr.length) {
            this.f31318a = AbstractC8280c.m35431e(this.f31318a, AbstractC7961d.f30682a.m34386e(objArr.length, i10));
        }
    }

    /* JADX INFO: renamed from: z */
    private final void m35408z(int i10) {
        m35407y(this.f31319b + i10);
    }

    @Override // kotlin.collections.AbstractC7963f
    /* JADX INFO: renamed from: a */
    public int mo34349a() {
        return this.f31319b;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        m35405w();
        m35404t(this.f31319b, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        m35405w();
        int size = elements.size();
        m35403s(this.f31319b, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        m35405w();
        m35392E(0, this.f31319b);
    }

    @Override // kotlin.collections.AbstractC7963f
    /* JADX INFO: renamed from: d */
    public Object mo34350d(int i10) {
        m35405w();
        AbstractC7961d.f30682a.m34383b(i10, this.f31319b);
        return m35391D(i10);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof List) && m35406x((List) obj);
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        AbstractC7961d.f30682a.m34383b(i10, this.f31319b);
        return this.f31318a[i10];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return AbstractC8280c.m35435i(this.f31318a, 0, this.f31319b);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i10 = 0; i10 < this.f31319b; i10++) {
            if (Intrinsics.m34617b(this.f31318a[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.f31319b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i10 = this.f31319b - 1; i10 >= 0; i10--) {
            if (Intrinsics.m34617b(this.f31318a[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        m35405w();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            mo34350d(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        m35405w();
        return m35393G(0, this.f31319b, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        m35405w();
        return m35393G(0, this.f31319b, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        m35405w();
        AbstractC7961d.f30682a.m34383b(i10, this.f31319b);
        Object[] objArr = this.f31318a;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int i10, int i11) {
        AbstractC7961d.f30682a.m34385d(i10, i11, this.f31319b);
        return new a(this.f31318a, i10, i11 - i10, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        int length = array.length;
        int i10 = this.f31319b;
        if (length >= i10) {
            AbstractC7967j.m34412h(this.f31318a, array, 0, 0, i10);
            return CollectionsKt.m34521g(this.f31319b, array);
        }
        Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f31318a, 0, i10, array.getClass());
        Intrinsics.checkNotNullExpressionValue(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return AbstractC8280c.m35436j(this.f31318a, 0, this.f31319b, this);
    }

    /* JADX INFO: renamed from: u */
    public final List m35409u() {
        m35405w();
        this.f31320c = true;
        return this.f31319b > 0 ? this : f31317e;
    }

    public C8279b(int i10) {
        this.f31318a = AbstractC8280c.m35430d(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        AbstractC7961d.f30682a.m34384c(i10, this.f31319b);
        return new c(this, i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        m35405w();
        AbstractC7961d.f30682a.m34384c(i10, this.f31319b);
        m35404t(i10, obj);
    }

    public /* synthetic */ C8279b(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        m35405w();
        AbstractC7961d.f30682a.m34384c(i10, this.f31319b);
        int size = elements.size();
        m35403s(i10, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return AbstractC7967j.m34417m(this.f31318a, 0, this.f31319b);
    }
}
