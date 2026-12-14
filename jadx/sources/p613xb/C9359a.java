package p613xb;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: xb.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C9359a {

    /* JADX INFO: renamed from: d */
    private InputStream f35007d;

    /* JADX INFO: renamed from: e */
    private boolean f35008e;

    /* JADX INFO: renamed from: f */
    long f35009f;

    /* JADX INFO: renamed from: g */
    int f35010g;

    /* JADX INFO: renamed from: h */
    private int f35011h;

    /* JADX INFO: renamed from: a */
    private final byte[] f35004a = new byte[4160];

    /* JADX INFO: renamed from: b */
    private final int[] f35005b = new int[1040];

    /* JADX INFO: renamed from: c */
    private final C9367i f35006c = new C9367i();

    /* JADX INFO: renamed from: i */
    private int f35012i = 0;

    C9359a() {
    }

    /* JADX INFO: renamed from: a */
    static void m39903a(C9359a c9359a, boolean z10) {
        if (c9359a.f35008e) {
            int i10 = ((c9359a.f35011h << 2) + ((c9359a.f35010g + 7) >> 3)) - 8;
            int i11 = c9359a.f35012i;
            if (i10 > i11) {
                throw new C9361c("Read after end");
            }
            if (z10 && i10 != i11) {
                throw new C9361c("Unused bytes after end");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    static void m39904b(C9359a c9359a) throws IOException {
        InputStream inputStream = c9359a.f35007d;
        c9359a.f35007d = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    /* JADX INFO: renamed from: c */
    static void m39905c(C9359a c9359a, byte[] bArr, int i10, int i11) {
        if ((c9359a.f35010g & 7) != 0) {
            throw new C9361c("Unaligned copyBytes");
        }
        while (true) {
            int i12 = c9359a.f35010g;
            if (i12 == 64 || i11 == 0) {
                break;
            }
            bArr[i10] = (byte) (c9359a.f35009f >>> i12);
            c9359a.f35010g = i12 + 8;
            i11--;
            i10++;
        }
        if (i11 == 0) {
            return;
        }
        int iMin = Math.min(m39908f(c9359a), i11 >> 2);
        if (iMin > 0) {
            int i13 = iMin << 2;
            System.arraycopy(c9359a.f35004a, c9359a.f35011h << 2, bArr, i10, i13);
            i10 += i13;
            i11 -= i13;
            c9359a.f35011h += iMin;
        }
        if (i11 == 0) {
            return;
        }
        if (m39908f(c9359a) <= 0) {
            while (i11 > 0) {
                try {
                    int i14 = c9359a.f35007d.read(bArr, i10, i11);
                    if (i14 == -1) {
                        throw new C9361c("Unexpected end of input");
                    }
                    i10 += i14;
                    i11 -= i14;
                } catch (IOException e10) {
                    throw new C9361c("Failed to read input", e10);
                }
            }
            return;
        }
        m39906d(c9359a);
        while (i11 != 0) {
            long j10 = c9359a.f35009f;
            int i15 = c9359a.f35010g;
            bArr[i10] = (byte) (j10 >>> i15);
            c9359a.f35010g = i15 + 8;
            i11--;
            i10++;
        }
        m39903a(c9359a, false);
    }

    /* JADX INFO: renamed from: d */
    static void m39906d(C9359a c9359a) {
        int i10 = c9359a.f35010g;
        if (i10 >= 32) {
            int[] iArr = c9359a.f35005b;
            int i11 = c9359a.f35011h;
            c9359a.f35011h = i11 + 1;
            c9359a.f35009f = (((long) iArr[i11]) << 32) | (c9359a.f35009f >>> 32);
            c9359a.f35010g = i10 - 32;
        }
    }

    /* JADX INFO: renamed from: e */
    static void m39907e(C9359a c9359a, InputStream inputStream) {
        if (c9359a.f35007d != null) {
            throw new IllegalStateException("Bit reader already has associated input stream");
        }
        C9367i.m39946b(c9359a.f35006c, c9359a.f35004a, c9359a.f35005b);
        c9359a.f35007d = inputStream;
        c9359a.f35009f = 0L;
        c9359a.f35010g = 64;
        c9359a.f35011h = UserVerificationMethods.USER_VERIFY_ALL;
        c9359a.f35008e = false;
        m39910h(c9359a);
    }

    /* JADX INFO: renamed from: f */
    static int m39908f(C9359a c9359a) {
        return (c9359a.f35008e ? (c9359a.f35012i + 3) >> 2 : UserVerificationMethods.USER_VERIFY_ALL) - c9359a.f35011h;
    }

    /* JADX INFO: renamed from: g */
    static void m39909g(C9359a c9359a) {
        int i10 = (64 - c9359a.f35010g) & 7;
        if (i10 != 0 && m39911i(c9359a, i10) != 0) {
            throw new C9361c("Corrupted padding bits");
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m39910h(C9359a c9359a) {
        m39912j(c9359a);
        m39903a(c9359a, false);
        m39906d(c9359a);
        m39906d(c9359a);
    }

    /* JADX INFO: renamed from: i */
    static int m39911i(C9359a c9359a, int i10) {
        m39906d(c9359a);
        long j10 = c9359a.f35009f;
        int i11 = c9359a.f35010g;
        int i12 = ((int) (j10 >>> i11)) & ((1 << i10) - 1);
        c9359a.f35010g = i11 + i10;
        return i12;
    }

    /* JADX INFO: renamed from: j */
    static void m39912j(C9359a c9359a) {
        int i10 = c9359a.f35011h;
        if (i10 <= 1015) {
            return;
        }
        if (c9359a.f35008e) {
            if (m39908f(c9359a) < -2) {
                throw new C9361c("No more input");
            }
            return;
        }
        int i11 = i10 << 2;
        int i12 = 4096 - i11;
        byte[] bArr = c9359a.f35004a;
        System.arraycopy(bArr, i11, bArr, 0, i12);
        c9359a.f35011h = 0;
        while (i12 < 4096) {
            try {
                int i13 = c9359a.f35007d.read(c9359a.f35004a, i12, 4096 - i12);
                if (i13 <= 0) {
                    c9359a.f35008e = true;
                    c9359a.f35012i = i12;
                    i12 += 3;
                    break;
                }
                i12 += i13;
            } catch (IOException e10) {
                throw new C9361c("Failed to read input", e10);
            }
        }
        C9367i.m39945a(c9359a.f35006c, i12 >> 2);
    }

    /* JADX INFO: renamed from: k */
    static void m39913k(C9359a c9359a) {
        if (c9359a.f35010g == 64) {
            m39910h(c9359a);
        }
    }
}
