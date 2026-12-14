package kotlin.collections;

import com.google.android.gms.common.api.Api;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: kotlin.collections.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7961d extends AbstractC7959b implements List, InterfaceC9409a {

    /* JADX INFO: renamed from: a */
    public static final a f30682a = new a(null);

    /* JADX INFO: renamed from: kotlin.collections.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m34382a(int i10, int i11, int i12) {
            if (i10 < 0 || i11 > i12) {
                throw new IndexOutOfBoundsException("startIndex: " + i10 + ", endIndex: " + i11 + ", size: " + i12);
            }
            if (i10 <= i11) {
                return;
            }
            throw new IllegalArgumentException("startIndex: " + i10 + " > endIndex: " + i11);
        }

        /* JADX INFO: renamed from: b */
        public final void m34383b(int i10, int i11) {
            if (i10 < 0 || i10 >= i11) {
                throw new IndexOutOfBoundsException("index: " + i10 + ", size: " + i11);
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m34384c(int i10, int i11) {
            if (i10 < 0 || i10 > i11) {
                throw new IndexOutOfBoundsException("index: " + i10 + ", size: " + i11);
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m34385d(int i10, int i11, int i12) {
            if (i10 < 0 || i11 > i12) {
                throw new IndexOutOfBoundsException("fromIndex: " + i10 + ", toIndex: " + i11 + ", size: " + i12);
            }
            if (i10 <= i11) {
                return;
            }
            throw new IllegalArgumentException("fromIndex: " + i10 + " > toIndex: " + i11);
        }

        /* JADX INFO: renamed from: e */
        public final int m34386e(int i10, int i11) {
            int i12 = i10 + (i10 >> 1);
            if (i12 - i11 < 0) {
                i12 = i11;
            }
            if (i12 - 2147483639 <= 0) {
                return i12;
            }
            if (i11 > 2147483639) {
                return Api.BaseClientBuilder.API_PRIORITY_OTHER;
            }
            return 2147483639;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m34387f(Collection c10, Collection other) {
            Intrinsics.checkNotNullParameter(c10, "c");
            Intrinsics.checkNotNullParameter(other, "other");
            if (c10.size() != other.size()) {
                return false;
            }
            Iterator it = other.iterator();
            Iterator it2 = c10.iterator();
            while (it2.hasNext()) {
                if (!Intrinsics.m34617b(it2.next(), it.next())) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: g */
        public final int m34388g(Collection c10) {
            Intrinsics.checkNotNullParameter(c10, "c");
            Iterator it = c10.iterator();
            int iHashCode = 1;
            while (it.hasNext()) {
                Object next = it.next();
                iHashCode = (iHashCode * 31) + (next != null ? next.hashCode() : 0);
            }
            return iHashCode;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: kotlin.collections.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class b implements Iterator, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        private int f30683a;

        public b() {
        }

        /* JADX INFO: renamed from: d */
        protected final int m34389d() {
            return this.f30683a;
        }

        /* JADX INFO: renamed from: e */
        protected final void m34390e(int i10) {
            this.f30683a = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f30683a < AbstractC7961d.this.size();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            AbstractC7961d abstractC7961d = AbstractC7961d.this;
            int i10 = this.f30683a;
            this.f30683a = i10 + 1;
            return abstractC7961d.get(i10);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: kotlin.collections.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class c extends b implements ListIterator, InterfaceC9409a {
        public c(int i10) {
            super();
            AbstractC7961d.f30682a.m34384c(i10, AbstractC7961d.this.size());
            m34390e(i10);
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return m34389d() > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return m34389d();
        }

        @Override // java.util.ListIterator
        public Object previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            AbstractC7961d abstractC7961d = AbstractC7961d.this;
            m34390e(m34389d() - 1);
            return abstractC7961d.get(m34389d());
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return m34389d() - 1;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: kotlin.collections.d$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d extends AbstractC7961d implements RandomAccess {

        /* JADX INFO: renamed from: b */
        private final AbstractC7961d f30686b;

        /* JADX INFO: renamed from: c */
        private final int f30687c;

        /* JADX INFO: renamed from: d */
        private int f30688d;

        public d(AbstractC7961d list, int i10, int i11) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.f30686b = list;
            this.f30687c = i10;
            AbstractC7961d.f30682a.m34385d(i10, i11, list.size());
            this.f30688d = i11 - i10;
        }

        @Override // kotlin.collections.AbstractC7959b
        /* JADX INFO: renamed from: d */
        public int mo34352d() {
            return this.f30688d;
        }

        @Override // kotlin.collections.AbstractC7961d, java.util.List
        public Object get(int i10) {
            AbstractC7961d.f30682a.m34383b(i10, this.f30688d);
            return this.f30686b.get(this.f30687c + i10);
        }

        @Override // kotlin.collections.AbstractC7961d, java.util.List
        public List subList(int i10, int i11) {
            AbstractC7961d.f30682a.m34385d(i10, i11, this.f30688d);
            AbstractC7961d abstractC7961d = this.f30686b;
            int i12 = this.f30687c;
            return new d(abstractC7961d, i10 + i12, i12 + i11);
        }
    }

    protected AbstractC7961d() {
    }

    @Override // java.util.List
    public void add(int i10, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i10, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            return f30682a.m34387f(this, (Collection) obj);
        }
        return false;
    }

    public abstract Object get(int i10);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return f30682a.m34388g(this);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        Iterator it = iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (Intrinsics.m34617b(it.next(), obj)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new b();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        ListIterator listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (Intrinsics.m34617b(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    public ListIterator listIterator() {
        return new c(0);
    }

    @Override // java.util.List
    public Object remove(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public Object set(int i10, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List subList(int i10, int i11) {
        return new d(this, i10, i11);
    }

    public ListIterator listIterator(int i10) {
        return new c(i10);
    }
}
