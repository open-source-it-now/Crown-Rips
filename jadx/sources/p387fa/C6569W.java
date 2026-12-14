package p387fa;

import java.io.IOException;

/* JADX INFO: renamed from: fa.W */
/* JADX INFO: loaded from: classes3.dex */
public class C6569W implements InterfaceC6581e, InterfaceC6554L0 {

    /* JADX INFO: renamed from: a */
    private C6537D f25798a;

    C6569W(C6537D c6537d) {
        this.f25798a = c6537d;
    }

    /* JADX INFO: renamed from: c */
    static C6568V m28903c(C6537D c6537d) {
        return new C6568V(c6537d.m28843h());
    }

    @Override // p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        try {
            return mo28813f();
        } catch (IOException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }

    @Override // p387fa.InterfaceC6554L0
    /* JADX INFO: renamed from: f */
    public AbstractC6621y mo28813f() {
        return m28903c(this.f25798a);
    }
}
