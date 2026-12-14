package p234T5;

/* JADX INFO: renamed from: T5.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC2370d {
    /* JADX INFO: renamed from: a */
    static int m9271a(C2368b c2368b) {
        return m9272b(c2368b, true) + m9272b(c2368b, false);
    }

    /* JADX INFO: renamed from: b */
    private static int m9272b(C2368b c2368b, boolean z10) {
        int iM9245d = z10 ? c2368b.m9245d() : c2368b.m9246e();
        int iM9246e = z10 ? c2368b.m9246e() : c2368b.m9245d();
        byte[][] bArrM9244c = c2368b.m9244c();
        int i10 = 0;
        for (int i11 = 0; i11 < iM9245d; i11++) {
            byte b10 = -1;
            int i12 = 0;
            for (int i13 = 0; i13 < iM9246e; i13++) {
                byte b11 = z10 ? bArrM9244c[i11][i13] : bArrM9244c[i13][i11];
                if (b11 == b10) {
                    i12++;
                } else {
                    if (i12 >= 5) {
                        i10 += i12 - 2;
                    }
                    i12 = 1;
                    b10 = b11;
                }
            }
            if (i12 >= 5) {
                i10 += i12 - 2;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    static int m9273c(C2368b c2368b) {
        byte[][] bArrM9244c = c2368b.m9244c();
        int iM9246e = c2368b.m9246e();
        int iM9245d = c2368b.m9245d();
        int i10 = 0;
        for (int i11 = 0; i11 < iM9245d - 1; i11++) {
            byte[] bArr = bArrM9244c[i11];
            int i12 = 0;
            while (i12 < iM9246e - 1) {
                byte b10 = bArr[i12];
                int i13 = i12 + 1;
                if (b10 == bArr[i13]) {
                    byte[] bArr2 = bArrM9244c[i11 + 1];
                    if (b10 == bArr2[i12] && b10 == bArr2[i13]) {
                        i10++;
                    }
                }
                i12 = i13;
            }
        }
        return i10 * 3;
    }

    /* JADX INFO: renamed from: d */
    static int m9274d(C2368b c2368b) {
        byte[][] bArrM9244c = c2368b.m9244c();
        int iM9246e = c2368b.m9246e();
        int iM9245d = c2368b.m9245d();
        int i10 = 0;
        for (int i11 = 0; i11 < iM9245d; i11++) {
            for (int i12 = 0; i12 < iM9246e; i12++) {
                byte[] bArr = bArrM9244c[i11];
                int i13 = i12 + 6;
                if (i13 < iM9246e && bArr[i12] == 1 && bArr[i12 + 1] == 0 && bArr[i12 + 2] == 1 && bArr[i12 + 3] == 1 && bArr[i12 + 4] == 1 && bArr[i12 + 5] == 0 && bArr[i13] == 1 && (m9277g(bArr, i12 - 4, i12) || m9277g(bArr, i12 + 7, i12 + 11))) {
                    i10++;
                }
                int i14 = i11 + 6;
                if (i14 < iM9245d && bArrM9244c[i11][i12] == 1 && bArrM9244c[i11 + 1][i12] == 0 && bArrM9244c[i11 + 2][i12] == 1 && bArrM9244c[i11 + 3][i12] == 1 && bArrM9244c[i11 + 4][i12] == 1 && bArrM9244c[i11 + 5][i12] == 0 && bArrM9244c[i14][i12] == 1 && (m9278h(bArrM9244c, i12, i11 - 4, i11) || m9278h(bArrM9244c, i12, i11 + 7, i11 + 11))) {
                    i10++;
                }
            }
        }
        return i10 * 40;
    }

    /* JADX INFO: renamed from: e */
    static int m9275e(C2368b c2368b) {
        byte[][] bArrM9244c = c2368b.m9244c();
        int iM9246e = c2368b.m9246e();
        int iM9245d = c2368b.m9245d();
        int i10 = 0;
        for (int i11 = 0; i11 < iM9245d; i11++) {
            byte[] bArr = bArrM9244c[i11];
            for (int i12 = 0; i12 < iM9246e; i12++) {
                if (bArr[i12] == 1) {
                    i10++;
                }
            }
        }
        int iM9245d2 = c2368b.m9245d() * c2368b.m9246e();
        return ((Math.abs((i10 << 1) - iM9245d2) * 10) / iM9245d2) * 10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x003d A[RETURN] */
    /* JADX INFO: renamed from: f */
    static boolean m9276f(int i10, int i11, int i12) {
        int i13;
        int i14;
        switch (i10) {
            case 0:
                i12 += i11;
                i13 = i12 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 1:
                i13 = i12 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 2:
                i13 = i11 % 3;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 3:
                i13 = (i12 + i11) % 3;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 4:
                i12 /= 2;
                i11 /= 3;
                i12 += i11;
                i13 = i12 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 5:
                int i15 = i12 * i11;
                i13 = (i15 & 1) + (i15 % 3);
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 6:
                int i16 = i12 * i11;
                i14 = (i16 & 1) + (i16 % 3);
                i13 = i14 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            case 7:
                i14 = ((i12 * i11) % 3) + ((i12 + i11) & 1);
                i13 = i14 & 1;
                if (i13 == 0) {
                    return true;
                }
                return false;
            default:
                throw new IllegalArgumentException("Invalid mask pattern: ".concat(String.valueOf(i10)));
        }
    }

    /* JADX INFO: renamed from: g */
    private static boolean m9277g(byte[] bArr, int i10, int i11) {
        int iMin = Math.min(i11, bArr.length);
        for (int iMax = Math.max(i10, 0); iMax < iMin; iMax++) {
            if (bArr[iMax] == 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    private static boolean m9278h(byte[][] bArr, int i10, int i11, int i12) {
        int iMin = Math.min(i12, bArr.length);
        for (int iMax = Math.max(i11, 0); iMax < iMin; iMax++) {
            if (bArr[iMax][i10] == 1) {
                return false;
            }
        }
        return true;
    }
}
