package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.NavigableSet;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.collect.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5449l extends AbstractC5450m implements NavigableSet, InterfaceC5433C {

    /* JADX INFO: renamed from: c */
    final transient Comparator f21667c;

    /* JADX INFO: renamed from: d */
    transient AbstractC5449l f21668d;

    /* JADX INFO: renamed from: com.google.common.collect.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC5448k.a {

        /* JADX INFO: renamed from: f */
        private final Comparator f21669f;

        public a(Comparator comparator) {
            this.f21669f = (Comparator) AbstractC8985n.m38504j(comparator);
        }

        @Override // com.google.common.collect.AbstractC5448k.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a mo23985h(Object obj) {
            super.mo23985h(obj);
            return this;
        }

        /* JADX INFO: renamed from: l */
        public a m24005l(Object... objArr) {
            super.m23986i(objArr);
            return this;
        }

        /* JADX INFO: renamed from: m */
        public AbstractC5449l m24006m() {
            AbstractC5449l abstractC5449lM23987C = AbstractC5449l.m23987C(this.f21669f, this.f21640b, this.f21639a);
            this.f21640b = abstractC5449lM23987C.size();
            this.f21641c = true;
            return abstractC5449lM23987C;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.l$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        final Comparator f21670a;

        /* JADX INFO: renamed from: b */
        final Object[] f21671b;

        public b(Comparator comparator, Object[] objArr) {
            this.f21670a = comparator;
            this.f21671b = objArr;
        }

        Object readResolve() {
            return new a(this.f21670a).m24005l(this.f21671b).m24006m();
        }
    }

    AbstractC5449l(Comparator comparator) {
        this.f21667c = comparator;
    }

    /* JADX INFO: renamed from: C */
    static AbstractC5449l m23987C(Comparator comparator, int i10, Object... objArr) {
        if (i10 == 0) {
            return m23988G(comparator);
        }
        AbstractC5457t.m24033c(objArr, i10);
        Arrays.sort(objArr, 0, i10, comparator);
        int i11 = 1;
        for (int i12 = 1; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (comparator.compare(obj, objArr[i11 - 1]) != 0) {
                objArr[i11] = obj;
                i11++;
            }
        }
        Arrays.fill(objArr, i11, i10, (Object) null);
        if (i11 < objArr.length / 2) {
            objArr = Arrays.copyOf(objArr, i11);
        }
        return new C5463z(AbstractC5446i.m23926l(objArr, i11), comparator);
    }

    /* JADX INFO: renamed from: G */
    static C5463z m23988G(Comparator comparator) {
        return AbstractC5458u.m24036b().equals(comparator) ? C5463z.f21706f : new C5463z(AbstractC5446i.m23934z(), comparator);
    }

    /* JADX INFO: renamed from: K */
    public static a m23989K() {
        return new a(AbstractC5458u.m24036b());
    }

    /* JADX INFO: renamed from: L */
    public static AbstractC5449l m23990L() {
        return C5463z.f21706f;
    }

    /* JADX INFO: renamed from: T */
    static int m23991T(Comparator comparator, Object obj, Object obj2) {
        return comparator.compare(obj, obj2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    /* JADX INFO: renamed from: D */
    abstract AbstractC5449l mo23992D();

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public AbstractC5449l descendingSet() {
        AbstractC5449l abstractC5449l = this.f21668d;
        if (abstractC5449l != null) {
            return abstractC5449l;
        }
        AbstractC5449l abstractC5449lMo23992D = mo23992D();
        this.f21668d = abstractC5449lMo23992D;
        abstractC5449lMo23992D.f21668d = this;
        return abstractC5449lMo23992D;
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public AbstractC5449l headSet(Object obj) {
        return headSet(obj, false);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public AbstractC5449l headSet(Object obj, boolean z10) {
        return mo23996J(AbstractC8985n.m38504j(obj), z10);
    }

    /* JADX INFO: renamed from: J */
    abstract AbstractC5449l mo23996J(Object obj, boolean z10);

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public AbstractC5449l subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public AbstractC5449l subSet(Object obj, boolean z10, Object obj2, boolean z11) {
        AbstractC8985n.m38504j(obj);
        AbstractC8985n.m38504j(obj2);
        AbstractC8985n.m38498d(this.f21667c.compare(obj, obj2) <= 0);
        return mo23999O(obj, z10, obj2, z11);
    }

    /* JADX INFO: renamed from: O */
    abstract AbstractC5449l mo23999O(Object obj, boolean z10, Object obj2, boolean z11);

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public AbstractC5449l tailSet(Object obj) {
        return tailSet(obj, true);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public AbstractC5449l tailSet(Object obj, boolean z10) {
        return mo24002R(AbstractC8985n.m38504j(obj), z10);
    }

    /* JADX INFO: renamed from: R */
    abstract AbstractC5449l mo24002R(Object obj, boolean z10);

    /* JADX INFO: renamed from: S */
    int m24003S(Object obj, Object obj2) {
        return m23991T(this.f21667c, obj, obj2);
    }

    @Override // java.util.SortedSet, com.google.common.collect.InterfaceC5433C
    public Comparator comparator() {
        return this.f21667c;
    }

    @Override // com.google.common.collect.AbstractC5448k, com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: i */
    public abstract AbstractC5436F iterator();

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractC5448k, com.google.common.collect.AbstractC5445h
    Object writeReplace() {
        return new b(this.f21667c, toArray());
    }
}
