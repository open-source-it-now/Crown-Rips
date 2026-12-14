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
import sb.C9007a;

/* JADX INFO: renamed from: Ba.f */
/* JADX INFO: loaded from: classes.dex */
public class C0211f extends AbstractC6607r {

    /* JADX INFO: renamed from: a */
    private final int f753a;

    /* JADX INFO: renamed from: b */
    private final int f754b;

    /* JADX INFO: renamed from: c */
    private final C9007a f755c;

    /* JADX INFO: renamed from: d */
    private final C7804a f756d;

    public C0211f(int i10, int i11, C9007a c9007a, C7804a c7804a) {
        this.f753a = i10;
        this.f754b = i11;
        this.f755c = new C9007a(c9007a.m38613c());
        this.f756d = c7804a;
    }

    /* JADX INFO: renamed from: l */
    public static C0211f m833l(Object obj) {
        if (obj instanceof C0211f) {
            return (C0211f) obj;
        }
        if (obj != null) {
            return new C0211f(AbstractC6533B.m28814y(obj));
        }
        return null;
    }

    @Override // p387fa.AbstractC6607r, p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        C6583f c6583f = new C6583f();
        c6583f.m28921a(new C6601o(this.f753a));
        c6583f.m28921a(new C6601o(this.f754b));
        c6583f.m28921a(new C6600n0(this.f755c.m38613c()));
        c6583f.m28921a(this.f756d);
        return new C6608r0(c6583f);
    }

    /* JADX INFO: renamed from: i */
    public C7804a m834i() {
        return this.f756d;
    }

    /* JADX INFO: renamed from: k */
    public C9007a m835k() {
        return this.f755c;
    }

    /* JADX INFO: renamed from: m */
    public int m836m() {
        return this.f753a;
    }

    /* JADX INFO: renamed from: n */
    public int m837n() {
        return this.f754b;
    }

    private C0211f(AbstractC6533B abstractC6533B) {
        this.f753a = ((C6601o) abstractC6533B.mo28825z(0)).m28966D();
        this.f754b = ((C6601o) abstractC6533B.mo28825z(1)).m28966D();
        this.f755c = new C9007a(((AbstractC6613u) abstractC6533B.mo28825z(2)).m28992z());
        this.f756d = C7804a.m33932k(abstractC6533B.mo28825z(3));
    }
}
