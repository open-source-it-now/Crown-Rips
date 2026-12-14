package p387fa;

import java.io.IOException;

/* JADX INFO: renamed from: fa.g0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6586g0 implements InterfaceC6581e, InterfaceC6554L0 {

    /* JADX INFO: renamed from: a */
    private C6537D f25829a;

    public C6586g0(C6537D c6537d) {
        this.f25829a = c6537d;
    }

    /* JADX INFO: renamed from: c */
    static C6534B0 m28927c(C6537D c6537d) throws C6587h {
        try {
            return new C6534B0(new C6540E0(c6537d.m28843h()));
        } catch (IllegalArgumentException e10) {
            throw new C6587h(e10.getMessage(), e10);
        }
    }

    @Override // p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        try {
            return mo28813f();
        } catch (IOException e10) {
            throw new C6619x("unable to get DER object", e10);
        } catch (IllegalArgumentException e11) {
            throw new C6619x("unable to get DER object", e11);
        }
    }

    @Override // p387fa.InterfaceC6554L0
    /* JADX INFO: renamed from: f */
    public AbstractC6621y mo28813f() {
        return m28927c(this.f25829a);
    }
}
