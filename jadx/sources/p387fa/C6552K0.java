package p387fa;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import p600wb.AbstractC9315a;

/* JADX INFO: renamed from: fa.K0 */
/* JADX INFO: loaded from: classes3.dex */
class C6552K0 extends AbstractC6562P0 {

    /* JADX INFO: renamed from: e */
    private static final byte[] f25770e = new byte[0];

    /* JADX INFO: renamed from: c */
    private final int f25771c;

    /* JADX INFO: renamed from: d */
    private int f25772d;

    C6552K0(InputStream inputStream, int i10, int i11) {
        super(inputStream, i11);
        if (i10 <= 0) {
            if (i10 < 0) {
                throw new IllegalArgumentException("negative lengths not allowed");
            }
            m28895g(true);
        }
        this.f25771c = i10;
        this.f25772d = i10;
    }

    /* JADX INFO: renamed from: h */
    int m28873h() {
        return this.f25772d;
    }

    /* JADX INFO: renamed from: i */
    void m28874i(byte[] bArr) throws IOException {
        int i10 = this.f25772d;
        if (i10 != bArr.length) {
            throw new IllegalArgumentException("buffer length not right for data");
        }
        if (i10 == 0) {
            return;
        }
        int iM28894c = m28894c();
        int i11 = this.f25772d;
        if (i11 >= iM28894c) {
            throw new IOException("corrupted stream - out of bounds length found: " + this.f25772d + " >= " + iM28894c);
        }
        int iM39857d = i11 - AbstractC9315a.m39857d(this.f25787a, bArr, 0, bArr.length);
        this.f25772d = iM39857d;
        if (iM39857d == 0) {
            m28895g(true);
            return;
        }
        throw new EOFException("DEF length " + this.f25771c + " object truncated by " + this.f25772d);
    }

    /* JADX INFO: renamed from: j */
    byte[] m28875j() throws IOException {
        if (this.f25772d == 0) {
            return f25770e;
        }
        int iM28894c = m28894c();
        int i10 = this.f25772d;
        if (i10 >= iM28894c) {
            throw new IOException("corrupted stream - out of bounds length found: " + this.f25772d + " >= " + iM28894c);
        }
        byte[] bArr = new byte[i10];
        int iM39857d = i10 - AbstractC9315a.m39857d(this.f25787a, bArr, 0, i10);
        this.f25772d = iM39857d;
        if (iM39857d == 0) {
            m28895g(true);
            return bArr;
        }
        throw new EOFException("DEF length " + this.f25771c + " object truncated by " + this.f25772d);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f25772d == 0) {
            return -1;
        }
        int i10 = this.f25787a.read();
        if (i10 >= 0) {
            int i11 = this.f25772d - 1;
            this.f25772d = i11;
            if (i11 == 0) {
                m28895g(true);
            }
            return i10;
        }
        throw new EOFException("DEF length " + this.f25771c + " object truncated by " + this.f25772d);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f25772d;
        if (i12 == 0) {
            return -1;
        }
        int i13 = this.f25787a.read(bArr, i10, Math.min(i11, i12));
        if (i13 >= 0) {
            int i14 = this.f25772d - i13;
            this.f25772d = i14;
            if (i14 == 0) {
                m28895g(true);
            }
            return i13;
        }
        throw new EOFException("DEF length " + this.f25771c + " object truncated by " + this.f25772d);
    }
}
