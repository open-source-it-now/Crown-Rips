package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3623j0 {

    /* JADX INFO: renamed from: a */
    private static final b f14239a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public static void m15478h(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) throws C3637v {
            if (m15483m(b11) || (((b10 << 28) + (b11 + 112)) >> 30) != 0 || m15483m(b12) || m15483m(b13)) {
                throw C3637v.m15590d();
            }
            int iM15488r = ((b10 & 7) << 18) | (m15488r(b11) << 12) | (m15488r(b12) << 6) | m15488r(b13);
            cArr[i10] = m15482l(iM15488r);
            cArr[i10 + 1] = m15487q(iM15488r);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static void m15479i(byte b10, char[] cArr, int i10) {
            cArr[i10] = (char) b10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public static void m15480j(byte b10, byte b11, byte b12, char[] cArr, int i10) throws C3637v {
            if (m15483m(b11) || ((b10 == -32 && b11 < -96) || ((b10 == -19 && b11 >= -96) || m15483m(b12)))) {
                throw C3637v.m15590d();
            }
            cArr[i10] = (char) (((b10 & 15) << 12) | (m15488r(b11) << 6) | m15488r(b12));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static void m15481k(byte b10, byte b11, char[] cArr, int i10) throws C3637v {
            if (b10 < -62 || m15483m(b11)) {
                throw C3637v.m15590d();
            }
            cArr[i10] = (char) (((b10 & 31) << 6) | m15488r(b11));
        }

        /* JADX INFO: renamed from: l */
        private static char m15482l(int i10) {
            return (char) ((i10 >>> 10) + 55232);
        }

        /* JADX INFO: renamed from: m */
        private static boolean m15483m(byte b10) {
            return b10 > -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public static boolean m15484n(byte b10) {
            return b10 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public static boolean m15485o(byte b10) {
            return b10 < -16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public static boolean m15486p(byte b10) {
            return b10 < -32;
        }

        /* JADX INFO: renamed from: q */
        private static char m15487q(int i10) {
            return (char) ((i10 & 1023) + 56320);
        }

        /* JADX INFO: renamed from: r */
        private static int m15488r(byte b10) {
            return b10 & 63;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static abstract class b {
        b() {
        }

        /* JADX INFO: renamed from: a */
        abstract String mo15489a(byte[] bArr, int i10, int i11);

        /* JADX INFO: renamed from: b */
        abstract int mo15490b(String str, byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends b {
        c() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3623j0.b
        /* JADX INFO: renamed from: a */
        String mo15489a(byte[] bArr, int i10, int i11) throws C3637v {
            if ((i10 | i11 | ((bArr.length - i10) - i11)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            int i12 = i10 + i11;
            char[] cArr = new char[i11];
            int i13 = 0;
            while (i10 < i12) {
                byte b10 = bArr[i10];
                if (!a.m15484n(b10)) {
                    break;
                }
                i10++;
                a.m15479i(b10, cArr, i13);
                i13++;
            }
            int i14 = i13;
            while (i10 < i12) {
                int i15 = i10 + 1;
                byte b11 = bArr[i10];
                if (a.m15484n(b11)) {
                    int i16 = i14 + 1;
                    a.m15479i(b11, cArr, i14);
                    int i17 = i15;
                    while (i17 < i12) {
                        byte b12 = bArr[i17];
                        if (!a.m15484n(b12)) {
                            break;
                        }
                        i17++;
                        a.m15479i(b12, cArr, i16);
                        i16++;
                    }
                    i14 = i16;
                    i10 = i17;
                } else if (a.m15486p(b11)) {
                    if (i15 >= i12) {
                        throw C3637v.m15590d();
                    }
                    i10 += 2;
                    a.m15481k(b11, bArr[i15], cArr, i14);
                    i14++;
                } else if (a.m15485o(b11)) {
                    if (i15 >= i12 - 1) {
                        throw C3637v.m15590d();
                    }
                    int i18 = i10 + 2;
                    i10 += 3;
                    a.m15480j(b11, bArr[i15], bArr[i18], cArr, i14);
                    i14++;
                } else {
                    if (i15 >= i12 - 2) {
                        throw C3637v.m15590d();
                    }
                    byte b13 = bArr[i15];
                    int i19 = i10 + 3;
                    byte b14 = bArr[i10 + 2];
                    i10 += 4;
                    a.m15478h(b11, b13, b14, bArr[i19], cArr, i14);
                    i14 += 2;
                }
            }
            return new String(cArr, 0, i14);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3623j0.b
        /* JADX INFO: renamed from: b */
        int mo15490b(String str, byte[] bArr, int i10, int i11) {
            int i12;
            int i13;
            char cCharAt;
            int length = str.length();
            int i14 = i11 + i10;
            int i15 = 0;
            while (i15 < length && (i13 = i15 + i10) < i14 && (cCharAt = str.charAt(i15)) < 128) {
                bArr[i13] = (byte) cCharAt;
                i15++;
            }
            if (i15 == length) {
                return i10 + length;
            }
            int i16 = i10 + i15;
            while (i15 < length) {
                char cCharAt2 = str.charAt(i15);
                if (cCharAt2 < 128 && i16 < i14) {
                    bArr[i16] = (byte) cCharAt2;
                    i16++;
                } else if (cCharAt2 < 2048 && i16 <= i14 - 2) {
                    int i17 = i16 + 1;
                    bArr[i16] = (byte) ((cCharAt2 >>> 6) | 960);
                    i16 += 2;
                    bArr[i17] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i16 > i14 - 3) {
                        if (i16 > i14 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i12 = i15 + 1) == str.length() || !Character.isSurrogatePair(cCharAt2, str.charAt(i12)))) {
                                throw new d(i15, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i16);
                        }
                        int i18 = i15 + 1;
                        if (i18 != str.length()) {
                            char cCharAt3 = str.charAt(i18);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i16] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i16 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i19 = i16 + 3;
                                bArr[i16 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i16 += 4;
                                bArr[i19] = (byte) ((codePoint & 63) | 128);
                                i15 = i18;
                            } else {
                                i15 = i18;
                            }
                        }
                        throw new d(i15 - 1, length);
                    }
                    bArr[i16] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i20 = i16 + 2;
                    bArr[i16 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    i16 += 3;
                    bArr[i20] = (byte) ((cCharAt2 & '?') | 128);
                }
                i15++;
            }
            return i16;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j0$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class d extends IllegalArgumentException {
        d(int i10, int i11) {
            super("Unpaired surrogate at index " + i10 + " of " + i11);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j0$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class e extends b {
        e() {
        }

        /* JADX INFO: renamed from: c */
        static boolean m15491c() {
            return AbstractC3621i0.m15345B() && AbstractC3621i0.m15346C();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3623j0.b
        /* JADX INFO: renamed from: a */
        String mo15489a(byte[] bArr, int i10, int i11) throws C3637v {
            Charset charset = AbstractC3636u.f14373b;
            String str = new String(bArr, i10, i11, charset);
            if (str.indexOf(65533) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i10, i11 + i10))) {
                throw C3637v.m15590d();
            }
            return str;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3623j0.b
        /* JADX INFO: renamed from: b */
        int mo15490b(String str, byte[] bArr, int i10, int i11) {
            long j10;
            long j11;
            long j12;
            int i12;
            char cCharAt;
            long j13 = i10;
            long j14 = ((long) i11) + j13;
            int length = str.length();
            if (length > i11 || bArr.length - i11 < i10) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length - 1) + " at index " + (i10 + i11));
            }
            int i13 = 0;
            while (true) {
                j10 = 1;
                if (i13 >= length || (cCharAt = str.charAt(i13)) >= 128) {
                    break;
                }
                AbstractC3621i0.m15351H(bArr, j13, (byte) cCharAt);
                i13++;
                j13 = 1 + j13;
            }
            if (i13 == length) {
                return (int) j13;
            }
            while (i13 < length) {
                char cCharAt2 = str.charAt(i13);
                if (cCharAt2 < 128 && j13 < j14) {
                    AbstractC3621i0.m15351H(bArr, j13, (byte) cCharAt2);
                    j12 = j14;
                    j11 = j10;
                    j13 += j10;
                } else if (cCharAt2 >= 2048 || j13 > j14 - 2) {
                    j11 = j10;
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j13 > j14 - 3) {
                        j12 = j14;
                        if (j13 > j12 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i12 = i13 + 1) == length || !Character.isSurrogatePair(cCharAt2, str.charAt(i12)))) {
                                throw new d(i13, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + j13);
                        }
                        int i14 = i13 + 1;
                        if (i14 != length) {
                            char cCharAt3 = str.charAt(i14);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                AbstractC3621i0.m15351H(bArr, j13, (byte) ((codePoint >>> 18) | 240));
                                AbstractC3621i0.m15351H(bArr, j13 + j11, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j15 = j13 + 3;
                                AbstractC3621i0.m15351H(bArr, j13 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j13 += 4;
                                AbstractC3621i0.m15351H(bArr, j15, (byte) ((codePoint & 63) | 128));
                                i13 = i14;
                            } else {
                                i13 = i14;
                            }
                        }
                        throw new d(i13 - 1, length);
                    }
                    AbstractC3621i0.m15351H(bArr, j13, (byte) ((cCharAt2 >>> '\f') | 480));
                    long j16 = j13 + 2;
                    j12 = j14;
                    AbstractC3621i0.m15351H(bArr, j13 + j11, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    j13 += 3;
                    AbstractC3621i0.m15351H(bArr, j16, (byte) ((cCharAt2 & '?') | 128));
                } else {
                    j11 = j10;
                    long j17 = j13 + j11;
                    AbstractC3621i0.m15351H(bArr, j13, (byte) ((cCharAt2 >>> 6) | 960));
                    j13 += 2;
                    AbstractC3621i0.m15351H(bArr, j17, (byte) ((cCharAt2 & '?') | 128));
                    j12 = j14;
                }
                i13++;
                j10 = j11;
                j14 = j12;
            }
            return (int) j13;
        }
    }

    static {
        f14239a = (!e.m15491c() || AbstractC3610d.m15074c()) ? new c() : new e();
    }

    /* JADX INFO: renamed from: a */
    static String m15467a(byte[] bArr, int i10, int i11) {
        return f14239a.mo15489a(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: b */
    static int m15468b(String str, byte[] bArr, int i10, int i11) {
        return f14239a.mo15490b(str, bArr, i10, i11);
    }

    /* JADX INFO: renamed from: c */
    static int m15469c(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length && str.charAt(i10) < 128) {
            i10++;
        }
        int iM15470d = length;
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt >= 2048) {
                iM15470d += m15470d(str, i10);
                break;
            }
            iM15470d += (127 - cCharAt) >>> 31;
            i10++;
        }
        if (iM15470d >= length) {
            return iM15470d;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iM15470d) + 4294967296L));
    }

    /* JADX INFO: renamed from: d */
    private static int m15470d(String str, int i10) {
        int length = str.length();
        int i11 = 0;
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < 2048) {
                i11 += (127 - cCharAt) >>> 31;
            } else {
                i11 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(str, i10) < 65536) {
                        throw new d(i10, length);
                    }
                    i10++;
                }
            }
            i10++;
        }
        return i11;
    }
}
