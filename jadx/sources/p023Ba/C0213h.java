package p023Ba;

import p387fa.AbstractC6533B;
import p387fa.AbstractC6607r;
import p387fa.AbstractC6621y;
import p387fa.C6583f;
import p387fa.C6601o;
import p387fa.C6608r0;
import p437ja.C7804a;

/* JADX INFO: renamed from: Ba.h */
/* JADX INFO: loaded from: classes.dex */
public class C0213h extends AbstractC6607r {

    /* JADX INFO: renamed from: a */
    private final C6601o f818a;

    /* JADX INFO: renamed from: b */
    private final C7804a f819b;

    private C0213h(AbstractC6533B abstractC6533B) {
        this.f818a = C6601o.m28964y(abstractC6533B.mo28825z(0));
        this.f819b = C7804a.m33932k(abstractC6533B.mo28825z(1));
    }

    /* JADX INFO: renamed from: i */
    public static final C0213h m838i(Object obj) {
        if (obj instanceof C0213h) {
            return (C0213h) obj;
        }
        if (obj != null) {
            return new C0213h(AbstractC6533B.m28814y(obj));
        }
        return null;
    }

    @Override // p387fa.AbstractC6607r, p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        C6583f c6583f = new C6583f();
        c6583f.m28921a(this.f818a);
        c6583f.m28921a(this.f819b);
        return new C6608r0(c6583f);
    }

    /* JADX INFO: renamed from: k */
    public C7804a m839k() {
        return this.f819b;
    }

    public C0213h(C7804a c7804a) {
        this.f818a = new C6601o(0L);
        this.f819b = c7804a;
    }
}
