package p578v1;

import kotlin.jvm.internal.Intrinsics;
import p430j3.C7754a;

/* JADX INFO: renamed from: v1.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9211i {

    /* JADX INFO: renamed from: a */
    public static final C9211i f34599a = new C9211i();

    private C9211i() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m39566a(C9203a x10, C9203a b10) {
        if (C7754a.m33777c(C9211i.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            Intrinsics.checkNotNullParameter(b10, "b");
            int iM39516b = x10.m39516b(0);
            int iM39516b2 = x10.m39516b(1);
            int iM39516b3 = x10.m39516b(2);
            float[] fArrM39515a = x10.m39515a();
            float[] fArrM39515a2 = b10.m39515a();
            for (int i10 = 0; i10 < iM39516b; i10++) {
                for (int i11 = 0; i11 < iM39516b2; i11++) {
                    for (int i12 = 0; i12 < iM39516b3; i12++) {
                        int i13 = (i10 * iM39516b2 * iM39516b3) + (i11 * iM39516b3) + i12;
                        fArrM39515a[i13] = fArrM39515a[i13] + fArrM39515a2[i12];
                    }
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9211i.class);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C9203a m39567b(C9203a[] tensors) {
        if (C7754a.m33777c(C9211i.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(tensors, "tensors");
            int iM39516b = tensors[0].m39516b(0);
            int iM39516b2 = 0;
            for (C9203a c9203a : tensors) {
                iM39516b2 += c9203a.m39516b(1);
            }
            C9203a c9203a2 = new C9203a(new int[]{iM39516b, iM39516b2});
            float[] fArrM39515a = c9203a2.m39515a();
            for (int i10 = 0; i10 < iM39516b; i10++) {
                int i11 = i10 * iM39516b2;
                int length = tensors.length;
                for (int i12 = 0; i12 < length; i12++) {
                    float[] fArrM39515a2 = tensors[i12].m39515a();
                    int iM39516b3 = tensors[i12].m39516b(1);
                    System.arraycopy(fArrM39515a2, i10 * iM39516b3, fArrM39515a, i11, iM39516b3);
                    i11 += iM39516b3;
                }
            }
            return c9203a2;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9211i.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final C9203a m39568c(C9203a x10, C9203a w10) {
        C9203a c9203a;
        C9203a c9203a2 = null;
        if (C7754a.m33777c(C9211i.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            Intrinsics.checkNotNullParameter(w10, "w");
            int i10 = 0;
            int iM39516b = x10.m39516b(0);
            int iM39516b2 = x10.m39516b(1);
            int iM39516b3 = x10.m39516b(2);
            int iM39516b4 = w10.m39516b(0);
            int i11 = (iM39516b2 - iM39516b4) + 1;
            int iM39516b5 = w10.m39516b(2);
            C9203a c9203a3 = new C9203a(new int[]{iM39516b, i11, iM39516b5});
            float[] fArrM39515a = x10.m39515a();
            float[] fArrM39515a2 = c9203a3.m39515a();
            float[] fArrM39515a3 = w10.m39515a();
            int i12 = 0;
            while (i12 < iM39516b) {
                int i13 = i10;
                while (i13 < iM39516b5) {
                    int i14 = i10;
                    while (i14 < i11) {
                        float f10 = 0.0f;
                        while (i10 < iM39516b4) {
                            c9203a = c9203a2;
                            for (int i15 = 0; i15 < iM39516b3; i15++) {
                                try {
                                    f10 += fArrM39515a[(iM39516b2 * iM39516b3 * i12) + ((i10 + i14) * iM39516b3) + i15] * fArrM39515a3[(((i10 * iM39516b3) + i15) * iM39516b5) + i13];
                                } catch (Throwable th) {
                                    th = th;
                                    C7754a.m33776b(th, C9211i.class);
                                    return c9203a;
                                }
                            }
                            i10++;
                            c9203a2 = c9203a;
                        }
                        C9203a c9203a4 = c9203a2;
                        fArrM39515a2[(i11 * iM39516b5 * i12) + (i14 * iM39516b5) + i13] = f10;
                        i14++;
                        c9203a2 = c9203a4;
                        i10 = 0;
                    }
                    i13++;
                    i10 = 0;
                }
                i12++;
                i10 = 0;
            }
            return c9203a3;
        } catch (Throwable th2) {
            th = th2;
            c9203a = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final C9203a m39569d(C9203a x10, C9203a w10, C9203a b10) {
        if (C7754a.m33777c(C9211i.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            Intrinsics.checkNotNullParameter(w10, "w");
            Intrinsics.checkNotNullParameter(b10, "b");
            int iM39516b = x10.m39516b(0);
            int iM39516b2 = b10.m39516b(0);
            C9203a c9203aM39573h = m39573h(x10, w10);
            float[] fArrM39515a = b10.m39515a();
            float[] fArrM39515a2 = c9203aM39573h.m39515a();
            for (int i10 = 0; i10 < iM39516b; i10++) {
                for (int i11 = 0; i11 < iM39516b2; i11++) {
                    int i12 = (i10 * iM39516b2) + i11;
                    fArrM39515a2[i12] = fArrM39515a2[i12] + fArrM39515a[i11];
                }
            }
            return c9203aM39573h;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9211i.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final C9203a m39570e(String[] texts, int i10, C9203a w10) {
        if (C7754a.m33777c(C9211i.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(texts, "texts");
            Intrinsics.checkNotNullParameter(w10, "w");
            int length = texts.length;
            int iM39516b = w10.m39516b(1);
            C9203a c9203a = new C9203a(new int[]{length, i10, iM39516b});
            float[] fArrM39515a = c9203a.m39515a();
            float[] fArrM39515a2 = w10.m39515a();
            for (int i11 = 0; i11 < length; i11++) {
                int[] iArrM39581d = C9212j.f34600a.m39581d(texts[i11], i10);
                for (int i12 = 0; i12 < i10; i12++) {
                    System.arraycopy(fArrM39515a2, iArrM39581d[i12] * iM39516b, fArrM39515a, (iM39516b * i10 * i11) + (iM39516b * i12), iM39516b);
                }
            }
            return c9203a;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9211i.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m39571f(C9203a x10, int i10) {
        if (C7754a.m33777c(C9211i.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            if (i10 >= x10.m39517c()) {
                return;
            }
            int iM39517c = x10.m39517c();
            int iM39516b = 1;
            for (int i11 = i10; i11 < iM39517c; i11++) {
                iM39516b *= x10.m39516b(i11);
            }
            int[] iArr = new int[i10 + 1];
            for (int i12 = 0; i12 < i10; i12++) {
                iArr[i12] = x10.m39516b(i12);
            }
            iArr[i10] = iM39516b;
            x10.m39518d(iArr);
        } catch (Throwable th) {
            C7754a.m33776b(th, C9211i.class);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final C9203a m39572g(C9203a x10, int i10) {
        C9203a c9203a;
        C9203a c9203a2 = null;
        if (C7754a.m33777c(C9211i.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            int i11 = 0;
            int iM39516b = x10.m39516b(0);
            int iM39516b2 = x10.m39516b(1);
            int iM39516b3 = x10.m39516b(2);
            int i12 = (iM39516b2 - i10) + 1;
            C9203a c9203a3 = new C9203a(new int[]{iM39516b, i12, iM39516b3});
            float[] fArrM39515a = x10.m39515a();
            float[] fArrM39515a2 = c9203a3.m39515a();
            int i13 = 0;
            while (i13 < iM39516b) {
                int i14 = i11;
                while (i14 < iM39516b3) {
                    int i15 = i11;
                    while (i15 < i12) {
                        int i16 = i15 * iM39516b3;
                        int i17 = (i13 * i12 * iM39516b3) + i16 + i14;
                        int i18 = (i13 * iM39516b2 * iM39516b3) + i16 + i14;
                        fArrM39515a2[i17] = Float.MIN_VALUE;
                        int i19 = i11;
                        while (i19 < i10) {
                            c9203a = c9203a2;
                            try {
                                fArrM39515a2[i17] = Math.max(fArrM39515a2[i17], fArrM39515a[i18 + (i19 * iM39516b3)]);
                                i19++;
                                c9203a2 = c9203a;
                            } catch (Throwable th) {
                                th = th;
                                C7754a.m33776b(th, C9211i.class);
                                return c9203a;
                            }
                        }
                        i15++;
                        i11 = 0;
                    }
                    i14++;
                    i11 = 0;
                }
                i13++;
                i11 = 0;
            }
            return c9203a3;
        } catch (Throwable th2) {
            th = th2;
            c9203a = c9203a2;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final C9203a m39573h(C9203a x10, C9203a w10) {
        if (C7754a.m33777c(C9211i.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            Intrinsics.checkNotNullParameter(w10, "w");
            int iM39516b = x10.m39516b(0);
            int iM39516b2 = w10.m39516b(0);
            int iM39516b3 = w10.m39516b(1);
            C9203a c9203a = new C9203a(new int[]{iM39516b, iM39516b3});
            float[] fArrM39515a = x10.m39515a();
            float[] fArrM39515a2 = w10.m39515a();
            float[] fArrM39515a3 = c9203a.m39515a();
            for (int i10 = 0; i10 < iM39516b; i10++) {
                for (int i11 = 0; i11 < iM39516b3; i11++) {
                    int i12 = (i10 * iM39516b3) + i11;
                    fArrM39515a3[i12] = 0.0f;
                    for (int i13 = 0; i13 < iM39516b2; i13++) {
                        fArrM39515a3[i12] = fArrM39515a3[i12] + (fArrM39515a[(i10 * iM39516b2) + i13] * fArrM39515a2[(i13 * iM39516b3) + i11]);
                    }
                }
            }
            return c9203a;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9211i.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m39574i(C9203a x10) {
        if (C7754a.m33777c(C9211i.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            float[] fArrM39515a = x10.m39515a();
            int length = fArrM39515a.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (fArrM39515a[i10] < 0.0f) {
                    fArrM39515a[i10] = 0.0f;
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9211i.class);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m39575j(C9203a x10) {
        if (C7754a.m33777c(C9211i.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            int iM39516b = x10.m39516b(0);
            int iM39516b2 = x10.m39516b(1);
            float[] fArrM39515a = x10.m39515a();
            for (int i10 = 0; i10 < iM39516b; i10++) {
                int i11 = i10 * iM39516b2;
                int i12 = i11 + iM39516b2;
                float f10 = Float.MIN_VALUE;
                for (int i13 = i11; i13 < i12; i13++) {
                    float f11 = fArrM39515a[i13];
                    if (f11 > f10) {
                        f10 = f11;
                    }
                }
                float f12 = 0.0f;
                for (int i14 = i11; i14 < i12; i14++) {
                    float fExp = (float) Math.exp(fArrM39515a[i14] - f10);
                    fArrM39515a[i14] = fExp;
                    f12 += fExp;
                }
                while (i11 < i12) {
                    fArrM39515a[i11] = fArrM39515a[i11] / f12;
                    i11++;
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9211i.class);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final C9203a m39576k(C9203a x10) {
        if (C7754a.m33777c(C9211i.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            int iM39516b = x10.m39516b(0);
            int iM39516b2 = x10.m39516b(1);
            C9203a c9203a = new C9203a(new int[]{iM39516b2, iM39516b});
            float[] fArrM39515a = x10.m39515a();
            float[] fArrM39515a2 = c9203a.m39515a();
            for (int i10 = 0; i10 < iM39516b; i10++) {
                for (int i11 = 0; i11 < iM39516b2; i11++) {
                    fArrM39515a2[(i11 * iM39516b) + i10] = fArrM39515a[(i10 * iM39516b2) + i11];
                }
            }
            return c9203a;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9211i.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static final C9203a m39577l(C9203a x10) {
        if (C7754a.m33777c(C9211i.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            int iM39516b = x10.m39516b(0);
            int iM39516b2 = x10.m39516b(1);
            int iM39516b3 = x10.m39516b(2);
            C9203a c9203a = new C9203a(new int[]{iM39516b3, iM39516b2, iM39516b});
            float[] fArrM39515a = x10.m39515a();
            float[] fArrM39515a2 = c9203a.m39515a();
            for (int i10 = 0; i10 < iM39516b; i10++) {
                for (int i11 = 0; i11 < iM39516b2; i11++) {
                    for (int i12 = 0; i12 < iM39516b3; i12++) {
                        fArrM39515a2[(i12 * iM39516b * iM39516b2) + (i11 * iM39516b) + i10] = fArrM39515a[(i10 * iM39516b2 * iM39516b3) + (i11 * iM39516b3) + i12];
                    }
                }
            }
            return c9203a;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9211i.class);
            return null;
        }
    }
}
