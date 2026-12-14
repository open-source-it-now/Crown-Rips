package p119Ja;

import java.io.ByteArrayOutputStream;
import okhttp3.internal.http2.Settings;
import p575ub.InterfaceC9172c;

/* JADX INFO: renamed from: Ja.a */
/* JADX INFO: loaded from: classes.dex */
public class C1132a {

    /* JADX INFO: renamed from: a */
    private final ByteArrayOutputStream f3670a = new ByteArrayOutputStream();

    private C1132a() {
    }

    /* JADX INFO: renamed from: f */
    public static C1132a m4259f() {
        return new C1132a();
    }

    /* JADX INFO: renamed from: a */
    public C1132a m4260a(boolean z10) {
        this.f3670a.write(z10 ? 1 : 0);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public byte[] m4261b() {
        return this.f3670a.toByteArray();
    }

    /* JADX INFO: renamed from: c */
    public C1132a m4262c(InterfaceC9172c interfaceC9172c) {
        try {
            this.f3670a.write(interfaceC9172c.getEncoded());
            return this;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public C1132a m4263d(byte[] bArr) {
        try {
            this.f3670a.write(bArr);
            return this;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public C1132a m4264e(byte[][] bArr) {
        try {
            for (byte[] bArr2 : bArr) {
                this.f3670a.write(bArr2);
            }
            return this;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public C1132a m4265g(int i10, int i11) {
        while (this.f3670a.size() < i11) {
            this.f3670a.write(i10);
        }
        return this;
    }

    /* JADX INFO: renamed from: h */
    public C1132a m4266h(int i10) {
        int i11 = i10 & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        this.f3670a.write((byte) (i11 >>> 8));
        this.f3670a.write((byte) i11);
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C1132a m4267i(int i10) {
        this.f3670a.write((byte) (i10 >>> 24));
        this.f3670a.write((byte) (i10 >>> 16));
        this.f3670a.write((byte) (i10 >>> 8));
        this.f3670a.write((byte) i10);
        return this;
    }

    /* JADX INFO: renamed from: j */
    public C1132a m4268j(long j10) {
        m4267i((int) (j10 >>> 32));
        m4267i((int) j10);
        return this;
    }
}
