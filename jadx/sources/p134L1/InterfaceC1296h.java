package p134L1;

import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: L1.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1296h extends Closeable {

    /* JADX INFO: renamed from: L1.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends RuntimeException {
        public a() {
            super("Invalid bytebuf. Already closed");
        }
    }

    boolean isClosed();

    /* JADX INFO: renamed from: n */
    byte mo4855n(int i10);

    /* JADX INFO: renamed from: r */
    int mo4856r(int i10, byte[] bArr, int i11, int i12);

    /* JADX INFO: renamed from: s */
    ByteBuffer mo4857s();

    int size();

    /* JADX INFO: renamed from: x */
    long mo4858x();
}
