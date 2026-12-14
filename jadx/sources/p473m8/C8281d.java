package p473m8;

import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.collections.AbstractC7961d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p623y8.InterfaceC9409a;
import p623y8.InterfaceC9413e;

/* JADX INFO: renamed from: m8.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8281d implements Map, Serializable, InterfaceC9413e {

    /* JADX INFO: renamed from: t */
    public static final a f31334t = new a(null);

    /* JADX INFO: renamed from: u */
    private static final C8281d f31335u;

    /* JADX INFO: renamed from: a */
    private Object[] f31336a;

    /* JADX INFO: renamed from: b */
    private Object[] f31337b;

    /* JADX INFO: renamed from: c */
    private int[] f31338c;

    /* JADX INFO: renamed from: d */
    private int[] f31339d;

    /* JADX INFO: renamed from: e */
    private int f31340e;

    /* JADX INFO: renamed from: f */
    private int f31341f;

    /* JADX INFO: renamed from: i */
    private int f31342i;

    /* JADX INFO: renamed from: n */
    private int f31343n;

    /* JADX INFO: renamed from: o */
    private int f31344o;

    /* JADX INFO: renamed from: p */
    private C8283f f31345p;

    /* JADX INFO: renamed from: q */
    private C8284g f31346q;

    /* JADX INFO: renamed from: r */
    private C8282e f31347r;

    /* JADX INFO: renamed from: s */
    private boolean f31348s;

    /* JADX INFO: renamed from: m8.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final int m35481c(int i10) {
            return Integer.highestOneBit(AbstractC8056f.m34708c(i10, 1) * 3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final int m35482d(int i10) {
            return Integer.numberOfLeadingZeros(i10) + 1;
        }

        /* JADX INFO: renamed from: e */
        public final C8281d m35483e() {
            return C8281d.f31335u;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: m8.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends d implements Iterator, InterfaceC9409a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C8281d map) {
            super(map);
            Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public c next() {
            m35488d();
            if (m35489e() >= m35491g().f31341f) {
                throw new NoSuchElementException();
            }
            int iM35489e = m35489e();
            m35493i(iM35489e + 1);
            m35494j(iM35489e);
            c cVar = new c(m35491g(), m35490f());
            m35492h();
            return cVar;
        }

        /* JADX INFO: renamed from: l */
        public final void m35485l(StringBuilder sb2) {
            Intrinsics.checkNotNullParameter(sb2, "sb");
            if (m35489e() >= m35491g().f31341f) {
                throw new NoSuchElementException();
            }
            int iM35489e = m35489e();
            m35493i(iM35489e + 1);
            m35494j(iM35489e);
            Object obj = m35491g().f31336a[m35490f()];
            if (obj == m35491g()) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj);
            }
            sb2.append('=');
            Object[] objArr = m35491g().f31337b;
            Intrinsics.m34619d(objArr);
            Object obj2 = objArr[m35490f()];
            if (obj2 == m35491g()) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj2);
            }
            m35492h();
        }

        /* JADX INFO: renamed from: m */
        public final int m35486m() {
            if (m35489e() >= m35491g().f31341f) {
                throw new NoSuchElementException();
            }
            int iM35489e = m35489e();
            m35493i(iM35489e + 1);
            m35494j(iM35489e);
            Object obj = m35491g().f31336a[m35490f()];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = m35491g().f31337b;
            Intrinsics.m34619d(objArr);
            Object obj2 = objArr[m35490f()];
            int iHashCode2 = iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
            m35492h();
            return iHashCode2;
        }
    }

    /* JADX INFO: renamed from: m8.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Map.Entry, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        private final C8281d f31349a;

        /* JADX INFO: renamed from: b */
        private final int f31350b;

        /* JADX INFO: renamed from: c */
        private final int f31351c;

        public c(C8281d map, int i10) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.f31349a = map;
            this.f31350b = i10;
            this.f31351c = map.f31343n;
        }

        /* JADX INFO: renamed from: a */
        private final void m35487a() {
            if (this.f31349a.f31343n != this.f31351c) {
                throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
            }
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return Intrinsics.m34617b(entry.getKey(), getKey()) && Intrinsics.m34617b(entry.getValue(), getValue());
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            m35487a();
            return this.f31349a.f31336a[this.f31350b];
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            m35487a();
            Object[] objArr = this.f31349a.f31337b;
            Intrinsics.m34619d(objArr);
            return objArr[this.f31350b];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            Object value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            m35487a();
            this.f31349a.m35474n();
            Object[] objArrM35455l = this.f31349a.m35455l();
            int i10 = this.f31350b;
            Object obj2 = objArrM35455l[i10];
            objArrM35455l[i10] = obj;
            return obj2;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getKey());
            sb2.append('=');
            sb2.append(getValue());
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: m8.d$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class d {

        /* JADX INFO: renamed from: a */
        private final C8281d f31352a;

        /* JADX INFO: renamed from: b */
        private int f31353b;

        /* JADX INFO: renamed from: c */
        private int f31354c;

        /* JADX INFO: renamed from: d */
        private int f31355d;

        public d(C8281d map) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.f31352a = map;
            this.f31354c = -1;
            this.f31355d = map.f31343n;
            m35492h();
        }

        /* JADX INFO: renamed from: d */
        public final void m35488d() {
            if (this.f31352a.f31343n != this.f31355d) {
                throw new ConcurrentModificationException();
            }
        }

        /* JADX INFO: renamed from: e */
        public final int m35489e() {
            return this.f31353b;
        }

        /* JADX INFO: renamed from: f */
        public final int m35490f() {
            return this.f31354c;
        }

        /* JADX INFO: renamed from: g */
        public final C8281d m35491g() {
            return this.f31352a;
        }

        /* JADX INFO: renamed from: h */
        public final void m35492h() {
            while (this.f31353b < this.f31352a.f31341f) {
                int[] iArr = this.f31352a.f31338c;
                int i10 = this.f31353b;
                if (iArr[i10] >= 0) {
                    return;
                } else {
                    this.f31353b = i10 + 1;
                }
            }
        }

        public final boolean hasNext() {
            return this.f31353b < this.f31352a.f31341f;
        }

        /* JADX INFO: renamed from: i */
        public final void m35493i(int i10) {
            this.f31353b = i10;
        }

        /* JADX INFO: renamed from: j */
        public final void m35494j(int i10) {
            this.f31354c = i10;
        }

        public final void remove() {
            m35488d();
            if (this.f31354c == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.");
            }
            this.f31352a.m35474n();
            this.f31352a.m35444O(this.f31354c);
            this.f31354c = -1;
            this.f31355d = this.f31352a.f31343n;
        }
    }

    /* JADX INFO: renamed from: m8.d$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e extends d implements Iterator, InterfaceC9409a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C8281d map) {
            super(map);
            Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // java.util.Iterator
        public Object next() {
            m35488d();
            if (m35489e() >= m35491g().f31341f) {
                throw new NoSuchElementException();
            }
            int iM35489e = m35489e();
            m35493i(iM35489e + 1);
            m35494j(iM35489e);
            Object obj = m35491g().f31336a[m35490f()];
            m35492h();
            return obj;
        }
    }

    /* JADX INFO: renamed from: m8.d$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f extends d implements Iterator, InterfaceC9409a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C8281d map) {
            super(map);
            Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // java.util.Iterator
        public Object next() {
            m35488d();
            if (m35489e() >= m35491g().f31341f) {
                throw new NoSuchElementException();
            }
            int iM35489e = m35489e();
            m35493i(iM35489e + 1);
            m35494j(iM35489e);
            Object[] objArr = m35491g().f31337b;
            Intrinsics.m34619d(objArr);
            Object obj = objArr[m35490f()];
            m35492h();
            return obj;
        }
    }

    static {
        C8281d c8281d = new C8281d(0);
        c8281d.f31348s = true;
        f31335u = c8281d;
    }

    private C8281d(Object[] objArr, Object[] objArr2, int[] iArr, int[] iArr2, int i10, int i11) {
        this.f31336a = objArr;
        this.f31337b = objArr2;
        this.f31338c = iArr;
        this.f31339d = iArr2;
        this.f31340e = i10;
        this.f31341f = i11;
        this.f31342i = f31334t.m35482d(m35437B());
    }

    /* JADX INFO: renamed from: B */
    private final int m35437B() {
        return this.f31339d.length;
    }

    /* JADX INFO: renamed from: F */
    private final int m35438F(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f31342i;
    }

    /* JADX INFO: renamed from: I */
    private final boolean m35439I(Collection collection) {
        boolean z10 = false;
        if (collection.isEmpty()) {
            return false;
        }
        m35459v(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (m35440J((Map.Entry) it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: J */
    private final boolean m35440J(Map.Entry entry) {
        int iM35472k = m35472k(entry.getKey());
        Object[] objArrM35455l = m35455l();
        if (iM35472k >= 0) {
            objArrM35455l[iM35472k] = entry.getValue();
            return true;
        }
        int i10 = (-iM35472k) - 1;
        if (Intrinsics.m34617b(entry.getValue(), objArrM35455l[i10])) {
            return false;
        }
        objArrM35455l[i10] = entry.getValue();
        return true;
    }

    /* JADX INFO: renamed from: K */
    private final boolean m35441K(int i10) {
        int iM35438F = m35438F(this.f31336a[i10]);
        int i11 = this.f31340e;
        while (true) {
            int[] iArr = this.f31339d;
            if (iArr[iM35438F] == 0) {
                iArr[iM35438F] = i10 + 1;
                this.f31338c[i10] = iM35438F;
                return true;
            }
            i11--;
            if (i11 < 0) {
                return false;
            }
            iM35438F = iM35438F == 0 ? m35437B() - 1 : iM35438F - 1;
        }
    }

    /* JADX INFO: renamed from: L */
    private final void m35442L() {
        this.f31343n++;
    }

    /* JADX INFO: renamed from: M */
    private final void m35443M(int i10) {
        m35442L();
        int i11 = 0;
        if (this.f31341f > size()) {
            m35456o(false);
        }
        this.f31339d = new int[i10];
        this.f31342i = f31334t.m35482d(i10);
        while (i11 < this.f31341f) {
            int i12 = i11 + 1;
            if (!m35441K(i11)) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
            i11 = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public final void m35444O(int i10) {
        AbstractC8280c.m35432f(this.f31336a, i10);
        Object[] objArr = this.f31337b;
        if (objArr != null) {
            AbstractC8280c.m35432f(objArr, i10);
        }
        m35445P(this.f31338c[i10]);
        this.f31338c[i10] = -1;
        this.f31344o = size() - 1;
        m35442L();
    }

    /* JADX INFO: renamed from: P */
    private final void m35445P(int i10) {
        int iG = AbstractC8056f.m34712g(this.f31340e * 2, m35437B() / 2);
        int i11 = 0;
        int i12 = i10;
        do {
            i10 = i10 == 0 ? m35437B() - 1 : i10 - 1;
            i11++;
            if (i11 > this.f31340e) {
                this.f31339d[i12] = 0;
                return;
            }
            int[] iArr = this.f31339d;
            int i13 = iArr[i10];
            if (i13 == 0) {
                iArr[i12] = 0;
                return;
            }
            if (i13 < 0) {
                iArr[i12] = -1;
            } else {
                int i14 = i13 - 1;
                if (((m35438F(this.f31336a[i14]) - i10) & (m35437B() - 1)) >= i11) {
                    this.f31339d[i12] = i13;
                    this.f31338c[i14] = i12;
                }
                iG--;
            }
            i12 = i10;
            i11 = 0;
            iG--;
        } while (iG >= 0);
        this.f31339d[i12] = -1;
    }

    /* JADX INFO: renamed from: S */
    private final boolean m35446S(int i10) {
        int iM35478z = m35478z();
        int i11 = this.f31341f;
        int i12 = iM35478z - i11;
        int size = i11 - size();
        return i12 < i10 && i12 + size >= i10 && size >= m35478z() / 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final Object[] m35455l() {
        Object[] objArr = this.f31337b;
        if (objArr != null) {
            return objArr;
        }
        Object[] objArrM35430d = AbstractC8280c.m35430d(m35478z());
        this.f31337b = objArrM35430d;
        return objArrM35430d;
    }

    /* JADX INFO: renamed from: o */
    private final void m35456o(boolean z10) {
        int i10;
        Object[] objArr = this.f31337b;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10 = this.f31341f;
            if (i11 >= i10) {
                break;
            }
            int[] iArr = this.f31338c;
            int i13 = iArr[i11];
            if (i13 >= 0) {
                Object[] objArr2 = this.f31336a;
                objArr2[i12] = objArr2[i11];
                if (objArr != null) {
                    objArr[i12] = objArr[i11];
                }
                if (z10) {
                    iArr[i12] = i13;
                    this.f31339d[i13] = i12 + 1;
                }
                i12++;
            }
            i11++;
        }
        AbstractC8280c.m35433g(this.f31336a, i12, i10);
        if (objArr != null) {
            AbstractC8280c.m35433g(objArr, i12, this.f31341f);
        }
        this.f31341f = i12;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    /* JADX INFO: renamed from: t */
    private final boolean m35457t(Map map) {
        return size() == map.size() && m35475r(map.entrySet());
    }

    /* JADX INFO: renamed from: u */
    private final void m35458u(int i10) {
        if (i10 < 0) {
            throw new OutOfMemoryError();
        }
        if (i10 > m35478z()) {
            int iM34386e = AbstractC7961d.f30682a.m34386e(m35478z(), i10);
            this.f31336a = AbstractC8280c.m35431e(this.f31336a, iM34386e);
            Object[] objArr = this.f31337b;
            this.f31337b = objArr != null ? AbstractC8280c.m35431e(objArr, iM34386e) : null;
            int[] iArrCopyOf = Arrays.copyOf(this.f31338c, iM34386e);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.f31338c = iArrCopyOf;
            int iM35481c = f31334t.m35481c(iM34386e);
            if (iM35481c > m35437B()) {
                m35443M(iM35481c);
            }
        }
    }

    /* JADX INFO: renamed from: v */
    private final void m35459v(int i10) {
        if (m35446S(i10)) {
            m35456o(true);
        } else {
            m35458u(this.f31341f + i10);
        }
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.f31348s) {
            return new C8286i(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    /* JADX INFO: renamed from: x */
    private final int m35460x(Object obj) {
        int iM35438F = m35438F(obj);
        int i10 = this.f31340e;
        while (true) {
            int i11 = this.f31339d[iM35438F];
            if (i11 == 0) {
                return -1;
            }
            if (i11 > 0) {
                int i12 = i11 - 1;
                if (Intrinsics.m34617b(this.f31336a[i12], obj)) {
                    return i12;
                }
            }
            i10--;
            if (i10 < 0) {
                return -1;
            }
            iM35438F = iM35438F == 0 ? m35437B() - 1 : iM35438F - 1;
        }
    }

    /* JADX INFO: renamed from: y */
    private final int m35461y(Object obj) {
        int i10 = this.f31341f;
        while (true) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
            if (this.f31338c[i10] >= 0) {
                Object[] objArr = this.f31337b;
                Intrinsics.m34619d(objArr);
                if (Intrinsics.m34617b(objArr[i10], obj)) {
                    return i10;
                }
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public Set m35462A() {
        C8282e c8282e = this.f31347r;
        if (c8282e != null) {
            return c8282e;
        }
        C8282e c8282e2 = new C8282e(this);
        this.f31347r = c8282e2;
        return c8282e2;
    }

    /* JADX INFO: renamed from: C */
    public Set m35463C() {
        C8283f c8283f = this.f31345p;
        if (c8283f != null) {
            return c8283f;
        }
        C8283f c8283f2 = new C8283f(this);
        this.f31345p = c8283f2;
        return c8283f2;
    }

    /* JADX INFO: renamed from: D */
    public int m35464D() {
        return this.f31344o;
    }

    /* JADX INFO: renamed from: E */
    public Collection m35465E() {
        C8284g c8284g = this.f31346q;
        if (c8284g != null) {
            return c8284g;
        }
        C8284g c8284g2 = new C8284g(this);
        this.f31346q = c8284g2;
        return c8284g2;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m35466G() {
        return this.f31348s;
    }

    /* JADX INFO: renamed from: H */
    public final e m35467H() {
        return new e(this);
    }

    /* JADX INFO: renamed from: N */
    public final boolean m35468N(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        m35474n();
        int iM35460x = m35460x(entry.getKey());
        if (iM35460x < 0) {
            return false;
        }
        Object[] objArr = this.f31337b;
        Intrinsics.m34619d(objArr);
        if (!Intrinsics.m34617b(objArr[iM35460x], entry.getValue())) {
            return false;
        }
        m35444O(iM35460x);
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m35469Q(Object obj) {
        m35474n();
        int iM35460x = m35460x(obj);
        if (iM35460x < 0) {
            return false;
        }
        m35444O(iM35460x);
        return true;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m35470R(Object obj) {
        m35474n();
        int iM35461y = m35461y(obj);
        if (iM35461y < 0) {
            return false;
        }
        m35444O(iM35461y);
        return true;
    }

    /* JADX INFO: renamed from: T */
    public final f m35471T() {
        return new f(this);
    }

    @Override // java.util.Map
    public void clear() {
        m35474n();
        int i10 = this.f31341f - 1;
        if (i10 >= 0) {
            int i11 = 0;
            while (true) {
                int[] iArr = this.f31338c;
                int i12 = iArr[i11];
                if (i12 >= 0) {
                    this.f31339d[i12] = 0;
                    iArr[i11] = -1;
                }
                if (i11 == i10) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        AbstractC8280c.m35433g(this.f31336a, 0, this.f31341f);
        Object[] objArr = this.f31337b;
        if (objArr != null) {
            AbstractC8280c.m35433g(objArr, 0, this.f31341f);
        }
        this.f31344o = 0;
        this.f31341f = 0;
        m35442L();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return m35460x(obj) >= 0;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return m35461y(obj) >= 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return m35462A();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof Map) && m35457t((Map) obj);
        }
        return true;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        int iM35460x = m35460x(obj);
        if (iM35460x < 0) {
            return null;
        }
        Object[] objArr = this.f31337b;
        Intrinsics.m34619d(objArr);
        return objArr[iM35460x];
    }

    @Override // java.util.Map
    public int hashCode() {
        b bVarM35477w = m35477w();
        int iM35486m = 0;
        while (bVarM35477w.hasNext()) {
            iM35486m += bVarM35477w.m35486m();
        }
        return iM35486m;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: k */
    public final int m35472k(Object obj) {
        m35474n();
        while (true) {
            int iM35438F = m35438F(obj);
            int iG = AbstractC8056f.m34712g(this.f31340e * 2, m35437B() / 2);
            int i10 = 0;
            while (true) {
                int i11 = this.f31339d[iM35438F];
                if (i11 <= 0) {
                    if (this.f31341f >= m35478z()) {
                        m35459v(1);
                        break;
                    }
                    int i12 = this.f31341f;
                    int i13 = i12 + 1;
                    this.f31341f = i13;
                    this.f31336a[i12] = obj;
                    this.f31338c[i12] = iM35438F;
                    this.f31339d[iM35438F] = i13;
                    this.f31344o = size() + 1;
                    m35442L();
                    if (i10 > this.f31340e) {
                        this.f31340e = i10;
                    }
                    return i12;
                }
                if (Intrinsics.m34617b(this.f31336a[i11 - 1], obj)) {
                    return -i11;
                }
                i10++;
                if (i10 > iG) {
                    m35443M(m35437B() * 2);
                    break;
                }
                iM35438F = iM35438F == 0 ? m35437B() - 1 : iM35438F - 1;
            }
        }
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return m35463C();
    }

    /* JADX INFO: renamed from: m */
    public final Map m35473m() {
        m35474n();
        this.f31348s = true;
        if (size() > 0) {
            return this;
        }
        C8281d c8281d = f31335u;
        Intrinsics.m34620e(c8281d, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return c8281d;
    }

    /* JADX INFO: renamed from: n */
    public final void m35474n() {
        if (this.f31348s) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        m35474n();
        int iM35472k = m35472k(obj);
        Object[] objArrM35455l = m35455l();
        if (iM35472k >= 0) {
            objArrM35455l[iM35472k] = obj2;
            return null;
        }
        int i10 = (-iM35472k) - 1;
        Object obj3 = objArrM35455l[i10];
        objArrM35455l[i10] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public void putAll(Map from) {
        Intrinsics.checkNotNullParameter(from, "from");
        m35474n();
        m35439I(from.entrySet());
    }

    /* JADX INFO: renamed from: r */
    public final boolean m35475r(Collection m10) {
        Intrinsics.checkNotNullParameter(m10, "m");
        for (Object obj : m10) {
            if (obj != null) {
                try {
                    if (!m35476s((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        m35474n();
        int iM35460x = m35460x(obj);
        if (iM35460x < 0) {
            return null;
        }
        Object[] objArr = this.f31337b;
        Intrinsics.m34619d(objArr);
        Object obj2 = objArr[iM35460x];
        m35444O(iM35460x);
        return obj2;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m35476s(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        int iM35460x = m35460x(entry.getKey());
        if (iM35460x < 0) {
            return false;
        }
        Object[] objArr = this.f31337b;
        Intrinsics.m34619d(objArr);
        return Intrinsics.m34617b(objArr[iM35460x], entry.getValue());
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return m35464D();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((size() * 3) + 2);
        sb2.append("{");
        b bVarM35477w = m35477w();
        int i10 = 0;
        while (bVarM35477w.hasNext()) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            bVarM35477w.m35485l(sb2);
            i10++;
        }
        sb2.append("}");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return m35465E();
    }

    /* JADX INFO: renamed from: w */
    public final b m35477w() {
        return new b(this);
    }

    /* JADX INFO: renamed from: z */
    public final int m35478z() {
        return this.f31336a.length;
    }

    public C8281d() {
        this(8);
    }

    public C8281d(int i10) {
        this(AbstractC8280c.m35430d(i10), null, new int[i10], new int[f31334t.m35481c(i10)], 2, 0);
    }
}
