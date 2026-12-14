package p215Ra;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.reflect.Array;
import p575ub.AbstractC9176g;

/* JADX INFO: renamed from: Ra.b */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC2227b {

    /* JADX INFO: renamed from: a */
    static final byte[][] f7455a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, UserVerificationMethods.USER_VERIFY_HANDPRINT, UserVerificationMethods.USER_VERIFY_HANDPRINT);

    /* JADX INFO: renamed from: b */
    static final byte[] f7456b = new byte[UserVerificationMethods.USER_VERIFY_HANDPRINT];

    static {
        long j10;
        int i10 = 1;
        long j11 = 72340172838076673L;
        while (true) {
            j10 = 506097522914230528L;
            if (i10 > 255) {
                break;
            }
            for (int i11 = 0; i11 < 256; i11 += 8) {
                AbstractC9176g.m39402i(m8548f(j11, j10), f7455a[i10], i11);
                j10 += 578721382704613384L;
            }
            j11 += 72340172838076673L;
            i10++;
        }
        for (int i12 = 0; i12 < 256; i12 += 8) {
            AbstractC9176g.m39402i(m8547e(j10), f7456b, i12);
            j10 += 578721382704613384L;
        }
    }

    /* JADX INFO: renamed from: a */
    public static short m8543a(short s10, short s11) {
        return (short) (s10 ^ s11);
    }

    /* JADX INFO: renamed from: b */
    private static long m8544b(long j10) {
        long j11 = 3689348814741910323L & j10;
        long j12 = j10 & (-3689348814741910324L);
        long j13 = (j11 << 2) ^ j12;
        long j14 = j12 >>> 2;
        return j14 ^ m8550h(j13 ^ j14);
    }

    /* JADX INFO: renamed from: c */
    private static long m8545c(long j10, long j11) {
        long jM8551i = m8551i(j10, j11);
        long j12 = 3689348814741910323L & jM8551i;
        return (m8551i(((j10 ^ (j10 << 2)) & (-3689348814741910324L)) ^ ((jM8551i & (-3689348814741910324L)) >>> 2), ((j11 ^ (j11 << 2)) & (-3689348814741910324L)) ^ 2459565876494606882L) ^ (j12 << 2)) ^ j12;
    }

    /* JADX INFO: renamed from: d */
    private static long m8546d(long j10) {
        long jM8552j = m8552j(j10);
        return jM8552j ^ (m8550h((-3689348814741910324L) & jM8552j) >>> 2);
    }

    /* JADX INFO: renamed from: e */
    private static long m8547e(long j10) {
        long jM8549g = m8549g(j10);
        long jM8549g2 = m8549g(jM8549g);
        long jM8548f = m8548f(m8548f(jM8549g2, jM8549g), m8549g(jM8549g2));
        return m8548f(jM8549g, m8549g(m8548f(m8549g(m8549g(m8549g(jM8548f))), jM8548f)));
    }

    /* JADX INFO: renamed from: f */
    private static long m8548f(long j10, long j11) {
        long jM8545c = m8545c(j10, j11);
        long j12 = 1085102592571150095L & jM8545c;
        return (m8545c(((j10 ^ (j10 << 4)) & (-1085102592571150096L)) ^ ((jM8545c & (-1085102592571150096L)) >>> 4), ((j11 ^ (j11 << 4)) & (-1085102592571150096L)) ^ 578721382704613384L) ^ (j12 << 4)) ^ j12;
    }

    /* JADX INFO: renamed from: g */
    private static long m8549g(long j10) {
        long jM8546d = m8546d(j10);
        return jM8546d ^ (m8544b((-1085102592571150096L) & jM8546d) >>> 4);
    }

    /* JADX INFO: renamed from: h */
    private static long m8550h(long j10) {
        long j11 = 6148914691236517205L & j10;
        long j12 = j10 & (-6148914691236517206L);
        return (j12 >>> 1) ^ ((j11 << 1) ^ j12);
    }

    /* JADX INFO: renamed from: i */
    private static long m8551i(long j10, long j11) {
        long j12 = (((j10 << 1) & j11) ^ ((j11 << 1) & j10)) & (-6148914691236517206L);
        long j13 = j10 & j11;
        return ((j13 & (-6148914691236517206L)) >>> 1) ^ (j13 ^ j12);
    }

    /* JADX INFO: renamed from: j */
    private static long m8552j(long j10) {
        return j10 ^ (((-6148914691236517206L) & j10) >>> 1);
    }

    /* JADX INFO: renamed from: k */
    public static short m8553k(short s10, short s11) {
        return (short) (f7455a[s10][s11] & 255);
    }
}
