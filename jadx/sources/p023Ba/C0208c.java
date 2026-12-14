package p023Ba;

import p387fa.AbstractC6533B;
import p387fa.AbstractC6607r;
import p387fa.AbstractC6613u;
import p387fa.AbstractC6621y;
import p387fa.C6583f;
import p387fa.C6600n0;
import p387fa.C6601o;
import p387fa.C6608r0;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Ba.c */
/* JADX INFO: loaded from: classes.dex */
public class C0208c extends AbstractC6607r {

    /* JADX INFO: renamed from: a */
    private int f741a;

    /* JADX INFO: renamed from: b */
    private byte[] f742b;

    /* JADX INFO: renamed from: c */
    private byte[] f743c;

    /* JADX INFO: renamed from: d */
    private byte[] f744d;

    /* JADX INFO: renamed from: e */
    private C0209d f745e;

    public C0208c(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, C0209d c0209d) {
        this.f741a = i10;
        this.f742b = bArr;
        this.f743c = bArr2;
        this.f744d = bArr3;
        this.f745e = c0209d;
    }

    /* JADX INFO: renamed from: l */
    public static C0208c m819l(Object obj) {
        if (obj instanceof C0208c) {
            return (C0208c) obj;
        }
        if (obj != null) {
            return new C0208c(AbstractC6533B.m28814y(obj));
        }
        return null;
    }

    @Override // p387fa.AbstractC6607r, p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        C6583f c6583f = new C6583f();
        c6583f.m28921a(new C6601o(this.f741a));
        c6583f.m28921a(new C6600n0(this.f742b));
        c6583f.m28921a(new C6600n0(this.f743c));
        c6583f.m28921a(new C6600n0(this.f744d));
        C0209d c0209d = this.f745e;
        if (c0209d != null) {
            c6583f.m28921a(new C0209d(c0209d.m825i()));
        }
        return new C6608r0(c6583f);
    }

    /* JADX INFO: renamed from: i */
    public byte[] m820i() {
        return AbstractC9170a.m39372f(this.f744d);
    }

    /* JADX INFO: renamed from: k */
    public byte[] m821k() {
        return AbstractC9170a.m39372f(this.f743c);
    }

    /* JADX INFO: renamed from: m */
    public C0209d m822m() {
        return this.f745e;
    }

    /* JADX INFO: renamed from: n */
    public byte[] m823n() {
        return AbstractC9170a.m39372f(this.f742b);
    }

    private C0208c(AbstractC6533B abstractC6533B) {
        int iM28966D = C6601o.m28964y(abstractC6533B.mo28825z(0)).m28966D();
        this.f741a = iM28966D;
        if (iM28966D != 0) {
            throw new IllegalArgumentException("unrecognized version");
        }
        this.f742b = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533B.mo28825z(1)).m28992z());
        this.f743c = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533B.mo28825z(2)).m28992z());
        this.f744d = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533B.mo28825z(3)).m28992z());
        if (abstractC6533B.size() == 5) {
            this.f745e = C0209d.m824k(abstractC6533B.mo28825z(4));
        }
    }
}
