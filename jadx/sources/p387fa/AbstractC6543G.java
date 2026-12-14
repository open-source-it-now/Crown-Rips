package p387fa;

import com.facebook.imageutils.JfifUtil;
import java.io.IOException;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: fa.G */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6543G extends AbstractC6621y implements InterfaceC6581e, InterfaceC6554L0 {

    /* JADX INFO: renamed from: a */
    final int f25755a;

    /* JADX INFO: renamed from: b */
    final int f25756b;

    /* JADX INFO: renamed from: c */
    final int f25757c;

    /* JADX INFO: renamed from: d */
    final InterfaceC6581e f25758d;

    AbstractC6543G(int i10, int i11, int i12, InterfaceC6581e interfaceC6581e) {
        if (interfaceC6581e == null) {
            throw new NullPointerException("'obj' cannot be null");
        }
        if (i11 == 0 || (i11 & JfifUtil.MARKER_SOFn) != i11) {
            throw new IllegalArgumentException("invalid tag class: " + i11);
        }
        this.f25755a = i10;
        this.f25756b = i11;
        this.f25757c = i12;
        this.f25758d = interfaceC6581e;
    }

    /* JADX INFO: renamed from: D */
    public static AbstractC6543G m28852D(Object obj) {
        if (obj == null || (obj instanceof AbstractC6543G)) {
            return (AbstractC6543G) obj;
        }
        if (obj instanceof InterfaceC6581e) {
            AbstractC6621y abstractC6621yMo811b = ((InterfaceC6581e) obj).mo811b();
            if (abstractC6621yMo811b instanceof AbstractC6543G) {
                return (AbstractC6543G) abstractC6621yMo811b;
            }
        } else if (obj instanceof byte[]) {
            try {
                return m28853w(AbstractC6621y.m29010s((byte[]) obj));
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct tagged object from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    /* JADX INFO: renamed from: w */
    private static AbstractC6543G m28853w(AbstractC6621y abstractC6621y) {
        if (abstractC6621y instanceof AbstractC6543G) {
            return (AbstractC6543G) abstractC6621y;
        }
        throw new IllegalStateException("unexpected object: " + abstractC6621y.getClass().getName());
    }

    /* JADX INFO: renamed from: x */
    static AbstractC6621y m28854x(int i10, int i11, C6583f c6583f) {
        return c6583f.m28924f() == 1 ? new C6548I0(3, i10, i11, c6583f.m28923d(0)) : new C6548I0(4, i10, i11, AbstractC6536C0.m28833a(c6583f));
    }

    /* JADX INFO: renamed from: y */
    static AbstractC6621y m28855y(int i10, int i11, C6583f c6583f) {
        return c6583f.m28924f() == 1 ? new C6572Z(3, i10, i11, c6583f.m28923d(0)) : new C6572Z(4, i10, i11, AbstractC6565S.m28899a(c6583f));
    }

    /* JADX INFO: renamed from: z */
    static AbstractC6621y m28856z(int i10, int i11, byte[] bArr) {
        return new C6548I0(4, i10, i11, new C6600n0(bArr));
    }

    /* JADX INFO: renamed from: A */
    AbstractC6621y m28857A(boolean z10, AbstractC6553L abstractC6553L) {
        if (z10) {
            if (m28862I()) {
                return abstractC6553L.m28876a(this.f25758d.mo811b());
            }
            throw new IllegalStateException("object implicit - explicit expected.");
        }
        if (1 == this.f25755a) {
            throw new IllegalStateException("object explicit - implicit expected.");
        }
        AbstractC6621y abstractC6621yMo811b = this.f25758d.mo811b();
        int i10 = this.f25755a;
        if (i10 == 3) {
            return abstractC6553L.mo28826c(mo28863J(abstractC6621yMo811b));
        }
        if (i10 != 4) {
            return abstractC6553L.m28876a(abstractC6621yMo811b);
        }
        return abstractC6621yMo811b instanceof AbstractC6533B ? abstractC6553L.mo28826c((AbstractC6533B) abstractC6621yMo811b) : abstractC6553L.mo28809d((C6600n0) abstractC6621yMo811b);
    }

    /* JADX INFO: renamed from: C */
    public AbstractC6607r m28858C() {
        if (!m28862I()) {
            throw new IllegalStateException("object implicit - explicit expected.");
        }
        InterfaceC6581e interfaceC6581e = this.f25758d;
        return interfaceC6581e instanceof AbstractC6607r ? (AbstractC6607r) interfaceC6581e : interfaceC6581e.mo811b();
    }

    /* JADX INFO: renamed from: E */
    public int m28859E() {
        return this.f25756b;
    }

    /* JADX INFO: renamed from: G */
    public int m28860G() {
        return this.f25757c;
    }

    /* JADX INFO: renamed from: H */
    public boolean m28861H(int i10) {
        return this.f25756b == i10;
    }

    /* JADX INFO: renamed from: I */
    public boolean m28862I() {
        int i10 = this.f25755a;
        return i10 == 1 || i10 == 3;
    }

    /* JADX INFO: renamed from: J */
    abstract AbstractC6533B mo28863J(AbstractC6621y abstractC6621y);

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public int hashCode() {
        return this.f25758d.mo811b().hashCode() ^ (((this.f25756b * 7919) ^ this.f25757c) ^ (m28862I() ? 15 : 240));
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    final boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (!(abstractC6621y instanceof AbstractC6543G)) {
            return false;
        }
        AbstractC6543G abstractC6543G = (AbstractC6543G) abstractC6621y;
        if (this.f25757c != abstractC6543G.f25757c || this.f25756b != abstractC6543G.f25756b) {
            return false;
        }
        if (this.f25755a != abstractC6543G.f25755a && m28862I() != abstractC6543G.m28862I()) {
            return false;
        }
        AbstractC6621y abstractC6621yMo811b = this.f25758d.mo811b();
        AbstractC6621y abstractC6621yMo811b2 = abstractC6543G.f25758d.mo811b();
        if (abstractC6621yMo811b == abstractC6621yMo811b2) {
            return true;
        }
        if (m28862I()) {
            return abstractC6621yMo811b.mo28804i(abstractC6621yMo811b2);
        }
        try {
            return AbstractC9170a.m39369c(getEncoded(), abstractC6543G.getEncoded());
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: t */
    AbstractC6621y mo28821t() {
        return new C6614u0(this.f25755a, this.f25756b, this.f25757c, this.f25758d);
    }

    public String toString() {
        return AbstractC6555M.m28883e(this.f25756b, this.f25757c) + this.f25758d;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: u */
    AbstractC6621y mo28822u() {
        return new C6548I0(this.f25755a, this.f25756b, this.f25757c, this.f25758d);
    }

    protected AbstractC6543G(boolean z10, int i10, int i11, InterfaceC6581e interfaceC6581e) {
        this(z10 ? 1 : 2, i10, i11, interfaceC6581e);
    }

    protected AbstractC6543G(boolean z10, int i10, InterfaceC6581e interfaceC6581e) {
        this(z10, 128, i10, interfaceC6581e);
    }

    @Override // p387fa.InterfaceC6554L0
    /* JADX INFO: renamed from: f */
    public final AbstractC6621y mo28813f() {
        return this;
    }
}
