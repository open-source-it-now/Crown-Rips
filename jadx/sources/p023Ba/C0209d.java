package p023Ba;

import p387fa.AbstractC6533B;
import p387fa.AbstractC6607r;
import p387fa.AbstractC6613u;
import p387fa.AbstractC6621y;
import p387fa.C6583f;
import p387fa.C6600n0;
import p387fa.C6608r0;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Ba.d */
/* JADX INFO: loaded from: classes.dex */
public class C0209d extends AbstractC6607r {

    /* JADX INFO: renamed from: a */
    private byte[] f746a;

    public C0209d(AbstractC6533B abstractC6533B) {
        this.f746a = AbstractC9170a.m39372f(AbstractC6613u.m28991y(abstractC6533B.mo28825z(0)).m28992z());
    }

    /* JADX INFO: renamed from: k */
    public static C0209d m824k(Object obj) {
        if (obj instanceof C0209d) {
            return (C0209d) obj;
        }
        if (obj != null) {
            return new C0209d(AbstractC6533B.m28814y(obj));
        }
        return null;
    }

    @Override // p387fa.AbstractC6607r, p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        C6583f c6583f = new C6583f();
        c6583f.m28921a(new C6600n0(this.f746a));
        return new C6608r0(c6583f);
    }

    /* JADX INFO: renamed from: i */
    public byte[] m825i() {
        return this.f746a;
    }

    public C0209d(byte[] bArr) {
        this.f746a = bArr;
    }
}
