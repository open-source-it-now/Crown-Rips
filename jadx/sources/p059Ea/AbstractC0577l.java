package p059Ea;

import p575ub.AbstractC9176g;

/* JADX INFO: renamed from: Ea.l */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0577l {
    /* JADX INFO: renamed from: a */
    static short m2345a(short s10, int i10) {
        short s11 = (short) (((s10 & 65280) >> 8) | ((s10 & 255) << 8));
        short s12 = (short) (((s11 & 61680) >> 4) | ((s11 & 3855) << 4));
        short s13 = (short) (((s12 & 52428) >> 2) | ((s12 & 13107) << 2));
        short s14 = (short) (((s13 & 43690) >> 1) | ((s13 & 21845) << 1));
        return (short) (i10 == 12 ? s14 >> 4 : s14 >> 3);
    }

    /* JADX INFO: renamed from: b */
    static int m2346b(byte[] bArr, int i10) {
        return AbstractC9176g.m39398e(bArr, i10);
    }

    /* JADX INFO: renamed from: c */
    static long m2347c(byte[] bArr, int i10) {
        return AbstractC9176g.m39399f(bArr, i10);
    }

    /* JADX INFO: renamed from: d */
    static short m2348d(byte[] bArr, int i10, int i11) {
        return (short) (AbstractC9176g.m39400g(bArr, i10) & i11);
    }

    /* JADX INFO: renamed from: e */
    static void m2349e(byte[] bArr, int i10, long j10) {
        bArr[i10] = (byte) (j10 & 255);
        bArr[i10 + 1] = (byte) ((j10 >> 8) & 255);
        bArr[i10 + 2] = (byte) ((j10 >> 16) & 255);
        bArr[i10 + 3] = (byte) ((j10 >> 24) & 255);
        bArr[i10 + 4] = (byte) ((j10 >> 32) & 255);
        bArr[i10 + 5] = (byte) ((j10 >> 40) & 255);
        bArr[i10 + 6] = (byte) ((j10 >> 48) & 255);
        bArr[i10 + 7] = (byte) ((j10 >> 56) & 255);
    }
}
