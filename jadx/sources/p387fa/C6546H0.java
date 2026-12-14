package p387fa;

import java.io.IOException;

/* JADX INFO: renamed from: fa.H0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6546H0 implements InterfaceC6581e, InterfaceC6554L0 {

    /* JADX INFO: renamed from: a */
    private C6537D f25761a;

    C6546H0(C6537D c6537d) {
        this.f25761a = c6537d;
    }

    @Override // p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        try {
            return mo28813f();
        } catch (IOException e10) {
            throw new C6619x(e10.getMessage(), e10);
        }
    }

    @Override // p387fa.InterfaceC6554L0
    /* JADX INFO: renamed from: f */
    public AbstractC6621y mo28813f() {
        return AbstractC6536C0.m28834b(this.f25761a.m28843h());
    }
}
