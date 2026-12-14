package p387fa;

import java.io.IOException;
import java.io.InputStream;
import p600wb.AbstractC9315a;

/* JADX INFO: renamed from: fa.Q */
/* JADX INFO: loaded from: classes3.dex */
public class C6563Q implements InterfaceC6577c {

    /* JADX INFO: renamed from: a */
    private C6537D f25789a;

    /* JADX INFO: renamed from: b */
    private C6576b0 f25790b;

    C6563Q(C6537D c6537d) {
        this.f25789a = c6537d;
    }

    /* JADX INFO: renamed from: c */
    static C6561P m28896c(C6537D c6537d) {
        C6576b0 c6576b0 = new C6576b0(c6537d, false);
        return new C6561P(AbstractC9315a.m39856c(c6576b0), c6576b0.m28915g());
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

    @Override // p387fa.InterfaceC6577c
    /* JADX INFO: renamed from: d */
    public InputStream mo28811d() {
        C6576b0 c6576b0 = new C6576b0(this.f25789a, false);
        this.f25790b = c6576b0;
        return c6576b0;
    }

    @Override // p387fa.InterfaceC6577c
    /* JADX INFO: renamed from: e */
    public int mo28812e() {
        return this.f25790b.m28915g();
    }

    @Override // p387fa.InterfaceC6554L0
    /* JADX INFO: renamed from: f */
    public AbstractC6621y mo28813f() {
        return m28896c(this.f25789a);
    }
}
