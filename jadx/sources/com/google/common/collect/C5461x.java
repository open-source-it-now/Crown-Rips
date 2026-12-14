package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.collect.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5461x extends AbstractC5447j {

    /* JADX INFO: renamed from: n */
    static final AbstractC5447j f21685n = new C5461x(null, new Object[0], 0);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e */
    private final transient Object f21686e;

    /* JADX INFO: renamed from: f */
    final transient Object[] f21687f;

    /* JADX INFO: renamed from: i */
    private final transient int f21688i;

    /* JADX INFO: renamed from: com.google.common.collect.x$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC5448k {

        /* JADX INFO: renamed from: c */
        private final transient AbstractC5447j f21689c;

        /* JADX INFO: renamed from: d */
        private final transient Object[] f21690d;

        /* JADX INFO: renamed from: e */
        private final transient int f21691e;

        /* JADX INFO: renamed from: f */
        private final transient int f21692f;

        /* JADX INFO: renamed from: com.google.common.collect.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class C9586a extends AbstractC5446i {
            C9586a() {
            }

            @Override // java.util.List
            /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
            public Map.Entry get(int i10) {
                AbstractC8985n.m38502h(i10, a.this.f21692f);
                int i11 = i10 * 2;
                Object obj = a.this.f21690d[a.this.f21691e + i11];
                Objects.requireNonNull(obj);
                Object obj2 = a.this.f21690d[i11 + (a.this.f21691e ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // com.google.common.collect.AbstractC5445h
            /* JADX INFO: renamed from: g */
            public boolean mo23898g() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.this.f21692f;
            }
        }

        a(AbstractC5447j abstractC5447j, Object[] objArr, int i10, int i11) {
            this.f21689c = abstractC5447j;
            this.f21690d = objArr;
            this.f21691e = i10;
            this.f21692f = i11;
        }

        @Override // com.google.common.collect.AbstractC5445h
        /* JADX INFO: renamed from: b */
        int mo23897b(Object[] objArr, int i10) {
            return mo23896a().mo23897b(objArr, i10);
        }

        @Override // com.google.common.collect.AbstractC5445h, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.f21689c.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.AbstractC5445h
        /* JADX INFO: renamed from: g */
        boolean mo23898g() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: i */
        public AbstractC5436F iterator() {
            return mo23896a().iterator();
        }

        @Override // com.google.common.collect.AbstractC5448k
        /* JADX INFO: renamed from: r */
        AbstractC5446i mo23982r() {
            return new C9586a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f21692f;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.x$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC5448k {

        /* JADX INFO: renamed from: c */
        private final transient AbstractC5447j f21694c;

        /* JADX INFO: renamed from: d */
        private final transient AbstractC5446i f21695d;

        b(AbstractC5447j abstractC5447j, AbstractC5446i abstractC5446i) {
            this.f21694c = abstractC5447j;
            this.f21695d = abstractC5446i;
        }

        @Override // com.google.common.collect.AbstractC5448k, com.google.common.collect.AbstractC5445h
        /* JADX INFO: renamed from: a */
        public AbstractC5446i mo23896a() {
            return this.f21695d;
        }

        @Override // com.google.common.collect.AbstractC5445h
        /* JADX INFO: renamed from: b */
        int mo23897b(Object[] objArr, int i10) {
            return mo23896a().mo23897b(objArr, i10);
        }

        @Override // com.google.common.collect.AbstractC5445h, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f21694c.get(obj) != null;
        }

        @Override // com.google.common.collect.AbstractC5445h
        /* JADX INFO: renamed from: g */
        boolean mo23898g() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: i */
        public AbstractC5436F iterator() {
            return mo23896a().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f21694c.size();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.x$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC5446i {

        /* JADX INFO: renamed from: c */
        private final transient Object[] f21696c;

        /* JADX INFO: renamed from: d */
        private final transient int f21697d;

        /* JADX INFO: renamed from: e */
        private final transient int f21698e;

        c(Object[] objArr, int i10, int i11) {
            this.f21696c = objArr;
            this.f21697d = i10;
            this.f21698e = i11;
        }

        @Override // com.google.common.collect.AbstractC5445h
        /* JADX INFO: renamed from: g */
        boolean mo23898g() {
            return true;
        }

        @Override // java.util.List
        public Object get(int i10) {
            AbstractC8985n.m38502h(i10, this.f21698e);
            Object obj = this.f21696c[(i10 * 2) + this.f21697d];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f21698e;
        }
    }

    private C5461x(Object obj, Object[] objArr, int i10) {
        this.f21686e = obj;
        this.f21687f = objArr;
        this.f21688i = i10;
    }

    /* JADX INFO: renamed from: n */
    static C5461x m24040n(int i10, Object[] objArr) {
        return m24041o(i10, objArr, null);
    }

    /* JADX INFO: renamed from: o */
    static C5461x m24041o(int i10, Object[] objArr, AbstractC5447j.a aVar) {
        if (i10 == 0) {
            return (C5461x) f21685n;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            AbstractC5440c.m23903a(obj, obj2);
            return new C5461x(null, objArr, 1);
        }
        AbstractC8985n.m38507m(i10, objArr.length >> 1);
        Object objM24042p = m24042p(objArr, i10, AbstractC5448k.m23972k(i10), 0);
        if (objM24042p instanceof Object[]) {
            Object[] objArr2 = (Object[]) objM24042p;
            AbstractC5447j.a.C9584a c9584a = (AbstractC5447j.a.C9584a) objArr2[2];
            if (aVar == null) {
                throw c9584a.m23968a();
            }
            aVar.f21657e = c9584a;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objM24042p = obj3;
            i10 = iIntValue;
        }
        return new C5461x(objM24042p, objArr, i10);
    }

    /* JADX INFO: renamed from: p */
    private static Object m24042p(Object[] objArr, int i10, int i11, int i12) {
        int i13;
        AbstractC5447j.a.C9584a c9584a = null;
        int i14 = 1;
        if (i10 == 1) {
            Object obj = objArr[i12];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i12 ^ 1];
            Objects.requireNonNull(obj2);
            AbstractC5440c.m23903a(obj, obj2);
            return null;
        }
        int i15 = i11 - 1;
        if (i11 <= 128) {
            byte[] bArr = new byte[i11];
            Arrays.fill(bArr, (byte) -1);
            int i16 = 0;
            for (int i17 = 0; i17 < i10; i17++) {
                int i18 = (i17 * 2) + i12;
                int i19 = (i16 * 2) + i12;
                Object obj3 = objArr[i18];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i18 ^ 1];
                Objects.requireNonNull(obj4);
                AbstractC5440c.m23903a(obj3, obj4);
                int iM23908a = AbstractC5444g.m23908a(obj3.hashCode());
                while (true) {
                    int i20 = iM23908a & i15;
                    int i21 = bArr[i20] & 255;
                    if (i21 == 255) {
                        bArr[i20] = (byte) i19;
                        if (i16 < i17) {
                            objArr[i19] = obj3;
                            objArr[i19 ^ 1] = obj4;
                        }
                        i16++;
                        break;
                    }
                    if (obj3.equals(objArr[i21])) {
                        int i22 = i21 ^ 1;
                        Object obj5 = objArr[i22];
                        Objects.requireNonNull(obj5);
                        c9584a = new AbstractC5447j.a.C9584a(obj3, obj4, obj5);
                        objArr[i22] = obj4;
                        break;
                    }
                    iM23908a = i20 + 1;
                }
            }
            return i16 == i10 ? bArr : new Object[]{bArr, Integer.valueOf(i16), c9584a};
        }
        if (i11 <= 32768) {
            short[] sArr = new short[i11];
            Arrays.fill(sArr, (short) -1);
            int i23 = 0;
            for (int i24 = 0; i24 < i10; i24++) {
                int i25 = (i24 * 2) + i12;
                int i26 = (i23 * 2) + i12;
                Object obj6 = objArr[i25];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i25 ^ 1];
                Objects.requireNonNull(obj7);
                AbstractC5440c.m23903a(obj6, obj7);
                int iM23908a2 = AbstractC5444g.m23908a(obj6.hashCode());
                while (true) {
                    int i27 = iM23908a2 & i15;
                    int i28 = sArr[i27] & 65535;
                    if (i28 == 65535) {
                        sArr[i27] = (short) i26;
                        if (i23 < i24) {
                            objArr[i26] = obj6;
                            objArr[i26 ^ 1] = obj7;
                        }
                        i23++;
                        break;
                    }
                    if (obj6.equals(objArr[i28])) {
                        int i29 = i28 ^ 1;
                        Object obj8 = objArr[i29];
                        Objects.requireNonNull(obj8);
                        c9584a = new AbstractC5447j.a.C9584a(obj6, obj7, obj8);
                        objArr[i29] = obj7;
                        break;
                    }
                    iM23908a2 = i27 + 1;
                }
            }
            return i23 == i10 ? sArr : new Object[]{sArr, Integer.valueOf(i23), c9584a};
        }
        int[] iArr = new int[i11];
        Arrays.fill(iArr, -1);
        int i30 = 0;
        int i31 = 0;
        while (i30 < i10) {
            int i32 = (i30 * 2) + i12;
            int i33 = (i31 * 2) + i12;
            Object obj9 = objArr[i32];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i32 ^ i14];
            Objects.requireNonNull(obj10);
            AbstractC5440c.m23903a(obj9, obj10);
            int iM23908a3 = AbstractC5444g.m23908a(obj9.hashCode());
            while (true) {
                int i34 = iM23908a3 & i15;
                int i35 = iArr[i34];
                if (i35 == -1) {
                    iArr[i34] = i33;
                    if (i31 < i30) {
                        objArr[i33] = obj9;
                        objArr[i33 ^ 1] = obj10;
                    }
                    i31++;
                    i13 = i14;
                    break;
                }
                i13 = i14;
                if (obj9.equals(objArr[i35])) {
                    int i36 = i35 ^ 1;
                    Object obj11 = objArr[i36];
                    Objects.requireNonNull(obj11);
                    c9584a = new AbstractC5447j.a.C9584a(obj9, obj10, obj11);
                    objArr[i36] = obj10;
                    break;
                }
                iM23908a3 = i34 + 1;
                i14 = i13;
            }
            i30++;
            i14 = i13;
        }
        int i37 = i14;
        if (i31 == i10) {
            return iArr;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = iArr;
        objArr2[i37] = Integer.valueOf(i31);
        objArr2[2] = c9584a;
        return objArr2;
    }

    /* JADX INFO: renamed from: r */
    static Object m24043r(Object obj, Object[] objArr, int i10, int i11, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i10 == 1) {
            Object obj3 = objArr[i11];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i11 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iM23908a = AbstractC5444g.m23908a(obj2.hashCode());
            while (true) {
                int i12 = iM23908a & length;
                int i13 = bArr[i12] & 255;
                if (i13 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i13])) {
                    return objArr[i13 ^ 1];
                }
                iM23908a = i12 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iM23908a2 = AbstractC5444g.m23908a(obj2.hashCode());
            while (true) {
                int i14 = iM23908a2 & length2;
                int i15 = sArr[i14] & 65535;
                if (i15 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i15])) {
                    return objArr[i15 ^ 1];
                }
                iM23908a2 = i14 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iM23908a3 = AbstractC5444g.m23908a(obj2.hashCode());
            while (true) {
                int i16 = iM23908a3 & length3;
                int i17 = iArr[i16];
                if (i17 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i17])) {
                    return objArr[i17 ^ 1];
                }
                iM23908a3 = i16 + 1;
            }
        }
    }

    @Override // com.google.common.collect.AbstractC5447j
    /* JADX INFO: renamed from: d */
    AbstractC5448k mo23952d() {
        return new a(this, this.f21687f, 0, this.f21688i);
    }

    @Override // com.google.common.collect.AbstractC5447j
    /* JADX INFO: renamed from: e */
    AbstractC5448k mo23953e() {
        return new b(this, new c(this.f21687f, 0, this.f21688i));
    }

    @Override // com.google.common.collect.AbstractC5447j
    /* JADX INFO: renamed from: f */
    AbstractC5445h mo23954f() {
        return new c(this.f21687f, 1, this.f21688i);
    }

    @Override // com.google.common.collect.AbstractC5447j, java.util.Map
    public Object get(Object obj) {
        Object objM24043r = m24043r(this.f21686e, this.f21687f, this.f21688i, 0, obj);
        if (objM24043r == null) {
            return null;
        }
        return objM24043r;
    }

    @Override // java.util.Map
    public int size() {
        return this.f21688i;
    }
}
