package p134L1;

import java.io.InputStream;
import java.io.OutputStream;
import okhttp3.internal.http2.Http2;
import p098I1.AbstractC0924k;

/* JADX INFO: renamed from: L1.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1300l {

    /* JADX INFO: renamed from: a */
    private final int f4288a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1289a f4289b;

    public C1300l(InterfaceC1289a interfaceC1289a) {
        this(interfaceC1289a, Http2.INITIAL_MAX_FRAME_SIZE);
    }

    /* JADX INFO: renamed from: a */
    public long m4865a(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = (byte[]) this.f4289b.get(this.f4288a);
        long j10 = 0;
        while (true) {
            try {
                int i10 = inputStream.read(bArr, 0, this.f4288a);
                if (i10 == -1) {
                    this.f4289b.mo4003a(bArr);
                    return j10;
                }
                outputStream.write(bArr, 0, i10);
                j10 += (long) i10;
            } catch (Throwable th) {
                this.f4289b.mo4003a(bArr);
                throw th;
            }
        }
    }

    public C1300l(InterfaceC1289a interfaceC1289a, int i10) {
        AbstractC0924k.m3497b(Boolean.valueOf(i10 > 0));
        this.f4288a = i10;
        this.f4289b = interfaceC1289a;
    }
}
