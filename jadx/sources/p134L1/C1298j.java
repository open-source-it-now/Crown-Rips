package p134L1;

import java.io.InputStream;
import p098I1.AbstractC0924k;

/* JADX INFO: renamed from: L1.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1298j extends InputStream {

    /* JADX INFO: renamed from: a */
    final InterfaceC1296h f4285a;

    /* JADX INFO: renamed from: b */
    int f4286b;

    /* JADX INFO: renamed from: c */
    int f4287c;

    public C1298j(InterfaceC1296h interfaceC1296h) {
        AbstractC0924k.m3497b(Boolean.valueOf(!interfaceC1296h.isClosed()));
        this.f4285a = (InterfaceC1296h) AbstractC0924k.m3502g(interfaceC1296h);
        this.f4286b = 0;
        this.f4287c = 0;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f4285a.size() - this.f4286b;
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.f4287c = this.f4286b;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (available() <= 0) {
            return -1;
        }
        InterfaceC1296h interfaceC1296h = this.f4285a;
        int i10 = this.f4286b;
        this.f4286b = i10 + 1;
        return interfaceC1296h.mo4855n(i10) & 255;
    }

    @Override // java.io.InputStream
    public void reset() {
        this.f4286b = this.f4287c;
    }

    @Override // java.io.InputStream
    public long skip(long j10) {
        AbstractC0924k.m3497b(Boolean.valueOf(j10 >= 0));
        int iMin = Math.min((int) j10, available());
        this.f4286b += iMin;
        return iMin;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        if (i10 >= 0 && i11 >= 0 && i10 + i11 <= bArr.length) {
            int iAvailable = available();
            if (iAvailable <= 0) {
                return -1;
            }
            if (i11 <= 0) {
                return 0;
            }
            int iMin = Math.min(iAvailable, i11);
            this.f4285a.mo4856r(this.f4286b, bArr, i10, iMin);
            this.f4286b += iMin;
            return iMin;
        }
        throw new ArrayIndexOutOfBoundsException("length=" + bArr.length + "; regionStart=" + i10 + "; regionLength=" + i11);
    }
}
