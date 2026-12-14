package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: kotlin.collections.S */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7950S extends AbstractC7963f {

    /* JADX INFO: renamed from: a */
    private final List f30653a;

    /* JADX INFO: renamed from: kotlin.collections.S$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements ListIterator, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        private final ListIterator f30654a;

        a(int i10) {
            this.f30654a = C7950S.this.f30653a.listIterator(C7982y.m34559S(C7950S.this, i10));
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            this.f30654a.add(obj);
            this.f30654a.previous();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f30654a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f30654a.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            return this.f30654a.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return C7982y.m34558R(C7950S.this, this.f30654a.previousIndex());
        }

        @Override // java.util.ListIterator
        public Object previous() {
            return this.f30654a.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return C7982y.m34558R(C7950S.this, this.f30654a.nextIndex());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            this.f30654a.remove();
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            this.f30654a.set(obj);
        }
    }

    public C7950S(List delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f30653a = delegate;
    }

    @Override // kotlin.collections.AbstractC7963f
    /* JADX INFO: renamed from: a */
    public int mo34349a() {
        return this.f30653a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        this.f30653a.add(C7982y.m34559S(this, i10), obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f30653a.clear();
    }

    @Override // kotlin.collections.AbstractC7963f
    /* JADX INFO: renamed from: d */
    public Object mo34350d(int i10) {
        return this.f30653a.remove(C7982y.m34557Q(this, i10));
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        return this.f30653a.get(C7982y.m34557Q(this, i10));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        return this.f30653a.set(C7982y.m34557Q(this, i10), obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        return new a(i10);
    }
}
