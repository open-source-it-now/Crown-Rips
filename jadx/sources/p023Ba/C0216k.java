package p023Ba;

import p387fa.AbstractC6533B;
import p387fa.AbstractC6607r;
import p387fa.AbstractC6621y;
import p387fa.C6583f;
import p387fa.C6601o;
import p387fa.C6608r0;
import p437ja.C7804a;

/* JADX INFO: renamed from: Ba.k */
/* JADX INFO: loaded from: classes.dex */
public class C0216k extends AbstractC6607r {

    /* JADX INFO: renamed from: a */
    private final C6601o f826a;

    /* JADX INFO: renamed from: b */
    private final int f827b;

    /* JADX INFO: renamed from: c */
    private final C7804a f828c;

    public C0216k(int i10, C7804a c7804a) {
        this.f826a = new C6601o(0L);
        this.f827b = i10;
        this.f828c = c7804a;
    }

    /* JADX INFO: renamed from: k */
    public static C0216k m847k(Object obj) {
        if (obj instanceof C0216k) {
            return (C0216k) obj;
        }
        if (obj != null) {
            return new C0216k(AbstractC6533B.m28814y(obj));
        }
        return null;
    }

    @Override // p387fa.AbstractC6607r, p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        C6583f c6583f = new C6583f();
        c6583f.m28921a(this.f826a);
        c6583f.m28921a(new C6601o(this.f827b));
        c6583f.m28921a(this.f828c);
        return new C6608r0(c6583f);
    }

    /* JADX INFO: renamed from: i */
    public int m848i() {
        return this.f827b;
    }

    /* JADX INFO: renamed from: l */
    public C7804a m849l() {
        return this.f828c;
    }

    private C0216k(AbstractC6533B abstractC6533B) {
        this.f826a = C6601o.m28964y(abstractC6533B.mo28825z(0));
        this.f827b = C6601o.m28964y(abstractC6533B.mo28825z(1)).m28966D();
        this.f828c = C7804a.m33932k(abstractC6533B.mo28825z(2));
    }
}
