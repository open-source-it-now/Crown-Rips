package p613xb;

import java.io.IOException;
import java.io.InputStream;
import okhttp3.internal.http2.Http2;

/* JADX INFO: renamed from: xb.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9360b extends InputStream {

    /* JADX INFO: renamed from: a */
    private byte[] f35013a;

    /* JADX INFO: renamed from: b */
    private int f35014b;

    /* JADX INFO: renamed from: c */
    private int f35015c;

    /* JADX INFO: renamed from: d */
    private final C9369k f35016d;

    public C9360b(InputStream inputStream) {
        this(inputStream, Http2.INITIAL_MAX_FRAME_SIZE, null);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        C9369k.m39947a(this.f35016d);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f35015c >= this.f35014b) {
            byte[] bArr = this.f35013a;
            int i10 = read(bArr, 0, bArr.length);
            this.f35014b = i10;
            this.f35015c = 0;
            if (i10 == -1) {
                return -1;
            }
        }
        byte[] bArr2 = this.f35013a;
        int i11 = this.f35015c;
        this.f35015c = i11 + 1;
        return bArr2[i11] & 255;
    }

    public C9360b(InputStream inputStream, int i10, byte[] bArr) throws IOException {
        C9369k c9369k = new C9369k();
        this.f35016d = c9369k;
        if (i10 <= 0) {
            throw new IllegalArgumentException("Bad buffer size:" + i10);
        }
        if (inputStream == null) {
            throw new IllegalArgumentException("source is null");
        }
        this.f35013a = new byte[i10];
        this.f35014b = 0;
        this.f35015c = 0;
        try {
            C9369k.m39949c(c9369k, inputStream);
            if (bArr != null) {
                AbstractC9363e.m39932s(c9369k, bArr);
            }
        } catch (C9361c e10) {
            throw new IOException("Brotli decoder initialization failed", e10);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (i10 < 0) {
            throw new IllegalArgumentException("Bad offset: " + i10);
        }
        if (i11 >= 0) {
            int i12 = i10 + i11;
            if (i12 > bArr.length) {
                throw new IllegalArgumentException("Buffer overflow: " + i12 + " > " + bArr.length);
            }
            if (i11 == 0) {
                return 0;
            }
            int iMax = Math.max(this.f35014b - this.f35015c, 0);
            if (iMax != 0) {
                iMax = Math.min(iMax, i11);
                System.arraycopy(this.f35013a, this.f35015c, bArr, i10, iMax);
                this.f35015c += iMax;
                i10 += iMax;
                i11 -= iMax;
                if (i11 == 0) {
                    return iMax;
                }
            }
            try {
                C9369k c9369k = this.f35016d;
                c9369k.f35064Z = bArr;
                c9369k.f35059U = i10;
                c9369k.f35060V = i11;
                c9369k.f35061W = 0;
                AbstractC9363e.m39922i(c9369k);
                int i13 = this.f35016d.f35061W;
                if (i13 == 0) {
                    return -1;
                }
                return i13 + iMax;
            } catch (C9361c e10) {
                throw new IOException("Brotli stream decoding failed", e10);
            }
        }
        throw new IllegalArgumentException("Bad length: " + i11);
    }
}
