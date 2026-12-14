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

/* JADX INFO: renamed from: Ba.i */
/* JADX INFO: loaded from: classes.dex */
public class C0214i extends AbstractC6607r {

    /* JADX INFO: renamed from: a */
    private int f820a;

    /* JADX INFO: renamed from: b */
    private byte[] f821b;

    /* JADX INFO: renamed from: c */
    private byte[] f822c;

    /* JADX INFO: renamed from: d */
    private C0215j f823d;

    public C0214i(AbstractC6533B abstractC6533B) {
        int iM28966D = C6601o.m28964y(abstractC6533B.mo28825z(0)).m28966D();
        this.f820a = iM28966D;
        if (iM28966D != 0) {
            throw new IllegalArgumentException("unrecognized version");
        }
        this.f821b = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533B.mo28825z(1)).m28992z());
        this.f822c = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533B.mo28825z(2)).m28992z());
        if (abstractC6533B.size() == 4) {
            this.f823d = C0215j.m844i(abstractC6533B.mo28825z(3));
        }
    }

    /* JADX INFO: renamed from: i */
    public static C0214i m840i(Object obj) {
        if (obj instanceof C0214i) {
            return (C0214i) obj;
        }
        if (obj != null) {
            return new C0214i(AbstractC6533B.m28814y(obj));
        }
        return null;
    }

    @Override // p387fa.AbstractC6607r, p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        C6583f c6583f = new C6583f();
        c6583f.m28921a(new C6601o(this.f820a));
        c6583f.m28921a(new C6600n0(this.f821b));
        c6583f.m28921a(new C6600n0(this.f822c));
        C0215j c0215j = this.f823d;
        if (c0215j != null) {
            c6583f.m28921a(new C0215j(c0215j.m846l(), this.f823d.m845k()));
        }
        return new C6608r0(c6583f);
    }

    /* JADX INFO: renamed from: k */
    public C0215j m841k() {
        return this.f823d;
    }

    /* JADX INFO: renamed from: l */
    public byte[] m842l() {
        return AbstractC9170a.m39372f(this.f822c);
    }

    /* JADX INFO: renamed from: m */
    public byte[] m843m() {
        return AbstractC9170a.m39372f(this.f821b);
    }
}
