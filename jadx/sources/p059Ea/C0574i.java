package p059Ea;

import p011Aa.AbstractC0088a;

/* JADX INFO: renamed from: Ea.i */
/* JADX INFO: loaded from: classes.dex */
final class C0574i extends AbstractC0576k {
    C0574i() {
    }

    @Override // p059Ea.AbstractC0576k
    /* JADX INFO: renamed from: a */
    protected short mo2336a(short s10) {
        short sMo2337b = mo2337b(m2339d(s10), s10);
        short sMo2337b2 = mo2337b(m2339d(m2339d(sMo2337b)), sMo2337b);
        return m2339d(mo2337b(m2339d(mo2337b(m2339d(m2339d(mo2337b(m2339d(m2339d(m2339d(m2339d(sMo2337b2)))), sMo2337b2))), sMo2337b)), s10));
    }

    @Override // p059Ea.AbstractC0576k
    /* JADX INFO: renamed from: b */
    protected short mo2337b(short s10, short s11) {
        int i10 = (s11 & 1) * s10;
        for (int i11 = 1; i11 < 12; i11++) {
            i10 ^= ((1 << i11) & s11) * s10;
        }
        return m2338c(i10);
    }

    /* JADX INFO: renamed from: c */
    protected short m2338c(int i10) {
        int i11 = (2093056 & i10) >>> 9;
        int i12 = (14680064 & i10) >>> 18;
        return (short) (((((i10 & 4095) ^ (i10 >>> 12)) ^ i11) ^ i12) ^ (i10 >>> 21));
    }

    /* JADX INFO: renamed from: d */
    protected short m2339d(short s10) {
        return m2338c(AbstractC0088a.m355a(s10));
    }
}
