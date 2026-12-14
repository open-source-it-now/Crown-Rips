package p474m9;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: m9.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8297j {

    /* JADX INFO: renamed from: a */
    public static final byte[] f31430a;

    /* JADX INFO: renamed from: b */
    public static final ByteBuffer f31431b;

    /* JADX INFO: renamed from: m9.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        int getNumber();
    }

    /* JADX INFO: renamed from: m9.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        a mo27766a(int i10);
    }

    static {
        byte[] bArr = new byte[0];
        f31430a = bArr;
        f31431b = ByteBuffer.wrap(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m35725a(byte[] bArr) {
        return AbstractC8311x.m35804e(bArr);
    }

    /* JADX INFO: renamed from: b */
    public static String m35726b(byte[] bArr) {
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }
}
