package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.collect.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5463z extends AbstractC5449l {

    /* JADX INFO: renamed from: f */
    static final C5463z f21706f = new C5463z(AbstractC5446i.m23934z(), AbstractC5458u.m24036b());

    /* JADX INFO: renamed from: e */
    final transient AbstractC5446i f21707e;

    C5463z(AbstractC5446i abstractC5446i, Comparator comparator) {
        super(comparator);
        this.f21707e = abstractC5446i;
    }

    /* JADX INFO: renamed from: Z */
    private int m24048Z(Object obj) {
        return Collections.binarySearch(this.f21707e, obj, m24053a0());
    }

    @Override // com.google.common.collect.AbstractC5449l
    /* JADX INFO: renamed from: D */
    AbstractC5449l mo23992D() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.f21667c);
        return isEmpty() ? AbstractC5449l.m23988G(comparatorReverseOrder) : new C5463z(this.f21707e.mo23935H(), comparatorReverseOrder);
    }

    @Override // com.google.common.collect.AbstractC5449l
    /* JADX INFO: renamed from: J */
    AbstractC5449l mo23996J(Object obj, boolean z10) {
        return m24050W(0, m24051X(obj, z10));
    }

    @Override // com.google.common.collect.AbstractC5449l
    /* JADX INFO: renamed from: O */
    AbstractC5449l mo23999O(Object obj, boolean z10, Object obj2, boolean z11) {
        return mo24002R(obj, z10).mo23996J(obj2, z11);
    }

    @Override // com.google.common.collect.AbstractC5449l
    /* JADX INFO: renamed from: R */
    AbstractC5449l mo24002R(Object obj, boolean z10) {
        return m24050W(m24052Y(obj, z10), size());
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public AbstractC5436F descendingIterator() {
        return this.f21707e.mo23935H().iterator();
    }

    /* JADX INFO: renamed from: W */
    C5463z m24050W(int i10, int i11) {
        if (i10 == 0 && i11 == size()) {
            return this;
        }
        return i10 < i11 ? new C5463z(this.f21707e.subList(i10, i11), this.f21667c) : AbstractC5449l.m23988G(this.f21667c);
    }

    /* JADX INFO: renamed from: X */
    int m24051X(Object obj, boolean z10) {
        int iBinarySearch = Collections.binarySearch(this.f21707e, AbstractC8985n.m38504j(obj), comparator());
        if (iBinarySearch >= 0) {
            return z10 ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    /* JADX INFO: renamed from: Y */
    int m24052Y(Object obj, boolean z10) {
        int iBinarySearch = Collections.binarySearch(this.f21707e, AbstractC8985n.m38504j(obj), comparator());
        if (iBinarySearch >= 0) {
            return z10 ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    @Override // com.google.common.collect.AbstractC5448k, com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: a */
    public AbstractC5446i mo23896a() {
        return this.f21707e;
    }

    /* JADX INFO: renamed from: a0 */
    Comparator m24053a0() {
        return this.f21667c;
    }

    @Override // com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: b */
    int mo23897b(Object[] objArr, int i10) {
        return this.f21707e.mo23897b(objArr, i10);
    }

    @Override // java.util.NavigableSet
    public Object ceiling(Object obj) {
        int iM24052Y = m24052Y(obj, true);
        if (iM24052Y == size()) {
            return null;
        }
        return this.f21707e.get(iM24052Y);
    }

    @Override // com.google.common.collect.AbstractC5445h, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (m24048Z(obj) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        if (!AbstractC5434D.m23901b(comparator(), collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        AbstractC5436F it = iterator();
        Iterator it2 = collection.iterator();
        if (!it.hasNext()) {
            return false;
        }
        Object next = it2.next();
        Object next2 = it.next();
        while (true) {
            try {
                int iM24003S = m24003S(next2, next);
                if (iM24003S < 0) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    next2 = it.next();
                } else if (iM24003S == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iM24003S > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    @Override // com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: d */
    Object[] mo23910d() {
        return this.f21707e.mo23910d();
    }

    @Override // com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: e */
    int mo23911e() {
        return this.f21707e.mo23911e();
    }

    @Override // com.google.common.collect.AbstractC5448k, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!AbstractC5434D.m23901b(this.f21667c, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            AbstractC5436F it2 = iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                Object next2 = it.next();
                if (next2 == null || m24003S(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: f */
    int mo23912f() {
        return this.f21707e.mo23912f();
    }

    @Override // java.util.SortedSet
    public Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f21707e.get(0);
    }

    @Override // java.util.NavigableSet
    public Object floor(Object obj) {
        int iM24051X = m24051X(obj, true) - 1;
        if (iM24051X == -1) {
            return null;
        }
        return this.f21707e.get(iM24051X);
    }

    @Override // com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: g */
    boolean mo23898g() {
        return this.f21707e.mo23898g();
    }

    @Override // java.util.NavigableSet
    public Object higher(Object obj) {
        int iM24052Y = m24052Y(obj, false);
        if (iM24052Y == size()) {
            return null;
        }
        return this.f21707e.get(iM24052Y);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* JADX INFO: renamed from: i */
    public AbstractC5436F iterator() {
        return this.f21707e.iterator();
    }

    @Override // java.util.SortedSet
    public Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f21707e.get(size() - 1);
    }

    @Override // java.util.NavigableSet
    public Object lower(Object obj) {
        int iM24051X = m24051X(obj, false) - 1;
        if (iM24051X == -1) {
            return null;
        }
        return this.f21707e.get(iM24051X);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f21707e.size();
    }
}
