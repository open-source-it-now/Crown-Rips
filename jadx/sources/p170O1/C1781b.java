package p170O1;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: O1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1781b extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    private final byte[] f5894a;

    /* JADX INFO: renamed from: b */
    private int f5895b;

    /* JADX INFO: renamed from: c */
    private int f5896c;

    public C1781b(InputStream inputStream, byte[] bArr) {
        super(inputStream);
        inputStream.getClass();
        bArr.getClass();
        this.f5894a = bArr;
    }

    /* JADX INFO: renamed from: c */
    private int m7015c() {
        int i10 = this.f5895b;
        byte[] bArr = this.f5894a;
        if (i10 >= bArr.length) {
            return -1;
        }
        this.f5895b = i10 + 1;
        return bArr[i10] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i10) {
        if (((FilterInputStream) this).in.markSupported()) {
            super.mark(i10);
            this.f5896c = this.f5895b;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i10 = ((FilterInputStream) this).in.read();
        return i10 != -1 ? i10 : m7015c();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("mark is not supported");
        }
        ((FilterInputStream) this).in.reset();
        this.f5895b = this.f5896c;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = ((FilterInputStream) this).in.read(bArr, i10, i11);
        if (i12 != -1) {
            return i12;
        }
        int i13 = 0;
        if (i11 == 0) {
            return 0;
        }
        while (i13 < i11) {
            int iM7015c = m7015c();
            if (iM7015c == -1) {
                break;
            }
            bArr[i10 + i13] = (byte) iM7015c;
            i13++;
        }
        if (i13 > 0) {
            return i13;
        }
        return -1;
    }
}
