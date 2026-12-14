package p134L1;

import java.io.IOException;
import java.io.InputStream;
import p098I1.AbstractC0924k;
import p110J1.AbstractC1026a;
import p146M1.InterfaceC1467h;

/* JADX INFO: renamed from: L1.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1295g extends InputStream {

    /* JADX INFO: renamed from: a */
    private final InputStream f4279a;

    /* JADX INFO: renamed from: b */
    private final byte[] f4280b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1467h f4281c;

    /* JADX INFO: renamed from: d */
    private int f4282d = 0;

    /* JADX INFO: renamed from: e */
    private int f4283e = 0;

    /* JADX INFO: renamed from: f */
    private boolean f4284f = false;

    public C1295g(InputStream inputStream, byte[] bArr, InterfaceC1467h interfaceC1467h) {
        this.f4279a = (InputStream) AbstractC0924k.m3502g(inputStream);
        this.f4280b = (byte[]) AbstractC0924k.m3502g(bArr);
        this.f4281c = (InterfaceC1467h) AbstractC0924k.m3502g(interfaceC1467h);
    }

    /* JADX INFO: renamed from: c */
    private boolean m4853c() throws IOException {
        if (this.f4283e < this.f4282d) {
            return true;
        }
        int i10 = this.f4279a.read(this.f4280b);
        if (i10 <= 0) {
            return false;
        }
        this.f4282d = i10;
        this.f4283e = 0;
        return true;
    }

    /* JADX INFO: renamed from: g */
    private void m4854g() throws IOException {
        if (this.f4284f) {
            throw new IOException("stream already closed");
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        AbstractC0924k.m3504i(this.f4283e <= this.f4282d);
        m4854g();
        return (this.f4282d - this.f4283e) + this.f4279a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f4284f) {
            return;
        }
        this.f4284f = true;
        this.f4281c.mo4003a(this.f4280b);
        super.close();
    }

    protected void finalize() throws Throwable {
        if (!this.f4284f) {
            AbstractC1026a.m3959j("PooledByteInputStream", "Finalized without closing");
            close();
        }
        super.finalize();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        AbstractC0924k.m3504i(this.f4283e <= this.f4282d);
        m4854g();
        if (!m4853c()) {
            return -1;
        }
        byte[] bArr = this.f4280b;
        int i10 = this.f4283e;
        this.f4283e = i10 + 1;
        return bArr[i10] & 255;
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        AbstractC0924k.m3504i(this.f4283e <= this.f4282d);
        m4854g();
        int i10 = this.f4282d;
        int i11 = this.f4283e;
        long j11 = i10 - i11;
        if (j11 >= j10) {
            this.f4283e = (int) (((long) i11) + j10);
            return j10;
        }
        this.f4283e = i10;
        return j11 + this.f4279a.skip(j10 - j11);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        AbstractC0924k.m3504i(this.f4283e <= this.f4282d);
        m4854g();
        if (!m4853c()) {
            return -1;
        }
        int iMin = Math.min(this.f4282d - this.f4283e, i11);
        System.arraycopy(this.f4280b, this.f4283e, bArr, i10, iMin);
        this.f4283e += iMin;
        return iMin;
    }
}
