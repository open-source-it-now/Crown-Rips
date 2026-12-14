package p155Ma;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: renamed from: Ma.i */
/* JADX INFO: loaded from: classes.dex */
class C1579i {

    /* JADX INFO: renamed from: b */
    private C1572b f5311b;

    /* JADX INFO: renamed from: c */
    private int f5312c;

    /* JADX INFO: renamed from: d */
    private int f5313d;

    /* JADX INFO: renamed from: f */
    private AbstractC1582l f5315f;

    /* JADX INFO: renamed from: a */
    private short[] f5310a = new short[UserVerificationMethods.USER_VERIFY_HANDPRINT];

    /* JADX INFO: renamed from: e */
    private int f5314e = C1572b.m5908c();

    public C1579i(C1572b c1572b) {
        this.f5311b = c1572b;
        this.f5312c = c1572b.m5915h();
        this.f5313d = c1572b.m5910b();
        this.f5315f = c1572b.m5919l();
    }

    /* JADX INFO: renamed from: b */
    public static void m5936b(C1579i c1579i, C1579i c1579i2, C1579i c1579i3) {
        for (int i10 = 0; i10 < 64; i10++) {
            int i11 = i10 * 4;
            short sM5940e = c1579i2.m5940e(i11);
            int i12 = i11 + 1;
            short sM5940e2 = c1579i2.m5940e(i12);
            short sM5940e3 = c1579i3.m5940e(i11);
            short sM5940e4 = c1579i3.m5940e(i12);
            short[] sArr = AbstractC1578h.f5308a;
            int i13 = i10 + 64;
            AbstractC1578h.m5933a(c1579i, i11, sM5940e, sM5940e2, sM5940e3, sM5940e4, sArr[i13]);
            int i14 = i11 + 2;
            int i15 = i11 + 3;
            AbstractC1578h.m5933a(c1579i, i14, c1579i2.m5940e(i14), c1579i2.m5940e(i15), c1579i3.m5940e(i14), c1579i3.m5940e(i15), (short) (sArr[i13] * (-1)));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m5937a(C1579i c1579i) {
        for (int i10 = 0; i10 < 256; i10++) {
            m5945j(i10, (short) (m5940e(i10) + c1579i.m5940e(i10)));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m5938c() {
        for (int i10 = 0; i10 < 256; i10++) {
            m5945j(i10, AbstractC1581k.m5955b(m5940e(i10)));
        }
    }

    /* JADX INFO: renamed from: d */
    public void m5939d() {
        for (int i10 = 0; i10 < 256; i10++) {
            m5945j(i10, AbstractC1581k.m5956c(m5940e(i10) * 1353));
        }
    }

    /* JADX INFO: renamed from: e */
    public short m5940e(int i10) {
        return this.f5310a[i10];
    }

    /* JADX INFO: renamed from: f */
    public short[] m5941f() {
        return this.f5310a;
    }

    /* JADX INFO: renamed from: g */
    public void m5942g(byte[] bArr, byte b10) {
        byte[] bArr2 = new byte[(this.f5313d * UserVerificationMethods.USER_VERIFY_HANDPRINT) / 4];
        this.f5315f.mo5959c(bArr2, bArr, b10);
        AbstractC1571a.m5907c(this, bArr2, this.f5313d);
    }

    /* JADX INFO: renamed from: h */
    public void m5943h() {
        m5946k(AbstractC1578h.m5935c(m5941f()));
        m5944i();
    }

    /* JADX INFO: renamed from: i */
    public void m5944i() {
        for (int i10 = 0; i10 < 256; i10++) {
            m5945j(i10, AbstractC1581k.m5954a(m5940e(i10)));
        }
    }

    /* JADX INFO: renamed from: j */
    public void m5945j(int i10, short s10) {
        this.f5310a[i10] = s10;
    }

    /* JADX INFO: renamed from: k */
    public void m5946k(short[] sArr) {
        this.f5310a = sArr;
    }

    /* JADX INFO: renamed from: l */
    public byte[] m5947l() {
        byte[] bArr = new byte[384];
        m5938c();
        for (int i10 = 0; i10 < 128; i10++) {
            int i11 = i10 * 2;
            short sM5940e = m5940e(i11);
            short sM5940e2 = m5940e(i11 + 1);
            int i12 = i10 * 3;
            bArr[i12] = (byte) sM5940e;
            bArr[i12 + 1] = (byte) ((sM5940e >> 8) | (sM5940e2 << 4));
            bArr[i12 + 2] = (byte) (sM5940e2 >> 4);
        }
        return bArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        int i10 = 0;
        while (true) {
            short[] sArr = this.f5310a;
            if (i10 >= sArr.length) {
                stringBuffer.append("]");
                return stringBuffer.toString();
            }
            stringBuffer.append((int) sArr[i10]);
            if (i10 != this.f5310a.length - 1) {
                stringBuffer.append(", ");
            }
            i10++;
        }
    }
}
