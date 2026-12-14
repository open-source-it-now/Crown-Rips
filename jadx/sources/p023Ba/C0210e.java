package p023Ba;

import p387fa.AbstractC6533B;
import p387fa.AbstractC6607r;
import p387fa.AbstractC6613u;
import p387fa.AbstractC6621y;
import p387fa.C6583f;
import p387fa.C6600n0;
import p387fa.C6601o;
import p387fa.C6608r0;
import p437ja.C7804a;
import sb.C9008b;
import sb.C9014h;
import sb.C9015i;

/* JADX INFO: renamed from: Ba.e */
/* JADX INFO: loaded from: classes.dex */
public class C0210e extends AbstractC6607r {

    /* JADX INFO: renamed from: a */
    private int f747a;

    /* JADX INFO: renamed from: b */
    private int f748b;

    /* JADX INFO: renamed from: c */
    private byte[] f749c;

    /* JADX INFO: renamed from: d */
    private byte[] f750d;

    /* JADX INFO: renamed from: e */
    private byte[] f751e;

    /* JADX INFO: renamed from: f */
    private C7804a f752f;

    public C0210e(int i10, int i11, C9008b c9008b, C9015i c9015i, C9014h c9014h, C7804a c7804a) {
        this.f747a = i10;
        this.f748b = i11;
        this.f749c = c9008b.m38619e();
        this.f750d = c9015i.m38650h();
        this.f751e = c9014h.m38636a();
        this.f752f = c7804a;
    }

    /* JADX INFO: renamed from: m */
    public static C0210e m826m(Object obj) {
        if (obj instanceof C0210e) {
            return (C0210e) obj;
        }
        if (obj != null) {
            return new C0210e(AbstractC6533B.m28814y(obj));
        }
        return null;
    }

    @Override // p387fa.AbstractC6607r, p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        C6583f c6583f = new C6583f();
        c6583f.m28921a(new C6601o(this.f747a));
        c6583f.m28921a(new C6601o(this.f748b));
        c6583f.m28921a(new C6600n0(this.f749c));
        c6583f.m28921a(new C6600n0(this.f750d));
        c6583f.m28921a(new C6600n0(this.f751e));
        c6583f.m28921a(this.f752f);
        return new C6608r0(c6583f);
    }

    /* JADX INFO: renamed from: i */
    public C7804a m827i() {
        return this.f752f;
    }

    /* JADX INFO: renamed from: k */
    public C9008b m828k() {
        return new C9008b(this.f749c);
    }

    /* JADX INFO: renamed from: l */
    public C9015i m829l() {
        return new C9015i(m828k(), this.f750d);
    }

    /* JADX INFO: renamed from: n */
    public int m830n() {
        return this.f748b;
    }

    /* JADX INFO: renamed from: q */
    public int m831q() {
        return this.f747a;
    }

    /* JADX INFO: renamed from: r */
    public C9014h m832r() {
        return new C9014h(this.f751e);
    }

    private C0210e(AbstractC6533B abstractC6533B) {
        this.f747a = ((C6601o) abstractC6533B.mo28825z(0)).m28966D();
        this.f748b = ((C6601o) abstractC6533B.mo28825z(1)).m28966D();
        this.f749c = ((AbstractC6613u) abstractC6533B.mo28825z(2)).m28992z();
        this.f750d = ((AbstractC6613u) abstractC6533B.mo28825z(3)).m28992z();
        this.f751e = ((AbstractC6613u) abstractC6533B.mo28825z(4)).m28992z();
        this.f752f = C7804a.m33932k(abstractC6533B.mo28825z(5));
    }
}
