package p387fa;

import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9177h;

/* JADX INFO: renamed from: fa.A */
/* JADX INFO: loaded from: classes3.dex */
public class C6531A extends AbstractC6621y {

    /* JADX INFO: renamed from: c */
    static final AbstractC6553L f25731c = new a(C6531A.class, 13);

    /* JADX INFO: renamed from: d */
    private static final ConcurrentMap f25732d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    private final byte[] f25733a;

    /* JADX INFO: renamed from: b */
    private String f25734b;

    /* JADX INFO: renamed from: fa.A$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: d */
        AbstractC6621y mo28809d(C6600n0 c6600n0) {
            return C6531A.m28803y(c6600n0.m28992z(), false);
        }
    }

    private C6531A(byte[] bArr, String str) {
        this.f25733a = bArr;
        this.f25734b = str;
    }

    /* JADX INFO: renamed from: A */
    static boolean m28795A(byte[] bArr) {
        if (AbstractC9177h.m39407b("org.bouncycastle.asn1.allow_wrong_oid_enc")) {
            return true;
        }
        if (bArr.length < 1) {
            return false;
        }
        boolean z10 = true;
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (z10 && (bArr[i10] & 255) == 128) {
                return false;
            }
            z10 = (bArr[i10] & 128) == 0;
        }
        return z10;
    }

    /* JADX INFO: renamed from: C */
    static boolean m28796C(String str, int i10) {
        int length = str.length();
        int i11 = 0;
        while (true) {
            int i12 = length - 1;
            if (i12 < i10) {
                return i11 != 0 && (i11 <= 1 || str.charAt(length) != '0');
            }
            char cCharAt = str.charAt(i12);
            if (cCharAt == '.') {
                if (i11 == 0 || (i11 > 1 && str.charAt(length) == '0')) {
                    return false;
                }
                i11 = 0;
            } else {
                if ('0' > cCharAt || cCharAt > '9') {
                    return false;
                }
                i11++;
            }
            length = i12;
        }
    }

    /* JADX INFO: renamed from: D */
    static String m28797D(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        BigInteger bigIntegerShiftLeft = null;
        long j10 = 0;
        for (int i10 = 0; i10 != bArr.length; i10++) {
            byte b10 = bArr[i10];
            if (j10 <= 72057594037927808L) {
                long j11 = j10 + ((long) (b10 & 127));
                if ((b10 & 128) == 0) {
                    if (z10) {
                        z10 = false;
                    } else {
                        sb2.append('.');
                    }
                    sb2.append(j11);
                    j10 = 0;
                } else {
                    j10 = j11 << 7;
                }
            } else {
                if (bigIntegerShiftLeft == null) {
                    bigIntegerShiftLeft = BigInteger.valueOf(j10);
                }
                BigInteger bigIntegerOr = bigIntegerShiftLeft.or(BigInteger.valueOf(b10 & 127));
                if ((b10 & 128) == 0) {
                    if (z10) {
                        z10 = false;
                    } else {
                        sb2.append('.');
                    }
                    sb2.append(bigIntegerOr);
                    bigIntegerShiftLeft = null;
                    j10 = 0;
                } else {
                    bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                }
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: E */
    static byte[] m28798E(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C6564Q0 c6564q0 = new C6564Q0(str);
        while (c6564q0.m28897a()) {
            String strM28898b = c6564q0.m28898b();
            if (strM28898b.length() <= 18) {
                m28799G(byteArrayOutputStream, Long.parseLong(strM28898b));
            } else {
                m28800H(byteArrayOutputStream, new BigInteger(strM28898b));
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: G */
    static void m28799G(ByteArrayOutputStream byteArrayOutputStream, long j10) {
        byte[] bArr = new byte[9];
        int i10 = 8;
        bArr[8] = (byte) (((int) j10) & 127);
        while (j10 >= 128) {
            j10 >>= 7;
            i10--;
            bArr[i10] = (byte) (((int) j10) | 128);
        }
        byteArrayOutputStream.write(bArr, i10, 9 - i10);
    }

    /* JADX INFO: renamed from: H */
    static void m28800H(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
        int iBitLength = (bigInteger.bitLength() + 6) / 7;
        if (iBitLength == 0) {
            byteArrayOutputStream.write(0);
            return;
        }
        byte[] bArr = new byte[iBitLength];
        int i10 = iBitLength - 1;
        for (int i11 = i10; i11 >= 0; i11--) {
            bArr[i11] = (byte) (bigInteger.intValue() | 128);
            bigInteger = bigInteger.shiftRight(7);
        }
        bArr[i10] = (byte) (bArr[i10] & 127);
        byteArrayOutputStream.write(bArr, 0, iBitLength);
    }

    /* JADX INFO: renamed from: w */
    static void m28801w(int i10) {
        if (i10 > 4096) {
            throw new IllegalArgumentException("exceeded relative OID contents length limit");
        }
    }

    /* JADX INFO: renamed from: x */
    static void m28802x(String str) {
        if (str == null) {
            throw new NullPointerException("'identifier' cannot be null");
        }
        if (str.length() > 16383) {
            throw new IllegalArgumentException("exceeded relative OID contents length limit");
        }
        if (m28796C(str, 0)) {
            return;
        }
        throw new IllegalArgumentException("string " + str + " not a valid relative OID");
    }

    /* JADX INFO: renamed from: y */
    static C6531A m28803y(byte[] bArr, boolean z10) {
        m28801w(bArr.length);
        C6531A c6531a = (C6531A) f25732d.get(new C6611t.b(bArr));
        if (c6531a != null) {
            return c6531a;
        }
        if (!m28795A(bArr)) {
            throw new IllegalArgumentException("invalid relative OID contents");
        }
        if (z10) {
            bArr = AbstractC9170a.m39372f(bArr);
        }
        return new C6531A(bArr, null);
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public int hashCode() {
        return AbstractC9170a.m39383q(this.f25733a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (this == abstractC6621y) {
            return true;
        }
        if (abstractC6621y instanceof C6531A) {
            return AbstractC9170a.m39369c(this.f25733a, ((C6531A) abstractC6621y).f25733a);
        }
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) {
        c6617w.m29004o(z10, 13, this.f25733a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    boolean mo28806l() {
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, this.f25733a.length);
    }

    public String toString() {
        return m28808z();
    }

    /* JADX INFO: renamed from: z */
    public synchronized String m28808z() {
        try {
            if (this.f25734b == null) {
                this.f25734b = m28797D(this.f25733a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f25734b;
    }
}
