package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.protobuf.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5789q {

    /* JADX INFO: renamed from: a */
    static final Charset f22388a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b */
    static final Charset f22389b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c */
    static final Charset f22390c = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: d */
    public static final byte[] f22391d;

    /* JADX INFO: renamed from: e */
    public static final ByteBuffer f22392e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC5778f f22393f;

    /* JADX INFO: renamed from: com.google.protobuf.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean m24963a(int i10);
    }

    /* JADX INFO: renamed from: com.google.protobuf.q$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b extends List, RandomAccess {
        /* JADX INFO: renamed from: B */
        boolean mo24686B();

        /* JADX INFO: renamed from: h */
        void mo24688h();

        /* JADX INFO: renamed from: j */
        b mo24573j(int i10);
    }

    static {
        byte[] bArr = new byte[0];
        f22391d = bArr;
        f22392e = ByteBuffer.wrap(bArr);
        f22393f = AbstractC5778f.m24828i(bArr);
    }

    /* JADX INFO: renamed from: a */
    static Object m24954a(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: b */
    static Object m24955b(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: c */
    public static int m24956c(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    /* JADX INFO: renamed from: d */
    public static int m24957d(byte[] bArr) {
        return m24958e(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: e */
    static int m24958e(byte[] bArr, int i10, int i11) {
        int iM24961h = m24961h(i11, bArr, i10, i11);
        if (iM24961h == 0) {
            return 1;
        }
        return iM24961h;
    }

    /* JADX INFO: renamed from: f */
    public static int m24959f(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    /* JADX INFO: renamed from: g */
    public static boolean m24960g(byte[] bArr) {
        return AbstractC5775d0.m24763j(bArr);
    }

    /* JADX INFO: renamed from: h */
    static int m24961h(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    /* JADX INFO: renamed from: i */
    public static String m24962i(byte[] bArr) {
        return new String(bArr, f22389b);
    }
}
