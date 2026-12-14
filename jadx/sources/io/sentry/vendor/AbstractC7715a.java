package io.sentry.vendor;

import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: io.sentry.vendor.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7715a {

    /* JADX INFO: renamed from: io.sentry.vendor.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static abstract class a {

        /* JADX INFO: renamed from: a */
        public byte[] f29900a;

        /* JADX INFO: renamed from: b */
        public int f29901b;

        a() {
        }
    }

    /* JADX INFO: renamed from: io.sentry.vendor.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b extends a {

        /* JADX INFO: renamed from: f */
        private static final int[] f29902f = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: g */
        private static final int[] f29903g = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: c */
        private int f29904c;

        /* JADX INFO: renamed from: d */
        private int f29905d;

        /* JADX INFO: renamed from: e */
        private final int[] f29906e;

        public b(int i10, byte[] bArr) {
            this.f29900a = bArr;
            this.f29906e = (i10 & 8) == 0 ? f29902f : f29903g;
            this.f29904c = 0;
            this.f29905d = 0;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
        /* JADX INFO: renamed from: a */
        public boolean m33511a(byte[] bArr, int i10, int i11, boolean z10) {
            int i12 = this.f29904c;
            if (i12 == 6) {
                return false;
            }
            int i13 = i11 + i10;
            int i14 = this.f29905d;
            byte[] bArr2 = this.f29900a;
            int[] iArr = this.f29906e;
            int i15 = 0;
            int i16 = i14;
            int i17 = i12;
            int i18 = i10;
            while (i18 < i13) {
                if (i17 == 0) {
                    while (true) {
                        int i19 = i18 + 4;
                        if (i19 > i13 || (i16 = (iArr[bArr[i18] & 255] << 18) | (iArr[bArr[i18 + 1] & 255] << 12) | (iArr[bArr[i18 + 2] & 255] << 6) | iArr[bArr[i18 + 3] & 255]) < 0) {
                            break;
                        }
                        bArr2[i15 + 2] = (byte) i16;
                        bArr2[i15 + 1] = (byte) (i16 >> 8);
                        bArr2[i15] = (byte) (i16 >> 16);
                        i15 += 3;
                        i18 = i19;
                    }
                    if (i18 >= i13) {
                        break;
                    }
                }
                int i20 = i18 + 1;
                int i21 = iArr[bArr[i18] & 255];
                if (i17 != 0) {
                    if (i17 != 1) {
                        if (i17 != 2) {
                            if (i17 != 3) {
                                if (i17 != 4) {
                                    if (i17 == 5 && i21 != -1) {
                                        this.f29904c = 6;
                                        return false;
                                    }
                                } else if (i21 == -2) {
                                    i17++;
                                } else if (i21 != -1) {
                                    this.f29904c = 6;
                                    return false;
                                }
                            } else if (i21 >= 0) {
                                int i22 = i21 | (i16 << 6);
                                bArr2[i15 + 2] = (byte) i22;
                                bArr2[i15 + 1] = (byte) (i22 >> 8);
                                bArr2[i15] = (byte) (i22 >> 16);
                                i15 += 3;
                                i16 = i22;
                                i17 = 0;
                            } else if (i21 == -2) {
                                bArr2[i15 + 1] = (byte) (i16 >> 2);
                                bArr2[i15] = (byte) (i16 >> 10);
                                i15 += 2;
                                i17 = 5;
                            } else if (i21 != -1) {
                                this.f29904c = 6;
                                return false;
                            }
                        } else if (i21 >= 0) {
                            i21 |= i16 << 6;
                            i17++;
                            i16 = i21;
                        } else if (i21 == -2) {
                            bArr2[i15] = (byte) (i16 >> 4);
                            i15++;
                            i17 = 4;
                        } else if (i21 != -1) {
                            this.f29904c = 6;
                            return false;
                        }
                    } else if (i21 >= 0) {
                        i21 |= i16 << 6;
                        i17++;
                        i16 = i21;
                    } else if (i21 != -1) {
                        this.f29904c = 6;
                        return false;
                    }
                } else if (i21 >= 0) {
                    i17++;
                    i16 = i21;
                } else if (i21 != -1) {
                    this.f29904c = 6;
                    return false;
                }
                i18 = i20;
            }
            if (!z10) {
                this.f29904c = i17;
                this.f29905d = i16;
                this.f29901b = i15;
                return true;
            }
            if (i17 == 1) {
                this.f29904c = 6;
                return false;
            }
            if (i17 == 2) {
                bArr2[i15] = (byte) (i16 >> 4);
                i15++;
            } else if (i17 == 3) {
                int i23 = i15 + 1;
                bArr2[i15] = (byte) (i16 >> 10);
                i15 += 2;
                bArr2[i23] = (byte) (i16 >> 2);
            } else if (i17 == 4) {
                this.f29904c = 6;
                return false;
            }
            this.f29904c = i17;
            this.f29901b = i15;
            return true;
        }
    }

    /* JADX INFO: renamed from: io.sentry.vendor.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c extends a {

        /* JADX INFO: renamed from: j */
        private static final byte[] f29907j = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* JADX INFO: renamed from: k */
        private static final byte[] f29908k = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* JADX INFO: renamed from: c */
        private final byte[] f29909c;

        /* JADX INFO: renamed from: d */
        int f29910d;

        /* JADX INFO: renamed from: e */
        private int f29911e;

        /* JADX INFO: renamed from: f */
        public final boolean f29912f;

        /* JADX INFO: renamed from: g */
        public final boolean f29913g;

        /* JADX INFO: renamed from: h */
        public final boolean f29914h;

        /* JADX INFO: renamed from: i */
        private final byte[] f29915i;

        public c(int i10, byte[] bArr) {
            this.f29900a = bArr;
            this.f29912f = (i10 & 1) == 0;
            boolean z10 = (i10 & 2) == 0;
            this.f29913g = z10;
            this.f29914h = (i10 & 4) != 0;
            this.f29915i = (i10 & 8) == 0 ? f29907j : f29908k;
            this.f29909c = new byte[2];
            this.f29910d = 0;
            this.f29911e = z10 ? 19 : -1;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0050  */
        /* JADX INFO: renamed from: a */
        public boolean m33512a(byte[] bArr, int i10, int i11, boolean z10) {
            int i12;
            int i13;
            int i14;
            int i15;
            byte b10;
            byte b11;
            byte b12;
            int i16;
            int i17;
            byte[] bArr2 = this.f29915i;
            byte[] bArr3 = this.f29900a;
            int i18 = this.f29911e;
            int i19 = i11 + i10;
            int i20 = this.f29910d;
            char c10 = 2;
            int i21 = 0;
            if (i20 != 1) {
                if (i20 == 2 && (i17 = i10 + 1) <= i19) {
                    byte[] bArr4 = this.f29909c;
                    i13 = ((bArr4[1] & 255) << 8) | ((bArr4[0] & 255) << 16) | (bArr[i10] & 255);
                    this.f29910d = 0;
                    i12 = i17;
                } else {
                    i12 = i10;
                    i13 = -1;
                }
            } else if (i10 + 2 <= i19) {
                i12 = i10 + 2;
                i13 = (bArr[i10 + 1] & 255) | ((this.f29909c[0] & 255) << 16) | ((bArr[i10] & 255) << 8);
                this.f29910d = 0;
            } else {
                i12 = i10;
                i13 = -1;
            }
            if (i13 != -1) {
                bArr3[0] = bArr2[(i13 >> 18) & 63];
                bArr3[1] = bArr2[(i13 >> 12) & 63];
                bArr3[2] = bArr2[(i13 >> 6) & 63];
                bArr3[3] = bArr2[i13 & 63];
                i18--;
                if (i18 == 0) {
                    if (this.f29914h) {
                        bArr3[4] = 13;
                        i16 = 5;
                    } else {
                        i16 = 4;
                    }
                    i14 = i16 + 1;
                    bArr3[i16] = 10;
                    i18 = 19;
                } else {
                    i14 = 4;
                }
            } else {
                i14 = 0;
            }
            while (true) {
                i12 += 3;
                if (i12 > i19) {
                    break;
                }
                c10 = c10;
                int i22 = ((bArr[i12 + 1] & 255) << 8) | ((bArr[i12] & 255) << 16) | (bArr[i12 + 2] & 255);
                bArr3[i14] = bArr2[(i22 >> 18) & 63];
                bArr3[i14 + 1] = bArr2[(i22 >> 12) & 63];
                bArr3[i14 + 2] = bArr2[(i22 >> 6) & 63];
                bArr3[i14 + 3] = bArr2[i22 & 63];
                int i23 = i14 + 4;
                i18--;
                if (i18 == 0) {
                    if (this.f29914h) {
                        bArr3[i23] = 13;
                        i23 = i14 + 5;
                    }
                    i14 = i23 + 1;
                    bArr3[i23] = 10;
                    i18 = 19;
                } else {
                    i14 = i23;
                }
            }
            if (z10) {
                int i24 = this.f29910d;
                if (i12 - i24 == i19 - 1) {
                    if (i24 > 0) {
                        b12 = this.f29909c[0];
                        i21 = 1;
                    } else {
                        b12 = bArr[i12];
                    }
                    int i25 = (b12 & 255) << 4;
                    this.f29910d = i24 - i21;
                    bArr3[i14] = bArr2[(i25 >> 6) & 63];
                    int i26 = i14 + 2;
                    bArr3[i14 + 1] = bArr2[i25 & 63];
                    if (this.f29912f) {
                        bArr3[i26] = 61;
                        i26 = i14 + 4;
                        bArr3[i14 + 3] = 61;
                    }
                    if (this.f29913g) {
                        if (this.f29914h) {
                            bArr3[i26] = 13;
                            i26++;
                        }
                        i15 = i26 + 1;
                        bArr3[i26] = 10;
                        i14 = i15;
                    } else {
                        i14 = i26;
                    }
                } else if (i12 - i24 == i19 - 2) {
                    if (i24 > 1) {
                        b10 = this.f29909c[0];
                        i21 = 1;
                    } else {
                        byte b13 = bArr[i12];
                        i12++;
                        b10 = b13;
                    }
                    int i27 = (b10 & 255) << 10;
                    if (i24 > 0) {
                        b11 = this.f29909c[i21];
                        i21++;
                    } else {
                        b11 = bArr[i12];
                    }
                    int i28 = i27 | ((b11 & 255) << 2);
                    this.f29910d = i24 - i21;
                    bArr3[i14] = bArr2[(i28 >> 12) & 63];
                    bArr3[i14 + 1] = bArr2[(i28 >> 6) & 63];
                    int i29 = i14 + 3;
                    bArr3[i14 + 2] = bArr2[i28 & 63];
                    if (this.f29912f) {
                        bArr3[i29] = 61;
                        i29 = i14 + 4;
                    }
                    if (this.f29913g) {
                        if (this.f29914h) {
                            bArr3[i29] = 13;
                            i29++;
                        }
                        i15 = i29 + 1;
                        bArr3[i29] = 10;
                        i14 = i15;
                    } else {
                        i14 = i29;
                    }
                } else if (this.f29913g && i14 > 0 && i18 != 19) {
                    if (this.f29914h) {
                        bArr3[i14] = 13;
                        i14++;
                    }
                    i15 = i14 + 1;
                    bArr3[i14] = 10;
                    i14 = i15;
                }
            } else if (i12 == i19 - 1) {
                byte[] bArr5 = this.f29909c;
                int i30 = this.f29910d;
                this.f29910d = i30 + 1;
                bArr5[i30] = bArr[i12];
            } else if (i12 == i19 - 2) {
                byte[] bArr6 = this.f29909c;
                int i31 = this.f29910d;
                int i32 = i31 + 1;
                this.f29910d = i32;
                bArr6[i31] = bArr[i12];
                this.f29910d = i31 + 2;
                bArr6[i32] = bArr[i12 + 1];
            }
            this.f29901b = i14;
            this.f29911e = i18;
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m33505a(String str, int i10) {
        return m33506b(str.getBytes(), i10);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m33506b(byte[] bArr, int i10) {
        return m33507c(bArr, 0, bArr.length, i10);
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m33507c(byte[] bArr, int i10, int i11, int i12) {
        b bVar = new b(i12, new byte[(i11 * 3) / 4]);
        if (!bVar.m33511a(bArr, i10, i11, true)) {
            throw new IllegalArgumentException("bad base-64");
        }
        int i13 = bVar.f29901b;
        byte[] bArr2 = bVar.f29900a;
        if (i13 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i13];
        System.arraycopy(bArr2, 0, bArr3, 0, i13);
        return bArr3;
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m33508d(byte[] bArr, int i10) {
        return m33509e(bArr, 0, bArr.length, i10);
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m33509e(byte[] bArr, int i10, int i11, int i12) {
        c cVar = new c(i12, null);
        int i13 = (i11 / 3) * 4;
        if (!cVar.f29912f) {
            int i14 = i11 % 3;
            if (i14 == 1) {
                i13 += 2;
            } else if (i14 == 2) {
                i13 += 3;
            }
        } else if (i11 % 3 > 0) {
            i13 += 4;
        }
        if (cVar.f29913g && i11 > 0) {
            i13 += (((i11 - 1) / 57) + 1) * (cVar.f29914h ? 2 : 1);
        }
        cVar.f29900a = new byte[i13];
        cVar.m33512a(bArr, i10, i11, true);
        return cVar.f29900a;
    }

    /* JADX INFO: renamed from: f */
    public static String m33510f(byte[] bArr, int i10) {
        try {
            return new String(m33508d(bArr, i10), "US-ASCII");
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }
}
