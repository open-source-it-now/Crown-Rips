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

/* JADX INFO: renamed from: Ba.p */
/* JADX INFO: loaded from: classes.dex */
public class C0221p extends AbstractC6607r {

    /* JADX INFO: renamed from: a */
    private final byte[] f851a;

    /* JADX INFO: renamed from: b */
    private final byte[] f852b;

    private C0221p(AbstractC6533B abstractC6533B) {
        if (!C6601o.m28964y(abstractC6533B.mo28825z(0)).m28965A(0)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.f851a = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533B.mo28825z(1)).m28992z());
        this.f852b = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533B.mo28825z(2)).m28992z());
    }

    /* JADX INFO: renamed from: i */
    public static C0221p m872i(Object obj) {
        if (obj instanceof C0221p) {
            return (C0221p) obj;
        }
        if (obj != null) {
            return new C0221p(AbstractC6533B.m28814y(obj));
        }
        return null;
    }

    @Override // p387fa.AbstractC6607r, p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        C6583f c6583f = new C6583f();
        c6583f.m28921a(new C6601o(0L));
        c6583f.m28921a(new C6600n0(this.f851a));
        c6583f.m28921a(new C6600n0(this.f852b));
        return new C6608r0(c6583f);
    }

    /* JADX INFO: renamed from: k */
    public byte[] m873k() {
        return AbstractC9170a.m39372f(this.f851a);
    }

    /* JADX INFO: renamed from: l */
    public byte[] m874l() {
        return AbstractC9170a.m39372f(this.f852b);
    }

    public C0221p(byte[] bArr, byte[] bArr2) {
        this.f851a = AbstractC9170a.m39372f(bArr);
        this.f852b = AbstractC9170a.m39372f(bArr2);
    }
}
