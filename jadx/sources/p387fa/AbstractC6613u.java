package p387fa;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9178i;
import p587vb.AbstractC9280c;

/* JADX INFO: renamed from: fa.u */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6613u extends AbstractC6621y implements InterfaceC6615v {

    /* JADX INFO: renamed from: b */
    static final AbstractC6553L f25867b = new a(AbstractC6613u.class, 4);

    /* JADX INFO: renamed from: c */
    static final byte[] f25868c = new byte[0];

    /* JADX INFO: renamed from: a */
    byte[] f25869a;

    public AbstractC6613u(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.f25869a = bArr;
    }

    /* JADX INFO: renamed from: w */
    static AbstractC6613u m28989w(byte[] bArr) {
        return new C6600n0(bArr);
    }

    /* JADX INFO: renamed from: x */
    public static AbstractC6613u m28990x(AbstractC6543G abstractC6543G, boolean z10) {
        return (AbstractC6613u) f25867b.m28878e(abstractC6543G, z10);
    }

    /* JADX INFO: renamed from: y */
    public static AbstractC6613u m28991y(Object obj) {
        if (obj == null || (obj instanceof AbstractC6613u)) {
            return (AbstractC6613u) obj;
        }
        if (obj instanceof InterfaceC6581e) {
            AbstractC6621y abstractC6621yMo811b = ((InterfaceC6581e) obj).mo811b();
            if (abstractC6621yMo811b instanceof AbstractC6613u) {
                return (AbstractC6613u) abstractC6621yMo811b;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (AbstractC6613u) f25867b.m28877b((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct OCTET STRING from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    @Override // p387fa.InterfaceC6615v
    /* JADX INFO: renamed from: a */
    public InputStream mo28902a() {
        return new ByteArrayInputStream(this.f25869a);
    }

    @Override // p387fa.InterfaceC6554L0
    /* JADX INFO: renamed from: f */
    public AbstractC6621y mo28813f() {
        return mo811b();
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public int hashCode() {
        return AbstractC9170a.m39383q(m28992z());
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (abstractC6621y instanceof AbstractC6613u) {
            return AbstractC9170a.m39369c(this.f25869a, ((AbstractC6613u) abstractC6621y).f25869a);
        }
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: t */
    AbstractC6621y mo28821t() {
        return new C6600n0(this.f25869a);
    }

    public String toString() {
        return "#" + AbstractC9178i.m39410b(AbstractC9280c.m39764b(this.f25869a));
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: u */
    AbstractC6621y mo28822u() {
        return new C6600n0(this.f25869a);
    }

    /* JADX INFO: renamed from: z */
    public byte[] m28992z() {
        return this.f25869a;
    }

    /* JADX INFO: renamed from: fa.u$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: c */
        AbstractC6621y mo28826c(AbstractC6533B abstractC6533B) {
            return abstractC6533B.mo28818E();
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: d */
        AbstractC6621y mo28809d(C6600n0 c6600n0) {
            return c6600n0;
        }
    }
}
