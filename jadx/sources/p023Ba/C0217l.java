package p023Ba;

import p387fa.AbstractC6533B;
import p387fa.AbstractC6607r;
import p387fa.AbstractC6621y;
import p387fa.C6583f;
import p387fa.C6601o;
import p387fa.C6608r0;
import p437ja.C7804a;

/* JADX INFO: renamed from: Ba.l */
/* JADX INFO: loaded from: classes.dex */
public class C0217l extends AbstractC6607r {

    /* JADX INFO: renamed from: a */
    private final C6601o f829a;

    /* JADX INFO: renamed from: b */
    private final int f830b;

    /* JADX INFO: renamed from: c */
    private final int f831c;

    /* JADX INFO: renamed from: d */
    private final C7804a f832d;

    public C0217l(int i10, int i11, C7804a c7804a) {
        this.f829a = new C6601o(0L);
        this.f830b = i10;
        this.f831c = i11;
        this.f832d = c7804a;
    }

    /* JADX INFO: renamed from: k */
    public static C0217l m850k(Object obj) {
        if (obj instanceof C0217l) {
            return (C0217l) obj;
        }
        if (obj != null) {
            return new C0217l(AbstractC6533B.m28814y(obj));
        }
        return null;
    }

    @Override // p387fa.AbstractC6607r, p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        C6583f c6583f = new C6583f();
        c6583f.m28921a(this.f829a);
        c6583f.m28921a(new C6601o(this.f830b));
        c6583f.m28921a(new C6601o(this.f831c));
        c6583f.m28921a(this.f832d);
        return new C6608r0(c6583f);
    }

    /* JADX INFO: renamed from: i */
    public int m851i() {
        return this.f830b;
    }

    /* JADX INFO: renamed from: l */
    public int m852l() {
        return this.f831c;
    }

    /* JADX INFO: renamed from: m */
    public C7804a m853m() {
        return this.f832d;
    }

    private C0217l(AbstractC6533B abstractC6533B) {
        this.f829a = C6601o.m28964y(abstractC6533B.mo28825z(0));
        this.f830b = C6601o.m28964y(abstractC6533B.mo28825z(1)).m28966D();
        this.f831c = C6601o.m28964y(abstractC6533B.mo28825z(2)).m28966D();
        this.f832d = C7804a.m33932k(abstractC6533B.mo28825z(3));
    }
}
