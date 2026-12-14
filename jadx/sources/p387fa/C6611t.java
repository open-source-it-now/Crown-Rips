package p387fa;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: fa.t */
/* JADX INFO: loaded from: classes3.dex */
public class C6611t extends AbstractC6621y {

    /* JADX INFO: renamed from: c */
    static final AbstractC6553L f25861c = new a(C6611t.class, 6);

    /* JADX INFO: renamed from: d */
    private static final ConcurrentMap f25862d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    private final byte[] f25863a;

    /* JADX INFO: renamed from: b */
    private String f25864b;

    /* JADX INFO: renamed from: fa.t$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: d */
        AbstractC6621y mo28809d(C6600n0 c6600n0) {
            return C6611t.m28984z(c6600n0.m28992z(), false);
        }
    }

    /* JADX INFO: renamed from: fa.t$b */
    static class b {

        /* JADX INFO: renamed from: a */
        private final int f25865a;

        /* JADX INFO: renamed from: b */
        private final byte[] f25866b;

        b(byte[] bArr) {
            this.f25865a = AbstractC9170a.m39383q(bArr);
            this.f25866b = bArr;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return AbstractC9170a.m39369c(this.f25866b, ((b) obj).f25866b);
            }
            return false;
        }

        public int hashCode() {
            return this.f25865a;
        }
    }

    public C6611t(String str) {
        m28983y(str);
        byte[] bArrM28981I = m28981I(str);
        m28982x(bArrM28981I.length);
        this.f25863a = bArrM28981I;
        this.f25864b = str;
    }

    /* JADX INFO: renamed from: C */
    public static C6611t m28978C(Object obj) {
        if (obj == null || (obj instanceof C6611t)) {
            return (C6611t) obj;
        }
        if (obj instanceof InterfaceC6581e) {
            AbstractC6621y abstractC6621yMo811b = ((InterfaceC6581e) obj).mo811b();
            if (abstractC6621yMo811b instanceof C6611t) {
                return (C6611t) abstractC6621yMo811b;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (C6611t) f25861c.m28877b((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct object identifier from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    /* JADX INFO: renamed from: E */
    private static boolean m28979E(String str) {
        char cCharAt;
        if (str.length() < 3 || str.charAt(1) != '.' || (cCharAt = str.charAt(0)) < '0' || cCharAt > '2' || !C6531A.m28796C(str, 2)) {
            return false;
        }
        if (cCharAt == '2' || str.length() == 3 || str.charAt(3) == '.') {
            return true;
        }
        return (str.length() == 4 || str.charAt(4) == '.') && str.charAt(2) < '4';
    }

    /* JADX INFO: renamed from: H */
    private static String m28980H(byte[] bArr) {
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
                        if (j11 < 40) {
                            sb2.append('0');
                        } else if (j11 < 80) {
                            sb2.append('1');
                            j11 -= 40;
                        } else {
                            sb2.append('2');
                            j11 -= 80;
                        }
                        z10 = false;
                    }
                    sb2.append('.');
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
                        sb2.append('2');
                        bigIntegerOr = bigIntegerOr.subtract(BigInteger.valueOf(80L));
                        z10 = false;
                    }
                    sb2.append('.');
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

    /* JADX INFO: renamed from: I */
    private static byte[] m28981I(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C6564Q0 c6564q0 = new C6564Q0(str);
        int i10 = Integer.parseInt(c6564q0.m28898b()) * 40;
        String strM28898b = c6564q0.m28898b();
        if (strM28898b.length() <= 18) {
            C6531A.m28799G(byteArrayOutputStream, ((long) i10) + Long.parseLong(strM28898b));
        } else {
            C6531A.m28800H(byteArrayOutputStream, new BigInteger(strM28898b).add(BigInteger.valueOf(i10)));
        }
        while (c6564q0.m28897a()) {
            String strM28898b2 = c6564q0.m28898b();
            if (strM28898b2.length() <= 18) {
                C6531A.m28799G(byteArrayOutputStream, Long.parseLong(strM28898b2));
            } else {
                C6531A.m28800H(byteArrayOutputStream, new BigInteger(strM28898b2));
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: x */
    static void m28982x(int i10) {
        if (i10 > 4096) {
            throw new IllegalArgumentException("exceeded OID contents length limit");
        }
    }

    /* JADX INFO: renamed from: y */
    static void m28983y(String str) {
        if (str == null) {
            throw new NullPointerException("'identifier' cannot be null");
        }
        if (str.length() > 16385) {
            throw new IllegalArgumentException("exceeded OID contents length limit");
        }
        if (m28979E(str)) {
            return;
        }
        throw new IllegalArgumentException("string " + str + " not a valid OID");
    }

    /* JADX INFO: renamed from: z */
    static C6611t m28984z(byte[] bArr, boolean z10) {
        m28982x(bArr.length);
        C6611t c6611t = (C6611t) f25862d.get(new b(bArr));
        if (c6611t != null) {
            return c6611t;
        }
        if (!C6531A.m28795A(bArr)) {
            throw new IllegalArgumentException("invalid OID contents");
        }
        if (z10) {
            bArr = AbstractC9170a.m39372f(bArr);
        }
        return new C6611t(bArr, null);
    }

    /* JADX INFO: renamed from: A */
    public synchronized String m28985A() {
        try {
            if (this.f25864b == null) {
                this.f25864b = m28980H(this.f25863a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f25864b;
    }

    /* JADX INFO: renamed from: D */
    public C6611t m28986D() {
        b bVar = new b(this.f25863a);
        ConcurrentMap concurrentMap = f25862d;
        C6611t c6611t = (C6611t) concurrentMap.get(bVar);
        if (c6611t != null) {
            return c6611t;
        }
        synchronized (concurrentMap) {
            try {
                if (concurrentMap.containsKey(bVar)) {
                    this = (C6611t) concurrentMap.get(bVar);
                } else {
                    concurrentMap.put(bVar, this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: G */
    public boolean m28987G(C6611t c6611t) {
        byte[] bArr = this.f25863a;
        byte[] bArr2 = c6611t.f25863a;
        int length = bArr2.length;
        return bArr.length > length && AbstractC9170a.m39368b(bArr, 0, length, bArr2, 0, length);
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public int hashCode() {
        return AbstractC9170a.m39383q(this.f25863a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (this == abstractC6621y) {
            return true;
        }
        if (abstractC6621y instanceof C6611t) {
            return AbstractC9170a.m39369c(this.f25863a, ((C6611t) abstractC6621y).f25863a);
        }
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) {
        c6617w.m29004o(z10, 6, this.f25863a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    boolean mo28806l() {
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, this.f25863a.length);
    }

    public String toString() {
        return m28985A();
    }

    /* JADX INFO: renamed from: w */
    public C6611t m28988w(String str) {
        byte[] bArrM39374h;
        C6531A.m28802x(str);
        if (str.length() <= 2) {
            m28982x(this.f25863a.length + 1);
            int iCharAt = str.charAt(0) - '0';
            if (str.length() == 2) {
                iCharAt = (iCharAt * 10) + (str.charAt(1) - '0');
            }
            bArrM39374h = AbstractC9170a.m39367a(this.f25863a, (byte) iCharAt);
        } else {
            byte[] bArrM28798E = C6531A.m28798E(str);
            m28982x(this.f25863a.length + bArrM28798E.length);
            bArrM39374h = AbstractC9170a.m39374h(this.f25863a, bArrM28798E);
        }
        return new C6611t(bArrM39374h, m28985A() + "." + str);
    }

    private C6611t(byte[] bArr, String str) {
        this.f25863a = bArr;
        this.f25864b = str;
    }
}
