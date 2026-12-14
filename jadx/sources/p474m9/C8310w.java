package p474m9;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: m9.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8310w extends AbstractList implements RandomAccess, InterfaceC8301n {

    /* JADX INFO: renamed from: a */
    private final InterfaceC8301n f31471a;

    /* JADX INFO: renamed from: m9.w$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements ListIterator {

        /* JADX INFO: renamed from: a */
        ListIterator f31472a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f31473b;

        a(int i10) {
            this.f31473b = i10;
            this.f31472a = C8310w.this.f31471a.listIterator(i10);
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public String next() {
            return (String) this.f31472a.next();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return (String) this.f31472a.previous();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f31472a.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f31472a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f31472a.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f31472a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: m9.w$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Iterator {

        /* JADX INFO: renamed from: a */
        Iterator f31475a;

        b() {
            this.f31475a = C8310w.this.f31471a.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            return (String) this.f31475a.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f31475a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public C8310w(InterfaceC8301n interfaceC8301n) {
        this.f31471a = interfaceC8301n;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get(int i10) {
        return (String) this.f31471a.get(i10);
    }

    @Override // p474m9.InterfaceC8301n
    /* JADX INFO: renamed from: g1 */
    public AbstractC8291d mo35745g1(int i10) {
        return this.f31471a.mo35745g1(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        return new a(i10);
    }

    @Override // p474m9.InterfaceC8301n
    /* JADX INFO: renamed from: o */
    public List mo35746o() {
        return this.f31471a.mo35746o();
    }

    @Override // p474m9.InterfaceC8301n
    /* JADX INFO: renamed from: q1 */
    public void mo35747q1(AbstractC8291d abstractC8291d) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f31471a.size();
    }

    @Override // p474m9.InterfaceC8301n
    /* JADX INFO: renamed from: v */
    public InterfaceC8301n mo35748v() {
        return this;
    }
}
