package com.google.common.collect;

import com.google.android.gms.common.api.Api;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.collect.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5445h extends AbstractCollection implements Serializable {

    /* JADX INFO: renamed from: a */
    private static final Object[] f21638a = new Object[0];

    /* JADX INFO: renamed from: com.google.common.collect.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static abstract class a extends b {

        /* JADX INFO: renamed from: a */
        Object[] f21639a;

        /* JADX INFO: renamed from: b */
        int f21640b;

        /* JADX INFO: renamed from: c */
        boolean f21641c;

        a(int i10) {
            AbstractC5440c.m23904b(i10, "initialCapacity");
            this.f21639a = new Object[i10];
            this.f21640b = 0;
        }

        /* JADX INFO: renamed from: g */
        private void m23913g(int i10) {
            Object[] objArr = this.f21639a;
            if (objArr.length < i10) {
                this.f21639a = Arrays.copyOf(objArr, b.m23917c(objArr.length, i10));
                this.f21641c = false;
            } else if (this.f21641c) {
                this.f21639a = (Object[]) objArr.clone();
                this.f21641c = false;
            }
        }

        /* JADX INFO: renamed from: d */
        public a m23914d(Object obj) {
            AbstractC8985n.m38504j(obj);
            m23913g(this.f21640b + 1);
            Object[] objArr = this.f21639a;
            int i10 = this.f21640b;
            this.f21640b = i10 + 1;
            objArr[i10] = obj;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m23915e(Object... objArr) {
            m23916f(objArr, objArr.length);
            return this;
        }

        /* JADX INFO: renamed from: f */
        final void m23916f(Object[] objArr, int i10) {
            AbstractC5457t.m24033c(objArr, i10);
            m23913g(this.f21640b + i10);
            System.arraycopy(objArr, 0, this.f21639a, this.f21640b, i10);
            this.f21640b += i10;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class b {
        b() {
        }

        /* JADX INFO: renamed from: c */
        static int m23917c(int i10, int i11) {
            if (i11 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = i10 + (i10 >> 1) + 1;
            if (iHighestOneBit < i11) {
                iHighestOneBit = Integer.highestOneBit(i11 - 1) << 1;
            }
            return iHighestOneBit < 0 ? Api.BaseClientBuilder.API_PRIORITY_OTHER : iHighestOneBit;
        }

        /* JADX INFO: renamed from: a */
        public abstract b mo23918a(Object obj);

        /* JADX INFO: renamed from: b */
        public b m23919b(Iterator it) {
            while (it.hasNext()) {
                mo23918a(it.next());
            }
            return this;
        }
    }

    AbstractC5445h() {
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC5446i mo23896a();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: b */
    abstract int mo23897b(Object[] objArr, int i10);

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(Object obj);

    /* JADX INFO: renamed from: d */
    Object[] mo23910d() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    int mo23911e() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: f */
    int mo23912f() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: g */
    abstract boolean mo23898g();

    /* JADX INFO: renamed from: i */
    public abstract AbstractC5436F iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f21638a);
    }

    Object writeReplace() {
        return new AbstractC5446i.d(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        AbstractC8985n.m38504j(objArr);
        int size = size();
        if (objArr.length < size) {
            Object[] objArrMo23910d = mo23910d();
            if (objArrMo23910d != null) {
                return AbstractC5459v.m24038a(objArrMo23910d, mo23912f(), mo23911e(), objArr);
            }
            objArr = AbstractC5457t.m24034d(objArr, size);
        } else if (objArr.length > size) {
            objArr[size] = null;
        }
        mo23897b(objArr, 0);
        return objArr;
    }
}
