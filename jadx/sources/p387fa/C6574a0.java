package p387fa;

import java.io.IOException;

/* JADX INFO: renamed from: fa.a0 */
/* JADX INFO: loaded from: classes3.dex */
class C6574a0 implements InterfaceC6581e, InterfaceC6554L0 {

    /* JADX INFO: renamed from: a */
    final int f25802a;

    /* JADX INFO: renamed from: b */
    final int f25803b;

    /* JADX INFO: renamed from: c */
    final C6537D f25804c;

    C6574a0(int i10, int i11, C6537D c6537d) {
        this.f25802a = i10;
        this.f25803b = i11;
        this.f25804c = c6537d;
    }

    @Override // p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        try {
            return mo28813f();
        } catch (IOException e10) {
            throw new C6619x(e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: f */
    public AbstractC6621y mo28813f() {
        return this.f25804c.m28838c(this.f25802a, this.f25803b);
    }
}
