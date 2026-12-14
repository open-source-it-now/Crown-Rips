package p387fa;

import java.io.IOException;
import java.util.Iterator;
import okhttp3.HttpUrl;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: fa.C */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6535C extends AbstractC6621y implements Iterable {

    /* JADX INFO: renamed from: c */
    static final AbstractC6553L f25741c = new a(AbstractC6535C.class, 17);

    /* JADX INFO: renamed from: a */
    protected final InterfaceC6581e[] f25742a;

    /* JADX INFO: renamed from: b */
    protected InterfaceC6581e[] f25743b;

    /* JADX INFO: renamed from: fa.C$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: c */
        AbstractC6621y mo28826c(AbstractC6533B abstractC6533B) {
            return abstractC6533B.mo28819G();
        }
    }

    protected AbstractC6535C() {
        InterfaceC6581e[] interfaceC6581eArr = C6583f.f25821d;
        this.f25742a = interfaceC6581eArr;
        this.f25743b = interfaceC6581eArr;
    }

    /* JADX INFO: renamed from: w */
    private static byte[] m28828w(InterfaceC6581e interfaceC6581e) {
        try {
            return interfaceC6581e.mo811b().m28973g("DER");
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }

    /* JADX INFO: renamed from: x */
    public static AbstractC6535C m28829x(AbstractC6543G abstractC6543G, boolean z10) {
        return (AbstractC6535C) f25741c.m28878e(abstractC6543G, z10);
    }

    /* JADX INFO: renamed from: y */
    private static boolean m28830y(byte[] bArr, byte[] bArr2) {
        int i10 = bArr[0] & 223;
        int i11 = bArr2[0] & 223;
        if (i10 != i11) {
            return i10 < i11;
        }
        int iMin = Math.min(bArr.length, bArr2.length) - 1;
        for (int i12 = 1; i12 < iMin; i12++) {
            byte b10 = bArr[i12];
            byte b11 = bArr2[i12];
            if (b10 != b11) {
                return (b10 & 255) < (b11 & 255);
            }
        }
        return (bArr[iMin] & 255) <= (bArr2[iMin] & 255);
    }

    /* JADX INFO: renamed from: z */
    private static void m28831z(InterfaceC6581e[] interfaceC6581eArr) {
        int i10;
        int length = interfaceC6581eArr.length;
        if (length < 2) {
            return;
        }
        InterfaceC6581e interfaceC6581e = interfaceC6581eArr[0];
        InterfaceC6581e interfaceC6581e2 = interfaceC6581eArr[1];
        byte[] bArrM28828w = m28828w(interfaceC6581e);
        byte[] bArrM28828w2 = m28828w(interfaceC6581e2);
        if (m28830y(bArrM28828w2, bArrM28828w)) {
            interfaceC6581e2 = interfaceC6581e;
            interfaceC6581e = interfaceC6581e2;
            bArrM28828w2 = bArrM28828w;
            bArrM28828w = bArrM28828w2;
        }
        for (int i11 = 2; i11 < length; i11++) {
            InterfaceC6581e interfaceC6581e3 = interfaceC6581eArr[i11];
            byte[] bArrM28828w3 = m28828w(interfaceC6581e3);
            if (m28830y(bArrM28828w2, bArrM28828w3)) {
                interfaceC6581eArr[i11 - 2] = interfaceC6581e;
                interfaceC6581e = interfaceC6581e2;
                bArrM28828w = bArrM28828w2;
                interfaceC6581e2 = interfaceC6581e3;
                bArrM28828w2 = bArrM28828w3;
            } else if (m28830y(bArrM28828w, bArrM28828w3)) {
                interfaceC6581eArr[i11 - 2] = interfaceC6581e;
                interfaceC6581e = interfaceC6581e3;
                bArrM28828w = bArrM28828w3;
            } else {
                int i12 = i11 - 1;
                while (true) {
                    i10 = i12 - 1;
                    if (i10 <= 0) {
                        break;
                    }
                    InterfaceC6581e interfaceC6581e4 = interfaceC6581eArr[i12 - 2];
                    if (m28830y(m28828w(interfaceC6581e4), bArrM28828w3)) {
                        break;
                    }
                    interfaceC6581eArr[i10] = interfaceC6581e4;
                    i12 = i10;
                }
                interfaceC6581eArr[i10] = interfaceC6581e3;
            }
        }
        interfaceC6581eArr[length - 2] = interfaceC6581e;
        interfaceC6581eArr[length - 1] = interfaceC6581e2;
    }

    /* JADX INFO: renamed from: A */
    public InterfaceC6581e[] m28832A() {
        return C6583f.m28919b(this.f25742a);
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public int hashCode() {
        int length = this.f25742a.length;
        int iHashCode = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return iHashCode;
            }
            iHashCode += this.f25742a[length].mo811b().hashCode();
        }
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (!(abstractC6621y instanceof AbstractC6535C)) {
            return false;
        }
        AbstractC6535C abstractC6535C = (AbstractC6535C) abstractC6621y;
        int size = size();
        if (abstractC6535C.size() != size) {
            return false;
        }
        C6610s0 c6610s0 = (C6610s0) mo28821t();
        C6610s0 c6610s1 = (C6610s0) abstractC6535C.mo28821t();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC6621y abstractC6621yMo811b = c6610s0.f25742a[i10].mo811b();
            AbstractC6621y abstractC6621yMo811b2 = c6610s1.f25742a[i10].mo811b();
            if (abstractC6621yMo811b != abstractC6621yMo811b2 && !abstractC6621yMo811b.mo28804i(abstractC6621yMo811b2)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new AbstractC9170a.a(m28832A());
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    boolean mo28806l() {
        return true;
    }

    public int size() {
        return this.f25742a.length;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: t */
    AbstractC6621y mo28821t() {
        if (this.f25743b == null) {
            InterfaceC6581e[] interfaceC6581eArr = (InterfaceC6581e[]) this.f25742a.clone();
            this.f25743b = interfaceC6581eArr;
            m28831z(interfaceC6581eArr);
        }
        return new C6610s0(true, this.f25743b);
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
            stringBuffer.append(this.f25742a[i10]);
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
        return new C6544G0(this.f25742a, this.f25743b);
    }

    protected AbstractC6535C(C6583f c6583f, boolean z10) {
        InterfaceC6581e[] interfaceC6581eArrM28925g;
        if (c6583f == null) {
            throw new NullPointerException("'elementVector' cannot be null");
        }
        if (!z10 || c6583f.m28924f() < 2) {
            interfaceC6581eArrM28925g = c6583f.m28925g();
        } else {
            interfaceC6581eArrM28925g = c6583f.m28922c();
            m28831z(interfaceC6581eArrM28925g);
        }
        this.f25742a = interfaceC6581eArrM28925g;
        if (!z10 && interfaceC6581eArrM28925g.length >= 2) {
            interfaceC6581eArrM28925g = null;
        }
        this.f25743b = interfaceC6581eArrM28925g;
    }

    AbstractC6535C(boolean z10, InterfaceC6581e[] interfaceC6581eArr) {
        this.f25742a = interfaceC6581eArr;
        if (!z10 && interfaceC6581eArr.length >= 2) {
            interfaceC6581eArr = null;
        }
        this.f25743b = interfaceC6581eArr;
    }

    AbstractC6535C(InterfaceC6581e[] interfaceC6581eArr, InterfaceC6581e[] interfaceC6581eArr2) {
        this.f25742a = interfaceC6581eArr;
        this.f25743b = interfaceC6581eArr2;
    }
}
