package p564u;

import java.util.ArrayList;
import p527r.C8844b;
import p527r.C8846d;
import p527r.C8851i;

/* JADX INFO: renamed from: u.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9075b {
    /* JADX WARN: Code duplicated, block: B:100:0x016d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0173  */
    /* JADX WARN: Code duplicated, block: B:104:0x0194  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[PHI: r15 r16
  0x0033: PHI (r15v26 boolean) = (r15v1 boolean), (r15v28 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0033: PHI (r16v5 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[PHI: r15 r16
  0x0035: PHI (r15v3 boolean) = (r15v1 boolean), (r15v28 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0035: PHI (r16v3 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:218:0x038a  */
    /* JADX WARN: Code duplicated, block: B:289:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:292:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:293:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:296:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:297:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:299:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:301:0x04da  */
    /* JADX WARN: Code duplicated, block: B:304:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:317:0x038b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x016a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [r.d] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [r.d] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [u.e] */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r5v17, types: [r.i] */
    /* JADX INFO: renamed from: a */
    static void m38844a(C9079f c9079f, C8846d c8846d, int i10, int i11, C9076c c9076c) {
        boolean z10;
        boolean z11;
        boolean z12;
        float f10;
        ?? r10;
        C9077d c9077d;
        C8851i c8851i;
        C8851i c8851i2;
        int i12;
        C9077d c9077d2;
        C8851i c8851i3;
        int i13;
        C9077d[] c9077dArr;
        int i14;
        C9077d c9077d3;
        C9077d c9077d4;
        C8851i c8851i4;
        C9077d c9077d5;
        Object obj;
        int size;
        C9077d c9077d6;
        int i15;
        int i16 = i10;
        C9078e c9078e = c9076c.f33960a;
        C9078e c9078e2 = c9076c.f33962c;
        C9078e c9078e3 = c9076c.f33961b;
        C9078e c9078e4 = c9076c.f33963d;
        C9078e c9078e5 = c9076c.f33964e;
        float f11 = c9076c.f33970k;
        boolean z13 = c9079f.f34035Y[i16] == C9078e.b.WRAP_CONTENT;
        if (i16 == 0) {
            int i17 = c9078e5.f34084x0;
            z10 = i17 == 0;
            z11 = i17 == 1;
            if (i17 == 2) {
                z12 = true;
            } else {
                z12 = false;
            }
        } else {
            int i18 = c9078e5.f34086y0;
            z10 = i18 == 0;
            z11 = i18 == 1;
            if (i18 == 2) {
                z12 = true;
            } else {
                z12 = false;
            }
        }
        ?? r14 = c9078e;
        boolean z14 = false;
        while (true) {
            f10 = f11;
            Object obj2 = null;
            if (z14) {
                break;
            }
            C9077d c9077d7 = r14.f34032V[i11];
            int i19 = z12 ? 1 : 4;
            int iM38854f = c9077d7.m38854f();
            C9078e.b bVar = r14.f34035Y[i16];
            boolean z15 = z13;
            C9078e.b bVar2 = C9078e.b.MATCH_CONSTRAINT;
            boolean z16 = bVar == bVar2 && r14.f34083x[i16] == 0;
            boolean z17 = z12;
            C9077d c9077d8 = c9077d7.f33987f;
            if (c9077d8 != null && r14 != c9078e) {
                iM38854f += c9077d8.m38854f();
            }
            int i20 = iM38854f;
            if (z17 && r14 != c9078e && r14 != c9078e3) {
                i19 = 8;
            }
            boolean z18 = z16;
            C9077d c9077d9 = c9077d7.f33987f;
            if (c9077d9 != null) {
                if (r14 == c9078e3) {
                    c8846d.m37824h(c9077d7.f33990i, c9077d9.f33990i, i20, 6);
                } else {
                    c8846d.m37824h(c9077d7.f33990i, c9077d9.f33990i, i20, 8);
                }
                if (z18 && !z17) {
                    i19 = 5;
                }
                c8846d.m37821e(c9077d7.f33990i, c9077d7.f33987f.f33990i, i20, (r14 == c9078e3 && z17 && r14.m38933e0(i16)) ? 5 : i19);
            } else {
                z14 = z14;
                z10 = z10;
            }
            if (z15) {
                if (r14.m38909S() == 8 || r14.f34035Y[i16] != bVar2) {
                    i15 = 0;
                } else {
                    C9077d[] c9077dArr2 = r14.f34032V;
                    i15 = 0;
                    c8846d.m37824h(c9077dArr2[i11 + 1].f33990i, c9077dArr2[i11].f33990i, 0, 5);
                }
                c8846d.m37824h(r14.f34032V[i11].f33990i, c9079f.f34032V[i11].f33990i, i15, 8);
            }
            C9077d c9077d10 = r14.f34032V[i11 + 1].f33987f;
            if (c9077d10 != null) {
                C9078e c9078e6 = c9077d10.f33985d;
                C9077d c9077d11 = c9078e6.f34032V[i11].f33987f;
                if (c9077d11 != null && c9077d11.f33985d == r14) {
                    obj2 = c9078e6;
                }
            }
            if (obj2 != null) {
                r14 = obj2;
                z14 = z14;
            } else {
                z14 = true;
            }
            f11 = f10;
            z13 = z15;
            z12 = z17;
            z10 = z10;
            r14 = r14;
        }
        boolean z19 = z13;
        boolean z20 = z12;
        boolean z21 = z10;
        if (c9078e4 != null) {
            int i21 = i11 + 1;
            if (c9078e2.f34032V[i21].f33987f != null) {
                C9077d c9077d12 = c9078e4.f34032V[i21];
                if (c9078e4.f34035Y[i16] == C9078e.b.MATCH_CONSTRAINT && c9078e4.f34083x[i16] == 0 && !z20) {
                    C9077d c9077d13 = c9077d12.f33987f;
                    if (c9077d13.f33985d == c9079f) {
                        c8846d.m37821e(c9077d12.f33990i, c9077d13.f33990i, -c9077d12.m38854f(), 5);
                    } else if (z20) {
                        c9077d6 = c9077d12.f33987f;
                        if (c9077d6.f33985d == c9079f) {
                            c8846d.m37821e(c9077d12.f33990i, c9077d6.f33990i, -c9077d12.m38854f(), 4);
                        }
                    }
                } else if (z20) {
                    c9077d6 = c9077d12.f33987f;
                    if (c9077d6.f33985d == c9079f) {
                        c8846d.m37821e(c9077d12.f33990i, c9077d6.f33990i, -c9077d12.m38854f(), 4);
                    }
                }
                c8846d.m37826j(c9077d12.f33990i, c9078e2.f34032V[i21].f33987f.f33990i, -c9077d12.m38854f(), 6);
            }
        }
        if (z19) {
            int i22 = i11 + 1;
            C8851i c8851i5 = c9079f.f34032V[i22].f33990i;
            C9077d c9077d14 = c9078e2.f34032V[i22];
            c8846d.m37824h(c8851i5, c9077d14.f33990i, c9077d14.m38854f(), 8);
        }
        ArrayList arrayList = c9076c.f33967h;
        if (arrayList != null && (size = arrayList.size()) > 1) {
            float f12 = (!c9076c.f33977r || c9076c.f33979t) ? f10 : c9076c.f33969j;
            float f13 = 0.0f;
            float f14 = 0.0f;
            C9078e c9078e7 = null;
            int i23 = 0;
            while (i23 < size) {
                C9078e c9078e8 = (C9078e) arrayList.get(i23);
                float f15 = c9078e8.f34006B0[i16];
                if (f15 < f13) {
                    if (c9076c.f33979t) {
                        C9077d[] c9077dArr3 = c9078e8.f34032V;
                        f13 = f13;
                        c8846d.m37821e(c9077dArr3[i11 + 1].f33990i, c9077dArr3[i11].f33990i, 0, 4);
                    } else {
                        f15 = 1.0f;
                    }
                    arrayList = arrayList;
                    i23++;
                    f13 = f13;
                    arrayList = arrayList;
                }
                float f16 = f15;
                if (f16 == f13) {
                    C9077d[] c9077dArr4 = c9078e8.f34032V;
                    c8846d.m37821e(c9077dArr4[i11 + 1].f33990i, c9077dArr4[i11].f33990i, 0, 8);
                    arrayList = arrayList;
                } else {
                    if (c9078e7 != null) {
                        C9077d[] c9077dArr5 = c9078e7.f34032V;
                        C8851i c8851i6 = c9077dArr5[i11].f33990i;
                        int i24 = i11 + 1;
                        C8851i c8851i7 = c9077dArr5[i24].f33990i;
                        C9077d[] c9077dArr6 = c9078e8.f34032V;
                        C8851i c8851i8 = c9077dArr6[i11].f33990i;
                        C8851i c8851i9 = c9077dArr6[i24].f33990i;
                        C8844b c8844bM37832r = c8846d.m37832r();
                        c8844bM37832r.m37794l(f14, f12, f16, c8851i6, c8851i7, c8851i8, c8851i9);
                        c8846d.m37820d(c8844bM37832r);
                    }
                    c9078e7 = c9078e8;
                    f14 = f16;
                }
                i23++;
                f13 = f13;
                arrayList = arrayList;
            }
        }
        if (c9078e3 != null && (c9078e3 == c9078e4 || z20)) {
            C9077d c9077d15 = c9078e.f34032V[i11];
            int i25 = i11 + 1;
            C9077d c9077d16 = c9078e2.f34032V[i25];
            C9077d c9077d17 = c9077d15.f33987f;
            C8851i c8851i10 = c9077d17 != null ? c9077d17.f33990i : null;
            C9077d c9077d18 = c9077d16.f33987f;
            C8851i c8851i11 = c9077d18 != null ? c9077d18.f33990i : null;
            C9077d c9077d19 = c9078e3.f34032V[i11];
            if (c9078e4 != null) {
                c9077d16 = c9078e4.f34032V[i25];
            }
            if (c8851i10 != null && c8851i11 != null) {
                c8846d.m37819c(c9077d19.f33990i, c8851i10, c9077d19.m38854f(), i16 == 0 ? c9078e5.f34064n0 : c9078e5.f34066o0, c8851i11, c9077d16.f33990i, c9077d16.m38854f(), 7);
            }
        } else {
            if (!z21 || c9078e3 == null) {
                if (z11 && c9078e3 != null) {
                    int i26 = c9076c.f33969j;
                    boolean z22 = i26 > 0 && c9076c.f33968i == i26;
                    C9078e c9078e9 = c9078e3;
                    C9078e c9078e10 = c9078e9;
                    while (c9078e9 != null) {
                        C9078e c9078e11 = c9078e9.f34010D0[i10];
                        while (c9078e11 != null && c9078e11.m38909S() == 8) {
                            c9078e11 = c9078e11.f34010D0[i10];
                        }
                        if (c9078e9 != c9078e3 && c9078e9 != c9078e4 && c9078e11 != null) {
                            if (c9078e11 == c9078e4) {
                                c9078e11 = null;
                            }
                            C9077d c9077d20 = c9078e9.f34032V[i11];
                            C8851i c8851i12 = c9077d20.f33990i;
                            C9077d c9077d21 = c9077d20.f33987f;
                            if (c9077d21 != null) {
                                C8851i c8851i13 = c9077d21.f33990i;
                            }
                            int i27 = i11 + 1;
                            C8851i c8851i14 = c9078e10.f34032V[i27].f33990i;
                            int iM38854f2 = c9077d20.m38854f();
                            int iM38854f3 = c9078e9.f34032V[i27].m38854f();
                            if (c9078e11 != null) {
                                c9077d = c9078e11.f34032V[i11];
                                c8851i = c9077d.f33990i;
                                C9077d c9077d22 = c9077d.f33987f;
                                c8851i2 = c9077d22 != null ? c9077d22.f33990i : null;
                            } else {
                                c9077d = c9078e4.f34032V[i11];
                                c8851i = c9077d != null ? c9077d.f33990i : null;
                                c8851i2 = c9078e9.f34032V[i27].f33990i;
                            }
                            if (c9077d != null) {
                                iM38854f3 += c9077d.m38854f();
                            }
                            int iM38854f4 = iM38854f2 + c9078e10.f34032V[i27].m38854f();
                            int i28 = z22 ? 8 : 4;
                            if (c8851i12 != null && c8851i14 != null && c8851i != null && c8851i2 != null) {
                                c8846d.m37819c(c8851i12, c8851i14, iM38854f4, 0.5f, c8851i, c8851i2, iM38854f3, i28);
                            }
                            c9078e11 = c9078e11;
                        }
                        if (c9078e9.m38909S() != 8) {
                            c9078e10 = c9078e9;
                        }
                        c9078e9 = c9078e11;
                    }
                    C9077d c9077d23 = c9078e3.f34032V[i11];
                    C9077d c9077d24 = c9078e.f34032V[i11].f33987f;
                    int i29 = i11 + 1;
                    C9077d c9077d25 = c9078e4.f34032V[i29];
                    C9077d c9077d26 = c9078e2.f34032V[i29].f33987f;
                    if (c9077d24 == null) {
                        r10 = c8846d;
                    } else {
                        if (c9078e3 != c9078e4) {
                            c8846d.m37821e(c9077d23.f33990i, c9077d24.f33990i, c9077d23.m38854f(), 5);
                        } else if (c9077d26 != null) {
                            C8846d c8846d2 = c8846d;
                            c8846d2.m37819c(c9077d23.f33990i, c9077d24.f33990i, c9077d23.m38854f(), 0.5f, c9077d25.f33990i, c9077d26.f33990i, c9077d25.m38854f(), 5);
                            r10 = c8846d2;
                        }
                        r10 = c8846d;
                    }
                    if (c9077d26 != null && c9078e3 != c9078e4) {
                        r10.m37821e(c9077d25.f33990i, c9077d26.f33990i, -c9077d25.m38854f(), 5);
                    }
                }
                if ((z21 && !z11) || c9078e3 == null || c9078e3 == c9078e4) {
                    return;
                }
                c9077dArr = c9078e3.f34032V;
                C9077d c9077d27 = c9077dArr[i11];
                if (c9078e4 == null) {
                    c9078e4 = c9078e3;
                }
                i14 = i11 + 1;
                c9077d3 = c9078e4.f34032V[i14];
                c9077d4 = c9077d27.f33987f;
                if (c9077d4 != null) {
                    c8851i4 = c9077d4.f33990i;
                } else {
                    c8851i4 = null;
                }
                c9077d5 = c9077d3.f33987f;
                if (c9077d5 != null) {
                    obj = c9077d5.f33990i;
                } else {
                    obj = null;
                }
                if (c9078e2 != c9078e4) {
                    C9077d c9077d28 = c9078e2.f34032V[i14].f33987f;
                    obj = c9077d28 != null ? c9077d28.f33990i : null;
                }
                if (c9078e3 == c9078e4) {
                    c9077d3 = c9077dArr[i14];
                }
                if (c8851i4 != null || obj == null) {
                }
                r10.m37819c(c9077d27.f33990i, c8851i4, c9077d27.m38854f(), 0.5f, obj, c9077d3.f33990i, c9078e4.f34032V[i14].m38854f(), 5);
                return;
            }
            int i30 = c9076c.f33969j;
            boolean z23 = i30 > 0 && c9076c.f33968i == i30;
            C9078e c9078e12 = c9078e3;
            C9078e c9078e13 = c9078e12;
            while (c9078e12 != null) {
                C9078e c9078e14 = c9078e12.f34010D0[i16];
                while (true) {
                    if (c9078e14 == null) {
                        i12 = 8;
                        break;
                    }
                    i12 = 8;
                    if (c9078e14.m38909S() != 8) {
                        break;
                    } else {
                        c9078e14 = c9078e14.f34010D0[i16];
                    }
                }
                if (c9078e14 != null || c9078e12 == c9078e4) {
                    C9077d c9077d29 = c9078e12.f34032V[i11];
                    C8851i c8851i15 = c9077d29.f33990i;
                    C9077d c9077d30 = c9077d29.f33987f;
                    C8851i c8851i16 = c9077d30 != null ? c9077d30.f33990i : null;
                    if (c9078e13 != c9078e12) {
                        c8851i16 = c9078e13.f34032V[i11 + 1].f33990i;
                    } else if (c9078e12 == c9078e3) {
                        C9077d c9077d31 = c9078e.f34032V[i11].f33987f;
                        c8851i16 = c9077d31 != null ? c9077d31.f33990i : null;
                    }
                    int iM38854f5 = c9077d29.m38854f();
                    int i31 = i11 + 1;
                    int iM38854f6 = c9078e12.f34032V[i31].m38854f();
                    if (c9078e14 != null) {
                        c9077d2 = c9078e14.f34032V[i11];
                        c8851i3 = c9077d2.f33990i;
                    } else {
                        c9077d2 = c9078e2.f34032V[i31].f33987f;
                        c8851i3 = c9077d2 != null ? c9077d2.f33990i : null;
                    }
                    C8851i c8851i17 = c9078e12.f34032V[i31].f33990i;
                    if (c9077d2 != null) {
                        iM38854f6 += c9077d2.m38854f();
                    }
                    int iM38854f7 = iM38854f5 + c9078e13.f34032V[i31].m38854f();
                    if (c8851i15 == null || c8851i16 == null || c8851i3 == null || c8851i17 == null) {
                        i13 = 8;
                    } else {
                        if (c9078e12 == c9078e3) {
                            iM38854f7 = c9078e3.f34032V[i11].m38854f();
                        }
                        if (c9078e12 == c9078e4) {
                            iM38854f6 = c9078e4.f34032V[i31].m38854f();
                        }
                        c9078e14 = c9078e14;
                        i13 = 8;
                        c8846d.m37819c(c8851i15, c8851i16, iM38854f7, 0.5f, c8851i3, c8851i17, iM38854f6, z23 ? 8 : 5);
                    }
                    if (c9078e12.m38909S() != i13) {
                        c9078e13 = c9078e12;
                    }
                    i16 = i10;
                    c9078e12 = c9078e14;
                } else {
                    i13 = i12;
                }
                if (c9078e12.m38909S() != i13) {
                    c9078e13 = c9078e12;
                }
                i16 = i10;
                c9078e12 = c9078e14;
            }
        }
        r10 = c8846d;
        if (z21) {
        }
        c9077dArr = c9078e3.f34032V;
        C9077d c9077d210 = c9077dArr[i11];
        if (c9078e4 == null) {
            c9078e4 = c9078e3;
        }
        i14 = i11 + 1;
        c9077d3 = c9078e4.f34032V[i14];
        c9077d4 = c9077d210.f33987f;
        if (c9077d4 != null) {
            c8851i4 = c9077d4.f33990i;
        } else {
            c8851i4 = null;
        }
        c9077d5 = c9077d3.f33987f;
        if (c9077d5 != null) {
            obj = c9077d5.f33990i;
        } else {
            obj = null;
        }
        if (c9078e2 != c9078e4) {
            C9077d c9077d211 = c9078e2.f34032V[i14].f33987f;
            obj = c9077d211 != null ? c9077d211.f33990i : null;
        }
        if (c9078e3 == c9078e4) {
            c9077d3 = c9077dArr[i14];
        }
        if (c8851i4 != null) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m38845b(C9079f c9079f, C8846d c8846d, ArrayList arrayList, int i10) {
        int i11;
        C9076c[] c9076cArr;
        int i12;
        if (i10 == 0) {
            i11 = c9079f.f34106U0;
            c9076cArr = c9079f.f34109X0;
            i12 = 0;
        } else {
            i11 = c9079f.f34107V0;
            c9076cArr = c9079f.f34108W0;
            i12 = 2;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            C9076c c9076c = c9076cArr[i13];
            c9076c.m38848a();
            if (arrayList == null || arrayList.contains(c9076c.f33960a)) {
                m38844a(c9079f, c8846d, i10, i12, c9076c);
            }
        }
    }
}
