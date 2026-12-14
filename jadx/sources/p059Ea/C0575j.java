package p059Ea;

import p011Aa.AbstractC0088a;

/* JADX INFO: renamed from: Ea.j */
/* JADX INFO: loaded from: classes.dex */
final class C0575j extends AbstractC0576k {
    C0575j() {
    }

    /* JADX INFO: renamed from: e */
    private short m2340e(short s10) {
        return m2344d(AbstractC0088a.m355a(m2344d(AbstractC0088a.m355a(s10))));
    }

    /* JADX INFO: renamed from: f */
    private short m2341f(short s10, short s11) {
        long j10 = s10;
        long j11 = s11;
        long j12 = (j11 << 18) * (64 & j10);
        long j13 = j10 ^ (j10 << 21);
        long j14 = ((j11 << 15) * (j13 & 8589934624L)) ^ (((((j12 ^ ((268435457 & j13) * j11)) ^ ((j11 << 3) * (536870914 & j13))) ^ ((j11 << 6) * (1073741828 & j13))) ^ ((j11 << 9) * (2147483656L & j13))) ^ ((j11 << 12) * (4294967312L & j13)));
        long j15 = 2305834213120671744L & j14;
        long j16 = j14 ^ ((j15 >>> 26) ^ (((j15 >>> 18) ^ (j15 >>> 20)) ^ (j15 >>> 24)));
        long j17 = 8796025913344L & j16;
        return m2344d(((int) (j16 ^ ((j17 >>> 26) ^ (((j17 >>> 18) ^ (j17 >>> 20)) ^ (j17 >>> 24))))) & 67108863);
    }

    /* JADX INFO: renamed from: g */
    private short m2342g(short s10, short s11) {
        long j10 = s10;
        long j11 = s11;
        long j12 = (j11 << 6) * (64 & j10);
        long j13 = j10 ^ (j10 << 7);
        long j14 = ((j11 << 5) * (j13 & 524320)) ^ (((((j12 ^ ((16385 & j13) * j11)) ^ ((j11 << 1) * (32770 & j13))) ^ ((j11 << 2) * (65540 & j13))) ^ ((j11 << 3) * (131080 & j13))) ^ ((j11 << 4) * (262160 & j13)));
        long j15 = 137371844608L & j14;
        return m2344d(((int) (j14 ^ ((j15 >>> 26) ^ (((j15 >>> 18) ^ (j15 >>> 20)) ^ (j15 >>> 24))))) & 67108863);
    }

    @Override // p059Ea.AbstractC0576k
    /* JADX INFO: renamed from: a */
    protected short mo2336a(short s10) {
        return m2343c(s10, (short) 1);
    }

    @Override // p059Ea.AbstractC0576k
    /* JADX INFO: renamed from: b */
    protected short mo2337b(short s10, short s11) {
        int i10 = (s11 & 1) * s10;
        for (int i11 = 1; i11 < 13; i11++) {
            i10 ^= ((1 << i11) & s11) * s10;
        }
        return m2344d(i10);
    }

    /* JADX INFO: renamed from: c */
    protected short m2343c(short s10, short s11) {
        short sM2342g = m2342g(s10, s10);
        short sM2341f = m2341f(sM2342g, sM2342g);
        return m2342g(m2341f(m2340e(m2341f(m2340e(sM2341f), sM2341f)), sM2341f), s11);
    }

    /* JADX INFO: renamed from: d */
    protected short m2344d(int i10) {
        int i11 = i10 & 8191;
        int i12 = i10 >>> 13;
        int i13 = ((i12 << 4) ^ (i12 << 3)) ^ (i12 << 1);
        int i14 = i13 >>> 13;
        return (short) ((((i11 ^ i12) ^ i14) ^ (i13 & 8191)) ^ (((i14 << 4) ^ (i14 << 3)) ^ (i14 << 1)));
    }
}
