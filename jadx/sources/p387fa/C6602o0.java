package p387fa;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: fa.o0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6602o0 implements InterfaceC6615v {

    /* JADX INFO: renamed from: a */
    private C6552K0 f25853a;

    C6602o0(C6552K0 c6552k0) {
        this.f25853a = c6552k0;
    }

    @Override // p387fa.InterfaceC6615v
    /* JADX INFO: renamed from: a */
    public InputStream mo28902a() {
        return this.f25853a;
    }

    @Override // p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public AbstractC6621y mo811b() {
        try {
            return mo28813f();
        } catch (IOException e10) {
            throw new C6619x("IOException converting stream to byte array: " + e10.getMessage(), e10);
        }
    }

    @Override // p387fa.InterfaceC6554L0
    /* JADX INFO: renamed from: f */
    public AbstractC6621y mo28813f() {
        return new C6600n0(this.f25853a.m28875j());
    }
}
