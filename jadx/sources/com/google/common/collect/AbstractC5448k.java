package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.collect.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5448k extends AbstractC5445h implements Set {

    /* JADX INFO: renamed from: b */
    private transient AbstractC5446i f21663b;

    /* JADX INFO: renamed from: com.google.common.collect.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends AbstractC5445h.a {

        /* JADX INFO: renamed from: d */
        Object[] f21664d;

        /* JADX INFO: renamed from: e */
        private int f21665e;

        public a() {
            super(4);
        }

        /* JADX INFO: renamed from: j */
        private void m23984j(Object obj) {
            Objects.requireNonNull(this.f21664d);
            int length = this.f21664d.length - 1;
            int iHashCode = obj.hashCode();
            int iM23908a = AbstractC5444g.m23908a(iHashCode);
            while (true) {
                int i10 = iM23908a & length;
                Object[] objArr = this.f21664d;
                Object obj2 = objArr[i10];
                if (obj2 == null) {
                    objArr[i10] = obj;
                    this.f21665e += iHashCode;
                    super.m23914d(obj);
                    return;
                } else if (obj2.equals(obj)) {
                    return;
                } else {
                    iM23908a = i10 + 1;
                }
            }
        }

        /* JADX INFO: renamed from: h */
        public a mo23985h(Object obj) {
            AbstractC8985n.m38504j(obj);
            if (this.f21664d != null && AbstractC5448k.m23972k(this.f21640b) <= this.f21664d.length) {
                m23984j(obj);
                return this;
            }
            this.f21664d = null;
            super.m23914d(obj);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public a m23986i(Object... objArr) {
            if (this.f21664d == null) {
                super.m23915e(objArr);
                return this;
            }
            for (Object obj : objArr) {
                mo23985h(obj);
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        final Object[] f21666a;

        b(Object[] objArr) {
            this.f21666a = objArr;
        }

        Object readResolve() {
            return AbstractC5448k.m23975n(this.f21666a);
        }
    }

    AbstractC5448k() {
    }

    /* JADX INFO: renamed from: A */
    private static boolean m23971A(int i10, int i11) {
        return i10 < (i11 >> 1) + (i11 >> 2);
    }

    /* JADX INFO: renamed from: k */
    static int m23972k(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= 751619276) {
            AbstractC8985n.m38499e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: renamed from: l */
    private static AbstractC5448k m23973l(int i10, Object... objArr) {
        if (i10 == 0) {
            return m23976t();
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return m23977u(obj);
        }
        int iM23972k = m23972k(i10);
        Object[] objArr2 = new Object[iM23972k];
        int i11 = iM23972k - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object objM24031a = AbstractC5457t.m24031a(objArr[i14], i14);
            int iHashCode = objM24031a.hashCode();
            int iM23908a = AbstractC5444g.m23908a(iHashCode);
            while (true) {
                int i15 = iM23908a & i11;
                Object obj2 = objArr2[i15];
                if (obj2 == null) {
                    objArr[i13] = objM24031a;
                    objArr2[i15] = objM24031a;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj2.equals(objM24031a)) {
                    break;
                }
                iM23908a++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new C5432B(obj3);
        }
        if (m23972k(i13) < iM23972k / 2) {
            return m23973l(i13, objArr);
        }
        if (m23971A(i13, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new C5462y(objArr, i12, objArr2, i11, i13);
    }

    /* JADX INFO: renamed from: m */
    public static AbstractC5448k m23974m(Collection collection) {
        if ((collection instanceof AbstractC5448k) && !(collection instanceof SortedSet)) {
            AbstractC5448k abstractC5448k = (AbstractC5448k) collection;
            if (!abstractC5448k.mo23898g()) {
                return abstractC5448k;
            }
        }
        Object[] array = collection.toArray();
        return m23973l(array.length, array);
    }

    /* JADX INFO: renamed from: n */
    public static AbstractC5448k m23975n(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? m23973l(objArr.length, (Object[]) objArr.clone()) : m23977u(objArr[0]);
        }
        return m23976t();
    }

    /* JADX INFO: renamed from: t */
    public static AbstractC5448k m23976t() {
        return C5462y.f21700o;
    }

    /* JADX INFO: renamed from: u */
    public static AbstractC5448k m23977u(Object obj) {
        return new C5432B(obj);
    }

    /* JADX INFO: renamed from: w */
    public static AbstractC5448k m23978w(Object obj, Object obj2) {
        return m23973l(2, obj, obj2);
    }

    /* JADX INFO: renamed from: x */
    public static AbstractC5448k m23979x(Object obj, Object obj2, Object obj3) {
        return m23973l(3, obj, obj2, obj3);
    }

    /* JADX INFO: renamed from: y */
    public static AbstractC5448k m23980y(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return m23973l(5, obj, obj2, obj3, obj4, obj5);
    }

    /* JADX INFO: renamed from: z */
    public static AbstractC5448k m23981z(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        AbstractC8985n.m38499e(objArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return m23973l(length, objArr2);
    }

    @Override // com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: a */
    public AbstractC5446i mo23896a() {
        AbstractC5446i abstractC5446i = this.f21663b;
        if (abstractC5446i != null) {
            return abstractC5446i;
        }
        AbstractC5446i abstractC5446iMo23982r = mo23982r();
        this.f21663b = abstractC5446iMo23982r;
        return abstractC5446iMo23982r;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC5448k) && mo23983s() && ((AbstractC5448k) obj).mo23983s() && hashCode() != obj.hashCode()) {
            return false;
        }
        return AbstractC5431A.m23892a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return AbstractC5431A.m23893b(this);
    }

    @Override // com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: i */
    public abstract AbstractC5436F iterator();

    /* JADX INFO: renamed from: r */
    AbstractC5446i mo23982r() {
        return AbstractC5446i.m23925k(toArray());
    }

    /* JADX INFO: renamed from: s */
    boolean mo23983s() {
        return false;
    }

    @Override // com.google.common.collect.AbstractC5445h
    Object writeReplace() {
        return new b(toArray());
    }
}
