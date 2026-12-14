package androidx.collection;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p515q.AbstractC8655a;

/* JADX INFO: renamed from: androidx.collection.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3503q {

    /* JADX INFO: renamed from: a */
    private int[] f13038a;

    /* JADX INFO: renamed from: b */
    private Object[] f13039b;

    /* JADX INFO: renamed from: c */
    private int f13040c;

    public C3503q() {
        this(0, 1, null);
    }

    /* JADX INFO: renamed from: d */
    private final int m14191d(Object obj, int i10) {
        int i11 = this.f13040c;
        if (i11 == 0) {
            return -1;
        }
        int iM37218a = AbstractC8655a.m37218a(this.f13038a, i11, i10);
        if (iM37218a < 0 || Intrinsics.m34617b(obj, this.f13039b[iM37218a << 1])) {
            return iM37218a;
        }
        int i12 = iM37218a + 1;
        while (i12 < i11 && this.f13038a[i12] == i10) {
            if (Intrinsics.m34617b(obj, this.f13039b[i12 << 1])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iM37218a - 1; i13 >= 0 && this.f13038a[i13] == i10; i13--) {
            if (Intrinsics.m34617b(obj, this.f13039b[i13 << 1])) {
                return i13;
            }
        }
        return ~i12;
    }

    /* JADX INFO: renamed from: f */
    private final int m14192f() {
        int i10 = this.f13040c;
        if (i10 == 0) {
            return -1;
        }
        int iM37218a = AbstractC8655a.m37218a(this.f13038a, i10, 0);
        if (iM37218a < 0 || this.f13039b[iM37218a << 1] == null) {
            return iM37218a;
        }
        int i11 = iM37218a + 1;
        while (i11 < i10 && this.f13038a[i11] == 0) {
            if (this.f13039b[i11 << 1] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iM37218a - 1; i12 >= 0 && this.f13038a[i12] == 0; i12--) {
            if (this.f13039b[i12 << 1] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    /* JADX INFO: renamed from: a */
    public final int m14193a(Object obj) {
        int i10 = this.f13040c * 2;
        Object[] objArr = this.f13039b;
        if (obj == null) {
            for (int i11 = 1; i11 < i10; i11 += 2) {
                if (objArr[i11] == null) {
                    return i11 >> 1;
                }
            }
            return -1;
        }
        for (int i12 = 1; i12 < i10; i12 += 2) {
            if (Intrinsics.m34617b(obj, objArr[i12])) {
                return i12 >> 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public void m14194c(int i10) {
        int i11 = this.f13040c;
        int[] iArr = this.f13038a;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f13038a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f13039b, i10 * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f13039b = objArrCopyOf;
        }
        if (this.f13040c != i11) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        if (this.f13040c > 0) {
            this.f13038a = AbstractC8655a.f32508a;
            this.f13039b = AbstractC8655a.f32510c;
            this.f13040c = 0;
        }
        if (this.f13040c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return m14195e(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return m14193a(obj) >= 0;
    }

    /* JADX INFO: renamed from: e */
    public int m14195e(Object obj) {
        return obj == null ? m14192f() : m14191d(obj, obj.hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C3503q) {
                if (size() != ((C3503q) obj).size()) {
                    return false;
                }
                C3503q c3503q = (C3503q) obj;
                int i10 = this.f13040c;
                for (int i11 = 0; i11 < i10; i11++) {
                    Object objM14196g = m14196g(i11);
                    Object objM14200k = m14200k(i11);
                    Object obj2 = c3503q.get(objM14196g);
                    if (objM14200k == null) {
                        if (obj2 != null || !c3503q.containsKey(objM14196g)) {
                            return false;
                        }
                    } else if (!Intrinsics.m34617b(objM14200k, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || size() != ((Map) obj).size()) {
                return false;
            }
            int i12 = this.f13040c;
            for (int i13 = 0; i13 < i12; i13++) {
                Object objM14196g2 = m14196g(i13);
                Object objM14200k2 = m14200k(i13);
                Object obj3 = ((Map) obj).get(objM14196g2);
                if (objM14200k2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objM14196g2)) {
                        return false;
                    }
                } else if (!Intrinsics.m34617b(objM14200k2, obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public Object m14196g(int i10) {
        if (i10 >= 0 && i10 < this.f13040c) {
            return this.f13039b[i10 << 1];
        }
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i10).toString());
    }

    public Object get(Object obj) {
        int iM14195e = m14195e(obj);
        if (iM14195e >= 0) {
            return this.f13039b[(iM14195e << 1) + 1];
        }
        return null;
    }

    public Object getOrDefault(Object obj, Object obj2) {
        int iM14195e = m14195e(obj);
        return iM14195e >= 0 ? this.f13039b[(iM14195e << 1) + 1] : obj2;
    }

    /* JADX INFO: renamed from: h */
    public void m14197h(C3503q map) {
        Intrinsics.checkNotNullParameter(map, "map");
        int i10 = map.f13040c;
        m14194c(this.f13040c + i10);
        if (this.f13040c != 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                put(map.m14196g(i11), map.m14200k(i11));
            }
        } else if (i10 > 0) {
            AbstractC7967j.m34410f(map.f13038a, this.f13038a, 0, 0, i10);
            AbstractC7967j.m34412h(map.f13039b, this.f13039b, 0, 0, i10 << 1);
            this.f13040c = i10;
        }
    }

    public int hashCode() {
        int[] iArr = this.f13038a;
        Object[] objArr = this.f13039b;
        int i10 = this.f13040c;
        int i11 = 1;
        int i12 = 0;
        int iHashCode = 0;
        while (i12 < i10) {
            Object obj = objArr[i11];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i12];
            i12++;
            i11 += 2;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public Object m14198i(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f13040c)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i10).toString());
        }
        Object[] objArr = this.f13039b;
        int i12 = i10 << 1;
        Object obj = objArr[i12 + 1];
        if (i11 <= 1) {
            clear();
            return obj;
        }
        int i13 = i11 - 1;
        int[] iArr = this.f13038a;
        if (iArr.length <= 8 || i11 >= iArr.length / 3) {
            if (i10 < i13) {
                int i14 = i10 + 1;
                AbstractC7967j.m34410f(iArr, iArr, i10, i14, i11);
                Object[] objArr2 = this.f13039b;
                AbstractC7967j.m34412h(objArr2, objArr2, i12, i14 << 1, i11 << 1);
            }
            Object[] objArr3 = this.f13039b;
            int i15 = i13 << 1;
            objArr3[i15] = null;
            objArr3[i15 + 1] = null;
        } else {
            int i16 = i11 > 8 ? i11 + (i11 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i16);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f13038a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f13039b, i16 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f13039b = objArrCopyOf;
            if (i11 != this.f13040c) {
                throw new ConcurrentModificationException();
            }
            if (i10 > 0) {
                AbstractC7967j.m34410f(iArr, this.f13038a, 0, 0, i10);
                AbstractC7967j.m34412h(objArr, this.f13039b, 0, 0, i12);
            }
            if (i10 < i13) {
                int i17 = i10 + 1;
                AbstractC7967j.m34410f(iArr, this.f13038a, i10, i17, i11);
                AbstractC7967j.m34412h(objArr, this.f13039b, i12, i17 << 1, i11 << 1);
            }
        }
        if (i11 != this.f13040c) {
            throw new ConcurrentModificationException();
        }
        this.f13040c = i13;
        return obj;
    }

    public boolean isEmpty() {
        return this.f13040c <= 0;
    }

    /* JADX INFO: renamed from: j */
    public Object m14199j(int i10, Object obj) {
        if (i10 < 0 || i10 >= this.f13040c) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i10).toString());
        }
        int i11 = (i10 << 1) + 1;
        Object[] objArr = this.f13039b;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        return obj2;
    }

    /* JADX INFO: renamed from: k */
    public Object m14200k(int i10) {
        if (i10 >= 0 && i10 < this.f13040c) {
            return this.f13039b[(i10 << 1) + 1];
        }
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i10).toString());
    }

    public Object put(Object obj, Object obj2) {
        int i10 = this.f13040c;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iM14191d = obj != null ? m14191d(obj, iHashCode) : m14192f();
        if (iM14191d >= 0) {
            int i11 = (iM14191d << 1) + 1;
            Object[] objArr = this.f13039b;
            Object obj3 = objArr[i11];
            objArr[i11] = obj2;
            return obj3;
        }
        int i12 = ~iM14191d;
        int[] iArr = this.f13038a;
        if (i10 >= iArr.length) {
            int i13 = 8;
            if (i10 >= 8) {
                i13 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i13 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f13038a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f13039b, i13 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f13039b = objArrCopyOf;
            if (i10 != this.f13040c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i12 < i10) {
            int[] iArr2 = this.f13038a;
            int i14 = i12 + 1;
            AbstractC7967j.m34410f(iArr2, iArr2, i14, i12, i10);
            Object[] objArr2 = this.f13039b;
            AbstractC7967j.m34412h(objArr2, objArr2, i14 << 1, i12 << 1, this.f13040c << 1);
        }
        int i15 = this.f13040c;
        if (i10 == i15) {
            int[] iArr3 = this.f13038a;
            if (i12 < iArr3.length) {
                iArr3[i12] = iHashCode;
                Object[] objArr3 = this.f13039b;
                int i16 = i12 << 1;
                objArr3[i16] = obj;
                objArr3[i16 + 1] = obj2;
                this.f13040c = i15 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iM14195e = m14195e(obj);
        if (iM14195e >= 0) {
            return m14198i(iM14195e);
        }
        return null;
    }

    public Object replace(Object obj, Object obj2) {
        int iM14195e = m14195e(obj);
        if (iM14195e >= 0) {
            return m14199j(iM14195e, obj2);
        }
        return null;
    }

    public int size() {
        return this.f13040c;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f13040c * 28);
        sb2.append('{');
        int i10 = this.f13040c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            Object objM14196g = m14196g(i11);
            if (objM14196g != sb2) {
                sb2.append(objM14196g);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            Object objM14200k = m14200k(i11);
            if (objM14200k != sb2) {
                sb2.append(objM14200k);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public C3503q(int i10) {
        this.f13038a = i10 == 0 ? AbstractC8655a.f32508a : new int[i10];
        this.f13039b = i10 == 0 ? AbstractC8655a.f32510c : new Object[i10 << 1];
    }

    public boolean remove(Object obj, Object obj2) {
        int iM14195e = m14195e(obj);
        if (iM14195e < 0 || !Intrinsics.m34617b(obj2, m14200k(iM14195e))) {
            return false;
        }
        m14198i(iM14195e);
        return true;
    }

    public boolean replace(Object obj, Object obj2, Object obj3) {
        int iM14195e = m14195e(obj);
        if (iM14195e < 0 || !Intrinsics.m34617b(obj2, m14200k(iM14195e))) {
            return false;
        }
        m14199j(iM14195e, obj3);
        return true;
    }

    public /* synthetic */ C3503q(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }

    public C3503q(C3503q c3503q) {
        this(0, 1, null);
        if (c3503q != null) {
            m14197h(c3503q);
        }
    }
}
