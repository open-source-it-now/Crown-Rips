package p143La;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: renamed from: La.h */
/* JADX INFO: loaded from: classes.dex */
class C1443h {

    /* JADX INFO: renamed from: a */
    private final int f4696a;

    /* JADX INFO: renamed from: b */
    private int[] f4697b = new int[UserVerificationMethods.USER_VERIFY_HANDPRINT];

    /* JADX INFO: renamed from: c */
    private final C1436a f4698c;

    /* JADX INFO: renamed from: d */
    private final AbstractC1449n f4699d;

    public C1443h(C1436a c1436a) {
        this.f4698c = c1436a;
        AbstractC1449n abstractC1449nM5300a = c1436a.m5300a();
        this.f4699d = abstractC1449nM5300a;
        int i10 = abstractC1449nM5300a.f4703a;
        this.f4696a = (i10 + 767) / i10;
    }

    /* JADX INFO: renamed from: q */
    private static int m5320q(C1443h c1443h, int i10, int i11, byte[] bArr, int i12, int i13) {
        int i14 = 0;
        int i15 = 0;
        while (i14 < i11 && i15 < i12) {
            byte b10 = bArr[i15];
            int i16 = b10 & 15;
            i15++;
            int i17 = (b10 & 255) >> 4;
            if (i13 == 2) {
                if (i16 < 15) {
                    c1443h.m5338s(i10 + i14, 2 - (i16 - (((i16 * 205) >> 10) * 5)));
                    i14++;
                }
                if (i17 < 15 && i14 < i11) {
                    c1443h.m5338s(i10 + i14, 2 - (i17 - (((i17 * 205) >> 10) * 5)));
                    i14++;
                }
            } else if (i13 == 4) {
                if (i16 < 9) {
                    c1443h.m5338s(i10 + i14, 4 - i16);
                    i14++;
                }
                if (i17 < 9 && i14 < i11) {
                    c1443h.m5338s(i10 + i14, 4 - i17);
                    i14++;
                }
            }
        }
        return i14;
    }

    /* JADX INFO: renamed from: r */
    private static int m5321r(C1443h c1443h, int i10, int i11, byte[] bArr, int i12) {
        int i13 = 0;
        int i14 = 0;
        while (i13 < i11 && i14 + 3 <= i12) {
            int i15 = i14 + 2;
            int i16 = ((bArr[i14 + 1] & 255) << 8) | (bArr[i14] & 255);
            i14 += 3;
            int i17 = (i16 | ((bArr[i15] & 255) << 16)) & 8388607;
            if (i17 < 8380417) {
                c1443h.m5338s(i10 + i13, i17);
                i13++;
            }
        }
        return i13;
    }

