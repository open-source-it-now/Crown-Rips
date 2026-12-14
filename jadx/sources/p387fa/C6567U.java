package p387fa;

import java.io.IOException;
import java.io.InputStream;
import p600wb.AbstractC9315a;

/* JADX INFO: renamed from: fa.U */
/* JADX INFO: loaded from: classes3.dex */
public class C6567U implements InterfaceC6615v {

    /* JADX INFO: renamed from: a */
    private C6537D f25797a;

    C6567U(C6537D c6537d) {
        this.f25797a = c6537d;
    }

    /* JADX INFO: renamed from: c */
    static C6566T m28901c(C6537D c6537d) {
        return new C6566T(AbstractC9315a.m39856c(new C6578c0(c6537d)));
    }

    @Override // p387fa.InterfaceC6615v
    /* JADX INFO: renamed from: a */
    public InputStream mo28902a() {
        return new C6578c0(this.f25797a);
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
        return m28901c(this.f25797a);
    }
}
