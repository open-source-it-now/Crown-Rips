package androidx.profileinstaller;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: androidx.profileinstaller.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3803m {

    /* JADX INFO: renamed from: a */
    static final byte[] f15067a = {112, 114, 111, 0};

    /* JADX INFO: renamed from: b */
    static final byte[] f15068b = {112, 114, 109, 0};

    /* JADX INFO: renamed from: A */
    private static void m16441A(InputStream inputStream) {
        AbstractC3795e.m16417h(inputStream);
        int iM16419j = AbstractC3795e.m16419j(inputStream);
        if (iM16419j == 6 || iM16419j == 7) {
            return;
        }
        while (iM16419j > 0) {
            AbstractC3795e.m16419j(inputStream);
            for (int iM16419j2 = AbstractC3795e.m16419j(inputStream); iM16419j2 > 0; iM16419j2--) {
                AbstractC3795e.m16417h(inputStream);
            }
            iM16419j--;
        }
    }

    /* JADX INFO: renamed from: B */
    static boolean m16442B(OutputStream outputStream, byte[] bArr, C3794d[] c3794dArr) throws IOException {
        if (Arrays.equals(bArr, AbstractC3805o.f15079a)) {
            m16454N(outputStream, c3794dArr);
            return true;
        }
        if (Arrays.equals(bArr, AbstractC3805o.f15080b)) {
            m16453M(outputStream, c3794dArr);
            return true;
        }
        if (Arrays.equals(bArr, AbstractC3805o.f15082d)) {
            m16451K(outputStream, c3794dArr);
            return true;
        }
        if (Arrays.equals(bArr, AbstractC3805o.f15081c)) {
            m16452L(outputStream, c3794dArr);
            return true;
        }
        if (!Arrays.equals(bArr, AbstractC3805o.f15083e)) {
            return false;
        }
        m16450J(outputStream, c3794dArr);
        return true;
    }

    /* JADX INFO: renamed from: C */
    private static void m16443C(OutputStream outputStream, C3794d c3794d) throws IOException {
        int[] iArr = c3794d.f15048h;
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = iArr[i10];
            AbstractC3795e.m16425p(outputStream, i12 - i11);
            i10++;
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: D */
    private static C3806p m16444D(C3794d[] c3794dArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            AbstractC3795e.m16425p(byteArrayOutputStream, c3794dArr.length);
            int i10 = 2;
            for (C3794d c3794d : c3794dArr) {
                AbstractC3795e.m16426q(byteArrayOutputStream, c3794d.f15043c);
                AbstractC3795e.m16426q(byteArrayOutputStream, c3794d.f15044d);
                AbstractC3795e.m16426q(byteArrayOutputStream, c3794d.f15047g);
                String strM16465j = m16465j(c3794d.f15041a, c3794d.f15042b, AbstractC3805o.f15079a);
                int iM16420k = AbstractC3795e.m16420k(strM16465j);
                AbstractC3795e.m16425p(byteArrayOutputStream, iM16420k);
                i10 = i10 + 14 + iM16420k;
                AbstractC3795e.m16423n(byteArrayOutputStream, strM16465j);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i10 == byteArray.length) {
                C3806p c3806p = new C3806p(EnumC3796f.DEX_FILES, i10, byteArray, false);
                byteArrayOutputStream.close();
                return c3806p;
            }
            throw AbstractC3795e.m16412c("Expected size " + i10 + ", does not match actual size " + byteArray.length);
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: E */
    static void m16445E(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(f15067a);
        outputStream.write(bArr);
    }

    /* JADX INFO: renamed from: F */
    private static void m16446F(OutputStream outputStream, C3794d c3794d) throws IOException {
        m16449I(outputStream, c3794d);
        m16443C(outputStream, c3794d);
        m16448H(outputStream, c3794d);
    }

    /* JADX INFO: renamed from: G */
    private static void m16447G(OutputStream outputStream, C3794d c3794d, String str) throws IOException {
        AbstractC3795e.m16425p(outputStream, AbstractC3795e.m16420k(str));
        AbstractC3795e.m16425p(outputStream, c3794d.f15045e);
        AbstractC3795e.m16426q(outputStream, c3794d.f15046f);
        AbstractC3795e.m16426q(outputStream, c3794d.f15043c);
        AbstractC3795e.m16426q(outputStream, c3794d.f15047g);
        AbstractC3795e.m16423n(outputStream, str);
    }

    /* JADX INFO: renamed from: H */
    private static void m16448H(OutputStream outputStream, C3794d c3794d) throws IOException {
        byte[] bArr = new byte[m16466k(c3794d.f15047g)];
        for (Map.Entry entry : c3794d.f15049i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                m16481z(bArr, 2, iIntValue, c3794d);
            }
            if ((iIntValue2 & 4) != 0) {
                m16481z(bArr, 4, iIntValue, c3794d);
            }
        }
        outputStream.write(bArr);
    }

    /* JADX INFO: renamed from: I */
    private static void m16449I(OutputStream outputStream, C3794d c3794d) throws IOException {
        int i10 = 0;
        for (Map.Entry entry : c3794d.f15049i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                AbstractC3795e.m16425p(outputStream, iIntValue - i10);
                AbstractC3795e.m16425p(outputStream, 0);
                i10 = iIntValue;
            }
        }
    }

    /* JADX INFO: renamed from: J */
    private static void m16450J(OutputStream outputStream, C3794d[] c3794dArr) throws IOException {
        AbstractC3795e.m16425p(outputStream, c3794dArr.length);
        for (C3794d c3794d : c3794dArr) {
            String strM16465j = m16465j(c3794d.f15041a, c3794d.f15042b, AbstractC3805o.f15083e);
            AbstractC3795e.m16425p(outputStream, AbstractC3795e.m16420k(strM16465j));
            AbstractC3795e.m16425p(outputStream, c3794d.f15049i.size());
            AbstractC3795e.m16425p(outputStream, c3794d.f15048h.length);
            AbstractC3795e.m16426q(outputStream, c3794d.f15043c);
            AbstractC3795e.m16423n(outputStream, strM16465j);
            Iterator it = c3794d.f15049i.keySet().iterator();
            while (it.hasNext()) {
                AbstractC3795e.m16425p(outputStream, ((Integer) it.next()).intValue());
            }
            for (int i10 : c3794d.f15048h) {
                AbstractC3795e.m16425p(outputStream, i10);
            }
        }
    }

    /* JADX INFO: renamed from: K */
    private static void m16451K(OutputStream outputStream, C3794d[] c3794dArr) throws IOException {
        AbstractC3795e.m16427r(outputStream, c3794dArr.length);
        for (C3794d c3794d : c3794dArr) {
            int size = c3794d.f15049i.size() * 4;
            String strM16465j = m16465j(c3794d.f15041a, c3794d.f15042b, AbstractC3805o.f15082d);
            AbstractC3795e.m16425p(outputStream, AbstractC3795e.m16420k(strM16465j));
            AbstractC3795e.m16425p(outputStream, c3794d.f15048h.length);
            AbstractC3795e.m16426q(outputStream, size);
            AbstractC3795e.m16426q(outputStream, c3794d.f15043c);
            AbstractC3795e.m16423n(outputStream, strM16465j);
            Iterator it = c3794d.f15049i.keySet().iterator();
            while (it.hasNext()) {
                AbstractC3795e.m16425p(outputStream, ((Integer) it.next()).intValue());
                AbstractC3795e.m16425p(outputStream, 0);
            }
            for (int i10 : c3794d.f15048h) {
                AbstractC3795e.m16425p(outputStream, i10);
            }
        }
    }

    /* JADX INFO: renamed from: L */
    private static void m16452L(OutputStream outputStream, C3794d[] c3794dArr) throws IOException {
        byte[] bArrM16457b = m16457b(c3794dArr, AbstractC3805o.f15081c);
        AbstractC3795e.m16427r(outputStream, c3794dArr.length);
        AbstractC3795e.m16422m(outputStream, bArrM16457b);
    }

    /* JADX INFO: renamed from: M */
    private static void m16453M(OutputStream outputStream, C3794d[] c3794dArr) throws IOException {
        byte[] bArrM16457b = m16457b(c3794dArr, AbstractC3805o.f15080b);
        AbstractC3795e.m16427r(outputStream, c3794dArr.length);
        AbstractC3795e.m16422m(outputStream, bArrM16457b);
    }

    /* JADX INFO: renamed from: N */
    private static void m16454N(OutputStream outputStream, C3794d[] c3794dArr) throws IOException {
        m16455O(outputStream, c3794dArr);
    }

    /* JADX INFO: renamed from: O */
    private static void m16455O(OutputStream outputStream, C3794d[] c3794dArr) throws IOException {
        int length;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(m16444D(c3794dArr));
        arrayList.add(m16458c(c3794dArr));
        arrayList.add(m16459d(c3794dArr));
        long length2 = ((long) AbstractC3805o.f15079a.length) + ((long) f15067a.length) + 4 + ((long) (arrayList.size() * 16));
        AbstractC3795e.m16426q(outputStream, arrayList.size());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            C3806p c3806p = (C3806p) arrayList.get(i10);
            AbstractC3795e.m16426q(outputStream, c3806p.f15086a.m16429b());
            AbstractC3795e.m16426q(outputStream, length2);
            if (c3806p.f15089d) {
                byte[] bArr = c3806p.f15088c;
                long length3 = bArr.length;
                byte[] bArrM16411b = AbstractC3795e.m16411b(bArr);
                arrayList2.add(bArrM16411b);
                AbstractC3795e.m16426q(outputStream, bArrM16411b.length);
                AbstractC3795e.m16426q(outputStream, length3);
                length = bArrM16411b.length;
            } else {
                arrayList2.add(c3806p.f15088c);
                AbstractC3795e.m16426q(outputStream, c3806p.f15088c.length);
                AbstractC3795e.m16426q(outputStream, 0L);
                length = c3806p.f15088c.length;
            }
            length2 += (long) length;
        }
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            outputStream.write((byte[]) arrayList2.get(i11));
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m16456a(C3794d c3794d) {
        Iterator it = c3794d.f15049i.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m16457b(C3794d[] c3794dArr, byte[] bArr) throws IOException {
        int i10 = 0;
        int iM16420k = 0;
        for (C3794d c3794d : c3794dArr) {
            iM16420k += AbstractC3795e.m16420k(m16465j(c3794d.f15041a, c3794d.f15042b, bArr)) + 16 + (c3794d.f15045e * 2) + c3794d.f15046f + m16466k(c3794d.f15047g);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iM16420k);
        if (Arrays.equals(bArr, AbstractC3805o.f15081c)) {
            int length = c3794dArr.length;
            while (i10 < length) {
                C3794d c3794d2 = c3794dArr[i10];
                m16447G(byteArrayOutputStream, c3794d2, m16465j(c3794d2.f15041a, c3794d2.f15042b, bArr));
                m16446F(byteArrayOutputStream, c3794d2);
                i10++;
            }
        } else {
            for (C3794d c3794d3 : c3794dArr) {
                m16447G(byteArrayOutputStream, c3794d3, m16465j(c3794d3.f15041a, c3794d3.f15042b, bArr));
            }
            int length2 = c3794dArr.length;
            while (i10 < length2) {
                m16446F(byteArrayOutputStream, c3794dArr[i10]);
                i10++;
            }
        }
        if (byteArrayOutputStream.size() == iM16420k) {
            return byteArrayOutputStream.toByteArray();
        }
        throw AbstractC3795e.m16412c("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + iM16420k);
    }

    /* JADX INFO: renamed from: c */
    private static C3806p m16458c(C3794d[] c3794dArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        for (int i11 = 0; i11 < c3794dArr.length; i11++) {
            try {
                C3794d c3794d = c3794dArr[i11];
                AbstractC3795e.m16425p(byteArrayOutputStream, i11);
                AbstractC3795e.m16425p(byteArrayOutputStream, c3794d.f15045e);
                i10 = i10 + 4 + (c3794d.f15045e * 2);
                m16443C(byteArrayOutputStream, c3794d);
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i10 == byteArray.length) {
            C3806p c3806p = new C3806p(EnumC3796f.CLASSES, i10, byteArray, true);
            byteArrayOutputStream.close();
            return c3806p;
        }
        throw AbstractC3795e.m16412c("Expected size " + i10 + ", does not match actual size " + byteArray.length);
    }

    /* JADX INFO: renamed from: d */
    private static C3806p m16459d(C3794d[] c3794dArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        for (int i11 = 0; i11 < c3794dArr.length; i11++) {
            try {
                C3794d c3794d = c3794dArr[i11];
                int iM16456a = m16456a(c3794d);
                byte[] bArrM16460e = m16460e(c3794d);
                byte[] bArrM16461f = m16461f(c3794d);
                AbstractC3795e.m16425p(byteArrayOutputStream, i11);
                int length = bArrM16460e.length + 2 + bArrM16461f.length;
                AbstractC3795e.m16426q(byteArrayOutputStream, length);
                AbstractC3795e.m16425p(byteArrayOutputStream, iM16456a);
                byteArrayOutputStream.write(bArrM16460e);
                byteArrayOutputStream.write(bArrM16461f);
                i10 = i10 + 6 + length;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i10 == byteArray.length) {
            C3806p c3806p = new C3806p(EnumC3796f.METHODS, i10, byteArray, true);
            byteArrayOutputStream.close();
            return c3806p;
        }
        throw AbstractC3795e.m16412c("Expected size " + i10 + ", does not match actual size " + byteArray.length);
    }

    /* JADX INFO: renamed from: e */
    private static byte[] m16460e(C3794d c3794d) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m16448H(byteArrayOutputStream, c3794d);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    private static byte[] m16461f(C3794d c3794d) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m16449I(byteArrayOutputStream, c3794d);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    private static String m16462g(String str, String str2) {
        if ("!".equals(str2)) {
            return str.replace(":", "!");
        }
        return ":".equals(str2) ? str.replace("!", ":") : str;
    }

    /* JADX INFO: renamed from: h */
    private static String m16463h(String str) {
        int iIndexOf = str.indexOf("!");
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(":");
        }
        return iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
    }

    /* JADX INFO: renamed from: i */
    private static C3794d m16464i(C3794d[] c3794dArr, String str) {
        if (c3794dArr.length <= 0) {
            return null;
        }
        String strM16463h = m16463h(str);
        for (int i10 = 0; i10 < c3794dArr.length; i10++) {
            if (c3794dArr[i10].f15042b.equals(strM16463h)) {
                return c3794dArr[i10];
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private static String m16465j(String str, String str2, byte[] bArr) {
        String strM16488a = AbstractC3805o.m16488a(bArr);
        if (str.length() <= 0) {
            return m16462g(str2, strM16488a);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            return m16462g(str2, strM16488a);
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return str + AbstractC3805o.m16488a(bArr) + str2;
    }

    /* JADX INFO: renamed from: k */
    private static int m16466k(int i10) {
        return m16480y(i10 * 2) / 8;
    }

    /* JADX INFO: renamed from: l */
    private static int m16467l(int i10, int i11, int i12) {
        if (i10 == 1) {
            throw AbstractC3795e.m16412c("HOT methods are not stored in the bitmap");
        }
        if (i10 == 2) {
            return i11;
        }
        if (i10 == 4) {
            return i11 + i12;
        }
        throw AbstractC3795e.m16412c("Unexpected flag: " + i10);
    }

    /* JADX INFO: renamed from: m */
    private static int[] m16468m(InputStream inputStream, int i10) {
        int[] iArr = new int[i10];
        int iM16417h = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iM16417h += AbstractC3795e.m16417h(inputStream);
            iArr[i11] = iM16417h;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: n */
    private static int m16469n(BitSet bitSet, int i10, int i11) {
        int i12 = bitSet.get(m16467l(2, i10, i11)) ? 2 : 0;
        return bitSet.get(m16467l(4, i10, i11)) ? i12 | 4 : i12;
    }

    /* JADX INFO: renamed from: o */
    static byte[] m16470o(InputStream inputStream, byte[] bArr) {
        if (Arrays.equals(bArr, AbstractC3795e.m16413d(inputStream, bArr.length))) {
            return AbstractC3795e.m16413d(inputStream, AbstractC3805o.f15080b.length);
        }
        throw AbstractC3795e.m16412c("Invalid magic");
    }

    /* JADX INFO: renamed from: p */
    private static void m16471p(InputStream inputStream, C3794d c3794d) {
        int iAvailable = inputStream.available() - c3794d.f15046f;
        int iM16417h = 0;
        while (inputStream.available() > iAvailable) {
            iM16417h += AbstractC3795e.m16417h(inputStream);
            c3794d.f15049i.put(Integer.valueOf(iM16417h), 1);
            for (int iM16417h2 = AbstractC3795e.m16417h(inputStream); iM16417h2 > 0; iM16417h2--) {
                m16441A(inputStream);
            }
        }
        if (inputStream.available() != iAvailable) {
            throw AbstractC3795e.m16412c("Read too much data during profile line parse");
        }
    }

    /* JADX INFO: renamed from: q */
    static C3794d[] m16472q(InputStream inputStream, byte[] bArr, byte[] bArr2, C3794d[] c3794dArr) {
        if (Arrays.equals(bArr, AbstractC3805o.f15084f)) {
            if (Arrays.equals(AbstractC3805o.f15079a, bArr2)) {
                throw AbstractC3795e.m16412c("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return m16473r(inputStream, bArr, c3794dArr);
        }
        if (Arrays.equals(bArr, AbstractC3805o.f15085g)) {
            return m16475t(inputStream, bArr2, c3794dArr);
        }
        throw AbstractC3795e.m16412c("Unsupported meta version");
    }

    /* JADX INFO: renamed from: r */
    static C3794d[] m16473r(InputStream inputStream, byte[] bArr, C3794d[] c3794dArr) throws IOException {
        if (!Arrays.equals(bArr, AbstractC3805o.f15084f)) {
            throw AbstractC3795e.m16412c("Unsupported meta version");
        }
        int iM16419j = AbstractC3795e.m16419j(inputStream);
        byte[] bArrM16414e = AbstractC3795e.m16414e(inputStream, (int) AbstractC3795e.m16418i(inputStream), (int) AbstractC3795e.m16418i(inputStream));
        if (inputStream.read() > 0) {
            throw AbstractC3795e.m16412c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM16414e);
        try {
            C3794d[] c3794dArrM16474s = m16474s(byteArrayInputStream, iM16419j, c3794dArr);
            byteArrayInputStream.close();
            return c3794dArrM16474s;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: s */
    private static C3794d[] m16474s(InputStream inputStream, int i10, C3794d[] c3794dArr) {
        if (inputStream.available() == 0) {
            return new C3794d[0];
        }
        if (i10 != c3794dArr.length) {
            throw AbstractC3795e.m16412c("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i10];
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int iM16417h = AbstractC3795e.m16417h(inputStream);
            iArr[i11] = AbstractC3795e.m16417h(inputStream);
            strArr[i11] = AbstractC3795e.m16415f(inputStream, iM16417h);
        }
        for (int i12 = 0; i12 < i10; i12++) {
            C3794d c3794d = c3794dArr[i12];
            if (!c3794d.f15042b.equals(strArr[i12])) {
                throw AbstractC3795e.m16412c("Order of dexfiles in metadata did not match baseline");
            }
            int i13 = iArr[i12];
            c3794d.f15045e = i13;
            c3794d.f15048h = m16468m(inputStream, i13);
        }
        return c3794dArr;
    }

    /* JADX INFO: renamed from: t */
    static C3794d[] m16475t(InputStream inputStream, byte[] bArr, C3794d[] c3794dArr) throws IOException {
        int iM16417h = AbstractC3795e.m16417h(inputStream);
        byte[] bArrM16414e = AbstractC3795e.m16414e(inputStream, (int) AbstractC3795e.m16418i(inputStream), (int) AbstractC3795e.m16418i(inputStream));
        if (inputStream.read() > 0) {
            throw AbstractC3795e.m16412c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM16414e);
        try {
            C3794d[] c3794dArrM16476u = m16476u(byteArrayInputStream, bArr, iM16417h, c3794dArr);
            byteArrayInputStream.close();
            return c3794dArrM16476u;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: u */
    private static C3794d[] m16476u(InputStream inputStream, byte[] bArr, int i10, C3794d[] c3794dArr) {
        if (inputStream.available() == 0) {
            return new C3794d[0];
        }
        if (i10 != c3794dArr.length) {
            throw AbstractC3795e.m16412c("Mismatched number of dex files found in metadata");
        }
        for (int i11 = 0; i11 < i10; i11++) {
            AbstractC3795e.m16417h(inputStream);
            String strM16415f = AbstractC3795e.m16415f(inputStream, AbstractC3795e.m16417h(inputStream));
            long jM16418i = AbstractC3795e.m16418i(inputStream);
            int iM16417h = AbstractC3795e.m16417h(inputStream);
            C3794d c3794dM16464i = m16464i(c3794dArr, strM16415f);
            if (c3794dM16464i == null) {
                throw AbstractC3795e.m16412c("Missing profile key: " + strM16415f);
            }
            c3794dM16464i.f15044d = jM16418i;
            int[] iArrM16468m = m16468m(inputStream, iM16417h);
            if (Arrays.equals(bArr, AbstractC3805o.f15083e)) {
                c3794dM16464i.f15045e = iM16417h;
                c3794dM16464i.f15048h = iArrM16468m;
            }
        }
        return c3794dArr;
    }

    /* JADX INFO: renamed from: v */
    private static void m16477v(InputStream inputStream, C3794d c3794d) {
        BitSet bitSetValueOf = BitSet.valueOf(AbstractC3795e.m16413d(inputStream, AbstractC3795e.m16410a(c3794d.f15047g * 2)));
        int i10 = 0;
        while (true) {
            int i11 = c3794d.f15047g;
            if (i10 >= i11) {
                return;
            }
            int iM16469n = m16469n(bitSetValueOf, i10, i11);
            if (iM16469n != 0) {
                Integer num = (Integer) c3794d.f15049i.get(Integer.valueOf(i10));
                if (num == null) {
                    num = 0;
                }
                c3794d.f15049i.put(Integer.valueOf(i10), Integer.valueOf(iM16469n | num.intValue()));
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: w */
    static C3794d[] m16478w(InputStream inputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, AbstractC3805o.f15080b)) {
            throw AbstractC3795e.m16412c("Unsupported version");
        }
        int iM16419j = AbstractC3795e.m16419j(inputStream);
        byte[] bArrM16414e = AbstractC3795e.m16414e(inputStream, (int) AbstractC3795e.m16418i(inputStream), (int) AbstractC3795e.m16418i(inputStream));
        if (inputStream.read() > 0) {
            throw AbstractC3795e.m16412c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM16414e);
        try {
            C3794d[] c3794dArrM16479x = m16479x(byteArrayInputStream, str, iM16419j);
            byteArrayInputStream.close();
            return c3794dArrM16479x;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: x */
    private static C3794d[] m16479x(InputStream inputStream, String str, int i10) {
        if (inputStream.available() == 0) {
            return new C3794d[0];
        }
        C3794d[] c3794dArr = new C3794d[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int iM16417h = AbstractC3795e.m16417h(inputStream);
            int iM16417h2 = AbstractC3795e.m16417h(inputStream);
            c3794dArr[i11] = new C3794d(str, AbstractC3795e.m16415f(inputStream, iM16417h), AbstractC3795e.m16418i(inputStream), 0L, iM16417h2, (int) AbstractC3795e.m16418i(inputStream), (int) AbstractC3795e.m16418i(inputStream), new int[iM16417h2], new TreeMap());
        }
        for (int i12 = 0; i12 < i10; i12++) {
            C3794d c3794d = c3794dArr[i12];
            m16471p(inputStream, c3794d);
            c3794d.f15048h = m16468m(inputStream, c3794d.f15045e);
            m16477v(inputStream, c3794d);
        }
        return c3794dArr;
    }

    /* JADX INFO: renamed from: y */
    private static int m16480y(int i10) {
        return (i10 + 7) & (-8);
    }

    /* JADX INFO: renamed from: z */
    private static void m16481z(byte[] bArr, int i10, int i11, C3794d c3794d) {
        int iM16467l = m16467l(i10, i11, c3794d.f15047g);
        int i12 = iM16467l / 8;
        bArr[i12] = (byte) ((1 << (iM16467l % 8)) | bArr[i12]);
    }
}
