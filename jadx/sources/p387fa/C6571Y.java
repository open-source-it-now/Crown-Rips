package p387fa;

import java.io.IOException;

/* JADX INFO: renamed from: fa.Y */
/* JADX INFO: loaded from: classes3.dex */
public class C6571Y implements InterfaceC6581e, InterfaceC6554L0 {

    /* JADX INFO: renamed from: a */
    private C6537D f25799a;

    C6571Y(C6537D c6537d) {
        this.f25799a = c6537d;
    }

    /* JADX INFO: renamed from: c */
    static C6570X m28904c(C6537D c6537d) {
        return new C6570X(c6537d.m28843h());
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
        return m28904c(this.f25799a);
    }
}
