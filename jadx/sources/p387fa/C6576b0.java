package p387fa;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: fa.b0 */
/* JADX INFO: loaded from: classes3.dex */
class C6576b0 extends InputStream {

    /* JADX INFO: renamed from: a */
    private final C6537D f25808a;

    /* JADX INFO: renamed from: b */
    private final boolean f25809b;

    /* JADX INFO: renamed from: c */
    private boolean f25810c = true;

    /* JADX INFO: renamed from: d */
    private int f25811d = 0;

    /* JADX INFO: renamed from: e */
    private InterfaceC6577c f25812e;

    /* JADX INFO: renamed from: f */
    private InputStream f25813f;

    C6576b0(C6537D c6537d, boolean z10) {
        this.f25808a = c6537d;
        this.f25809b = z10;
    }

    /* JADX INFO: renamed from: c */
    private InterfaceC6577c m28914c() throws IOException {
        InterfaceC6581e interfaceC6581eM28842g = this.f25808a.m28842g();
        if (interfaceC6581eM28842g == null) {
            if (!this.f25809b || this.f25811d == 0) {
                return null;
            }
            throw new IOException("expected octet-aligned bitstring, but found padBits: " + this.f25811d);
        }
        if (interfaceC6581eM28842g instanceof InterfaceC6577c) {
            if (this.f25811d == 0) {
                return (InterfaceC6577c) interfaceC6581eM28842g;
            }
            throw new IOException("only the last nested bitstring can have padding");
        }
        throw new IOException("unknown object encountered: " + interfaceC6581eM28842g.getClass());
    }

    /* JADX INFO: renamed from: g */
    int m28915g() {
        return this.f25811d;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f25813f == null) {
            if (!this.f25810c) {
                return -1;
            }
            InterfaceC6577c interfaceC6577cM28914c = m28914c();
            this.f25812e = interfaceC6577cM28914c;
            if (interfaceC6577cM28914c == null) {
                return -1;
            }
            this.f25810c = false;
            this.f25813f = interfaceC6577cM28914c.mo28811d();
        }
        while (true) {
            int i10 = this.f25813f.read();
            if (i10 >= 0) {
                return i10;
            }
            this.f25811d = this.f25812e.mo28812e();
            InterfaceC6577c interfaceC6577cM28914c2 = m28914c();
            this.f25812e = interfaceC6577cM28914c2;
            if (interfaceC6577cM28914c2 == null) {
                this.f25813f = null;
                return -1;
            }
            this.f25813f = interfaceC6577cM28914c2.mo28811d();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        if (this.f25813f == null) {
            if (!this.f25810c) {
                return -1;
            }
            InterfaceC6577c interfaceC6577cM28914c = m28914c();
            this.f25812e = interfaceC6577cM28914c;
            if (interfaceC6577cM28914c == null) {
                return -1;
            }
            this.f25810c = false;
            this.f25813f = interfaceC6577cM28914c.mo28811d();
        }
        while (true) {
            int i13 = this.f25813f.read(bArr, i10 + i12, i11 - i12);
            if (i13 >= 0) {
                i12 += i13;
                if (i12 == i11) {
                    return i12;
                }
            } else {
                this.f25811d = this.f25812e.mo28812e();
                InterfaceC6577c interfaceC6577cM28914c2 = m28914c();
                this.f25812e = interfaceC6577cM28914c2;
                if (interfaceC6577cM28914c2 == null) {
                    this.f25813f = null;
                    if (i12 < 1) {
                        return -1;
                    }
                    return i12;
                }
                this.f25813f = interfaceC6577cM28914c2.mo28811d();
            }
        }
    }
}
