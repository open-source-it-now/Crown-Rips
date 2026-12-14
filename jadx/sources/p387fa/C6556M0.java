package p387fa;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: fa.M0 */
/* JADX INFO: loaded from: classes3.dex */
class C6556M0 extends AbstractC6562P0 {

    /* JADX INFO: renamed from: c */
    private int f25774c;

    /* JADX INFO: renamed from: d */
    private int f25775d;

    /* JADX INFO: renamed from: e */
    private boolean f25776e;

    /* JADX INFO: renamed from: f */
    private boolean f25777f;

    C6556M0(InputStream inputStream, int i10) throws IOException {
        super(inputStream, i10);
        this.f25776e = false;
        this.f25777f = true;
        this.f25774c = inputStream.read();
        int i11 = inputStream.read();
        this.f25775d = i11;
        if (i11 < 0) {
            throw new EOFException();
        }
        m28885h();
    }

    /* JADX INFO: renamed from: h */
    private boolean m28885h() {
        if (!this.f25776e && this.f25777f && this.f25774c == 0 && this.f25775d == 0) {
            this.f25776e = true;
            m28895g(true);
        }
        return this.f25776e;
    }

    /* JADX INFO: renamed from: i */
    void m28886i(boolean z10) {
        this.f25777f = z10;
        m28885h();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (m28885h()) {
            return -1;
        }
        int i10 = this.f25787a.read();
        if (i10 < 0) {
            throw new EOFException();
        }
        int i11 = this.f25774c;
        this.f25774c = this.f25775d;
        this.f25775d = i10;
        return i11;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f25777f || i11 < 3) {
            return super.read(bArr, i10, i11);
        }
        if (this.f25776e) {
            return -1;
        }
        int i12 = this.f25787a.read(bArr, i10 + 2, i11 - 2);
        if (i12 < 0) {
            throw new EOFException();
        }
        bArr[i10] = (byte) this.f25774c;
        bArr[i10 + 1] = (byte) this.f25775d;
        this.f25774c = this.f25787a.read();
        int i13 = this.f25787a.read();
        this.f25775d = i13;
        if (i13 >= 0) {
            return i12 + 2;
        }
        throw new EOFException();
    }
}
