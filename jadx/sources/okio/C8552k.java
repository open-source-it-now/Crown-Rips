package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p323aa.AbstractC3242b;
import p323aa.AbstractC3243c;

/* JADX INFO: renamed from: okio.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8552k implements Serializable, Comparable {

    /* JADX INFO: renamed from: d */
    public static final a f32288d = new a(null);

    /* JADX INFO: renamed from: e */
    public static final C8552k f32289e = new C8552k(new byte[0]);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private final byte[] f32290a;

    /* JADX INFO: renamed from: b */
    private transient int f32291b;

    /* JADX INFO: renamed from: c */
    private transient String f32292c;

    /* JADX INFO: renamed from: okio.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: j */
        public static /* synthetic */ C8552k m37015j(a aVar, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = AbstractC8546e.m36923c();
            }
            return aVar.m37024i(bArr, i10, i11);
        }

        /* JADX INFO: renamed from: a */
        public final C8552k m37016a(String string) {
            Intrinsics.checkNotNullParameter(string, "string");
            return m37019d(string);
        }

        /* JADX INFO: renamed from: b */
        public final C8552k m37017b(String string) {
            Intrinsics.checkNotNullParameter(string, "string");
            return m37022g(string);
        }

        /* JADX INFO: renamed from: c */
        public final C8552k m37018c(ByteBuffer buffer) {
            Intrinsics.checkNotNullParameter(buffer, "buffer");
            return m37023h(buffer);
        }

        /* JADX INFO: renamed from: d */
        public final C8552k m37019d(String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            byte[] bArrM36912a = AbstractC8542a.m36912a(str);
            if (bArrM36912a != null) {
                return new C8552k(bArrM36912a);
            }
            return null;
        }

        /* JADX INFO: renamed from: e */
        public final C8552k m37020e(String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            if (str.length() % 2 != 0) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 2;
                bArr[i10] = (byte) ((AbstractC3243c.m12577b(str.charAt(i11)) << 4) + AbstractC3243c.m12577b(str.charAt(i11 + 1)));
            }
            return new C8552k(bArr);
        }

        /* JADX INFO: renamed from: f */
        public final C8552k m37021f(String str, Charset charset) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            Intrinsics.checkNotNullParameter(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return new C8552k(bytes);
        }

        /* JADX INFO: renamed from: g */
        public final C8552k m37022g(String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            C8552k c8552k = new C8552k(AbstractC8541I.m36910a(str));
            c8552k.m37010u(str);
            return c8552k;
        }

        /* JADX INFO: renamed from: h */
        public final C8552k m37023h(ByteBuffer byteBuffer) {
            Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            return new C8552k(bArr);
        }

        /* JADX INFO: renamed from: i */
        public final C8552k m37024i(byte[] bArr, int i10, int i11) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            int iM36926f = AbstractC8546e.m36926f(bArr, i11);
            AbstractC8546e.m36922b(bArr.length, i10, iM36926f);
            return new C8552k(AbstractC7967j.m34416l(bArr, i10, iM36926f + i10));
        }

        /* JADX INFO: renamed from: k */
        public final C8552k m37025k(InputStream inputStream, int i10) throws IOException {
            Intrinsics.checkNotNullParameter(inputStream, "<this>");
            if (i10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + i10).toString());
            }
            byte[] bArr = new byte[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = inputStream.read(bArr, i11, i10 - i11);
                if (i12 == -1) {
                    throw new EOFException();
                }
                i11 += i12;
            }
            return new C8552k(bArr);
        }

        private a() {
        }
    }

    public C8552k(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f32290a = data;
    }

    /* JADX INFO: renamed from: e */
    public static final C8552k m37000e(String str) {
        return f32288d.m37022g(str);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, NoSuchFieldException, IOException {
        C8552k c8552kM37025k = f32288d.m37025k(objectInputStream, objectInputStream.readInt());
        Field declaredField = C8552k.class.getDeclaredField("a");
        declaredField.setAccessible(true);
        declaredField.set(this, c8552kM37025k.f32290a);
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f32290a.length);
        objectOutputStream.write(this.f32290a);
    }

    /* JADX INFO: renamed from: B */
    public byte[] mo36894B() {
        byte[] bArrM37005h = m37005h();
        byte[] bArrCopyOf = Arrays.copyOf(bArrM37005h, bArrM37005h.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: C */
    public String m37001C() {
        String strM37007l = m37007l();
        if (strM37007l != null) {
            return strM37007l;
        }
        String strM36911b = AbstractC8541I.m36911b(mo36902n());
        m37010u(strM36911b);
        return strM36911b;
    }

    /* JADX INFO: renamed from: D */
    public void mo36895D(C8549h buffer, int i10, int i11) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        AbstractC3242b.m12574c(this, buffer, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public final int m37002a() {
        return m37013x();
    }

    /* JADX INFO: renamed from: b */
    public String mo36898b() {
        return AbstractC8542a.m36914c(m37005h(), null, 1, null);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(C8552k other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iM37013x = m37013x();
        int iM37013x2 = other.m37013x();
        int iMin = Math.min(iM37013x, iM37013x2);
        for (int i10 = 0; i10 < iMin; i10++) {
            int iM37004f = m37004f(i10) & 255;
            int iM37004f2 = other.m37004f(i10) & 255;
            if (iM37004f != iM37004f2) {
                return iM37004f < iM37004f2 ? -1 : 1;
            }
        }
        if (iM37013x == iM37013x2) {
            return 0;
        }
        return iM37013x < iM37013x2 ? -1 : 1;
    }

    /* JADX INFO: renamed from: d */
    public C8552k mo36899d(String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        messageDigest.update(this.f32290a, 0, m37013x());
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.m34619d(bArrDigest);
        return new C8552k(bArrDigest);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8552k) {
            C8552k c8552k = (C8552k) obj;
            if (c8552k.m37013x() == m37005h().length && c8552k.mo36905s(0, m37005h(), 0, m37005h().length)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final byte m37004f(int i10) {
        return mo36903o(i10);
    }

    /* JADX INFO: renamed from: h */
    public final byte[] m37005h() {
        return this.f32290a;
    }

    public int hashCode() {
        int iM37006j = m37006j();
        if (iM37006j != 0) {
            return iM37006j;
        }
        int iHashCode = Arrays.hashCode(m37005h());
        m37009t(iHashCode);
        return iHashCode;
    }

    /* JADX INFO: renamed from: j */
    public final int m37006j() {
        return this.f32291b;
    }

    /* JADX INFO: renamed from: k */
    public int mo36900k() {
        return m37005h().length;
    }

    /* JADX INFO: renamed from: l */
    public final String m37007l() {
        return this.f32292c;
    }

    /* JADX INFO: renamed from: m */
    public String mo36901m() {
        char[] cArr = new char[m37005h().length * 2];
        int i10 = 0;
        for (byte b10 : m37005h()) {
            int i11 = i10 + 1;
            cArr[i10] = AbstractC3242b.m12575d()[(b10 >> 4) & 15];
            i10 += 2;
            cArr[i11] = AbstractC3242b.m12575d()[b10 & 15];
        }
        return StringsKt.m35016q(cArr);
    }

    /* JADX INFO: renamed from: n */
    public byte[] mo36902n() {
        return m37005h();
    }

    /* JADX INFO: renamed from: o */
    public byte mo36903o(int i10) {
        return m37005h()[i10];
    }

    /* JADX INFO: renamed from: p */
    public final C8552k m37008p() {
        return mo36899d("MD5");
    }

    /* JADX INFO: renamed from: r */
    public boolean mo36904r(int i10, C8552k other, int i11, int i12) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other.mo36905s(i11, m37005h(), i10, i12);
    }

    /* JADX INFO: renamed from: s */
    public boolean mo36905s(int i10, byte[] other, int i11, int i12) {
        Intrinsics.checkNotNullParameter(other, "other");
        return i10 >= 0 && i10 <= m37005h().length - i12 && i11 >= 0 && i11 <= other.length - i12 && AbstractC8546e.m36921a(m37005h(), i10, other, i11, i12);
    }

    /* JADX INFO: renamed from: t */
    public final void m37009t(int i10) {
        this.f32291b = i10;
    }

    public String toString() {
        if (m37005h().length == 0) {
            return "[size=0]";
        }
        int iM12573b = AbstractC3242b.m12573b(m37005h(), 64);
        if (iM12573b != -1) {
            String strM37001C = m37001C();
            String strSubstring = strM37001C.substring(0, iM12573b);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strE = StringsKt.m35009E(StringsKt.m35009E(StringsKt.m35009E(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
            if (iM12573b >= strM37001C.length()) {
                return "[text=" + strE + ']';
            }
            return "[size=" + m37005h().length + " text=" + strE + "…]";
        }
        if (m37005h().length <= 64) {
            return "[hex=" + mo36901m() + ']';
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[size=");
        sb2.append(m37005h().length);
        sb2.append(" hex=");
        C8552k c8552k = this;
        int iM36925e = AbstractC8546e.m36925e(c8552k, 64);
        if (iM36925e > c8552k.m37005h().length) {
            throw new IllegalArgumentException(("endIndex > length(" + c8552k.m37005h().length + ')').toString());
        }
        if (iM36925e < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (iM36925e != c8552k.m37005h().length) {
            c8552k = new C8552k(AbstractC7967j.m34416l(c8552k.m37005h(), 0, iM36925e));
        }
        sb2.append(c8552k.mo36901m());
        sb2.append("…]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m37010u(String str) {
        this.f32292c = str;
    }

    /* JADX INFO: renamed from: v */
    public final C8552k m37011v() {
        return mo36899d("SHA-1");
    }

    /* JADX INFO: renamed from: w */
    public final C8552k m37012w() {
        return mo36899d("SHA-256");
    }

    /* JADX INFO: renamed from: x */
    public final int m37013x() {
        return mo36900k();
    }

    /* JADX INFO: renamed from: y */
    public final boolean m37014y(C8552k prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return mo36904r(0, prefix, 0, prefix.m37013x());
    }

    /* JADX INFO: renamed from: z */
    public C8552k mo36906z() {
        for (int i10 = 0; i10 < m37005h().length; i10++) {
            byte b10 = m37005h()[i10];
            if (b10 >= 65 && b10 <= 90) {
                byte[] bArrM37005h = m37005h();
                byte[] bArrCopyOf = Arrays.copyOf(bArrM37005h, bArrM37005h.length);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i10] = (byte) (b10 + 32);
                for (int i11 = i10 + 1; i11 < bArrCopyOf.length; i11++) {
                    byte b11 = bArrCopyOf[i11];
                    if (b11 >= 65 && b11 <= 90) {
                        bArrCopyOf[i11] = (byte) (b11 + 32);
                    }
                }
                return new C8552k(bArrCopyOf);
            }
        }
        return this;
    }
}
