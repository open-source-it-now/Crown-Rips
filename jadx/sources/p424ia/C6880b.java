package p424ia;

import java.util.Enumeration;
import p387fa.AbstractC6533B;
import p387fa.AbstractC6535C;
import p387fa.AbstractC6543G;
import p387fa.AbstractC6575b;
import p387fa.AbstractC6607r;
import p387fa.AbstractC6613u;
import p387fa.AbstractC6621y;
import p387fa.C6582e0;
import p387fa.C6583f;
import p387fa.C6600n0;
import p387fa.C6601o;
import p387fa.C6608r0;
import p387fa.C6614u0;
import p387fa.InterfaceC6581e;
import p437ja.C7804a;
import p575ub.AbstractC9171b;

/* JADX INFO: renamed from: ia.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6880b extends AbstractC6607r {

    /* JADX INFO: renamed from: a */
    private C6601o f27440a;

    /* JADX INFO: renamed from: b */
    private C7804a f27441b;

    /* JADX INFO: renamed from: c */
    private AbstractC6613u f27442c;

    /* JADX INFO: renamed from: d */
    private AbstractC6535C f27443d;

    /* JADX INFO: renamed from: e */
    private AbstractC6575b f27444e;

    private C6880b(AbstractC6533B abstractC6533B) {
        Enumeration enumerationMo28815A = abstractC6533B.mo28815A();
        C6601o c6601oM28964y = C6601o.m28964y(enumerationMo28815A.nextElement());
        this.f27440a = c6601oM28964y;
        int iM30138q = m30138q(c6601oM28964y);
        this.f27441b = C7804a.m33932k(enumerationMo28815A.nextElement());
        this.f27442c = AbstractC6613u.m28991y(enumerationMo28815A.nextElement());
        int i10 = -1;
        while (enumerationMo28815A.hasMoreElements()) {
            AbstractC6543G abstractC6543G = (AbstractC6543G) enumerationMo28815A.nextElement();
            int iM28860G = abstractC6543G.m28860G();
            if (iM28860G <= i10) {
                throw new IllegalArgumentException("invalid optional field in private key info");
            }
            if (iM28860G == 0) {
                this.f27443d = AbstractC6535C.m28829x(abstractC6543G, false);
            } else {
                if (iM28860G != 1) {
                    throw new IllegalArgumentException("unknown optional field in private key info");
                }
                if (iM30138q < 1) {
                    throw new IllegalArgumentException("'publicKey' requires version v2(1) or later");
                }
                this.f27444e = AbstractC6575b.m28909y(abstractC6543G, false);
            }
            i10 = iM28860G;
        }
    }

    /* JADX INFO: renamed from: k */
    public static C6880b m30137k(Object obj) {
        if (obj instanceof C6880b) {
            return (C6880b) obj;
        }
        if (obj != null) {
            return new C6880b(AbstractC6533B.m28814y(obj));
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    private static int m30138q(C6601o c6601o) {
        int iM28966D = c6601o.m28966D();
        if (iM28966D < 0 || iM28966D > 1) {
            throw new IllegalArgumentException("invalid version for private key info");
        }
        return iM28966D;
    }

    @Override // p387fa.AbstractC6607r, p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        C6583f c6583f = new C6583f(5);
        c6583f.m28921a(this.f27440a);
        c6583f.m28921a(this.f27441b);
        c6583f.m28921a(this.f27442c);
        AbstractC6535C abstractC6535C = this.f27443d;
        if (abstractC6535C != null) {
            c6583f.m28921a(new C6614u0(false, 0, abstractC6535C));
        }
        AbstractC6575b abstractC6575b = this.f27444e;
        if (abstractC6575b != null) {
            c6583f.m28921a(new C6614u0(false, 1, abstractC6575b));
        }
        return new C6608r0(c6583f);
    }

    /* JADX INFO: renamed from: i */
    public AbstractC6535C m30139i() {
        return this.f27443d;
    }

    /* JADX INFO: renamed from: l */
    public AbstractC6613u m30140l() {
        return new C6600n0(this.f27442c.m28992z());
    }

    /* JADX INFO: renamed from: m */
    public C7804a m30141m() {
        return this.f27441b;
    }

    /* JADX INFO: renamed from: n */
    public AbstractC6575b m30142n() {
        return this.f27444e;
    }

    /* JADX INFO: renamed from: r */
    public InterfaceC6581e m30143r() {
        return AbstractC6621y.m29010s(this.f27442c.m28992z());
    }

    public C6880b(C7804a c7804a, InterfaceC6581e interfaceC6581e) {
        this(c7804a, interfaceC6581e, (AbstractC6535C) null, (byte[]) null);
    }

    public C6880b(C7804a c7804a, InterfaceC6581e interfaceC6581e, AbstractC6535C abstractC6535C) {
        this(c7804a, interfaceC6581e, abstractC6535C, (byte[]) null);
    }

    public C6880b(C7804a c7804a, InterfaceC6581e interfaceC6581e, AbstractC6535C abstractC6535C, byte[] bArr) {
        this(c7804a, interfaceC6581e.mo811b().m28973g("DER"), abstractC6535C, bArr);
    }

    public C6880b(C7804a c7804a, byte[] bArr, AbstractC6535C abstractC6535C) {
        this(c7804a, bArr, abstractC6535C, (byte[]) null);
    }

    public C6880b(C7804a c7804a, byte[] bArr, AbstractC6535C abstractC6535C, byte[] bArr2) {
        this.f27440a = new C6601o(bArr2 != null ? AbstractC9171b.f34415b : AbstractC9171b.f34414a);
        this.f27441b = c7804a;
        this.f27442c = new C6600n0(bArr);
        this.f27443d = abstractC6535C;
        this.f27444e = bArr2 == null ? null : new C6582e0(bArr2);
    }
}
