package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.protobuf.d0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5775d0 {

    /* JADX INFO: renamed from: a */
    private static final b f22289a;

    /* JADX INFO: renamed from: com.google.protobuf.d0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public static void m24772h(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) throws C5790r {
            if (m24777m(b11) || (((b10 << 28) + (b11 + 112)) >> 30) != 0 || m24777m(b12) || m24777m(b13)) {
                throw C5790r.m24966d();
            }
            int iM24782r = ((b10 & 7) << 18) | (m24782r(b11) << 12) | (m24782r(b12) << 6) | m24782r(b13);
            cArr[i10] = m24776l(iM24782r);
            cArr[i10 + 1] = m24781q(iM24782r);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static void m24773i(byte b10, char[] cArr, int i10) {
            cArr[i10] = (char) b10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public static void m24774j(byte b10, byte b11, byte b12, char[] cArr, int i10) throws C5790r {
            if (m24777m(b11) || ((b10 == -32 && b11 < -96) || ((b10 == -19 && b11 >= -96) || m24777m(b12)))) {
                throw C5790r.m24966d();
            }
            cArr[i10] = (char) (((b10 & 15) << 12) | (m24782r(b11) << 6) | m24782r(b12));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static void m24775k(byte b10, byte b11, char[] cArr, int i10) throws C5790r {
            if (b10 < -62 || m24777m(b11)) {
                throw C5790r.m24966d();
            }
            cArr[i10] = (char) (((b10 & 31) << 6) | m24782r(b11));
        }

        /* JADX INFO: renamed from: l */
        private static char m24776l(int i10) {
            return (char) ((i10 >>> 10) + 55232);
        }

        /* JADX INFO: renamed from: m */
        private static boolean m24777m(byte b10) {
            return b10 > -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public static boolean m24778n(byte b10) {
            return b10 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public static boolean m24779o(byte b10) {
            return b10 < -16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public static boolean m24780p(byte b10) {
            return b10 < -32;
        }

        /* JADX INFO: renamed from: q */
        private static char m24781q(int i10) {
            return (char) ((i10 & 1023) + 56320);
        }

        /* JADX INFO: renamed from: r */
        private static int m24782r(byte b10) {
            return b10 & 63;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.d0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static abstract class b {
        b() {
        }

        /* JADX INFO: renamed from: a */
        abstract String mo24783a(byte[] bArr, int i10, int i11);

        /* JADX INFO: renamed from: b */
        final boolean m24784b(byte[] bArr, int i10, int i11) {
            return mo24785c(0, bArr, i10, i11) == 0;
        }

        /* JADX INFO: renamed from: c */
        abstract int mo24785c(int i10, byte[] bArr, int i11, int i12);
    }

    /* JADX INFO: renamed from: com.google.protobuf.d0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends b {
        c() {
        }

        /* JADX INFO: renamed from: d */
        private static int m24786d(byte[] bArr, int i10, int i11) {
            while (i10 < i11 && bArr[i10] >= 0) {
                i10++;
            }
            if (i10 >= i11) {
                return 0;
            }
            return m24787e(bArr, i10, i11);
        }

        /* JADX INFO: renamed from: e */
        private static int m24787e(byte[] bArr, int i10, int i11) {
            while (i10 < i11) {
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 < 0) {
                    if (b10 < -32) {
                        if (i12 >= i11) {
                            return b10;
                        }
                        if (b10 >= -62) {
                            i10 += 2;
                            if (bArr[i12] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b10 >= -16) {
                        if (i12 >= i11 - 2) {
                            return AbstractC5775d0.m24762i(bArr, i12, i11);
                        }
                        int i13 = i10 + 2;
                        byte b11 = bArr[i12];
                        if (b11 <= -65 && (((b10 << 28) + (b11 + 112)) >> 30) == 0) {
                            int i14 = i10 + 3;
                            if (bArr[i13] <= -65) {
                                i10 += 4;
                                if (bArr[i14] > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i12 >= i11 - 1) {
                        return AbstractC5775d0.m24762i(bArr, i12, i11);
                    }
                    int i15 = i10 + 2;
                    byte b12 = bArr[i12];
                    if (b12 <= -65 && ((b10 != -32 || b12 >= -96) && (b10 != -19 || b12 < -96))) {
                        i10 += 3;
                        if (bArr[i15] > -65) {
                        }
                    }
                    return -1;
                }
                i10 = i12;
            }
            return 0;
        }

        @Override // com.google.protobuf.AbstractC5775d0.b
        /* JADX INFO: renamed from: a */
        String mo24783a(byte[] bArr, int i10, int i11) throws C5790r {
            if ((i10 | i11 | ((bArr.length - i10) - i11)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            int i12 = i10 + i11;
            char[] cArr = new char[i11];
            int i13 = 0;
            while (i10 < i12) {
                byte b10 = bArr[i10];
                if (!a.m24778n(b10)) {
                    break;
                }
                i10++;
                a.m24773i(b10, cArr, i13);
                i13++;
            }
            int i14 = i13;
            while (i10 < i12) {
                int i15 = i10 + 1;
                byte b11 = bArr[i10];
                if (a.m24778n(b11)) {
                    int i16 = i14 + 1;
                    a.m24773i(b11, cArr, i14);
                    int i17 = i15;
                    while (i17 < i12) {
                        byte b12 = bArr[i17];
                        if (!a.m24778n(b12)) {
                            break;
                        }
                        i17++;
                        a.m24773i(b12, cArr, i16);
                        i16++;
                    }
                    i14 = i16;
                    i10 = i17;
                } else if (a.m24780p(b11)) {
                    if (i15 >= i12) {
                        throw C5790r.m24966d();
                    }
                    i10 += 2;
                    a.m24775k(b11, bArr[i15], cArr, i14);
                    i14++;
                } else if (a.m24779o(b11)) {
                    if (i15 >= i12 - 1) {
                        throw C5790r.m24966d();
                    }
                    int i18 = i10 + 2;
                    i10 += 3;
                    a.m24774j(b11, bArr[i15], bArr[i18], cArr, i14);
                    i14++;
                } else {
                    if (i15 >= i12 - 2) {
                        throw C5790r.m24966d();
                    }
                    byte b13 = bArr[i15];
                    int i19 = i10 + 3;
                    byte b14 = bArr[i10 + 2];
                    i10 += 4;
                    a.m24772h(b11, b13, b14, bArr[i19], cArr, i14);
                    i14 += 2;
                }
            }
            return new String(cArr, 0, i14);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
        
            if (r7[r8] > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
        
            if (r7[r8] > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
        
            if (r7[r6] > (-65)) goto L53;
         */
        @Override // com.google.protobuf.AbstractC5775d0.b
        /* JADX INFO: renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int mo24785c(int i10, byte[] bArr, int i11, int i12) {
            byte b10;
            int i13;
            int i14;
            if (i10 != 0) {
                if (i11 >= i12) {
                    return i10;
                }
                byte b11 = (byte) i10;
                if (b11 < -32) {
                    if (b11 >= -62) {
                        i14 = i11 + 1;
                    }
                    return -1;
                }
                if (b11 < -16) {
                    byte b12 = (byte) (~(i10 >> 8));
                    if (b12 == 0) {
                        int i15 = i11 + 1;
                        byte b13 = bArr[i11];
                        if (i15 >= i12) {
                            return AbstractC5775d0.m24760g(b11, b13);
                        }
                        i11 = i15;
                        b12 = b13;
                    }
                    if (b12 <= -65 && ((b11 != -32 || b12 >= -96) && (b11 != -19 || b12 < -96))) {
                        i14 = i11 + 1;
                    }
                    return -1;
                }
                byte b14 = (byte) (~(i10 >> 8));
                if (b14 == 0) {
                    i13 = i11 + 1;
                    b14 = bArr[i11];
                    if (i13 >= i12) {
                        return AbstractC5775d0.m24760g(b11, b14);
                    }
                    b10 = 0;
                } else {
                    b10 = (byte) (i10 >> 16);
                    i13 = i11;
                }
                if (b10 == 0) {
                    int i16 = i13 + 1;
                    byte b15 = bArr[i13];
                    if (i16 >= i12) {
                        return AbstractC5775d0.m24761h(b11, b14, b15);
                    }
                    b10 = b15;
                    i13 = i16;
                }
                if (b14 <= -65 && (((b11 << 28) + (b14 + 112)) >> 30) == 0 && b10 <= -65) {
                    i11 = i13 + 1;
                }
                return -1;
                i11 = i14;
            }
            return m24786d(bArr, i11, i12);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.d0$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class d extends b {
        d() {
        }

        /* JADX INFO: renamed from: d */
        static boolean m24788d() {
            return AbstractC5773c0.m24691C() && AbstractC5773c0.m24692D();
        }

        /* JADX INFO: renamed from: e */
        private static int m24789e(byte[] bArr, long j10, int i10) {
            int iM24790f = m24790f(bArr, j10, i10);
            int i11 = i10 - iM24790f;
            long j11 = j10 + ((long) iM24790f);
            while (true) {
                byte bM24724s = 0;
                while (i11 > 0) {
                    long j12 = j11 + 1;
                    bM24724s = AbstractC5773c0.m24724s(bArr, j11);
                    if (bM24724s < 0) {
                        j11 = j12;
                        break;
                    }
                    i11--;
                    j11 = j12;
                }
                if (i11 == 0) {
                    return 0;
                }
                int i12 = i11 - 1;
                if (bM24724s < -32) {
                    if (i12 == 0) {
                        return bM24724s;
                    }
                    i11 -= 2;
                    if (bM24724s >= -62) {
                        long j13 = 1 + j11;
                        if (AbstractC5773c0.m24724s(bArr, j11) <= -65) {
                            j11 = j13;
                        }
                    }
                    return -1;
                }
                if (bM24724s >= -16) {
                    if (i12 < 3) {
                        return m24791g(bArr, bM24724s, j11, i12);
                    }
                    i11 -= 4;
                    long j14 = 1 + j11;
                    byte bM24724s2 = AbstractC5773c0.m24724s(bArr, j11);
                    if (bM24724s2 <= -65 && (((bM24724s << 28) + (bM24724s2 + 112)) >> 30) == 0) {
                        long j15 = 2 + j11;
                        if (AbstractC5773c0.m24724s(bArr, j14) <= -65) {
                            j11 += 3;
                            if (AbstractC5773c0.m24724s(bArr, j15) > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i12 < 2) {
                    return m24791g(bArr, bM24724s, j11, i12);
                }
                i11 -= 3;
                long j16 = 1 + j11;
                byte bM24724s3 = AbstractC5773c0.m24724s(bArr, j11);
                if (bM24724s3 <= -65 && ((bM24724s != -32 || bM24724s3 >= -96) && (bM24724s != -19 || bM24724s3 < -96))) {
                    j11 += 2;
                    if (AbstractC5773c0.m24724s(bArr, j16) > -65) {
                    }
                }
                return -1;
            }
        }

        /* JADX INFO: renamed from: f */
        private static int m24790f(byte[] bArr, long j10, int i10) {
            int i11 = 0;
            if (i10 < 16) {
                return 0;
            }
            int i12 = 8 - (((int) j10) & 7);
            while (i11 < i12) {
                long j11 = 1 + j10;
                if (AbstractC5773c0.m24724s(bArr, j10) < 0) {
                    return i11;
                }
                i11++;
                j10 = j11;
            }
            while (true) {
                int i13 = i11 + 8;
                if (i13 > i10 || (AbstractC5773c0.m24730y(bArr, AbstractC5773c0.f22269h + j10) & (-9187201950435737472L)) != 0) {
                    break;
                }
                j10 += 8;
                i11 = i13;
            }
            while (i11 < i10) {
                long j12 = j10 + 1;
                if (AbstractC5773c0.m24724s(bArr, j10) < 0) {
                    return i11;
                }
                i11++;
                j10 = j12;
            }
            return i10;
        }

        /* JADX INFO: renamed from: g */
        private static int m24791g(byte[] bArr, int i10, long j10, int i11) {
            if (i11 == 0) {
                return AbstractC5775d0.m24759f(i10);
            }
            if (i11 == 1) {
                return AbstractC5775d0.m24760g(i10, AbstractC5773c0.m24724s(bArr, j10));
            }
            if (i11 == 2) {
                return AbstractC5775d0.m24761h(i10, AbstractC5773c0.m24724s(bArr, j10), AbstractC5773c0.m24724s(bArr, j10 + 1));
            }
            throw new AssertionError();
        }

        @Override // com.google.protobuf.AbstractC5775d0.b
        /* JADX INFO: renamed from: a */
        String mo24783a(byte[] bArr, int i10, int i11) throws C5790r {
            Charset charset = AbstractC5789q.f22389b;
            String str = new String(bArr, i10, i11, charset);
            if (str.contains("�") && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i10, i11 + i10))) {
                throw C5790r.m24966d();
            }
            return str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0058, code lost:
        
            if (com.google.protobuf.AbstractC5773c0.m24724s(r11, r0) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
        
            if (com.google.protobuf.AbstractC5773c0.m24724s(r11, r0) > (-65)) goto L59;
         */
        @Override // com.google.protobuf.AbstractC5775d0.b
        /* JADX INFO: renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int mo24785c(int i10, byte[] bArr, int i11, int i12) {
            byte bM24724s;
            long j10;
            if ((i11 | i12 | (bArr.length - i12)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i11), Integer.valueOf(i12)));
            }
            long j11 = i11;
            long j12 = i12;
            if (i10 != 0) {
                if (j11 >= j12) {
                    return i10;
                }
                byte b10 = (byte) i10;
                if (b10 < -32) {
                    if (b10 >= -62) {
                        long j13 = 1 + j11;
                        if (AbstractC5773c0.m24724s(bArr, j11) <= -65) {
                            j11 = j13;
                        }
                    }
                    return -1;
                }
                if (b10 < -16) {
                    byte bM24724s2 = (byte) (~(i10 >> 8));
                    if (bM24724s2 == 0) {
                        long j14 = j11 + 1;
                        bM24724s2 = AbstractC5773c0.m24724s(bArr, j11);
                        if (j14 >= j12) {
                            return AbstractC5775d0.m24760g(b10, bM24724s2);
                        }
                        j11 = j14;
                    }
                    if (bM24724s2 <= -65 && ((b10 != -32 || bM24724s2 >= -96) && (b10 != -19 || bM24724s2 < -96))) {
                        j10 = j11 + 1;
                    }
                    return -1;
                }
                byte bM24724s3 = (byte) (~(i10 >> 8));
                if (bM24724s3 == 0) {
                    long j15 = j11 + 1;
                    bM24724s3 = AbstractC5773c0.m24724s(bArr, j11);
                    if (j15 >= j12) {
                        return AbstractC5775d0.m24760g(b10, bM24724s3);
                    }
                    bM24724s = 0;
                    j11 = j15;
                } else {
                    bM24724s = (byte) (i10 >> 16);
                }
                if (bM24724s == 0) {
                    long j16 = j11 + 1;
                    bM24724s = AbstractC5773c0.m24724s(bArr, j11);
                    if (j16 >= j12) {
                        return AbstractC5775d0.m24761h(b10, bM24724s3, bM24724s);
                    }
                    j11 = j16;
                }
                if (bM24724s3 <= -65 && (((b10 << 28) + (bM24724s3 + 112)) >> 30) == 0 && bM24724s <= -65) {
                    j10 = j11 + 1;
                }
                return -1;
                j11 = j10;
            }
            return m24789e(bArr, j11, (int) (j12 - j11));
        }
    }

    static {
        f22289a = (!d.m24788d() || AbstractC5774d.m24753c()) ? new c() : new d();
    }

    /* JADX INFO: renamed from: e */
    static String m24758e(byte[] bArr, int i10, int i11) {
        return f22289a.mo24783a(bArr, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static int m24759f(int i10) {
        if (i10 > -12) {
            return -1;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static int m24760g(int i10, int i11) {
        if (i10 > -12 || i11 > -65) {
            return -1;
        }
        return i10 ^ (i11 << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static int m24761h(int i10, int i11, int i12) {
        if (i10 > -12 || i11 > -65 || i12 > -65) {
            return -1;
        }
        return (i10 ^ (i11 << 8)) ^ (i12 << 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static int m24762i(byte[] bArr, int i10, int i11) {
        byte b10 = bArr[i10 - 1];
        int i12 = i11 - i10;
        if (i12 == 0) {
            return m24759f(b10);
        }
        if (i12 == 1) {
            return m24760g(b10, bArr[i10]);
        }
        if (i12 == 2) {
            return m24761h(b10, bArr[i10], bArr[i10 + 1]);
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: j */
    static boolean m24763j(byte[] bArr) {
        return f22289a.m24784b(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: k */
    static boolean m24764k(byte[] bArr, int i10, int i11) {
        return f22289a.m24784b(bArr, i10, i11);
    }
}
