package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3636u {

    /* JADX INFO: renamed from: a */
    static final Charset f14372a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b */
    static final Charset f14373b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c */
    static final Charset f14374c = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: d */
    public static final byte[] f14375d;

    /* JADX INFO: renamed from: e */
    public static final ByteBuffer f14376e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC3616g f14377f;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean m15587a(int i10);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b extends List, RandomAccess {
        /* JADX INFO: renamed from: B */
        boolean mo15069B();

        /* JADX INFO: renamed from: h */
        void mo15071h();

        /* JADX INFO: renamed from: j */
        b mo14937j(int i10);
    }

    static {
        byte[] bArr = new byte[0];
        f14375d = bArr;
        f14376e = ByteBuffer.wrap(bArr);
        f14377f = AbstractC3616g.m15130i(bArr);
    }

    /* JADX INFO: renamed from: a */
    static Object m15580a(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: b */
    static Object m15581b(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: c */
    public static int m15582c(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    /* JADX INFO: renamed from: d */
    public static int m15583d(byte[] bArr) {
        return m15584e(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: e */
    static int m15584e(byte[] bArr, int i10, int i11) {
        int iM15586g = m15586g(i11, bArr, i10, i11);
        if (iM15586g == 0) {
            return 1;
        }
        return iM15586g;
    }

    /* JADX INFO: renamed from: f */
    public static int m15585f(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    /* JADX INFO: renamed from: g */
    static int m15586g(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }
}
