package p437ja;

import p387fa.AbstractC6533B;
import p387fa.AbstractC6607r;
import p387fa.AbstractC6621y;
import p387fa.C6583f;
import p387fa.C6608r0;
import p387fa.C6611t;
import p387fa.InterfaceC6581e;

/* JADX INFO: renamed from: ja.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7804a extends AbstractC6607r {

    /* JADX INFO: renamed from: a */
    private C6611t f30170a;

    /* JADX INFO: renamed from: b */
    private InterfaceC6581e f30171b;

    public C7804a(C6611t c6611t) {
        this.f30170a = c6611t;
    }

    /* JADX INFO: renamed from: k */
    public static C7804a m33932k(Object obj) {
        if (obj instanceof C7804a) {
            return (C7804a) obj;
        }
        if (obj != null) {
            return new C7804a(AbstractC6533B.m28814y(obj));
        }
        return null;
    }

    @Override // p387fa.AbstractC6607r, p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        C6583f c6583f = new C6583f(2);
        c6583f.m28921a(this.f30170a);
        InterfaceC6581e interfaceC6581e = this.f30171b;
        if (interfaceC6581e != null) {
            c6583f.m28921a(interfaceC6581e);
        }
        return new C6608r0(c6583f);
    }

    /* JADX INFO: renamed from: i */
    public C6611t m33933i() {
        return this.f30170a;
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC6581e m33934l() {
        return this.f30171b;
    }

    public C7804a(C6611t c6611t, InterfaceC6581e interfaceC6581e) {
        this.f30170a = c6611t;
        this.f30171b = interfaceC6581e;
    }

    private C7804a(AbstractC6533B abstractC6533B) {
        if (abstractC6533B.size() >= 1 && abstractC6533B.size() <= 2) {
            this.f30170a = C6611t.m28978C(abstractC6533B.mo28825z(0));
            this.f30171b = abstractC6533B.size() == 2 ? abstractC6533B.mo28825z(1) : null;
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + abstractC6533B.size());
        }
    }
}
