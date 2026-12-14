package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: kotlin.collections.T */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C7951T extends AbstractC7961d {

    /* JADX INFO: renamed from: b */
    private final List f30656b;

    /* JADX INFO: renamed from: kotlin.collections.T$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements ListIterator, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        private final ListIterator f30657a;

        a(int i10) {
            this.f30657a = C7951T.this.f30656b.listIterator(C7982y.m34559S(C7951T.this, i10));
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f30657a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f30657a.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            return this.f30657a.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return C7982y.m34558R(C7951T.this, this.f30657a.previousIndex());
        }

        @Override // java.util.ListIterator
        public Object previous() {
            return this.f30657a.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return C7982y.m34558R(C7951T.this, this.f30657a.nextIndex());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C7951T(List delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f30656b = delegate;
    }

    @Override // kotlin.collections.AbstractC7959b
    /* JADX INFO: renamed from: d */
    public int mo34352d() {
        return this.f30656b.size();
    }

    @Override // kotlin.collections.AbstractC7961d, java.util.List
    public Object get(int i10) {
        return this.f30656b.get(C7982y.m34557Q(this, i10));
    }

    @Override // kotlin.collections.AbstractC7961d, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // kotlin.collections.AbstractC7961d, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // kotlin.collections.AbstractC7961d, java.util.List
    public ListIterator listIterator(int i10) {
        return new a(i10);
    }
}
