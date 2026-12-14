package p155Ma;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Ma.c */
/* JADX INFO: loaded from: classes.dex */
class C1573c {

    /* JADX INFO: renamed from: a */
    private C1572b f5283a;

    /* JADX INFO: renamed from: b */
    private int f5284b;

    /* JADX INFO: renamed from: c */
    private int f5285c;

    /* JADX INFO: renamed from: d */
    private int f5286d;

    /* JADX INFO: renamed from: e */
    private int f5287e;

    /* JADX INFO: renamed from: f */
    private int f5288f;

    /* JADX INFO: renamed from: g */
    private int f5289g;

    /* JADX INFO: renamed from: h */
    private AbstractC1582l f5290h;

    /* JADX INFO: renamed from: i */
    public final int f5291i;

    public C1573c(C1572b c1572b) {
        this.f5283a = c1572b;
        this.f5284b = c1572b.m5914g();
        this.f5285c = c1572b.m5918k();
        this.f5286d = c1572b.m5916i();
        this.f5287e = c1572b.m5911d();
        this.f5288f = c1572b.m5917j();
        this.f5289g = c1572b.m5915h();
        AbstractC1582l abstractC1582lM5919l = c1572b.m5919l();
        this.f5290h = abstractC1582lM5919l;
        int i10 = abstractC1582lM5919l.f5320a;
        this.f5291i = (i10 + 472) / i10;
    }

    /* JADX INFO: renamed from: e */
    private static int m5920e(C1579i c1579i, int i10, int i11, byte[] bArr, int i12) {
        int i13 = 0;
        int i14 = 0;
        while (i13 < i11) {
            int i15 = i14 + 3;
            if (i15 > i12) {
                break;
            }
            short s10 = (short) (bArr[i14] & 255);
            byte b10 = bArr[i14 + 1];
            short s11 = (short) ((s10 | (((short) (b10 & 255)) << 8)) & 4095);
            short s12 = (short) (((((short) (bArr[i14 + 2] & 255)) << 4) | (((short) (b10 & 255)) >> 4)) & 4095);
            if (s11 < 3329) {
                c1579i.m5945j(i10 + i13, s11);
                i13++;
            }
            if (i13 < i11 && s12 < 3329) {
                c1579i.m5945j(i10 + i13, s12);
                i13++;
            }
            i14 = i15;
        }
        return i13;
    }

    /* JADX INFO: renamed from: a */
    byte[][] m5921a(byte[] bArr) {
        C1580j c1580j = new C1580j(this.f5283a);
        C1580j c1580j2 = new C1580j(this.f5283a);
        C1580j c1580j3 = new C1580j(this.f5283a);
        byte[] bArr2 = new byte[64];
        this.f5290h.mo5957a(bArr2, AbstractC9170a.m39367a(bArr, (byte) this.f5284b));
        byte[] bArr3 = new byte[32];
        byte[] bArr4 = new byte[32];
        System.arraycopy(bArr2, 0, bArr3, 0, 32);
        System.arraycopy(bArr2, 32, bArr4, 0, 32);
        C1580j[] c1580jArr = new C1580j[this.f5284b];
        for (int i10 = 0; i10 < this.f5284b; i10++) {
            c1580jArr[i10] = new C1580j(this.f5283a);
        }
        m5922b(c1580jArr, bArr3, false);
        byte b10 = 0;
        for (int i11 = 0; i11 < this.f5284b; i11++) {
            c1580j.m5950b(i11).m5942g(bArr4, b10);
            b10 = (byte) (b10 + 1);
        }
        for (int i12 = 0; i12 < this.f5284b; i12++) {
            c1580j3.m5950b(i12).m5942g(bArr4, b10);
            b10 = (byte) (b10 + 1);
        }
        c1580j.m5951d();
        c1580j3.m5951d();
        for (int i13 = 0; i13 < this.f5284b; i13++) {
            C1580j.m5948c(c1580j2.m5950b(i13), c1580jArr[i13], c1580j, this.f5283a);
            c1580j2.m5950b(i13).m5939d();
        }
        c1580j2.m5949a(c1580j3);
        c1580j2.m5952e();
        return new byte[][]{m5923c(c1580j2, bArr3), m5924d(c1580j)};
    }

    /* JADX INFO: renamed from: b */
    public void m5922b(C1580j[] c1580jArr, byte[] bArr, boolean z10) {
        byte b10;
        byte b11;
        byte[] bArr2 = new byte[(this.f5291i * this.f5290h.f5320a) + 2];
        for (int i10 = 0; i10 < this.f5284b; i10++) {
            for (int i11 = 0; i11 < this.f5284b; i11++) {
                AbstractC1582l abstractC1582l = this.f5290h;
                if (z10) {
                    b10 = (byte) i10;
                    b11 = (byte) i11;
                } else {
                    b10 = (byte) i11;
                    b11 = (byte) i10;
                }
                abstractC1582l.mo5960d(bArr, b10, b11);
                AbstractC1582l abstractC1582l2 = this.f5290h;
                abstractC1582l2.mo5961e(bArr2, 0, abstractC1582l2.f5320a * this.f5291i);
                int i12 = this.f5291i * this.f5290h.f5320a;
                int iM5920e = m5920e(c1580jArr[i10].m5950b(i11), 0, UserVerificationMethods.USER_VERIFY_HANDPRINT, bArr2, i12);
                while (iM5920e < 256) {
                    int i13 = i12 % 3;
                    for (int i14 = 0; i14 < i13; i14++) {
                        bArr2[i14] = bArr2[(i12 - i13) + i14];
                    }
                    AbstractC1582l abstractC1582l3 = this.f5290h;
                    abstractC1582l3.mo5961e(bArr2, i13, abstractC1582l3.f5320a * 2);
                    i12 = this.f5290h.f5320a + i13;
                    iM5920e += m5920e(c1580jArr[i10].m5950b(i11), iM5920e, 256 - iM5920e, bArr2, i12);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public byte[] m5923c(C1580j c1580j, byte[] bArr) {
        byte[] bArr2 = new byte[this.f5285c];
        System.arraycopy(c1580j.m5953f(), 0, bArr2, 0, this.f5286d);
        System.arraycopy(bArr, 0, bArr2, this.f5286d, 32);
        return bArr2;
    }

    /* JADX INFO: renamed from: d */
    public byte[] m5924d(C1580j c1580j) {
        return c1580j.m5953f();
    }
}
