package p474m9;

import com.google.android.gms.common.api.Api;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

/* JADX INFO: renamed from: m9.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C8307t extends AbstractC8291d {

    /* JADX INFO: renamed from: n */
    private static final int[] f31441n;

    /* JADX INFO: renamed from: b */
    private final int f31442b;

    /* JADX INFO: renamed from: c */
    private final AbstractC8291d f31443c;

    /* JADX INFO: renamed from: d */
    private final AbstractC8291d f31444d;

    /* JADX INFO: renamed from: e */
    private final int f31445e;

    /* JADX INFO: renamed from: f */
    private final int f31446f;

    /* JADX INFO: renamed from: i */
    private int f31447i;

    /* JADX INFO: renamed from: m9.t$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b {

        /* JADX INFO: renamed from: a */
        private final Stack f31448a;

        private b() {
            this.f31448a = new Stack();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public AbstractC8291d m35760b(AbstractC8291d abstractC8291d, AbstractC8291d abstractC8291d2) {
            m35761c(abstractC8291d);
            m35761c(abstractC8291d2);
            AbstractC8291d c8307t = (AbstractC8291d) this.f31448a.pop();
            while (!this.f31448a.isEmpty()) {
                c8307t = new C8307t((AbstractC8291d) this.f31448a.pop(), c8307t);
            }
            return c8307t;
        }

        /* JADX INFO: renamed from: c */
        private void m35761c(AbstractC8291d abstractC8291d) {
            if (abstractC8291d.mo35522m()) {
                m35763e(abstractC8291d);
                return;
            }
            if (abstractC8291d instanceof C8307t) {
                C8307t c8307t = (C8307t) abstractC8291d;
                m35761c(c8307t.f31443c);
                m35761c(c8307t.f31444d);
            } else {
                String strValueOf = String.valueOf(abstractC8291d.getClass());
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 49);
                sb2.append("Has a new type of ByteString been created? Found ");
                sb2.append(strValueOf);
                throw new IllegalArgumentException(sb2.toString());
            }
        }

        /* JADX INFO: renamed from: d */
        private int m35762d(int i10) {
            int iBinarySearch = Arrays.binarySearch(C8307t.f31441n, i10);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        /* JADX INFO: renamed from: e */
        private void m35763e(AbstractC8291d abstractC8291d) {
            int iM35762d = m35762d(abstractC8291d.size());
            int i10 = C8307t.f31441n[iM35762d + 1];
            if (this.f31448a.isEmpty() || ((AbstractC8291d) this.f31448a.peek()).size() >= i10) {
                this.f31448a.push(abstractC8291d);
                return;
            }
            int i11 = C8307t.f31441n[iM35762d];
            AbstractC8291d c8307t = (AbstractC8291d) this.f31448a.pop();
            while (true) {
                if (this.f31448a.isEmpty() || ((AbstractC8291d) this.f31448a.peek()).size() >= i11) {
                    break;
                } else {
                    c8307t = new C8307t((AbstractC8291d) this.f31448a.pop(), c8307t);
                }
            }
            C8307t c8307t2 = new C8307t(c8307t, abstractC8291d);
            while (!this.f31448a.isEmpty()) {
                if (((AbstractC8291d) this.f31448a.peek()).size() >= C8307t.f31441n[m35762d(c8307t2.size()) + 1]) {
                    break;
                } else {
                    c8307t2 = new C8307t((AbstractC8291d) this.f31448a.pop(), c8307t2);
                }
            }
            this.f31448a.push(c8307t2);
        }
    }

    /* JADX INFO: renamed from: m9.t$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c implements Iterator {

        /* JADX INFO: renamed from: a */
        private final Stack f31449a;

        /* JADX INFO: renamed from: b */
        private C8302o f31450b;

        /* JADX INFO: renamed from: b */
        private C8302o m35764b(AbstractC8291d abstractC8291d) {
            while (abstractC8291d instanceof C8307t) {
                C8307t c8307t = (C8307t) abstractC8291d;
                this.f31449a.push(c8307t);
                abstractC8291d = c8307t.f31443c;
            }
            return (C8302o) abstractC8291d;
        }

        /* JADX INFO: renamed from: c */
        private C8302o m35765c() {
            while (!this.f31449a.isEmpty()) {
                C8302o c8302oM35764b = m35764b(((C8307t) this.f31449a.pop()).f31444d);
                if (!c8302oM35764b.isEmpty()) {
                    return c8302oM35764b;
                }
            }
            return null;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public C8302o next() {
            C8302o c8302o = this.f31450b;
            if (c8302o == null) {
                throw new NoSuchElementException();
            }
            this.f31450b = m35765c();
            return c8302o;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f31450b != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private c(AbstractC8291d abstractC8291d) {
            this.f31449a = new Stack();
            this.f31450b = m35764b(abstractC8291d);
        }
    }

    /* JADX INFO: renamed from: m9.t$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class d implements AbstractC8291d.a {

        /* JADX INFO: renamed from: a */
        private final c f31451a;

        /* JADX INFO: renamed from: b */
        private AbstractC8291d.a f31452b;

        /* JADX INFO: renamed from: c */
        int f31453c;

        @Override // p474m9.AbstractC8291d.a
        /* JADX INFO: renamed from: a */
        public byte mo35511a() {
            if (!this.f31452b.hasNext()) {
                this.f31452b = this.f31451a.next().iterator();
            }
            this.f31453c--;
            return this.f31452b.mo35511a();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(mo35511a());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f31453c > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private d() {
            c cVar = new c(C8307t.this);
            this.f31451a = cVar;
            this.f31452b = cVar.next().iterator();
            this.f31453c = C8307t.this.size();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        int i11 = 1;
        while (i10 > 0) {
            arrayList.add(Integer.valueOf(i10));
            int i12 = i11 + i10;
            i11 = i10;
            i10 = i12;
        }
        arrayList.add(Integer.valueOf(Api.BaseClientBuilder.API_PRIORITY_OTHER));
        f31441n = new int[arrayList.size()];
        int i13 = 0;
        while (true) {
            int[] iArr = f31441n;
            if (i13 >= iArr.length) {
                return;
            }
            iArr[i13] = ((Integer) arrayList.get(i13)).intValue();
            i13++;
        }
    }

    /* JADX INFO: renamed from: E */
    static AbstractC8291d m35755E(AbstractC8291d abstractC8291d, AbstractC8291d abstractC8291d2) {
        C8307t c8307t = abstractC8291d instanceof C8307t ? (C8307t) abstractC8291d : null;
        if (abstractC8291d2.size() == 0) {
            return abstractC8291d;
        }
        if (abstractC8291d.size() == 0) {
            return abstractC8291d2;
        }
        int size = abstractC8291d.size() + abstractC8291d2.size();
        if (size < 128) {
            return m35756G(abstractC8291d, abstractC8291d2);
        }
        if (c8307t != null && c8307t.f31444d.size() + abstractC8291d2.size() < 128) {
            return new C8307t(c8307t.f31443c, m35756G(c8307t.f31444d, abstractC8291d2));
        }
        if (c8307t == null || c8307t.f31443c.mo35521l() <= c8307t.f31444d.mo35521l() || c8307t.mo35521l() <= abstractC8291d2.mo35521l()) {
            return size >= f31441n[Math.max(abstractC8291d.mo35521l(), abstractC8291d2.mo35521l()) + 1] ? new C8307t(abstractC8291d, abstractC8291d2) : new b().m35760b(abstractC8291d, abstractC8291d2);
        }
        return new C8307t(c8307t.f31443c, new C8307t(c8307t.f31444d, abstractC8291d2));
    }

    /* JADX INFO: renamed from: G */
    private static C8302o m35756G(AbstractC8291d abstractC8291d, AbstractC8291d abstractC8291d2) {
        int size = abstractC8291d.size();
        int size2 = abstractC8291d2.size();
        byte[] bArr = new byte[size + size2];
        abstractC8291d.m35520i(bArr, 0, 0, size);
        abstractC8291d2.m35520i(bArr, 0, size, size2);
        return new C8302o(bArr);
    }

    /* JADX INFO: renamed from: H */
    private boolean m35757H(AbstractC8291d abstractC8291d) {
        c cVar = new c(this);
        C8302o c8302o = (C8302o) cVar.next();
        c cVar2 = new c(abstractC8291d);
        C8302o c8302o2 = (C8302o) cVar2.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int size = c8302o.size() - i10;
            int size2 = c8302o2.size() - i11;
            int iMin = Math.min(size, size2);
            if (!(i10 == 0 ? c8302o.m35750A(c8302o2, i11, iMin) : c8302o2.m35750A(c8302o, i10, iMin))) {
                return false;
            }
            i12 += iMin;
            int i13 = this.f31442b;
            if (i12 >= i13) {
                if (i12 == i13) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                c8302o = (C8302o) cVar.next();
                i10 = 0;
            } else {
                i10 += iMin;
            }
            if (iMin == size2) {
                c8302o2 = (C8302o) cVar2.next();
                i11 = 0;
            } else {
                i11 += iMin;
            }
        }
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public AbstractC8291d.a iterator() {
        return new d();
    }

    public boolean equals(Object obj) {
        int iMo35526t;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC8291d)) {
            return false;
        }
        AbstractC8291d abstractC8291d = (AbstractC8291d) obj;
        if (this.f31442b != abstractC8291d.size()) {
            return false;
        }
        if (this.f31442b == 0) {
            return true;
        }
        if (this.f31447i == 0 || (iMo35526t = abstractC8291d.mo35526t()) == 0 || this.f31447i == iMo35526t) {
            return m35757H(abstractC8291d);
        }
        return false;
    }

    public int hashCode() {
        int iMo35524r = this.f31447i;
        if (iMo35524r == 0) {
            int i10 = this.f31442b;
            iMo35524r = mo35524r(i10, 0, i10);
            if (iMo35524r == 0) {
                iMo35524r = 1;
            }
            this.f31447i = iMo35524r;
        }
        return iMo35524r;
    }

    @Override // p474m9.AbstractC8291d
    /* JADX INFO: renamed from: k */
    protected void mo35510k(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        int i14 = this.f31445e;
        if (i13 <= i14) {
            this.f31443c.mo35510k(bArr, i10, i11, i12);
        } else {
            if (i10 >= i14) {
                this.f31444d.mo35510k(bArr, i10 - i14, i11, i12);
                return;
            }
            int i15 = i14 - i10;
            this.f31443c.mo35510k(bArr, i10, i11, i15);
            this.f31444d.mo35510k(bArr, 0, i11 + i15, i12 - i15);
        }
    }

    @Override // p474m9.AbstractC8291d
    /* JADX INFO: renamed from: l */
    protected int mo35521l() {
        return this.f31446f;
    }

    @Override // p474m9.AbstractC8291d
    /* JADX INFO: renamed from: m */
    protected boolean mo35522m() {
        return this.f31442b >= f31441n[this.f31446f];
    }

    @Override // p474m9.AbstractC8291d
    /* JADX INFO: renamed from: n */
    public boolean mo35523n() {
        int iMo35525s = this.f31443c.mo35525s(0, 0, this.f31445e);
        AbstractC8291d abstractC8291d = this.f31444d;
        return abstractC8291d.mo35525s(iMo35525s, 0, abstractC8291d.size()) == 0;
    }

    @Override // p474m9.AbstractC8291d
    /* JADX INFO: renamed from: r */
    protected int mo35524r(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f31445e;
        if (i13 <= i14) {
            return this.f31443c.mo35524r(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f31444d.mo35524r(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f31444d.mo35524r(this.f31443c.mo35524r(i10, i11, i15), 0, i12 - i15);
    }

    @Override // p474m9.AbstractC8291d
    /* JADX INFO: renamed from: s */
    protected int mo35525s(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f31445e;
        if (i13 <= i14) {
            return this.f31443c.mo35525s(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f31444d.mo35525s(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f31444d.mo35525s(this.f31443c.mo35525s(i10, i11, i15), 0, i12 - i15);
    }

    @Override // p474m9.AbstractC8291d
    public int size() {
        return this.f31442b;
    }

    @Override // p474m9.AbstractC8291d
    /* JADX INFO: renamed from: t */
    protected int mo35526t() {
        return this.f31447i;
    }

    @Override // p474m9.AbstractC8291d
    /* JADX INFO: renamed from: w */
    public String mo35528w(String str) {
        return new String(m35527u(), str);
    }

    @Override // p474m9.AbstractC8291d
    /* JADX INFO: renamed from: z */
    void mo35531z(OutputStream outputStream, int i10, int i11) {
        int i12 = i10 + i11;
        int i13 = this.f31445e;
        if (i12 <= i13) {
            this.f31443c.mo35531z(outputStream, i10, i11);
        } else {
            if (i10 >= i13) {
                this.f31444d.mo35531z(outputStream, i10 - i13, i11);
                return;
            }
            int i14 = i13 - i10;
            this.f31443c.mo35531z(outputStream, i10, i14);
            this.f31444d.mo35531z(outputStream, 0, i11 - i14);
        }
    }

    private C8307t(AbstractC8291d abstractC8291d, AbstractC8291d abstractC8291d2) {
        this.f31447i = 0;
        this.f31443c = abstractC8291d;
        this.f31444d = abstractC8291d2;
        int size = abstractC8291d.size();
        this.f31445e = size;
        this.f31442b = size + abstractC8291d2.size();
        this.f31446f = Math.max(abstractC8291d.mo35521l(), abstractC8291d2.mo35521l()) + 1;
    }
}
