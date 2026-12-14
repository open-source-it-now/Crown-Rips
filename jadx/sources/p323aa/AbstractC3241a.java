package p323aa;

import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;
import okio.AbstractC8541I;
import okio.AbstractC8546e;
import okio.C8534B;
import okio.C8549h;
import okio.C8552k;
import okio.C8563v;

/* JADX INFO: renamed from: aa.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3241a {

    /* JADX INFO: renamed from: a */
    private static final byte[] f11513a = AbstractC8541I.m36910a("0123456789abcdef");

    /* JADX INFO: renamed from: b */
    private static final long[] f11514b = {-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};

    /* JADX INFO: renamed from: b */
    public static final long m12562b(C8549h c8549h, C8552k bytes, long j10, long j11, int i10, int i11) {
        C8534B c8534b;
        int i12;
        long j12 = j10;
        long size = j11;
        Intrinsics.checkNotNullParameter(c8549h, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        long j13 = i11;
        AbstractC8546e.m36922b(bytes.m37013x(), i10, j13);
        if (i11 <= 0) {
            throw new IllegalArgumentException("byteCount == 0");
        }
        long size2 = 0;
        if (j12 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j12).toString());
        }
        if (j12 > size) {
            throw new IllegalArgumentException(("fromIndex > toIndex: " + j12 + " > " + size).toString());
        }
        if (size > c8549h.size()) {
            size = c8549h.size();
        }
        long j14 = -1;
        if (j12 == size || (c8534b = c8549h.f32277a) == null) {
            return -1L;
        }
        if (c8549h.size() - j12 >= j12) {
            while (true) {
                long j15 = ((long) (c8534b.f32253c - c8534b.f32252b)) + size2;
                if (j15 > j12) {
                    break;
                }
                c8534b = c8534b.f32256f;
                Intrinsics.m34619d(c8534b);
                size2 = j15;
            }
            byte[] bArrMo36902n = bytes.mo36902n();
            byte b10 = bArrMo36902n[i10];
            long jMin = Math.min(size, (c8549h.size() - j13) + 1);
            while (size2 < jMin) {
                byte[] bArr = c8534b.f32251a;
                int iMin = (int) Math.min(c8534b.f32253c, (((long) c8534b.f32252b) + jMin) - size2);
                i12 = (int) ((((long) c8534b.f32252b) + j12) - size2);
                while (i12 < iMin) {
                    if (bArr[i12] != b10 || !m12568h(c8534b, i12 + 1, bArrMo36902n, i10 + 1, i11)) {
                        i12++;
                    }
                }
                size2 += (long) (c8534b.f32253c - c8534b.f32252b);
                c8534b = c8534b.f32256f;
                Intrinsics.m34619d(c8534b);
                j12 = size2;
            }
            return -1L;
        }
        size2 = c8549h.size();
        while (size2 > j12) {
            c8534b = c8534b.f32257g;
            Intrinsics.m34619d(c8534b);
            size2 -= (long) (c8534b.f32253c - c8534b.f32252b);
            j14 = j14;
        }
        long j16 = j14;
        byte[] bArrMo36902n2 = bytes.mo36902n();
        byte b11 = bArrMo36902n2[i10];
        long jMin2 = Math.min(size, (c8549h.size() - j13) + 1);
        while (size2 < jMin2) {
            byte[] bArr2 = c8534b.f32251a;
            int iMin2 = (int) Math.min(c8534b.f32253c, (((long) c8534b.f32252b) + jMin2) - size2);
            i12 = (int) ((((long) c8534b.f32252b) + j12) - size2);
            while (i12 < iMin2) {
                if (bArr2[i12] != b11 || !m12568h(c8534b, i12 + 1, bArrMo36902n2, i10 + 1, i11)) {
                    i12++;
                }
            }
            size2 += (long) (c8534b.f32253c - c8534b.f32252b);
            c8534b = c8534b.f32256f;
            Intrinsics.m34619d(c8534b);
            j12 = size2;
        }
        return j16;
        return ((long) (i12 - c8534b.f32252b)) + size2;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ long m12563c(C8549h c8549h, C8552k c8552k, long j10, long j11, int i10, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            j11 = Long.MAX_VALUE;
        }
        return m12562b(c8549h, c8552k, j10, j11, (i12 & 8) != 0 ? 0 : i10, (i12 & 16) != 0 ? c8552k.m37013x() : i11);
    }

    /* JADX INFO: renamed from: d */
    public static final C8549h.a m12564d(C8549h c8549h, C8549h.a unsafeCursor) {
        Intrinsics.checkNotNullParameter(c8549h, "<this>");
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        C8549h.a aVarM36927g = AbstractC8546e.m36927g(unsafeCursor);
        if (aVarM36927g.f32279a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        aVarM36927g.f32279a = c8549h;
        aVarM36927g.f32280b = true;
        return aVarM36927g;
    }

    /* JADX INFO: renamed from: e */
    public static final C8549h.a m12565e(C8549h c8549h, C8549h.a unsafeCursor) {
        Intrinsics.checkNotNullParameter(c8549h, "<this>");
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        C8549h.a aVarM36927g = AbstractC8546e.m36927g(unsafeCursor);
        if (aVarM36927g.f32279a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        aVarM36927g.f32279a = c8549h;
        aVarM36927g.f32280b = false;
        return aVarM36927g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final int m12566f(long j10) {
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j10)) * 10) >>> 5;
        return iNumberOfLeadingZeros + (j10 > f11514b[iNumberOfLeadingZeros] ? 1 : 0);
    }

    /* JADX INFO: renamed from: g */
    public static final byte[] m12567g() {
        return f11513a;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m12568h(C8534B segment, int i10, byte[] bytes, int i11, int i12) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int i13 = segment.f32253c;
        byte[] bArr = segment.f32251a;
        while (i11 < i12) {
            if (i10 == i13) {
                segment = segment.f32256f;
                Intrinsics.m34619d(segment);
                byte[] bArr2 = segment.f32251a;
                bArr = bArr2;
                i10 = segment.f32252b;
                i13 = segment.f32253c;
            }
            if (bArr[i10] != bytes[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static final String m12569i(C8549h c8549h, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(c8549h, "<this>");
        if (j10 > 0) {
            long j11 = j10 - 1;
            if (c8549h.m36950F(j11) == 13) {
                String strM36952I1 = c8549h.m36952I1(j11);
                c8549h.skip(2L);
                return strM36952I1;
            }
        }
        String strM36952I2 = c8549h.m36952I1(j10);
        c8549h.skip(1L);
        return strM36952I2;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a5 A[LOOP:0: B:8:0x0026->B:46:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4 A[SYNTHETIC] */
    /* JADX INFO: renamed from: j */
    public static final int m12570j(C8549h c8549h, C8563v options, boolean z10) {
        int i10;
        int i11;
        C8534B c8534b;
        int i12;
        int i13;
        Intrinsics.checkNotNullParameter(c8549h, "<this>");
        Intrinsics.checkNotNullParameter(options, "options");
        C8534B c8534b2 = c8549h.f32277a;
        if (c8534b2 == null) {
            return z10 ? -2 : -1;
        }
        byte[] bArr = c8534b2.f32251a;
        int i14 = c8534b2.f32252b;
        int i15 = c8534b2.f32253c;
        int[] iArrM37063k = options.m37063k();
        C8534B c8534b3 = c8534b2;
        int i16 = -1;
        int i17 = 0;
        loop0: while (true) {
            int i18 = i17 + 1;
            int i19 = iArrM37063k[i17];
            int i20 = i17 + 2;
            int i21 = iArrM37063k[i18];
            if (i21 != -1) {
                i16 = i21;
            }
            if (c8534b3 == null) {
                break;
            }
            if (i19 >= 0) {
                i10 = i14 + 1;
                int i22 = bArr[i14] & 255;
                int i23 = i20 + i19;
                while (i20 != i23) {
                    if (i22 == iArrM37063k[i20]) {
                        i11 = iArrM37063k[i20 + i19];
                        if (i10 == i15) {
                            c8534b3 = c8534b3.f32256f;
                            Intrinsics.m34619d(c8534b3);
                            i10 = c8534b3.f32252b;
                            bArr = c8534b3.f32251a;
                            i15 = c8534b3.f32253c;
                            if (c8534b3 == c8534b2) {
                                c8534b3 = null;
                            }
                        }
                        if (i11 >= 0) {
                            return i11;
                        }
                        i17 = -i11;
                        i14 = i10;
                    } else {
                        i20++;
                    }
                }
                return i16;
            }
            int i24 = i20 + (i19 * (-1));
            while (true) {
                int i25 = i14 + 1;
                int i26 = i20 + 1;
                if ((bArr[i14] & 255) == iArrM37063k[i20]) {
                    boolean z11 = i26 == i24;
                    if (i25 == i15) {
                        Intrinsics.m34619d(c8534b3);
                        C8534B c8534b4 = c8534b3.f32256f;
                        Intrinsics.m34619d(c8534b4);
                        i13 = c8534b4.f32252b;
                        byte[] bArr2 = c8534b4.f32251a;
                        i12 = c8534b4.f32253c;
                        if (c8534b4 != c8534b2) {
                            c8534b = c8534b4;
                            bArr = bArr2;
                        } else {
                            if (!z11) {
                                break loop0;
                            }
                            bArr = bArr2;
                            c8534b = null;
                        }
                    } else {
                        c8534b = c8534b3;
                        i12 = i15;
                        i13 = i25;
                    }
                    if (z11) {
                        i11 = iArrM37063k[i26];
                        i10 = i13;
                        i15 = i12;
                        c8534b3 = c8534b;
                        break;
                    }
                    i14 = i13;
                    i15 = i12;
                    c8534b3 = c8534b;
                    i20 = i26;
                }
                return i16;
            }
            if (i11 >= 0) {
                return i11;
            }
            i17 = -i11;
            i14 = i10;
        }
        if (z10) {
            return -2;
        }
        return i16;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ int m12571k(C8549h c8549h, C8563v c8563v, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m12570j(c8549h, c8563v, z10);
    }
}
