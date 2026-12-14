package androidx.collection;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p515q.AbstractC8655a;
import p623y8.InterfaceC9410b;
import p623y8.InterfaceC9414f;

/* JADX INFO: renamed from: androidx.collection.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3488b implements Collection, Set, InterfaceC9410b, InterfaceC9414f {

    /* JADX INFO: renamed from: a */
    private int[] f13005a;

    /* JADX INFO: renamed from: b */
    private Object[] f13006b;

    /* JADX INFO: renamed from: c */
    private int f13007c;

    /* JADX INFO: renamed from: androidx.collection.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class a extends AbstractC3491e {
        public a() {
            super(C3488b.this.m14130g());
        }

        @Override // androidx.collection.AbstractC3491e
        /* JADX INFO: renamed from: d */
        protected Object mo14123d(int i10) {
            return C3488b.this.m14135n(i10);
        }

        @Override // androidx.collection.AbstractC3491e
        /* JADX INFO: renamed from: e */
        protected void mo14124e(int i10) {
            C3488b.this.m14131i(i10);
        }
    }

    public C3488b() {
        this(0, 1, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m14126a(int i10) {
        int iM14130g = m14130g();
        if (m14128e().length < i10) {
            int[] iArrM14128e = m14128e();
            Object[] objArrM14127d = m14127d();
            AbstractC3490d.m14137a(this, i10);
            if (m14130g() > 0) {
                AbstractC7967j.m34414j(iArrM14128e, m14128e(), 0, 0, m14130g(), 6, null);
                AbstractC7967j.m34415k(objArrM14127d, m14127d(), 0, 0, m14130g(), 6, null);
            }
        }
        if (m14130g() != iM14130g) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i10;
        int iM14139c;
        int iM14130g = m14130g();
        if (obj == null) {
            iM14139c = AbstractC3490d.m14140d(this);
            i10 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i10 = iHashCode;
            iM14139c = AbstractC3490d.m14139c(this, obj, iHashCode);
        }
        if (iM14139c >= 0) {
            return false;
        }
        int i11 = ~iM14139c;
        if (iM14130g >= m14128e().length) {
            int i12 = 8;
            if (iM14130g >= 8) {
                i12 = (iM14130g >> 1) + iM14130g;
            } else if (iM14130g < 4) {
                i12 = 4;
            }
            int[] iArrM14128e = m14128e();
            Object[] objArrM14127d = m14127d();
            AbstractC3490d.m14137a(this, i12);
            if (iM14130g != m14130g()) {
                throw new ConcurrentModificationException();
            }
            if (!(m14128e().length == 0)) {
                AbstractC7967j.m34414j(iArrM14128e, m14128e(), 0, 0, iArrM14128e.length, 6, null);
                AbstractC7967j.m34415k(objArrM14127d, m14127d(), 0, 0, objArrM14127d.length, 6, null);
            }
        }
        if (i11 < iM14130g) {
            int i13 = i11 + 1;
            AbstractC7967j.m34410f(m14128e(), m14128e(), i13, i11, iM14130g);
            AbstractC7967j.m34412h(m14127d(), m14127d(), i13, i11, iM14130g);
        }
        if (iM14130g != m14130g() || i11 >= m14128e().length) {
            throw new ConcurrentModificationException();
        }
        m14128e()[i11] = i10;
        m14127d()[i11] = obj;
        m14134m(m14130g() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        m14126a(m14130g() + elements.size());
        Iterator it = elements.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (m14130g() != 0) {
            m14133l(AbstractC8655a.f32508a);
            m14132k(AbstractC8655a.f32510c);
            m14134m(0);
        }
        if (m14130g() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final Object[] m14127d() {
        return this.f13006b;
    }

    /* JADX INFO: renamed from: e */
    public final int[] m14128e() {
        return this.f13005a;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int iM14130g = m14130g();
            for (int i10 = 0; i10 < iM14130g; i10++) {
                if (!((Set) obj).contains(m14135n(i10))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public int m14129f() {
        return this.f13007c;
    }

    /* JADX INFO: renamed from: g */
    public final int m14130g() {
        return this.f13007c;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArrM14128e = m14128e();
        int iM14130g = m14130g();
        int i10 = 0;
        for (int i11 = 0; i11 < iM14130g; i11++) {
            i10 += iArrM14128e[i11];
        }
        return i10;
    }

    /* JADX INFO: renamed from: i */
    public final Object m14131i(int i10) {
        int i11;
        Object[] objArr;
        int iM14130g = m14130g();
        Object obj = m14127d()[i10];
        if (iM14130g <= 1) {
            clear();
            return obj;
        }
        int i12 = iM14130g - 1;
        if (m14128e().length <= 8 || m14130g() >= m14128e().length / 3) {
            if (i10 < i12) {
                int i13 = i10 + 1;
                AbstractC7967j.m34410f(m14128e(), m14128e(), i10, i13, iM14130g);
                AbstractC7967j.m34412h(m14127d(), m14127d(), i10, i13, iM14130g);
            }
            m14127d()[i12] = null;
        } else {
            int iM14130g2 = m14130g() > 8 ? m14130g() + (m14130g() >> 1) : 8;
            int[] iArrM14128e = m14128e();
            Object[] objArrM14127d = m14127d();
            AbstractC3490d.m14137a(this, iM14130g2);
            if (i10 > 0) {
                AbstractC7967j.m34414j(iArrM14128e, m14128e(), 0, 0, i10, 6, null);
                objArr = objArrM14127d;
                AbstractC7967j.m34415k(objArr, m14127d(), 0, 0, i10, 6, null);
                i11 = i10;
            } else {
                i11 = i10;
                objArr = objArrM14127d;
            }
            if (i11 < i12) {
                int i14 = i11 + 1;
                AbstractC7967j.m34410f(iArrM14128e, m14128e(), i11, i14, iM14130g);
                AbstractC7967j.m34412h(objArr, m14127d(), i11, i14, iM14130g);
            }
        }
        if (iM14130g != m14130g()) {
            throw new ConcurrentModificationException();
        }
        m14134m(i12);
        return obj;
    }

    public final int indexOf(Object obj) {
        return obj == null ? AbstractC3490d.m14140d(this) : AbstractC3490d.m14139c(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return m14130g() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new a();
    }

    /* JADX INFO: renamed from: k */
    public final void m14132k(Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<set-?>");
        this.f13006b = objArr;
    }

    /* JADX INFO: renamed from: l */
    public final void m14133l(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.f13005a = iArr;
    }

    /* JADX INFO: renamed from: m */
    public final void m14134m(int i10) {
        this.f13007c = i10;
    }

    /* JADX INFO: renamed from: n */
    public final Object m14135n(int i10) {
        return m14127d()[i10];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        m14131i(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z10 = false;
        for (int iM14130g = m14130g() - 1; -1 < iM14130g; iM14130g--) {
            if (!CollectionsKt.m34271Y(elements, m14127d()[iM14130g])) {
                m14131i(iM14130g);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return m14129f();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return AbstractC7967j.m34417m(this.f13006b, 0, this.f13007c);
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(m14130g() * 14);
        sb2.append('{');
        int iM14130g = m14130g();
        for (int i10 = 0; i10 < iM14130g; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Object objM14135n = m14135n(i10);
            if (objM14135n != this) {
                sb2.append(objM14135n);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public C3488b(int i10) {
        this.f13005a = AbstractC8655a.f32508a;
        this.f13006b = AbstractC8655a.f32510c;
        if (i10 > 0) {
            AbstractC3490d.m14137a(this, i10);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        Object[] result = AbstractC3489c.m14136a(array, this.f13007c);
        AbstractC7967j.m34412h(this.f13006b, result, 0, 0, this.f13007c);
        Intrinsics.checkNotNullExpressionValue(result, "result");
        return result;
    }

    public /* synthetic */ C3488b(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}