    /* JADX INFO: renamed from: a */
    public void m5322a(C1443h c1443h) {
        for (int i10 = 0; i10 < 256; i10++) {
            m5338s(i10, m5325d(i10) + c1443h.m5325d(i10));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m5323b() {
        for (int i10 = 0; i10 < 256; i10++) {
            m5338s(i10, AbstractC1447l.m5356a(m5325d(i10)));
        }
    }

    /* JADX INFO: renamed from: c */
    void m5324c(C1443h c1443h) {
        System.arraycopy(this.f4697b, 0, c1443h.f4697b, 0, UserVerificationMethods.USER_VERIFY_HANDPRINT);
    }

    /* JADX INFO: renamed from: d */
    public int m5325d(int i10) {
        return this.f4697b[i10];
    }

    /* JADX INFO: renamed from: e */
    public int[] m5326e() {
        return this.f4697b;
    }

    /* JADX INFO: renamed from: f */
    public void m5327f() {
        m5339t(AbstractC1441f.m5315a(m5326e()));
    }

    /* JADX INFO: renamed from: g */
    public void m5328g(C1445j c1445j, C1445j c1445j2) {
        C1443h c1443h = new C1443h(this.f4698c);
        m5329h(c1445j.m5350b(0), c1445j2.m5350b(0));
        for (int i10 = 1; i10 < this.f4698c.m5306g(); i10++) {
            c1443h.m5329h(c1445j.m5350b(i10), c1445j2.m5350b(i10));
            m5322a(c1443h);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m5329h(C1443h c1443h, C1443h c1443h2) {
        for (int i10 = 0; i10 < 256; i10++) {
            m5338s(i10, AbstractC1447l.m5357b(((long) c1443h.m5325d(i10)) * ((long) c1443h2.m5325d(i10))));
        }
    }

    /* JADX INFO: renamed from: i */
    public byte[] m5330i(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[8];
        if (this.f4698c.m5304e() == 2) {
            for (int i11 = 0; i11 < 32; i11++) {
                int i12 = i11 * 8;
                bArr2[0] = (byte) (this.f4698c.m5304e() - m5325d(i12));
                bArr2[1] = (byte) (this.f4698c.m5304e() - m5325d(i12 + 1));
                bArr2[2] = (byte) (this.f4698c.m5304e() - m5325d(i12 + 2));
                bArr2[3] = (byte) (this.f4698c.m5304e() - m5325d(i12 + 3));
                bArr2[4] = (byte) (this.f4698c.m5304e() - m5325d(i12 + 4));
                bArr2[5] = (byte) (this.f4698c.m5304e() - m5325d(i12 + 5));
                bArr2[6] = (byte) (this.f4698c.m5304e() - m5325d(i12 + 6));
                bArr2[7] = (byte) (this.f4698c.m5304e() - m5325d(i12 + 7));
                int i13 = (i11 * 3) + i10;
                bArr[i13] = (byte) (bArr2[0] | (bArr2[1] << 3) | (bArr2[2] << 6));
                bArr[i13 + 1] = (byte) ((bArr2[3] << 1) | (bArr2[2] >> 2) | (bArr2[4] << 4) | (bArr2[5] << 7));
                bArr[i13 + 2] = (byte) ((bArr2[5] >> 1) | (bArr2[6] << 2) | (bArr2[7] << 5));
            }
        } else {
            if (this.f4698c.m5304e() != 4) {
                throw new RuntimeException("Eta needs to be 2 or 4!");
            }
            for (int i14 = 0; i14 < 128; i14++) {
                int i15 = i14 * 2;
                bArr2[0] = (byte) (this.f4698c.m5304e() - m5325d(i15));
                byte bM5304e = (byte) (this.f4698c.m5304e() - m5325d(i15 + 1));
                bArr2[1] = bM5304e;
                bArr[i10 + i14] = (byte) ((bM5304e << 4) | bArr2[0]);
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: j */
    public void m5331j(byte[] bArr, int i10) {
        int iM5304e = this.f4698c.m5304e();
        int i11 = 0;
        if (this.f4698c.m5304e() != 2) {
            if (this.f4698c.m5304e() == 4) {
                while (i11 < 128) {
                    int i12 = i11 * 2;
                    int i13 = i10 + i11;
                    m5338s(i12, bArr[i13] & 15);
                    int i14 = i12 + 1;
                    m5338s(i14, (bArr[i13] & 255) >> 4);
                    m5338s(i12, iM5304e - m5325d(i12));
                    m5338s(i14, iM5304e - m5325d(i14));
                    i11++;
                }
                return;
            }
            return;
        }
        while (i11 < 32) {
            int i15 = (i11 * 3) + i10;
            int i16 = i11 * 8;
            m5338s(i16, bArr[i15] & 7);
            int i17 = i16 + 1;
            m5338s(i17, ((bArr[i15] & 255) >> 3) & 7);
            int i18 = i16 + 2;
            int i19 = i15 + 1;
            m5338s(i18, ((bArr[i15] & 255) >> 6) | (((bArr[i19] & 255) << 2) & 7));
            int i20 = i16 + 3;
            m5338s(i20, ((bArr[i19] & 255) >> 1) & 7);
            int i21 = i16 + 4;
            m5338s(i21, ((bArr[i19] & 255) >> 4) & 7);
            int i22 = i16 + 5;
            int i23 = i15 + 2;
            m5338s(i22, ((bArr[i19] & 255) >> 7) | (((bArr[i23] & 255) << 1) & 7));
            int i24 = i16 + 6;
            m5338s(i24, ((bArr[i23] & 255) >> 2) & 7);
            int i25 = i16 + 7;
            m5338s(i25, ((bArr[i23] & 255) >> 5) & 7);
            m5338s(i16, iM5304e - m5325d(i16));
            m5338s(i17, iM5304e - m5325d(i17));
            m5338s(i18, iM5304e - m5325d(i18));
            m5338s(i20, iM5304e - m5325d(i20));
            m5338s(i21, iM5304e - m5325d(i21));
            m5338s(i22, iM5304e - m5325d(i22));
            m5338s(i24, iM5304e - m5325d(i24));
            m5338s(i25, iM5304e - m5325d(i25));
            i11++;
        }
    }

    /* JADX INFO: renamed from: k */
    public void m5332k() {
        m5339t(AbstractC1441f.m5316b(this.f4697b));
    }

    /* JADX INFO: renamed from: l */
    public byte[] m5333l(byte[] bArr, int i10) {
        for (int i11 = 0; i11 < 32; i11++) {
            int i12 = i11 * 8;
            int[] iArr = {4096 - m5325d(i12), 4096 - m5325d(i12 + 1), 4096 - m5325d(i12 + 2), 4096 - m5325d(i12 + 3), 4096 - m5325d(i12 + 4), 4096 - m5325d(i12 + 5), 4096 - m5325d(i12 + 6), 4096 - m5325d(i12 + 7)};
            int i13 = (i11 * 13) + i10;
            int i14 = iArr[0];
            bArr[i13] = (byte) i14;
            int i15 = i13 + 1;
            byte b10 = (byte) (i14 >> 8);
            bArr[i15] = b10;
            int i16 = iArr[1];
            bArr[i15] = (byte) (b10 | ((byte) (i16 << 5)));
            bArr[i13 + 2] = (byte) (i16 >> 3);
            int i17 = i13 + 3;
            byte b11 = (byte) (i16 >> 11);
            bArr[i17] = b11;
            int i18 = iArr[2];
            bArr[i17] = (byte) (b11 | ((byte) (i18 << 2)));
            int i19 = i13 + 4;
            byte b12 = (byte) (i18 >> 6);
            bArr[i19] = b12;
            int i20 = iArr[3];
            bArr[i19] = (byte) (b12 | ((byte) (i20 << 7)));
            bArr[i13 + 5] = (byte) (i20 >> 1);
            int i21 = i13 + 6;
            byte b13 = (byte) (i20 >> 9);
            bArr[i21] = b13;
            int i22 = iArr[4];
            bArr[i21] = (byte) (b13 | ((byte) (i22 << 4)));
            bArr[i13 + 7] = (byte) (i22 >> 4);
            int i23 = i13 + 8;
            byte b14 = (byte) (i22 >> 12);
            bArr[i23] = b14;
            int i24 = iArr[5];
            bArr[i23] = (byte) (b14 | ((byte) (i24 << 1)));
            int i25 = i13 + 9;
            byte b15 = (byte) (i24 >> 7);
            bArr[i25] = b15;
            int i26 = iArr[6];
            bArr[i25] = (byte) (b15 | ((byte) (i26 << 6)));
            bArr[i13 + 10] = (byte) (i26 >> 2);
            int i27 = i13 + 11;
            byte b16 = (byte) (i26 >> 10);
            bArr[i27] = b16;
            int i28 = iArr[7];
            bArr[i27] = (byte) (((byte) (i28 << 3)) | b16);
            bArr[i13 + 12] = (byte) (i28 >> 5);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: m */
    public void m5334m(byte[] bArr, int i10) {
        for (int i11 = 0; i11 < 32; i11++) {
            int i12 = (i11 * 13) + i10;
            int i13 = i11 * 8;
            int i14 = i12 + 1;
            m5338s(i13, ((bArr[i12] & 255) | ((bArr[i14] & 255) << 8)) & 8191);
            int i15 = i13 + 1;
            int i16 = i12 + 3;
            m5338s(i15, (((bArr[i14] & 255) >> 5) | ((bArr[i12 + 2] & 255) << 3) | ((bArr[i16] & 255) << 11)) & 8191);
            int i17 = i13 + 2;
            int i18 = i12 + 4;
            m5338s(i17, (((bArr[i16] & 255) >> 2) | ((bArr[i18] & 255) << 6)) & 8191);
            int i19 = i13 + 3;
            int i20 = i12 + 6;
            m5338s(i19, (((bArr[i18] & 255) >> 7) | ((bArr[i12 + 5] & 255) << 1) | ((bArr[i20] & 255) << 9)) & 8191);
            int i21 = i13 + 4;
            int i22 = i12 + 8;
            m5338s(i21, (((bArr[i20] & 255) >> 4) | ((bArr[i12 + 7] & 255) << 4) | ((bArr[i22] & 255) << 12)) & 8191);
            int i23 = i13 + 5;
            int i24 = i12 + 9;
            m5338s(i23, (((bArr[i22] & 255) >> 1) | ((bArr[i24] & 255) << 7)) & 8191);
            int i25 = i13 + 6;
            int i26 = i12 + 11;
            m5338s(i25, (((bArr[i24] & 255) >> 6) | ((bArr[i12 + 10] & 255) << 2) | ((bArr[i26] & 255) << 10)) & 8191);
            int i27 = i13 + 7;
            m5338s(i27, (((bArr[i12 + 12] & 255) << 5) | ((bArr[i26] & 255) >> 3)) & 8191);
            m5338s(i13, 4096 - m5325d(i13));
            m5338s(i15, 4096 - m5325d(i15));
            m5338s(i17, 4096 - m5325d(i17));
            m5338s(i19, 4096 - m5325d(i19));
            m5338s(i21, 4096 - m5325d(i21));
            m5338s(i23, 4096 - m5325d(i23));
            m5338s(i25, 4096 - m5325d(i25));
            m5338s(i27, 4096 - m5325d(i27));
        }
    }

    /* JADX INFO: renamed from: n */
    public byte[] m5335n() {
        byte[] bArr = new byte[320];
        for (int i10 = 0; i10 < 64; i10++) {
            int i11 = i10 * 5;
            int[] iArr = this.f4697b;
            int i12 = i10 * 4;
            int i13 = iArr[i12];
            bArr[i11] = (byte) i13;
            int i14 = iArr[i12 + 1];
            bArr[i11 + 1] = (byte) ((i13 >> 8) | (i14 << 2));
            int i15 = i14 >> 6;
            int i16 = iArr[i12 + 2];
            bArr[i11 + 2] = (byte) (i15 | (i16 << 4));
            int i17 = iArr[i12 + 3];
            bArr[i11 + 3] = (byte) ((i17 << 6) | (i16 >> 4));
            bArr[i11 + 4] = (byte) (i17 >> 2);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: o */
    public void m5336o(C1443h c1443h) {
        for (int i10 = 0; i10 < 256; i10++) {
            int[] iArrM5359a = AbstractC1448m.m5359a(m5325d(i10));
            m5338s(i10, iArrM5359a[0]);
            c1443h.m5338s(i10, iArrM5359a[1]);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m5337p() {
        for (int i10 = 0; i10 < 256; i10++) {
            m5338s(i10, AbstractC1447l.m5358c(m5325d(i10)));
        }
    }

    /* JADX INFO: renamed from: s */
    public void m5338s(int i10, int i11) {
        this.f4697b[i10] = i11;
    }

    /* JADX INFO: renamed from: t */
    public void m5339t(int[] iArr) {
        this.f4697b = iArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        int i10 = 0;
        while (true) {
            int[] iArr = this.f4697b;
            if (i10 >= iArr.length) {
                stringBuffer.append("]");
                return stringBuffer.toString();
            }
            stringBuffer.append(iArr[i10]);
            if (i10 != this.f4697b.length - 1) {
                stringBuffer.append(", ");
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: u */
    public void m5340u(byte[] bArr, short s10) {
        int i10 = this.f4696a;
        AbstractC1449n abstractC1449n = this.f4699d;
        int i11 = i10 * abstractC1449n.f4703a;
        byte[] bArr2 = new byte[i11 + 2];
        abstractC1449n.mo5360a(bArr, s10);
        this.f4699d.mo5361b(bArr2, 0, i11);
        int iM5321r = m5321r(this, 0, UserVerificationMethods.USER_VERIFY_HANDPRINT, bArr2, i11);
        while (iM5321r < 256) {
            int i12 = i11 % 3;
            for (int i13 = 0; i13 < i12; i13++) {
                bArr2[i13] = bArr2[(i11 - i12) + i13];
            }
            AbstractC1449n abstractC1449n2 = this.f4699d;
            abstractC1449n2.mo5361b(bArr2, i12, abstractC1449n2.f4703a);
            i11 = this.f4699d.f4703a + i12;
            iM5321r += m5321r(this, iM5321r, 256 - iM5321r, bArr2, i11);
        }
    }

    /* JADX INFO: renamed from: v */
    public void m5341v(byte[] bArr, short s10) {
        int i10;
        int i11;
        int iM5304e = this.f4698c.m5304e();
        if (this.f4698c.m5304e() == 2) {
            i10 = this.f4699d.f4704b;
            i11 = i10 + 135;
        } else {
            if (this.f4698c.m5304e() != 4) {
                throw new RuntimeException("Wrong Dilithium Eta!");
            }
            i10 = this.f4699d.f4704b;
            i11 = i10 + 226;
        }
        int i12 = i11 / i10;
        AbstractC1449n abstractC1449n = this.f4699d;
        int i13 = i12 * abstractC1449n.f4704b;
        byte[] bArr2 = new byte[i13];
        abstractC1449n.mo5362c(bArr, s10);
        this.f4699d.mo5363d(bArr2, 0, i13);
        int iM5320q = m5320q(this, 0, UserVerificationMethods.USER_VERIFY_HANDPRINT, bArr2, i13, iM5304e);
        while (iM5320q < 256) {
            AbstractC1449n abstractC1449n2 = this.f4699d;
            abstractC1449n2.mo5363d(bArr2, 0, abstractC1449n2.f4704b);
            iM5320q += m5320q(this, iM5320q, 256 - iM5320q, bArr2, this.f4699d.f4704b, iM5304e);
        }
    }
}
