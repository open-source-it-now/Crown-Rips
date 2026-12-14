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

/* JADX INFO: renamed from: Ba.m */
/* JADX INFO: loaded from: classes.dex */
public class C0218m extends AbstractC6607r {

    /* JADX INFO: renamed from: a */
    private final int f833a;

    /* JADX INFO: renamed from: b */
    private final long f834b;

    /* JADX INFO: renamed from: c */
    private final long f835c;

    /* JADX INFO: renamed from: d */
    private final byte[] f836d;

    /* JADX INFO: renamed from: e */
    private final byte[] f837e;

    /* JADX INFO: renamed from: f */
    private final byte[] f838f;

    /* JADX INFO: renamed from: i */
    private final byte[] f839i;

    /* JADX INFO: renamed from: n */
    private final byte[] f840n;

    public C0218m(long j10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f833a = 0;
        this.f834b = j10;
        this.f836d = AbstractC9170a.m39372f(bArr);
        this.f837e = AbstractC9170a.m39372f(bArr2);
        this.f838f = AbstractC9170a.m39372f(bArr3);
        this.f839i = AbstractC9170a.m39372f(bArr4);
        this.f840n = AbstractC9170a.m39372f(bArr5);
        this.f835c = -1L;
    }

    /* JADX INFO: renamed from: l */
    public static C0218m m854l(Object obj) {
        if (obj instanceof C0218m) {
            return (C0218m) obj;
        }
        if (obj != null) {
            return new C0218m(AbstractC6533B.m28814y(obj));
        }
        return null;
    }

    @Override // p387fa.AbstractC6607r, p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        C6583f c6583f = new C6583f();
        c6583f.m28921a(this.f835c >= 0 ? new C6601o(1L) : new C6601o(0L));
        C6583f c6583f2 = new C6583f();
        c6583f2.m28921a(new C6601o(this.f834b));
        c6583f2.m28921a(new C6600n0(this.f836d));
        c6583f2.m28921a(new C6600n0(this.f837e));
        c6583f2.m28921a(new C6600n0(this.f838f));
        c6583f2.m28921a(new C6600n0(this.f839i));
        if (this.f835c >= 0) {
            c6583f2.m28921a(new C6614u0(false, 0, new C6601o(this.f835c)));
        }
        c6583f.m28921a(new C6608r0(c6583f2));
        c6583f.m28921a(new C6614u0(true, 0, new C6600n0(this.f840n)));
        return new C6608r0(c6583f);
    }

    /* JADX INFO: renamed from: i */
    public byte[] m855i() {
        return AbstractC9170a.m39372f(this.f840n);
    }

    /* JADX INFO: renamed from: k */
    public long m856k() {
        return this.f834b;
    }

    /* JADX INFO: renamed from: m */
    public long m857m() {
        return this.f835c;
    }

    /* JADX INFO: renamed from: n */
    public byte[] m858n() {
        return AbstractC9170a.m39372f(this.f838f);
    }

    /* JADX INFO: renamed from: q */
    public byte[] m859q() {
        return AbstractC9170a.m39372f(this.f839i);
    }

    /* JADX INFO: renamed from: r */
    public byte[] m860r() {
        return AbstractC9170a.m39372f(this.f837e);
    }

    /* JADX INFO: renamed from: s */
    public byte[] m861s() {
        return AbstractC9170a.m39372f(this.f836d);
    }

    /* JADX INFO: renamed from: t */
    public int m862t() {
        return this.f833a;
    }

    public C0218m(long j10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, long j11) {
        this.f833a = 1;
        this.f834b = j10;
        this.f836d = AbstractC9170a.m39372f(bArr);
        this.f837e = AbstractC9170a.m39372f(bArr2);
        this.f838f = AbstractC9170a.m39372f(bArr3);
        this.f839i = AbstractC9170a.m39372f(bArr4);
        this.f840n = AbstractC9170a.m39372f(bArr5);
        this.f835c = j11;
    }

    private C0218m(AbstractC6533B abstractC6533B) {
        long jM28967H;
        C6601o c6601oM28964y = C6601o.m28964y(abstractC6533B.mo28825z(0));
        if (!c6601oM28964y.m28965A(0) && !c6601oM28964y.m28965A(1)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.f833a = c6601oM28964y.m28966D();
        if (abstractC6533B.size() != 2 && abstractC6533B.size() != 3) {
            throw new IllegalArgumentException("key sequence wrong size");
        }
        AbstractC6533B abstractC6533BM28814y = AbstractC6533B.m28814y(abstractC6533B.mo28825z(1));
        this.f834b = C6601o.m28964y(abstractC6533BM28814y.mo28825z(0)).m28967H();
        this.f836d = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533BM28814y.mo28825z(1)).m28992z());
        this.f837e = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533BM28814y.mo28825z(2)).m28992z());
        this.f838f = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533BM28814y.mo28825z(3)).m28992z());
        this.f839i = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533BM28814y.mo28825z(4)).m28992z());
        if (abstractC6533BM28814y.size() == 6) {
            AbstractC6543G abstractC6543GM28852D = AbstractC6543G.m28852D(abstractC6533BM28814y.mo28825z(5));
            if (abstractC6543GM28852D.m28860G() != 0) {
                throw new IllegalArgumentException("unknown tag in XMSSPrivateKey");
            }
            jM28967H = C6601o.m28963x(abstractC6543GM28852D, false).m28967H();
        } else {
            if (abstractC6533BM28814y.size() != 5) {
                throw new IllegalArgumentException("keySeq should be 5 or 6 in length");
            }
            jM28967H = -1;
        }
        this.f835c = jM28967H;
        if (abstractC6533B.size() == 3) {
            this.f840n = AbstractC9170a.m39372f(AbstractC6613u.m28990x(AbstractC6543G.m28852D(abstractC6533B.mo28825z(2)), true).m28992z());
        } else {
            this.f840n = null;
        }
    }
}
