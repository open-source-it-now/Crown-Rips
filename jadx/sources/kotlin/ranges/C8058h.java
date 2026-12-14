package kotlin.ranges;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: kotlin.ranges.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8058h extends C8057g {
    /* JADX INFO: renamed from: b */
    public static float m34707b(float f10, float f11) {
        return f10 < f11 ? f11 : f10;
    }

    /* JADX INFO: renamed from: c */
    public static int m34708c(int i10, int i11) {
        return i10 < i11 ? i11 : i10;
    }

    /* JADX INFO: renamed from: d */
    public static long m34709d(long j10, long j11) {
        return j10 < j11 ? j11 : j10;
    }

    /* JADX INFO: renamed from: e */
    public static double m34710e(double d10, double d11) {
        return d10 > d11 ? d11 : d10;
    }

    /* JADX INFO: renamed from: f */
    public static float m34711f(float f10, float f11) {
        return f10 > f11 ? f11 : f10;
    }

    /* JADX INFO: renamed from: g */
    public static int m34712g(int i10, int i11) {
        return i10 > i11 ? i11 : i10;
    }

    /* JADX INFO: renamed from: h */
    public static long m34713h(long j10, long j11) {
        return j10 > j11 ? j11 : j10;
    }

    /* JADX INFO: renamed from: i */
    public static double m34714i(double d10, double d11, double d12) {
        if (d11 <= d12) {
            if (d10 < d11) {
                return d11;
            }
            return d10 > d12 ? d12 : d10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d12 + " is less than minimum " + d11 + '.');
    }

    /* JADX INFO: renamed from: j */
    public static float m34715j(float f10, float f11, float f12) {
        if (f11 <= f12) {
            if (f10 < f11) {
                return f11;
            }
            return f10 > f12 ? f12 : f10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f12 + " is less than minimum " + f11 + '.');
    }

    /* JADX INFO: renamed from: k */
    public static int m34716k(int i10, int i11, int i12) {
        if (i11 <= i12) {
            if (i10 < i11) {
                return i11;
            }
            return i10 > i12 ? i12 : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i12 + " is less than minimum " + i11 + '.');
    }

    /* JADX INFO: renamed from: l */
    public static long m34717l(long j10, long j11, long j12) {
        if (j11 <= j12) {
            if (j10 < j11) {
                return j11;
            }
            return j10 > j12 ? j12 : j10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j12 + " is less than minimum " + j11 + '.');
    }

    /* JADX INFO: renamed from: m */
    public static C8053c m34718m(int i10, int i11) {
        return C8053c.f30768d.m34698a(i10, i11, -1);
    }

    /* JADX INFO: renamed from: n */
    public static C8053c m34719n(C8053c c8053c, int i10) {
        Intrinsics.checkNotNullParameter(c8053c, "<this>");
        C8057g.m34706a(i10 > 0, Integer.valueOf(i10));
        C8053c.a aVar = C8053c.f30768d;
        int iM34694a = c8053c.m34694a();
        int iM34695d = c8053c.m34695d();
        if (c8053c.m34696e() <= 0) {
            i10 = -i10;
        }
        return aVar.m34698a(iM34694a, iM34695d, i10);
    }

    /* JADX INFO: renamed from: o */
    public static C8054d m34720o(C8054d c8054d, long j10) {
        Intrinsics.checkNotNullParameter(c8054d, "<this>");
        C8057g.m34706a(j10 > 0, Long.valueOf(j10));
        C8054d.a aVar = C8054d.f30772d;
        long jM34699a = c8054d.m34699a();
        long jM34700d = c8054d.m34700d();
        if (c8054d.m34701e() <= 0) {
            j10 = -j10;
        }
        return aVar.m34703a(jM34699a, jM34700d, j10);
    }

    /* JADX INFO: renamed from: p */
    public static IntRange m34721p(int i10, int i11) {
        return i11 <= Integer.MIN_VALUE ? IntRange.INSTANCE.m34690a() : new IntRange(i10, i11 - 1);
    }

    /* JADX INFO: renamed from: q */
    public static C8055e m34722q(long j10, long j11) {
        return j11 <= Long.MIN_VALUE ? C8055e.f30776e.m34705a() : new C8055e(j10, j11 - 1);
    }
}
