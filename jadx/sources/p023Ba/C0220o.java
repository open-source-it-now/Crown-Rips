package p023Ba;

import p387fa.AbstractC6533B;
import p387fa.AbstractC6543G;
import p387fa.AbstractC6607r;
import p387fa.AbstractC6613u;
import p387fa.AbstractC6621y;
import p387fa.C6583f;
import p387fa.C6600n0;
import p387fa.C6601o;
import p387fa.C6608r0;
import p387fa.C6614u0;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Ba.o */
/* JADX INFO: loaded from: classes.dex */
public class C0220o extends AbstractC6607r {

    /* JADX INFO: renamed from: a */
    private final int f843a;

    /* JADX INFO: renamed from: b */
    private final int f844b;

    /* JADX INFO: renamed from: c */
    private final byte[] f845c;

    /* JADX INFO: renamed from: d */
    private final byte[] f846d;

    /* JADX INFO: renamed from: e */
    private final byte[] f847e;

    /* JADX INFO: renamed from: f */
    private final byte[] f848f;

    /* JADX INFO: renamed from: i */
    private final int f849i;

    /* JADX INFO: renamed from: n */
    private final byte[] f850n;

    public C0220o(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f843a = 0;
        this.f844b = i10;
        this.f845c = AbstractC9170a.m39372f(bArr);
        this.f846d = AbstractC9170a.m39372f(bArr2);
        this.f847e = AbstractC9170a.m39372f(bArr3);
        this.f848f = AbstractC9170a.m39372f(bArr4);
        this.f850n = AbstractC9170a.m39372f(bArr5);
        this.f849i = -1;
    }

    /* JADX INFO: renamed from: l */
    public static C0220o m863l(Object obj) {
        if (obj instanceof C0220o) {
            return (C0220o) obj;
        }
        if (obj != null) {
            return new C0220o(AbstractC6533B.m28814y(obj));
        }
        return null;
    }

    @Override // p387fa.AbstractC6607r, p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        C6583f c6583f = new C6583f();
        c6583f.m28921a(this.f849i >= 0 ? new C6601o(1L) : new C6601o(0L));
        C6583f c6583f2 = new C6583f();
        c6583f2.m28921a(new C6601o(this.f844b));
        c6583f2.m28921a(new C6600n0(this.f845c));
        c6583f2.m28921a(new C6600n0(this.f846d));
        c6583f2.m28921a(new C6600n0(this.f847e));
        c6583f2.m28921a(new C6600n0(this.f848f));
        if (this.f849i >= 0) {
            c6583f2.m28921a(new C6614u0(false, 0, new C6601o(this.f849i)));
        }
        c6583f.m28921a(new C6608r0(c6583f2));
        c6583f.m28921a(new C6614u0(true, 0, new C6600n0(this.f850n)));
        return new C6608r0(c6583f);
    }

    /* JADX INFO: renamed from: i */
    public byte[] m864i() {
        return AbstractC9170a.m39372f(this.f850n);
    }

    /* JADX INFO: renamed from: k */
    public int m865k() {
        return this.f844b;
    }

    /* JADX INFO: renamed from: m */
    public int m866m() {
        return this.f849i;
    }

    /* JADX INFO: renamed from: n */
    public byte[] m867n() {
        return AbstractC9170a.m39372f(this.f847e);
    }

    /* JADX INFO: renamed from: q */
    public byte[] m868q() {
        return AbstractC9170a.m39372f(this.f848f);
    }

    /* JADX INFO: renamed from: r */
    public byte[] m869r() {
        return AbstractC9170a.m39372f(this.f846d);
    }

    /* JADX INFO: renamed from: s */
    public byte[] m870s() {
        return AbstractC9170a.m39372f(this.f845c);
    }

    /* JADX INFO: renamed from: t */
    public int m871t() {
        return this.f843a;
    }

    public C0220o(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i11) {
        this.f843a = 1;
        this.f844b = i10;
        this.f845c = AbstractC9170a.m39372f(bArr);
        this.f846d = AbstractC9170a.m39372f(bArr2);
        this.f847e = AbstractC9170a.m39372f(bArr3);
        this.f848f = AbstractC9170a.m39372f(bArr4);
        this.f850n = AbstractC9170a.m39372f(bArr5);
        this.f849i = i11;
    }

    private C0220o(AbstractC6533B abstractC6533B) {
        int iM28966D;
        C6601o c6601oM28964y = C6601o.m28964y(abstractC6533B.mo28825z(0));
        if (!c6601oM28964y.m28965A(0) && !c6601oM28964y.m28965A(1)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.f843a = c6601oM28964y.m28966D();
        if (abstractC6533B.size() != 2 && abstractC6533B.size() != 3) {
            throw new IllegalArgumentException("key sequence wrong size");
        }
        AbstractC6533B abstractC6533BM28814y = AbstractC6533B.m28814y(abstractC6533B.mo28825z(1));
        this.f844b = C6601o.m28964y(abstractC6533BM28814y.mo28825z(0)).m28966D();
        this.f845c = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533BM28814y.mo28825z(1)).m28992z());
        this.f846d = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533BM28814y.mo28825z(2)).m28992z());
        this.f847e = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533BM28814y.mo28825z(3)).m28992z());
        this.f848f = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533BM28814y.mo28825z(4)).m28992z());
        if (abstractC6533BM28814y.size() == 6) {
            AbstractC6543G abstractC6543GM28852D = AbstractC6543G.m28852D(abstractC6533BM28814y.mo28825z(5));
            if (abstractC6543GM28852D.m28860G() != 0) {
                throw new IllegalArgumentException("unknown tag in XMSSPrivateKey");
            }
            iM28966D = C6601o.m28963x(abstractC6543GM28852D, false).m28966D();
        } else {
            if (abstractC6533BM28814y.size() != 5) {
                throw new IllegalArgumentException("keySeq should be 5 or 6 in length");
            }
            iM28966D = -1;
        }
        this.f849i = iM28966D;
        if (abstractC6533B.size() == 3) {
            this.f850n = AbstractC9170a.m39372f(AbstractC6613u.m28990x(AbstractC6543G.m28852D(abstractC6533B.mo28825z(2)), true).m28992z());
        } else {
            this.f850n = null;
        }
    }
}
