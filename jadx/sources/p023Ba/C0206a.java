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

/* JADX INFO: renamed from: Ba.a */
/* JADX INFO: loaded from: classes.dex */
public class C0206a extends AbstractC6607r {

    /* JADX INFO: renamed from: a */
    private int f733a;

    /* JADX INFO: renamed from: b */
    private byte[] f734b;

    /* JADX INFO: renamed from: c */
    private byte[] f735c;

    /* JADX INFO: renamed from: d */
    private byte[] f736d;

    /* JADX INFO: renamed from: e */
    private byte[] f737e;

    /* JADX INFO: renamed from: f */
    private byte[] f738f;

    /* JADX INFO: renamed from: i */
    private C0207b f739i;

    public C0206a(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, C0207b c0207b) {
        this.f733a = i10;
        if (i10 != 0) {
            throw new IllegalArgumentException("unrecognized version");
        }
        this.f734b = AbstractC9170a.m39372f(bArr);
        this.f735c = AbstractC9170a.m39372f(bArr2);
        this.f736d = AbstractC9170a.m39372f(bArr3);
        this.f737e = AbstractC9170a.m39372f(bArr4);
        this.f738f = AbstractC9170a.m39372f(bArr5);
        this.f739i = c0207b;
    }

    /* JADX INFO: renamed from: n */
    public static C0206a m810n(Object obj) {
        if (obj instanceof C0206a) {
            return (C0206a) obj;
        }
        if (obj != null) {
            return new C0206a(AbstractC6533B.m28814y(obj));
        }
        return null;
    }

    @Override // p387fa.AbstractC6607r, p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        C6583f c6583f = new C6583f();
        c6583f.m28921a(new C6601o(this.f733a));
        c6583f.m28921a(new C6600n0(this.f734b));
        c6583f.m28921a(new C6600n0(this.f735c));
        c6583f.m28921a(new C6600n0(this.f736d));
        c6583f.m28921a(new C6600n0(this.f737e));
        c6583f.m28921a(new C6600n0(this.f738f));
        C0207b c0207b = this.f739i;
        if (c0207b != null) {
            c6583f.m28921a(new C0207b(c0207b.m818k()));
        }
        return new C6608r0(c6583f);
    }

    /* JADX INFO: renamed from: i */
    public byte[] m812i() {
        return AbstractC9170a.m39372f(this.f737e);
    }

    /* JADX INFO: renamed from: k */
    public byte[] m813k() {
        return AbstractC9170a.m39372f(this.f735c);
    }

    /* JADX INFO: renamed from: l */
    public byte[] m814l() {
        return AbstractC9170a.m39372f(this.f734b);
    }

    /* JADX INFO: renamed from: m */
    public byte[] m815m() {
        return AbstractC9170a.m39372f(this.f736d);
    }

    /* JADX INFO: renamed from: q */
    public byte[] m816q() {
        return AbstractC9170a.m39372f(this.f738f);
    }

    private C0206a(AbstractC6533B abstractC6533B) {
        int iM28966D = C6601o.m28964y(abstractC6533B.mo28825z(0)).m28966D();
        this.f733a = iM28966D;
        if (iM28966D != 0) {
            throw new IllegalArgumentException("unrecognized version");
        }
        this.f734b = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533B.mo28825z(1)).m28992z());
        this.f735c = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533B.mo28825z(2)).m28992z());
        this.f736d = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533B.mo28825z(3)).m28992z());
        this.f737e = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533B.mo28825z(4)).m28992z());
        this.f738f = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533B.mo28825z(5)).m28992z());
        if (abstractC6533B.size() == 7) {
            this.f739i = C0207b.m817i(abstractC6533B.mo28825z(6));
        }
    }
}
