package p194Q1;

import java.io.IOException;
import java.io.InputStream;
import p098I1.AbstractC0924k;

/* JADX INFO: renamed from: Q1.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2062d {
    /* JADX INFO: renamed from: a */
    public static long m7928a(InputStream inputStream, long j10) throws IOException {
        AbstractC0924k.m3502g(inputStream);
        AbstractC0924k.m3497b(Boolean.valueOf(j10 >= 0));
        long j11 = j10;
        while (j11 > 0) {
            long jSkip = inputStream.skip(j11);
            if (jSkip <= 0) {
                if (inputStream.read() == -1) {
                    return j10 - j11;
                }
                jSkip = 1;
            }
            j11 -= jSkip;
        }
        return j10;
    }
}
