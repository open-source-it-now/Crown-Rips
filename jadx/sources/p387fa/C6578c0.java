package p387fa;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: fa.c0 */
/* JADX INFO: loaded from: classes3.dex */
class C6578c0 extends InputStream {

    /* JADX INFO: renamed from: a */
    private final C6537D f25814a;

    /* JADX INFO: renamed from: b */
    private boolean f25815b = true;

    /* JADX INFO: renamed from: c */
    private InputStream f25816c;

    C6578c0(C6537D c6537d) {
        this.f25814a = c6537d;
    }

    /* JADX INFO: renamed from: c */
    private InterfaceC6615v m28916c() throws IOException {
        InterfaceC6581e interfaceC6581eM28842g = this.f25814a.m28842g();
        if (interfaceC6581eM28842g == null) {
            return null;
        }
        if (interfaceC6581eM28842g instanceof InterfaceC6615v) {
            return (InterfaceC6615v) interfaceC6581eM28842g;
        }
        throw new IOException("unknown object encountered: " + interfaceC6581eM28842g.getClass());
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        InterfaceC6615v interfaceC6615vM28916c;
        if (this.f25816c == null) {
            if (!this.f25815b || (interfaceC6615vM28916c = m28916c()) == null) {
                return -1;
            }
            this.f25815b = false;
            this.f25816c = interfaceC6615vM28916c.mo28902a();
        }
        while (true) {
            int i10 = this.f25816c.read();
            if (i10 >= 0) {
                return i10;
            }
            InterfaceC6615v interfaceC6615vM28916c2 = m28916c();
            if (interfaceC6615vM28916c2 == null) {
                this.f25816c = null;
                return -1;
            }
            this.f25816c = interfaceC6615vM28916c2.mo28902a();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        InterfaceC6615v interfaceC6615vM28916c;
        int i12 = 0;
        if (this.f25816c == null) {
            if (!this.f25815b || (interfaceC6615vM28916c = m28916c()) == null) {
                return -1;
            }
            this.f25815b = false;
            this.f25816c = interfaceC6615vM28916c.mo28902a();
        }
        while (true) {
            int i13 = this.f25816c.read(bArr, i10 + i12, i11 - i12);
            if (i13 >= 0) {
                i12 += i13;
                if (i12 == i11) {
                    return i12;
                }
            } else {
                InterfaceC6615v interfaceC6615vM28916c2 = m28916c();
                if (interfaceC6615vM28916c2 == null) {
                    this.f25816c = null;
                    if (i12 < 1) {
                        return -1;
                    }
                    return i12;
                }
                this.f25816c = interfaceC6615vM28916c2.mo28902a();
            }
        }
    }
}
