package p023Ba;

import p387fa.AbstractC6533B;
import p387fa.AbstractC6607r;
import p387fa.AbstractC6613u;
import p387fa.AbstractC6621y;
import p387fa.C6583f;
import p387fa.C6600n0;
import p387fa.C6608r0;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Ba.j */
/* JADX INFO: loaded from: classes.dex */
public class C0215j extends AbstractC6607r {

    /* JADX INFO: renamed from: a */
    private byte[] f824a;

    /* JADX INFO: renamed from: b */
    private byte[] f825b;

    public C0215j(AbstractC6533B abstractC6533B) {
        this.f824a = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533B.mo28825z(0)).m28992z());
        this.f825b = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533B.mo28825z(1)).m28992z());
    }

    /* JADX INFO: renamed from: i */
    public static C0215j m844i(Object obj) {
        if (obj instanceof C0215j) {
            return (C0215j) obj;
        }
        if (obj != null) {
            return new C0215j(AbstractC6533B.m28814y(obj));
        }
        return null;
    }

    @Override // p387fa.AbstractC6607r, p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        C6583f c6583f = new C6583f();
        c6583f.m28921a(new C6600n0(this.f824a));
        c6583f.m28921a(new C6600n0(this.f825b));
        return new C6608r0(c6583f);
    }

    /* JADX INFO: renamed from: k */
    public byte[] m845k() {
        return AbstractC9170a.m39372f(this.f825b);
    }

    /* JADX INFO: renamed from: l */
    public byte[] m846l() {
        return AbstractC9170a.m39372f(this.f824a);
    }

    public C0215j(byte[] bArr, byte[] bArr2) {
        this.f824a = bArr;
        this.f825b = bArr2;
    }
}
