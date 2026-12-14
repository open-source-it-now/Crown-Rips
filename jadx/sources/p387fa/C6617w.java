package p387fa;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: fa.w */
/* JADX INFO: loaded from: classes3.dex */
public class C6617w {

    /* JADX INFO: renamed from: a */
    private OutputStream f25870a;

    C6617w(OutputStream outputStream) {
        this.f25870a = outputStream;
    }

    /* JADX INFO: renamed from: a */
    public static C6617w m28993a(OutputStream outputStream) {
        return new C6617w(outputStream);
    }

    /* JADX INFO: renamed from: b */
    public static C6617w m28994b(OutputStream outputStream, String str) {
        if (str.equals("DER")) {
            return new C6604p0(outputStream);
        }
        return str.equals("DL") ? new C6538D0(outputStream) : new C6617w(outputStream);
    }

    /* JADX INFO: renamed from: f */
    static int m28995f(int i10) {
        if (i10 < 128) {
            return 1;
        }
        int i11 = 2;
        while (true) {
            i10 >>>= 8;
            if (i10 == 0) {
                return i11;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: g */
    static int m28996g(boolean z10, int i10) {
        return (z10 ? 1 : 0) + m28995f(i10) + i10;
    }

    /* JADX INFO: renamed from: h */
    static int m28997h(int i10) {
        if (i10 < 31) {
            return 1;
        }
        int i11 = 2;
        while (true) {
            i10 >>>= 7;
            if (i10 == 0) {
                return i11;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: d */
    C6604p0 mo28970d() {
        return new C6604p0(this.f25870a);
    }

    /* JADX INFO: renamed from: e */
    C6538D0 mo28844e() {
        return new C6538D0(this.f25870a);
    }

    /* JADX INFO: renamed from: i */
    final void m28999i(int i10) throws IOException {
        this.f25870a.write(i10);
    }

    /* JADX INFO: renamed from: j */
    final void m29000j(byte[] bArr, int i10, int i11) throws IOException {
        this.f25870a.write(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: k */
    final void m29001k(int i10) throws IOException {
        if (i10 < 128) {
            m28999i(i10);
            return;
        }
        int i11 = 5;
        byte[] bArr = new byte[5];
        while (true) {
            int i12 = i11 - 1;
            bArr[i12] = (byte) i10;
            i10 >>>= 8;
            if (i10 == 0) {
                int i13 = i11 - 2;
                bArr[i13] = (byte) ((5 - i12) | 128);
                m29000j(bArr, i13, 6 - i12);
                return;
            }
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: l */
    void mo28845l(InterfaceC6581e[] interfaceC6581eArr) {
        for (InterfaceC6581e interfaceC6581e : interfaceC6581eArr) {
            interfaceC6581e.mo811b().mo28805k(this, true);
        }
    }

    /* JADX INFO: renamed from: m */
    final void m29002m(boolean z10, int i10, byte b10) throws IOException {
        m29008s(z10, i10);
        m29001k(1);
        m28999i(b10);
    }

    /* JADX INFO: renamed from: n */
    final void m29003n(boolean z10, int i10, byte b10, byte[] bArr, int i11, int i12) throws IOException {
        m29008s(z10, i10);
        m29001k(i12 + 1);
        m28999i(b10);
        m29000j(bArr, i11, i12);
    }

    /* JADX INFO: renamed from: o */
    final void m29004o(boolean z10, int i10, byte[] bArr) {
        m29008s(z10, i10);
        m29001k(bArr.length);
        m29000j(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: p */
    final void m29005p(boolean z10, int i10, byte[] bArr, int i11, int i12) {
        m29008s(z10, i10);
        m29001k(i12);
        m29000j(bArr, i11, i12);
    }

    /* JADX INFO: renamed from: q */
    final void m29006q(boolean z10, int i10, byte[] bArr, int i11, int i12, byte b10) throws IOException {
        m29008s(z10, i10);
        m29001k(i12 + 1);
        m29000j(bArr, i11, i12);
        m28999i(b10);
    }

    /* JADX INFO: renamed from: r */
    final void m29007r(boolean z10, int i10, InterfaceC6581e[] interfaceC6581eArr) throws IOException {
        m29008s(z10, i10);
        m28999i(128);
        mo28845l(interfaceC6581eArr);
        m28999i(0);
        m28999i(0);
    }

    /* JADX INFO: renamed from: s */
    final void m29008s(boolean z10, int i10) throws IOException {
        if (z10) {
            m28999i(i10);
        }
    }

    /* JADX INFO: renamed from: t */
    final void m29009t(boolean z10, int i10, int i11) throws IOException {
        if (z10) {
            if (i11 < 31) {
                m28999i(i10 | i11);
                return;
            }
            byte[] bArr = new byte[6];
            int i12 = 5;
            bArr[5] = (byte) (i11 & 127);
            while (i11 > 127) {
                i11 >>>= 7;
                i12--;
                bArr[i12] = (byte) ((i11 & 127) | 128);
            }
            int i13 = i12 - 1;
            bArr[i13] = (byte) (31 | i10);
            m29000j(bArr, i13, 6 - i13);
        }
    }

    /* JADX INFO: renamed from: u */
    void mo28846u(AbstractC6621y abstractC6621y, boolean z10) {
        abstractC6621y.mo28805k(this, z10);
    }

    /* JADX INFO: renamed from: v */
    void mo28847v(AbstractC6621y[] abstractC6621yArr) {
        for (AbstractC6621y abstractC6621y : abstractC6621yArr) {
            abstractC6621y.mo28805k(this, true);
        }
    }

    /* JADX INFO: renamed from: c */
    void m28998c() {
    }
}
