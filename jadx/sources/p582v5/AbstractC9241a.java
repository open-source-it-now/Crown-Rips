package p582v5;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import p546s5.AbstractC8981j;
import p546s5.AbstractC8985n;
import p594w5.AbstractC9297a;

/* JADX INFO: renamed from: v5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9241a {

    /* JADX INFO: renamed from: a */
    private static final AbstractC9241a f34744a = new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');

    /* JADX INFO: renamed from: b */
    private static final AbstractC9241a f34745b = new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');

    /* JADX INFO: renamed from: c */
    private static final AbstractC9241a f34746c = new d("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');

    /* JADX INFO: renamed from: d */
    private static final AbstractC9241a f34747d = new d("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');

    /* JADX INFO: renamed from: e */
    private static final AbstractC9241a f34748e = new b("base16()", "0123456789ABCDEF");

    /* JADX INFO: renamed from: v5.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final String f34749a;

        /* JADX INFO: renamed from: b */
        private final char[] f34750b;

        /* JADX INFO: renamed from: c */
        final int f34751c;

        /* JADX INFO: renamed from: d */
        final int f34752d;

        /* JADX INFO: renamed from: e */
        final int f34753e;

        /* JADX INFO: renamed from: f */
        final int f34754f;

        /* JADX INFO: renamed from: g */
        private final byte[] f34755g;

        /* JADX INFO: renamed from: h */
        private final boolean[] f34756h;

        a(String str, char[] cArr) {
            this.f34749a = (String) AbstractC8985n.m38504j(str);
            this.f34750b = (char[]) AbstractC8985n.m38504j(cArr);
            try {
                int iM39835d = AbstractC9297a.m39835d(cArr.length, RoundingMode.UNNECESSARY);
                this.f34752d = iM39835d;
                int iMin = Math.min(8, Integer.lowestOneBit(iM39835d));
                try {
                    this.f34753e = 8 / iMin;
                    this.f34754f = iM39835d / iMin;
                    this.f34751c = cArr.length - 1;
                    byte[] bArr = new byte[128];
                    Arrays.fill(bArr, (byte) -1);
                    for (int i10 = 0; i10 < cArr.length; i10++) {
                        char c10 = cArr[i10];
                        AbstractC8985n.m38500f(c10 < 128, "Non-ASCII character: %s", c10);
                        AbstractC8985n.m38500f(bArr[c10] == -1, "Duplicate character: %s", c10);
                        bArr[c10] = (byte) i10;
                    }
                    this.f34755g = bArr;
                    boolean[] zArr = new boolean[this.f34753e];
                    for (int i11 = 0; i11 < this.f34754f; i11++) {
                        zArr[AbstractC9297a.m39832a(i11 * 8, this.f34752d, RoundingMode.CEILING)] = true;
                    }
                    this.f34756h = zArr;
                } catch (ArithmeticException e10) {
                    String str2 = new String(cArr);
                    throw new IllegalArgumentException(str2.length() != 0 ? "Illegal alphabet ".concat(str2) : new String("Illegal alphabet "), e10);
                }
            } catch (ArithmeticException e11) {
                int length = cArr.length;
                StringBuilder sb2 = new StringBuilder(35);
                sb2.append("Illegal alphabet length ");
                sb2.append(length);
                throw new IllegalArgumentException(sb2.toString(), e11);
            }
        }

        /* JADX INFO: renamed from: b */
        char m39657b(int i10) {
            return this.f34750b[i10];
        }

        /* JADX INFO: renamed from: c */
        public boolean m39658c(char c10) {
            byte[] bArr = this.f34755g;
            return c10 < bArr.length && bArr[c10] != -1;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return Arrays.equals(this.f34750b, ((a) obj).f34750b);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f34750b);
        }

        public String toString() {
            return this.f34749a;
        }
    }

    /* JADX INFO: renamed from: v5.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends d {

        /* JADX INFO: renamed from: h */
        final char[] f34757h;

        b(String str, String str2) {
            this(new a(str, str2.toCharArray()));
        }

        @Override // p582v5.AbstractC9241a.d, p582v5.AbstractC9241a
        /* JADX INFO: renamed from: d */
        void mo39654d(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            AbstractC8985n.m38504j(appendable);
            AbstractC8985n.m38509o(i10, i10 + i11, bArr.length);
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = bArr[i10 + i12] & 255;
                appendable.append(this.f34757h[i13]);
                appendable.append(this.f34757h[i13 | UserVerificationMethods.USER_VERIFY_HANDPRINT]);
            }
        }

        private b(a aVar) {
            super(aVar, null);
            this.f34757h = new char[UserVerificationMethods.USER_VERIFY_NONE];
            AbstractC8985n.m38498d(aVar.f34750b.length == 16);
            for (int i10 = 0; i10 < 256; i10++) {
                this.f34757h[i10] = aVar.m39657b(i10 >>> 4);
                this.f34757h[i10 | UserVerificationMethods.USER_VERIFY_HANDPRINT] = aVar.m39657b(i10 & 15);
            }
        }
    }

    /* JADX INFO: renamed from: v5.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends d {
        c(String str, String str2, Character ch) {
            this(new a(str, str2.toCharArray()), ch);
        }

        @Override // p582v5.AbstractC9241a.d, p582v5.AbstractC9241a
        /* JADX INFO: renamed from: d */
        void mo39654d(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            AbstractC8985n.m38504j(appendable);
            int i12 = i10 + i11;
            AbstractC8985n.m38509o(i10, i12, bArr.length);
            while (i11 >= 3) {
                int i13 = i10 + 2;
                int i14 = ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10] & 255) << 16);
                i10 += 3;
                int i15 = i14 | (bArr[i13] & 255);
                appendable.append(this.f34758f.m39657b(i15 >>> 18));
                appendable.append(this.f34758f.m39657b((i15 >>> 12) & 63));
                appendable.append(this.f34758f.m39657b((i15 >>> 6) & 63));
                appendable.append(this.f34758f.m39657b(i15 & 63));
                i11 -= 3;
            }
            if (i10 < i12) {
                m39659f(appendable, bArr, i10, i12 - i10);
            }
        }

        private c(a aVar, Character ch) {
            super(aVar, ch);
            AbstractC8985n.m38498d(aVar.f34750b.length == 64);
        }
    }

    /* JADX INFO: renamed from: v5.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class d extends AbstractC9241a {

        /* JADX INFO: renamed from: f */
        final a f34758f;

        /* JADX INFO: renamed from: g */
        final Character f34759g;

        d(String str, String str2, Character ch) {
            this(new a(str, str2.toCharArray()), ch);
        }

        @Override // p582v5.AbstractC9241a
        /* JADX INFO: renamed from: d */
        void mo39654d(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            AbstractC8985n.m38504j(appendable);
            AbstractC8985n.m38509o(i10, i10 + i11, bArr.length);
            int i12 = 0;
            while (i12 < i11) {
                m39659f(appendable, bArr, i10 + i12, Math.min(this.f34758f.f34754f, i11 - i12));
                i12 += this.f34758f.f34754f;
            }
        }

        @Override // p582v5.AbstractC9241a
        /* JADX INFO: renamed from: e */
        int mo39655e(int i10) {
            a aVar = this.f34758f;
            return aVar.f34753e * AbstractC9297a.m39832a(i10, aVar.f34754f, RoundingMode.CEILING);
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.f34758f.equals(dVar.f34758f) && AbstractC8981j.m38485a(this.f34759g, dVar.f34759g)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        void m39659f(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            AbstractC8985n.m38504j(appendable);
            AbstractC8985n.m38509o(i10, i10 + i11, bArr.length);
            int i12 = 0;
            AbstractC8985n.m38498d(i11 <= this.f34758f.f34754f);
            long j10 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                j10 = (j10 | ((long) (bArr[i10 + i13] & 255))) << 8;
            }
            int i14 = ((i11 + 1) * 8) - this.f34758f.f34752d;
            while (i12 < i11 * 8) {
                a aVar = this.f34758f;
                appendable.append(aVar.m39657b(((int) (j10 >>> (i14 - i12))) & aVar.f34751c));
                i12 += this.f34758f.f34752d;
            }
            if (this.f34759g != null) {
                while (i12 < this.f34758f.f34754f * 8) {
                    appendable.append(this.f34759g.charValue());
                    i12 += this.f34758f.f34752d;
                }
            }
        }

        public int hashCode() {
            return AbstractC8981j.m38486b(this.f34759g) ^ this.f34758f.hashCode();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("BaseEncoding.");
            sb2.append(this.f34758f.toString());
            if (8 % this.f34758f.f34752d != 0) {
                if (this.f34759g == null) {
                    sb2.append(".omitPadding()");
                } else {
                    sb2.append(".withPadChar('");
                    sb2.append(this.f34759g);
                    sb2.append("')");
                }
            }
            return sb2.toString();
        }

        d(a aVar, Character ch) {
            this.f34758f = (a) AbstractC8985n.m38504j(aVar);
            AbstractC8985n.m38501g(ch == null || !aVar.m39658c(ch.charValue()), "Padding character %s was already in alphabet", ch);
            this.f34759g = ch;
        }
    }

    AbstractC9241a() {
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC9241a m39651a() {
        return f34745b;
    }

    /* JADX INFO: renamed from: b */
    public String m39652b(byte[] bArr) {
        return m39653c(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: c */
    public final String m39653c(byte[] bArr, int i10, int i11) {
        AbstractC8985n.m38509o(i10, i10 + i11, bArr.length);
        StringBuilder sb2 = new StringBuilder(mo39655e(i11));
        try {
            mo39654d(sb2, bArr, i10, i11);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    /* JADX INFO: renamed from: d */
    abstract void mo39654d(Appendable appendable, byte[] bArr, int i10, int i11);

    /* JADX INFO: renamed from: e */
    abstract int mo39655e(int i10);
}
