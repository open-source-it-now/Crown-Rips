package com.google.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.protobuf.b0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5771b0 extends AbstractList implements InterfaceC5792t, RandomAccess {

    /* JADX INFO: renamed from: a */
    private final InterfaceC5792t f22255a;

    /* JADX INFO: renamed from: com.google.protobuf.b0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements ListIterator {

        /* JADX INFO: renamed from: a */
        ListIterator f22256a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f22257b;

        a(int i10) {
            this.f22257b = i10;
            this.f22256a = C5771b0.this.f22255a.listIterator(i10);
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public String next() {
            return (String) this.f22256a.next();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return (String) this.f22256a.previous();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f22256a.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f22256a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f22256a.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f22256a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.b0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Iterator {

        /* JADX INFO: renamed from: a */
        Iterator f22259a;

        b() {
            this.f22259a = C5771b0.this.f22255a.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            return (String) this.f22259a.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f22259a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public C5771b0(InterfaceC5792t interfaceC5792t) {
        this.f22255a = interfaceC5792t;
    }

    @Override // com.google.protobuf.InterfaceC5792t
    /* JADX INFO: renamed from: U */
    public void mo24677U(AbstractC5776e abstractC5776e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get(int i10) {
        return (String) this.f22255a.get(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        return new a(i10);
    }

    @Override // com.google.protobuf.InterfaceC5792t
    /* JADX INFO: renamed from: o */
    public List mo24679o() {
        return this.f22255a.mo24679o();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f22255a.size();
    }

    @Override // com.google.protobuf.InterfaceC5792t
    /* JADX INFO: renamed from: v */
    public InterfaceC5792t mo24680v() {
        return this;
    }
}
