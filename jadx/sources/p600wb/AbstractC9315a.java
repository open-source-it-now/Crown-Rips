package p600wb;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: wb.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9315a {

    /* JADX INFO: renamed from: a */
    private static int f34934a = 4096;

    /* JADX INFO: renamed from: a */
    public static void m39854a(InputStream inputStream, OutputStream outputStream) throws IOException {
        m39855b(inputStream, outputStream, f34934a);
    }

    /* JADX INFO: renamed from: b */
    public static void m39855b(InputStream inputStream, OutputStream outputStream, int i10) throws IOException {
        byte[] bArr = new byte[i10];
        while (true) {
            int i11 = inputStream.read(bArr, 0, i10);
            if (i11 < 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i11);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m39856c(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m39854a(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: d */
    public static int m39857d(InputStream inputStream, byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        while (i12 < i11) {
            int i13 = inputStream.read(bArr, i10 + i12, i11 - i12);
            if (i13 < 0) {
                break;
            }
            i12 += i13;
        }
        return i12;
    }
}
