package kotlin.collections;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;

/* JADX INFO: renamed from: kotlin.collections.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7966i extends AbstractC7963f {

    /* JADX INFO: renamed from: d */
    public static final a f30691d = new a(null);

    /* JADX INFO: renamed from: e */
    private static final Object[] f30692e = new Object[0];

    /* JADX INFO: renamed from: a */
    private int f30693a;

    /* JADX INFO: renamed from: b */
    private Object[] f30694b = f30692e;

    /* JADX INFO: renamed from: c */
    private int f30695c;

    /* JADX INFO: renamed from: kotlin.collections.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m34393e(int i10, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f30694b.length;
        while (i10 < length && it.hasNext()) {
            this.f30694b[i10] = it.next();
            i10++;
        }
        int i11 = this.f30693a;
        for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
            this.f30694b[i12] = it.next();
        }
        this.f30695c = size() + collection.size();
    }

    /* JADX INFO: renamed from: f */
    private final void m34394f(int i10) {
        Object[] objArr = new Object[i10];
        Object[] objArr2 = this.f30694b;
        C7970m.m34412h(objArr2, objArr, 0, this.f30693a, objArr2.length);
        Object[] objArr3 = this.f30694b;
        int length = objArr3.length;
        int i11 = this.f30693a;
        C7970m.m34412h(objArr3, objArr, length - i11, 0, i11);
        this.f30693a = 0;
        this.f30694b = objArr;
    }

    /* JADX INFO: renamed from: g */
    private final int m34395g(int i10) {
        return i10 == 0 ? C7972o.m34454L(this.f30694b) : i10 - 1;
    }

    /* JADX INFO: renamed from: i */
    private final void m34396i(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f30694b;
        if (i10 <= objArr.length) {
            return;
        }
        if (objArr == f30692e) {
            this.f30694b = new Object[AbstractC8056f.m34708c(i10, 10)];
        } else {
            m34394f(AbstractC7961d.f30682a.m34386e(objArr.length, i10));
        }
    }

    /* JADX INFO: renamed from: k */
    private final int m34397k(int i10) {
        if (i10 == C7972o.m34454L(this.f30694b)) {
            return 0;
        }
        return i10 + 1;
    }

    /* JADX INFO: renamed from: l */
    private final int m34398l(int i10) {
        return i10 < 0 ? i10 + this.f30694b.length : i10;
    }

    /* JADX INFO: renamed from: m */
    private final void m34399m(int i10, int i11) {
        if (i10 < i11) {
            C7970m.m34420p(this.f30694b, null, i10, i11);
            return;
        }
        Object[] objArr = this.f30694b;
        C7970m.m34420p(objArr, null, i10, objArr.length);
        C7970m.m34420p(this.f30694b, null, 0, i11);
    }

    /* JADX INFO: renamed from: n */
    private final int m34400n(int i10) {
        Object[] objArr = this.f30694b;
        return i10 >= objArr.length ? i10 - objArr.length : i10;
    }

    /* JADX INFO: renamed from: r */
    private final void m34401r() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: t */
    private final void m34402t(int i10, int i11) {
        int iM34400n = m34400n(this.f30693a + (i10 - 1));
        int iM34400n2 = m34400n(this.f30693a + (i11 - 1));
        while (i10 > 0) {
            int i12 = iM34400n + 1;
            int iMin = Math.min(i10, Math.min(i12, iM34400n2 + 1));
            Object[] objArr = this.f30694b;
            int i13 = iM34400n2 - iMin;
            int i14 = iM34400n - iMin;
            C7970m.m34412h(objArr, objArr, i13 + 1, i14 + 1, i12);
            iM34400n = m34398l(i14);
            iM34400n2 = m34398l(i13);
            i10 -= iMin;
        }
    }

    /* JADX INFO: renamed from: u */
    private final void m34403u(int i10, int i11) {
        int iM34400n = m34400n(this.f30693a + i11);
        int iM34400n2 = m34400n(this.f30693a + i10);
        int size = size();
        while (true) {
            size -= i11;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.f30694b;
            i11 = Math.min(size, Math.min(objArr.length - iM34400n, objArr.length - iM34400n2));
            Object[] objArr2 = this.f30694b;
            int i12 = iM34400n + i11;
            C7970m.m34412h(objArr2, objArr2, iM34400n2, iM34400n, i12);
            iM34400n = m34400n(i12);
            iM34400n2 = m34400n(iM34400n2 + i11);
        }
    }

    @Override // kotlin.collections.AbstractC7963f
    /* JADX INFO: renamed from: a */
    public int mo34349a() {
        return this.f30695c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        m34401r();
        m34396i(size() + elements.size());
        m34393e(m34400n(this.f30693a + size()), elements);
        return true;
    }

    public final void addFirst(Object obj) {
        m34401r();
        m34396i(size() + 1);
        int iM34395g = m34395g(this.f30693a);
        this.f30693a = iM34395g;
        this.f30694b[iM34395g] = obj;
        this.f30695c = size() + 1;
    }

    public final void addLast(Object obj) {
        m34401r();
        m34396i(size() + 1);
        this.f30694b[m34400n(this.f30693a + size())] = obj;
        this.f30695c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            m34401r();
            m34399m(this.f30693a, m34400n(this.f30693a + size()));
        }
        this.f30693a = 0;
        this.f30695c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // kotlin.collections.AbstractC7963f
    /* JADX INFO: renamed from: d */
    public Object mo34350d(int i10) {
        AbstractC7961d.f30682a.m34383b(i10, size());
        if (i10 == C7976s.m34529o(this)) {
            return removeLast();
        }
        if (i10 == 0) {
            return removeFirst();
        }
        m34401r();
        int iM34400n = m34400n(this.f30693a + i10);
        Object obj = this.f30694b[iM34400n];
        if (i10 < (size() >> 1)) {
            int i11 = this.f30693a;
            if (iM34400n >= i11) {
                Object[] objArr = this.f30694b;
                C7970m.m34412h(objArr, objArr, i11 + 1, i11, iM34400n);
            } else {
                Object[] objArr2 = this.f30694b;
                C7970m.m34412h(objArr2, objArr2, 1, 0, iM34400n);
                Object[] objArr3 = this.f30694b;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i12 = this.f30693a;
                C7970m.m34412h(objArr3, objArr3, i12 + 1, i12, objArr3.length - 1);
            }
            Object[] objArr4 = this.f30694b;
            int i13 = this.f30693a;
            objArr4[i13] = null;
            this.f30693a = m34397k(i13);
        } else {
            int iM34400n2 = m34400n(this.f30693a + C7976s.m34529o(this));
            if (iM34400n <= iM34400n2) {
                Object[] objArr5 = this.f30694b;
                C7970m.m34412h(objArr5, objArr5, iM34400n, iM34400n + 1, iM34400n2 + 1);
            } else {
                Object[] objArr6 = this.f30694b;
                C7970m.m34412h(objArr6, objArr6, iM34400n, iM34400n + 1, objArr6.length);
                Object[] objArr7 = this.f30694b;
                objArr7[objArr7.length - 1] = objArr7[0];
                C7970m.m34412h(objArr7, objArr7, 0, 1, iM34400n2 + 1);
            }
            this.f30694b[iM34400n2] = null;
        }
        this.f30695c = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        AbstractC7961d.f30682a.m34383b(i10, size());
        return this.f30694b[m34400n(this.f30693a + i10)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i10;
        int iM34400n = m34400n(this.f30693a + size());
        int length = this.f30693a;
        if (length < iM34400n) {
            while (length < iM34400n) {
                if (Intrinsics.m34617b(obj, this.f30694b[length])) {
                    i10 = this.f30693a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iM34400n) {
            return -1;
        }
        int length2 = this.f30694b.length;
        while (length < length2) {
            if (Intrinsics.m34617b(obj, this.f30694b[length])) {
                i10 = this.f30693a;
            } else {
                length++;
            }
        }
        for (int i11 = 0; i11 < iM34400n; i11++) {
            if (Intrinsics.m34617b(obj, this.f30694b[i11])) {
                length = i11 + this.f30694b.length;
                i10 = this.f30693a;
            }
        }
        return -1;
        return length - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iM34454L;
        int i10;
        int iM34400n = m34400n(this.f30693a + size());
        int i11 = this.f30693a;
        if (i11 < iM34400n) {
            iM34454L = iM34400n - 1;
            if (i11 <= iM34454L) {
                while (!Intrinsics.m34617b(obj, this.f30694b[iM34454L])) {
                    if (iM34454L != i11) {
                        iM34454L--;
                    }
                }
                i10 = this.f30693a;
                return iM34454L - i10;
            }
            return -1;
        }
        if (i11 > iM34400n) {
            for (int i12 = iM34400n - 1; -1 < i12; i12--) {
                if (Intrinsics.m34617b(obj, this.f30694b[i12])) {
                    iM34454L = i12 + this.f30694b.length;
                    i10 = this.f30693a;
                    return iM34454L - i10;
                }
            }
            iM34454L = C7972o.m34454L(this.f30694b);
            int i13 = this.f30693a;
            if (i13 <= iM34454L) {
                while (!Intrinsics.m34617b(obj, this.f30694b[iM34454L])) {
                    if (iM34454L != i13) {
                        iM34454L--;
                    }
                }
                i10 = this.f30693a;
                return iM34454L - i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        mo34350d(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection elements) {
        int iM34400n;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f30694b.length != 0) {
            int iM34400n2 = m34400n(this.f30693a + size());
            int i10 = this.f30693a;
            if (i10 < iM34400n2) {
                iM34400n = i10;
                while (i10 < iM34400n2) {
                    Object obj = this.f30694b[i10];
                    if (elements.contains(obj)) {
                        z10 = true;
                    } else {
                        this.f30694b[iM34400n] = obj;
                        iM34400n++;
                    }
                    i10++;
                }
                C7970m.m34420p(this.f30694b, null, iM34400n, iM34400n2);
            } else {
                int length = this.f30694b.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.f30694b;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.f30694b[i11] = obj2;
                        i11++;
                    }
                    i10++;
                }
                iM34400n = m34400n(i11);
                for (int i12 = 0; i12 < iM34400n2; i12++) {
                    Object[] objArr2 = this.f30694b;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.f30694b[iM34400n] = obj3;
                        iM34400n = m34397k(iM34400n);
                    }
                }
                z10 = z11;
            }
            if (z10) {
                m34401r();
                this.f30695c = m34398l(iM34400n - this.f30693a);
            }
        }
        return z10;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m34401r();
        Object[] objArr = this.f30694b;
        int i10 = this.f30693a;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.f30693a = m34397k(i10);
        this.f30695c = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m34401r();
        int iM34400n = m34400n(this.f30693a + C7976s.m34529o(this));
        Object[] objArr = this.f30694b;
        Object obj = objArr[iM34400n];
        objArr[iM34400n] = null;
        this.f30695c = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        AbstractC7961d.f30682a.m34385d(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == 0) {
            return;
        }
        if (i12 == size()) {
            clear();
            return;
        }
        if (i12 == 1) {
            mo34350d(i10);
            return;
        }
        m34401r();
        if (i10 < size() - i11) {
            m34402t(i10, i11);
            int iM34400n = m34400n(this.f30693a + i12);
            m34399m(this.f30693a, iM34400n);
            this.f30693a = iM34400n;
        } else {
            m34403u(i10, i11);
            int iM34400n2 = m34400n(this.f30693a + size());
            m34399m(m34398l(iM34400n2 - i12), iM34400n2);
        }
        this.f30695c = size() - i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection elements) {
        int iM34400n;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f30694b.length != 0) {
            int iM34400n2 = m34400n(this.f30693a + size());
            int i10 = this.f30693a;
            if (i10 < iM34400n2) {
                iM34400n = i10;
                while (i10 < iM34400n2) {
                    Object obj = this.f30694b[i10];
                    if (elements.contains(obj)) {
                        this.f30694b[iM34400n] = obj;
                        iM34400n++;
                    } else {
                        z10 = true;
                    }
                    i10++;
                }
                C7970m.m34420p(this.f30694b, null, iM34400n, iM34400n2);
            } else {
                int length = this.f30694b.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.f30694b;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        this.f30694b[i11] = obj2;
                        i11++;
                    } else {
                        z11 = true;
                    }
                    i10++;
                }
                iM34400n = m34400n(i11);
                for (int i12 = 0; i12 < iM34400n2; i12++) {
                    Object[] objArr2 = this.f30694b;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        this.f30694b[iM34400n] = obj3;
                        iM34400n = m34397k(iM34400n);
                    } else {
                        z11 = true;
                    }
                }
                z10 = z11;
            }
            if (z10) {
                m34401r();
                this.f30695c = m34398l(iM34400n - this.f30693a);
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: s */
    public final Object m34404s() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        AbstractC7961d.f30682a.m34383b(i10, size());
        int iM34400n = m34400n(this.f30693a + i10);
        Object[] objArr = this.f30694b;
        Object obj2 = objArr[iM34400n];
        objArr[iM34400n] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        if (array.length < size()) {
            array = C7968k.m34405a(array, size());
        }
        Object[] objArr = array;
        int iM34400n = m34400n(this.f30693a + size());
        int i10 = this.f30693a;
        if (i10 < iM34400n) {
            C7970m.m34415k(this.f30694b, objArr, 0, i10, iM34400n, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f30694b;
            C7970m.m34412h(objArr2, objArr, 0, this.f30693a, objArr2.length);
            Object[] objArr3 = this.f30694b;
            C7970m.m34412h(objArr3, objArr, objArr3.length - this.f30693a, 0, iM34400n);
        }
        return C7975r.m34521g(size(), objArr);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        AbstractC7961d.f30682a.m34384c(i10, size());
        if (i10 == size()) {
            addLast(obj);
            return;
        }
        if (i10 == 0) {
            addFirst(obj);
            return;
        }
        m34401r();
        m34396i(size() + 1);
        int iM34400n = m34400n(this.f30693a + i10);
        if (i10 < ((size() + 1) >> 1)) {
            int iM34395g = m34395g(iM34400n);
            int iM34395g2 = m34395g(this.f30693a);
            int i11 = this.f30693a;
            if (iM34395g >= i11) {
                Object[] objArr = this.f30694b;
                objArr[iM34395g2] = objArr[i11];
                C7970m.m34412h(objArr, objArr, i11, i11 + 1, iM34395g + 1);
            } else {
                Object[] objArr2 = this.f30694b;
                C7970m.m34412h(objArr2, objArr2, i11 - 1, i11, objArr2.length);
                Object[] objArr3 = this.f30694b;
                objArr3[objArr3.length - 1] = objArr3[0];
                C7970m.m34412h(objArr3, objArr3, 0, 1, iM34395g + 1);
            }
            this.f30694b[iM34395g] = obj;
            this.f30693a = iM34395g2;
        } else {
            int iM34400n2 = m34400n(this.f30693a + size());
            if (iM34400n < iM34400n2) {
                Object[] objArr4 = this.f30694b;
                C7970m.m34412h(objArr4, objArr4, iM34400n + 1, iM34400n, iM34400n2);
            } else {
                Object[] objArr5 = this.f30694b;
                C7970m.m34412h(objArr5, objArr5, 1, 0, iM34400n2);
                Object[] objArr6 = this.f30694b;
                objArr6[0] = objArr6[objArr6.length - 1];
                C7970m.m34412h(objArr6, objArr6, iM34400n + 1, iM34400n, objArr6.length - 1);
            }
            this.f30694b[iM34400n] = obj;
        }
        this.f30695c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        AbstractC7961d.f30682a.m34384c(i10, size());
        if (elements.isEmpty()) {
            return false;
        }
        if (i10 == size()) {
            return addAll(elements);
        }
        m34401r();
        m34396i(size() + elements.size());
        int iM34400n = m34400n(this.f30693a + size());
        int iM34400n2 = m34400n(this.f30693a + i10);
        int size = elements.size();
        if (i10 < ((size() + 1) >> 1)) {
            int i11 = this.f30693a;
            int length = i11 - size;
            if (iM34400n2 < i11) {
                Object[] objArr = this.f30694b;
                C7970m.m34412h(objArr, objArr, length, i11, objArr.length);
                if (size >= iM34400n2) {
                    Object[] objArr2 = this.f30694b;
                    C7970m.m34412h(objArr2, objArr2, objArr2.length - size, 0, iM34400n2);
                } else {
                    Object[] objArr3 = this.f30694b;
                    C7970m.m34412h(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f30694b;
                    C7970m.m34412h(objArr4, objArr4, 0, size, iM34400n2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f30694b;
                C7970m.m34412h(objArr5, objArr5, length, i11, iM34400n2);
            } else {
                Object[] objArr6 = this.f30694b;
                length += objArr6.length;
                int i12 = iM34400n2 - i11;
                int length2 = objArr6.length - length;
                if (length2 >= i12) {
                    C7970m.m34412h(objArr6, objArr6, length, i11, iM34400n2);
                } else {
                    C7970m.m34412h(objArr6, objArr6, length, i11, i11 + length2);
                    Object[] objArr7 = this.f30694b;
                    C7970m.m34412h(objArr7, objArr7, 0, this.f30693a + length2, iM34400n2);
                }
            }
            this.f30693a = length;
            m34393e(m34398l(iM34400n2 - size), elements);
        } else {
            int i13 = iM34400n2 + size;
            if (iM34400n2 < iM34400n) {
                int i14 = size + iM34400n;
                Object[] objArr8 = this.f30694b;
                if (i14 <= objArr8.length) {
                    C7970m.m34412h(objArr8, objArr8, i13, iM34400n2, iM34400n);
                } else if (i13 >= objArr8.length) {
                    C7970m.m34412h(objArr8, objArr8, i13 - objArr8.length, iM34400n2, iM34400n);
                } else {
                    int length3 = iM34400n - (i14 - objArr8.length);
                    C7970m.m34412h(objArr8, objArr8, 0, length3, iM34400n);
                    Object[] objArr9 = this.f30694b;
                    C7970m.m34412h(objArr9, objArr9, i13, iM34400n2, length3);
                }
            } else {
                Object[] objArr10 = this.f30694b;
                C7970m.m34412h(objArr10, objArr10, size, 0, iM34400n);
                Object[] objArr11 = this.f30694b;
                if (i13 >= objArr11.length) {
                    C7970m.m34412h(objArr11, objArr11, i13 - objArr11.length, iM34400n2, objArr11.length);
                } else {
                    C7970m.m34412h(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f30694b;
                    C7970m.m34412h(objArr12, objArr12, i13, iM34400n2, objArr12.length - size);
                }
            }
            m34393e(iM34400n2, elements);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
