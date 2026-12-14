package p373ea;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: renamed from: ea.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6203b {

    /* JADX INFO: renamed from: a */
    public static final char f23650a = File.separatorChar;

    /* JADX INFO: renamed from: b */
    public static final String f23651b;

    static {
        StringWriter stringWriter = new StringWriter(4);
        new PrintWriter(stringWriter).println();
        f23651b = stringWriter.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m26605a(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m26606b(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m26607c(InputStream inputStream, OutputStream outputStream) throws IOException {
        long jM26608d = m26608d(inputStream, outputStream);
        if (jM26608d > 2147483647L) {
            return -1;
        }
        return (int) jM26608d;
    }

    /* JADX INFO: renamed from: d */
    public static long m26608d(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j10 = 0;
        while (true) {
            int i10 = inputStream.read(bArr);
            if (-1 == i10) {
                return j10;
            }
            outputStream.write(bArr, 0, i10);
            j10 += (long) i10;
        }
    }
}
