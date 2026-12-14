package p387fa;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: fa.A0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6532A0 implements InterfaceC6577c {

    /* JADX INFO: renamed from: a */
    private final C6552K0 f25735a;

    /* JADX INFO: renamed from: b */
    private int f25736b = 0;

    C6532A0(C6552K0 c6552k0) {
        this.f25735a = c6552k0;
    }

    /* JADX INFO: renamed from: c */
    private InputStream m28810c(boolean z10) throws IOException {
        int iM28873h = this.f25735a.m28873h();
        if (iM28873h < 1) {
            throw new IllegalStateException("content octets cannot be empty");
        }
        int i10 = this.f25735a.read();
        this.f25736b = i10;
        if (i10 > 0) {
            if (iM28873h < 2) {
                throw new IllegalStateException("zero length data with non-zero pad bits");
            }
            if (i10 > 7) {
                throw new IllegalStateException("pad bits cannot be greater than 7 or less than 0");
            }
            if (z10) {
                throw new IOException("expected octet-aligned bitstring, but found padBits: " + this.f25736b);
            }
        }
        return this.f25735a;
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
        return m28810c(false);
    }

    @Override // p387fa.InterfaceC6577c
    /* JADX INFO: renamed from: e */
    public int mo28812e() {
        return this.f25736b;
    }

    @Override // p387fa.InterfaceC6554L0
    /* JADX INFO: renamed from: f */
    public AbstractC6621y mo28813f() {
        return AbstractC6575b.m28908w(this.f25735a.m28875j());
    }
}
