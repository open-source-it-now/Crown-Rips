package p437ja;

import java.util.Enumeration;
import p387fa.AbstractC6533B;
import p387fa.AbstractC6575b;
import p387fa.AbstractC6607r;
import p387fa.AbstractC6621y;
import p387fa.C6582e0;
import p387fa.C6608r0;
import p387fa.InterfaceC6581e;

/* JADX INFO: renamed from: ja.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7805b extends AbstractC6607r {

    /* JADX INFO: renamed from: a */
    private C7804a f30172a;

    /* JADX INFO: renamed from: b */
    private AbstractC6575b f30173b;

    public C7805b(AbstractC6533B abstractC6533B) {
        if (abstractC6533B.size() == 2) {
            Enumeration enumerationMo28815A = abstractC6533B.mo28815A();
            this.f30172a = C7804a.m33932k(enumerationMo28815A.nextElement());
            this.f30173b = AbstractC6575b.m28910z(enumerationMo28815A.nextElement());
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + abstractC6533B.size());
        }
    }

    /* JADX INFO: renamed from: k */
    public static C7805b m33935k(Object obj) {
        if (obj instanceof C7805b) {
            return (C7805b) obj;
        }
        if (obj != null) {
            return new C7805b(AbstractC6533B.m28814y(obj));
        }
        return null;
    }

    @Override // p387fa.AbstractC6607r, p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        return new C6608r0(this.f30172a, this.f30173b);
    }

    /* JADX INFO: renamed from: i */
    public C7804a m33936i() {
        return this.f30172a;
    }

    /* JADX INFO: renamed from: l */
    public AbstractC6575b m33937l() {
        return this.f30173b;
    }

    /* JADX INFO: renamed from: m */
    public AbstractC6621y m33938m() {
        return AbstractC6621y.m29010s(this.f30173b.m28911A());
    }

    public C7805b(C7804a c7804a, InterfaceC6581e interfaceC6581e) {
        this.f30173b = new C6582e0(interfaceC6581e);
        this.f30172a = c7804a;
    }

    public C7805b(C7804a c7804a, byte[] bArr) {
        this.f30173b = new C6582e0(bArr);
        this.f30172a = c7804a;
    }
}
