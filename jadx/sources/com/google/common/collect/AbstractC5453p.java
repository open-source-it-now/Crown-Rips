package com.google.common.collect;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import p546s5.AbstractC8981j;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.collect.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5453p {

    /* JADX INFO: renamed from: com.google.common.collect.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a extends b implements RandomAccess {
        a(List list) {
            super(list);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.p$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b extends AbstractList {

        /* JADX INFO: renamed from: a */
        private final List f21674a;

        /* JADX INFO: renamed from: com.google.common.collect.p$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements ListIterator {

            /* JADX INFO: renamed from: a */
            boolean f21675a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ ListIterator f21676b;

            a(ListIterator listIterator) {
                this.f21676b = listIterator;
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                this.f21676b.add(obj);
                this.f21676b.previous();
                this.f21675a = false;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f21676b.hasPrevious();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f21676b.hasNext();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public Object next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f21675a = true;
                return this.f21676b.previous();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return b.this.m24020e(this.f21676b.nextIndex());
            }

            @Override // java.util.ListIterator
            public Object previous() {
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f21675a = true;
                return this.f21676b.next();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return nextIndex() - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                AbstractC5440c.m23905c(this.f21675a);
                this.f21676b.remove();
                this.f21675a = false;
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                AbstractC8985n.m38510p(this.f21675a);
                this.f21676b.set(obj);
            }
        }

        b(List list) {
            this.f21674a = (List) AbstractC8985n.m38504j(list);
        }

        /* JADX INFO: renamed from: d */
        private int m24019d(int i10) {
            int size = size();
            AbstractC8985n.m38502h(i10, size);
            return (size - 1) - i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public int m24020e(int i10) {
            int size = size();
            AbstractC8985n.m38507m(i10, size);
            return size - i10;
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i10, Object obj) {
            this.f21674a.add(m24020e(i10), obj);
        }

        /* JADX INFO: renamed from: b */
        List m24021b() {
            return this.f21674a;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.f21674a.clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i10) {
            return this.f21674a.get(m24019d(i10));
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i10) {
            return new a(this.f21674a.listIterator(m24020e(i10)));
        }

        @Override // java.util.AbstractList, java.util.List
        public Object remove(int i10) {
            return this.f21674a.remove(m24019d(i10));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int i10, int i11) {
            subList(i10, i11).clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int i10, Object obj) {
            return this.f21674a.set(m24019d(i10), obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f21674a.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i10, int i11) {
            AbstractC8985n.m38509o(i10, i11, size());
            return AbstractC5453p.m24017f(this.f21674a.subList(m24020e(i11), m24020e(i10)));
        }
    }

    /* JADX INFO: renamed from: a */
    static boolean m24012a(List list, Object obj) {
        if (obj == AbstractC8985n.m38504j(list)) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if (!(list instanceof RandomAccess) || !(list2 instanceof RandomAccess)) {
            return AbstractC5452o.m24009a(list.iterator(), list2.iterator());
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (!AbstractC8981j.m38485a(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    static int m24013b(List list, Object obj) {
        if (list instanceof RandomAccess) {
            return m24014c(list, obj);
        }
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (AbstractC8981j.m38485a(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    private static int m24014c(List list, Object obj) {
        int size = list.size();
        int i10 = 0;
        if (obj == null) {
            while (i10 < size) {
                if (list.get(i10) == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        while (i10 < size) {
            if (obj.equals(list.get(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    static int m24015d(List list, Object obj) {
        if (list instanceof RandomAccess) {
            return m24016e(list, obj);
        }
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (AbstractC8981j.m38485a(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    private static int m24016e(List list, Object obj) {
        if (obj == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (obj.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public static List m24017f(List list) {
        if (list instanceof AbstractC5446i) {
            return ((AbstractC5446i) list).mo23935H();
        }
        if (list instanceof b) {
            return ((b) list).m24021b();
        }
        return list instanceof RandomAccess ? new a(list) : new b(list);
    }
}
