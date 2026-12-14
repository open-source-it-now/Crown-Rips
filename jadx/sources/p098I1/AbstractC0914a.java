package p098I1;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: I1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0914a {
    /* JADX INFO: renamed from: a */
    public static long m3478a(InputStream inputStream, OutputStream outputStream) throws IOException {
        AbstractC0924k.m3502g(inputStream);
        AbstractC0924k.m3502g(outputStream);
        byte[] bArr = new byte[4096];
        long j10 = 0;
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return j10;
            }
            outputStream.write(bArr, 0, i10);
            j10 += (long) i10;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m3479b(InputStream inputStream, byte[] bArr, int i10, int i11) throws IOException {
        AbstractC0924k.m3502g(inputStream);
        AbstractC0924k.m3502g(bArr);
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("len is negative");
        }
        int i12 = 0;
        while (i12 < i11) {
            int i13 = inputStream.read(bArr, i10 + i12, i11 - i12);
            if (i13 == -1) {
                break;
            }
            i12 += i13;
        }
        return i12;
    }
}
