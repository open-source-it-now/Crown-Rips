package io.sentry.util;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: io.sentry.util.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7709z implements Serializable {

    /* JADX INFO: renamed from: c */
    static final AtomicLong f29858c = new AtomicLong(System.nanoTime());
    private static final long serialVersionUID = -4257915988930727506L;

    /* JADX INFO: renamed from: a */
    private long f29859a;

    /* JADX INFO: renamed from: b */
    private long f29860b;

    public C7709z() {
        this(m33464a(), m33464a());
    }

    /* JADX INFO: renamed from: a */
    private static long m33464a() {
        AtomicLong atomicLong;
        long j10;
        long j11;
        do {
            atomicLong = f29858c;
            j10 = atomicLong.get();
            long j12 = (j10 >> 12) ^ j10;
            long j13 = j12 ^ (j12 << 25);
            j11 = (j13 ^ (j13 >> 27)) * 2685821657736338717L;
        } while (!atomicLong.compareAndSet(j10, j11));
        return j11;
    }

    /* JADX INFO: renamed from: b */
    public void m33465b(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            long j10 = (this.f29859a * 6364136223846793005L) + this.f29860b;
            this.f29859a = j10;
            bArr[i10] = (byte) ((((j10 >>> 22) ^ j10) >>> ((int) ((j10 >>> 61) + 22))) >>> 24);
        }
    }

    /* JADX INFO: renamed from: c */
    public double m33466c() {
        long j10 = this.f29859a * 6364136223846793005L;
        long j11 = this.f29860b;
        long j12 = j10 + j11;
        long j13 = (((j12 >>> 22) ^ j12) >>> ((int) ((j12 >>> 61) + 22))) & 4294967295L;
        long j14 = (j12 * 6364136223846793005L) + j11;
        this.f29859a = j14;
        return (((j13 >>> 6) << 27) + (((((j14 >>> 22) ^ j14) >>> ((int) ((j14 >>> 61) + 22))) & 4294967295L) >>> 5)) / 9.007199254740992E15d;
    }

    /* JADX INFO: renamed from: d */
    public void m33467d(long j10, long j11) {
        long j12 = (j11 << 1) | 1;
        this.f29860b = j12;
        this.f29859a = j12 + j10;
    }

    public C7709z(long j10, long j11) {
        m33467d(j10, j11);
    }
}
