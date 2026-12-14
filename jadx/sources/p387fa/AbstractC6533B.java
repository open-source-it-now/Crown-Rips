package p387fa;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;
import okhttp3.HttpUrl;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: fa.B */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6533B extends AbstractC6621y implements Iterable {

    /* JADX INFO: renamed from: b */
    static final AbstractC6553L f25737b = new a(AbstractC6533B.class, 16);

    /* JADX INFO: renamed from: a */
    InterfaceC6581e[] f25738a;

    /* JADX INFO: renamed from: fa.B$b */
    class b implements Enumeration {

        /* JADX INFO: renamed from: a */
        private int f25739a = 0;

        b() {
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f25739a < AbstractC6533B.this.f25738a.length;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            int i10 = this.f25739a;
            InterfaceC6581e[] interfaceC6581eArr = AbstractC6533B.this.f25738a;
            if (i10 >= interfaceC6581eArr.length) {
                throw new NoSuchElementException();
            }
            this.f25739a = i10 + 1;
            return interfaceC6581eArr[i10];
        }
    }

    protected AbstractC6533B() {
        this.f25738a = C6583f.f25821d;
    }

    /* JADX INFO: renamed from: y */
    public static AbstractC6533B m28814y(Object obj) {
        if (obj == null || (obj instanceof AbstractC6533B)) {
            return (AbstractC6533B) obj;
        }
        if (obj instanceof InterfaceC6581e) {
            AbstractC6621y abstractC6621yMo811b = ((InterfaceC6581e) obj).mo811b();
            if (abstractC6621yMo811b instanceof AbstractC6533B) {
                return (AbstractC6533B) abstractC6621yMo811b;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (AbstractC6533B) f25737b.m28877b((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct sequence from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    /* JADX INFO: renamed from: A */
    public Enumeration mo28815A() {
        return new b();
    }

    /* JADX INFO: renamed from: C */
    abstract AbstractC6575b mo28816C();

    /* JADX INFO: renamed from: D */
    abstract AbstractC6589i mo28817D();

    /* JADX INFO: renamed from: E */
    abstract AbstractC6613u mo28818E();

    /* JADX INFO: renamed from: G */
    abstract AbstractC6535C mo28819G();

    /* JADX INFO: renamed from: H */
    InterfaceC6581e[] m28820H() {
        return this.f25738a;
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public int hashCode() {
        int length = this.f25738a.length;
        int iHashCode = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return iHashCode;
            }
            iHashCode = (iHashCode * 257) ^ this.f25738a[length].mo811b().hashCode();
        }
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (!(abstractC6621y instanceof AbstractC6533B)) {
            return false;
        }
        AbstractC6533B abstractC6533B = (AbstractC6533B) abstractC6621y;
        int size = size();
        if (abstractC6533B.size() != size) {
            return false;
        }
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC6621y abstractC6621yMo811b = this.f25738a[i10].mo811b();
            AbstractC6621y abstractC6621yMo811b2 = abstractC6533B.f25738a[i10].mo811b();
            if (abstractC6621yMo811b != abstractC6621yMo811b2 && !abstractC6621yMo811b.mo28804i(abstractC6621yMo811b2)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new AbstractC9170a.a(this.f25738a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    boolean mo28806l() {
        return true;
    }

    public int size() {
        return this.f25738a.length;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: t */
    AbstractC6621y mo28821t() {
        return new C6608r0(this.f25738a, false);
    }

    public String toString() {
        int size = size();
        if (size == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('[');
        int i10 = 0;
        while (true) {
            stringBuffer.append(this.f25738a[i10]);
            i10++;
            if (i10 >= size) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: u */
    AbstractC6621y mo28822u() {
        return new C6540E0(this.f25738a, false);
    }

    /* JADX INFO: renamed from: w */
    AbstractC6575b[] m28823w() {
        int size = size();
        AbstractC6575b[] abstractC6575bArr = new AbstractC6575b[size];
        for (int i10 = 0; i10 < size; i10++) {
            abstractC6575bArr[i10] = AbstractC6575b.m28910z(this.f25738a[i10]);
        }
        return abstractC6575bArr;
    }

    /* JADX INFO: renamed from: x */
    AbstractC6613u[] m28824x() {
        int size = size();
        AbstractC6613u[] abstractC6613uArr = new AbstractC6613u[size];
        for (int i10 = 0; i10 < size; i10++) {
            abstractC6613uArr[i10] = AbstractC6613u.m28991y(this.f25738a[i10]);
        }
        return abstractC6613uArr;
    }

    /* JADX INFO: renamed from: z */
    public InterfaceC6581e mo28825z(int i10) {
        return this.f25738a[i10];
    }

    protected AbstractC6533B(InterfaceC6581e interfaceC6581e) {
        if (interfaceC6581e == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        this.f25738a = new InterfaceC6581e[]{interfaceC6581e};
    }

    protected AbstractC6533B(InterfaceC6581e interfaceC6581e, InterfaceC6581e interfaceC6581e2) {
        if (interfaceC6581e == null) {
            throw new NullPointerException("'element1' cannot be null");
        }
        if (interfaceC6581e2 == null) {
            throw new NullPointerException("'element2' cannot be null");
        }
        this.f25738a = new InterfaceC6581e[]{interfaceC6581e, interfaceC6581e2};
    }

    protected AbstractC6533B(C6583f c6583f) {
        if (c6583f == null) {
            throw new NullPointerException("'elementVector' cannot be null");
        }
        this.f25738a = c6583f.m28925g();
    }

    AbstractC6533B(InterfaceC6581e[] interfaceC6581eArr, boolean z10) {
        this.f25738a = z10 ? C6583f.m28919b(interfaceC6581eArr) : interfaceC6581eArr;
    }

    /* JADX INFO: renamed from: fa.B$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: c */
        AbstractC6621y mo28826c(AbstractC6533B abstractC6533B) {
            return abstractC6533B;
        }
    }
}
