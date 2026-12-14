package p234T5;

import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.common.api.Api;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p090H5.C0872h;
import p090H5.EnumC0867c;
import p126K5.C1223a;
import p126K5.EnumC1225c;
import p138L5.C1316a;
import p138L5.C1318c;
import p222S5.C2307c;
import p222S5.EnumC2305a;
import p222S5.EnumC2306b;

/* JADX INFO: renamed from: T5.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2369c {

    /* JADX INFO: renamed from: a */
    private static final int[] f8146a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: T5.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f8147a;

        static {
            int[] iArr = new int[EnumC2306b.values().length];
            f8147a = iArr;
            try {
                iArr[EnumC2306b.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8147a[EnumC2306b.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8147a[EnumC2306b.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8147a[EnumC2306b.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    static void m9249a(String str, C1223a c1223a, String str2) throws C0872h {
        try {
            for (byte b10 : str.getBytes(str2)) {
                c1223a.m4578c(b10, 8);
            }
        } catch (UnsupportedEncodingException e10) {
            throw new C0872h(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    static void m9250b(CharSequence charSequence, C1223a c1223a) throws C0872h {
        int length = charSequence.length();
        int i10 = 0;
        while (i10 < length) {
            int iM9264p = m9264p(charSequence.charAt(i10));
            if (iM9264p == -1) {
                throw new C0872h();
            }
            int i11 = i10 + 1;
            if (i11 < length) {
                int iM9264p2 = m9264p(charSequence.charAt(i11));
                if (iM9264p2 == -1) {
                    throw new C0872h();
                }
                c1223a.m4578c((iM9264p * 45) + iM9264p2, 11);
                i10 += 2;
            } else {
                c1223a.m4578c(iM9264p, 6);
                i10 = i11;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    static void m9251c(String str, EnumC2306b enumC2306b, C1223a c1223a, String str2) throws C0872h {
        int i10 = a.f8147a[enumC2306b.ordinal()];
        if (i10 == 1) {
            m9256h(str, c1223a);
            return;
        }
        if (i10 == 2) {
            m9250b(str, c1223a);
        } else if (i10 == 3) {
            m9249a(str, c1223a, str2);
        } else {
            if (i10 != 4) {
                throw new C0872h("Invalid mode: ".concat(String.valueOf(enumC2306b)));
            }
            m9253e(str, c1223a);
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m9252d(EnumC1225c enumC1225c, C1223a c1223a) {
        c1223a.m4578c(EnumC2306b.ECI.m9032a(), 4);
        c1223a.m4578c(enumC1225c.m4595b(), 8);
    }

    /* JADX INFO: renamed from: e */
    static void m9253e(String str, C1223a c1223a) throws C0872h {
        int i10;
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            for (int i11 = 0; i11 < length; i11 += 2) {
                int i12 = ((bytes[i11] & 255) << 8) | (bytes[i11 + 1] & 255);
                int i13 = 33088;
                if (i12 >= 33088 && i12 <= 40956) {
                    i10 = i12 - i13;
                } else if (i12 < 57408 || i12 > 60351) {
                    i10 = -1;
                } else {
                    i13 = 49472;
                    i10 = i12 - i13;
                }
                if (i10 == -1) {
                    throw new C0872h("Invalid byte sequence");
                }
                c1223a.m4578c(((i10 >> 8) * JfifUtil.MARKER_SOFn) + (i10 & JfifUtil.MARKER_FIRST_BYTE), 13);
            }
        } catch (UnsupportedEncodingException e10) {
            throw new C0872h(e10);
        }
    }

    /* JADX INFO: renamed from: f */
    static void m9254f(int i10, C2307c c2307c, EnumC2306b enumC2306b, C1223a c1223a) throws C0872h {
        int iM9033b = enumC2306b.m9033b(c2307c);
        int i11 = 1 << iM9033b;
        if (i10 < i11) {
            c1223a.m4578c(i10, iM9033b);
            return;
        }
        throw new C0872h(i10 + " is bigger than " + (i11 - 1));
    }

    /* JADX INFO: renamed from: g */
    static void m9255g(EnumC2306b enumC2306b, C1223a c1223a) {
        c1223a.m4578c(enumC2306b.m9032a(), 4);
    }

    /* JADX INFO: renamed from: h */
    static void m9256h(CharSequence charSequence, C1223a c1223a) {
        int length = charSequence.length();
        int i10 = 0;
        while (i10 < length) {
            int iCharAt = charSequence.charAt(i10) - '0';
            int i11 = i10 + 2;
            if (i11 < length) {
                c1223a.m4578c((iCharAt * 100) + ((charSequence.charAt(i10 + 1) - '0') * 10) + (charSequence.charAt(i11) - '0'), 10);
                i10 += 3;
            } else {
                i10++;
                if (i10 < length) {
                    c1223a.m4578c((iCharAt * 10) + (charSequence.charAt(i10) - '0'), 7);
                    i10 = i11;
                } else {
                    c1223a.m4578c(iCharAt, 4);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private static int m9257i(EnumC2306b enumC2306b, C1223a c1223a, C1223a c1223a2, C2307c c2307c) {
        return c1223a.m4581h() + enumC2306b.m9033b(c2307c) + c1223a2.m4581h();
    }

    /* JADX INFO: renamed from: j */
    private static int m9258j(C2368b c2368b) {
        return AbstractC2370d.m9271a(c2368b) + AbstractC2370d.m9273c(c2368b) + AbstractC2370d.m9274d(c2368b) + AbstractC2370d.m9275e(c2368b);
    }

    /* JADX INFO: renamed from: k */
    private static int m9259k(C1223a c1223a, EnumC2305a enumC2305a, C2307c c2307c, C2368b c2368b) throws C0872h {
        int i10 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        int i11 = -1;
        for (int i12 = 0; i12 < 8; i12++) {
            AbstractC2371e.m9279a(c1223a, enumC2305a, c2307c, i12, c2368b);
            int iM9258j = m9258j(c2368b);
            if (iM9258j < i10) {
                i11 = i12;
                i10 = iM9258j;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: l */
    private static EnumC2306b m9260l(String str, String str2) {
        if ("Shift_JIS".equals(str2) && m9267s(str)) {
            return EnumC2306b.KANJI;
        }
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z11 = true;
            } else {
                if (m9264p(cCharAt) == -1) {
                    return EnumC2306b.BYTE;
                }
                z10 = true;
            }
        }
        if (z10) {
            return EnumC2306b.ALPHANUMERIC;
        }
        return z11 ? EnumC2306b.NUMERIC : EnumC2306b.BYTE;
    }

    /* JADX INFO: renamed from: m */
    private static C2307c m9261m(int i10, EnumC2305a enumC2305a) throws C0872h {
        for (int i11 = 1; i11 <= 40; i11++) {
            C2307c c2307cM9035e = C2307c.m9035e(i11);
            if (m9270v(i10, c2307cM9035e, enumC2305a)) {
                return c2307cM9035e;
            }
        }
        throw new C0872h("Data too big");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008d  */
    /* JADX INFO: renamed from: n */
    public static C2372f m9262n(String str, EnumC2305a enumC2305a, Map map) throws C0872h {
        C2307c c2307cM9268t;
        EnumC1225c enumC1225cM4594a;
        boolean z10 = map != null && map.containsKey(EnumC0867c.CHARACTER_SET);
        String string = z10 ? map.get(EnumC0867c.CHARACTER_SET).toString() : "ISO-8859-1";
        EnumC2306b enumC2306bM9260l = m9260l(str, string);
        C1223a c1223a = new C1223a();
        EnumC2306b enumC2306b = EnumC2306b.BYTE;
        if (enumC2306bM9260l == enumC2306b && z10 && (enumC1225cM4594a = EnumC1225c.m4594a(string)) != null) {
            m9252d(enumC1225cM4594a, c1223a);
        }
        if (map != null) {
            EnumC0867c enumC0867c = EnumC0867c.GS1_FORMAT;
            if (map.containsKey(enumC0867c) && Boolean.valueOf(map.get(enumC0867c).toString()).booleanValue()) {
                m9255g(EnumC2306b.FNC1_FIRST_POSITION, c1223a);
            }
        }
        m9255g(enumC2306bM9260l, c1223a);
        C1223a c1223a2 = new C1223a();
        m9251c(str, enumC2306bM9260l, c1223a2, string);
        if (map != null) {
            EnumC0867c enumC0867c2 = EnumC0867c.QR_VERSION;
            if (map.containsKey(enumC0867c2)) {
                c2307cM9268t = C2307c.m9035e(Integer.parseInt(map.get(enumC0867c2).toString()));
                if (!m9270v(m9257i(enumC2306bM9260l, c1223a, c1223a2, c2307cM9268t), c2307cM9268t, enumC2305a)) {
                    throw new C0872h("Data too big for requested version");
                }
            } else {
                c2307cM9268t = m9268t(enumC2305a, enumC2306bM9260l, c1223a, c1223a2);
            }
        } else {
            c2307cM9268t = m9268t(enumC2305a, enumC2306bM9260l, c1223a, c1223a2);
        }
        C1223a c1223a3 = new C1223a();
        c1223a3.m4577b(c1223a);
        m9254f(enumC2306bM9260l == enumC2306b ? c1223a2.m4582j() : str.length(), c2307cM9268t, enumC2306bM9260l, c1223a3);
        c1223a3.m4577b(c1223a2);
        C2307c.b bVarM9037c = c2307cM9268t.m9037c(enumC2305a);
        int iM9038d = c2307cM9268t.m9038d() - bVarM9037c.m9045d();
        m9269u(iM9038d, c1223a3);
        C1223a c1223aM9266r = m9266r(c1223a3, c2307cM9268t.m9038d(), iM9038d, bVarM9037c.m9044c());
        C2372f c2372f = new C2372f();
        c2372f.m9300c(enumC2305a);
        c2372f.m9303f(enumC2306bM9260l);
        c2372f.m9304g(c2307cM9268t);
        int iM9036b = c2307cM9268t.m9036b();
        C2368b c2368b = new C2368b(iM9036b, iM9036b);
        int iM9259k = m9259k(c1223aM9266r, enumC2305a, c2307cM9268t, c2368b);
        c2372f.m9301d(iM9259k);
        AbstractC2371e.m9279a(c1223aM9266r, enumC2305a, c2307cM9268t, iM9259k, c2368b);
        c2372f.m9302e(c2368b);
        return c2372f;
    }

    /* JADX INFO: renamed from: o */
    static byte[] m9263o(byte[] bArr, int i10) {
        int length = bArr.length;
        int[] iArr = new int[length + i10];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = bArr[i11] & 255;
        }
        new C1318c(C1316a.f4345l).m4939b(iArr, i10);
        byte[] bArr2 = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr2[i12] = (byte) iArr[length + i12];
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: p */
    static int m9264p(int i10) {
        int[] iArr = f8146a;
        if (i10 < iArr.length) {
            return iArr[i10];
        }
        return -1;
    }

    /* JADX INFO: renamed from: q */
    static void m9265q(int i10, int i11, int i12, int i13, int[] iArr, int[] iArr2) throws C0872h {
        if (i13 >= i12) {
            throw new C0872h("Block ID too large");
        }
        int i14 = i10 % i12;
        int i15 = i12 - i14;
        int i16 = i10 / i12;
        int i17 = i16 + 1;
        int i18 = i11 / i12;
        int i19 = i18 + 1;
        int i20 = i16 - i18;
        int i21 = i17 - i19;
        if (i20 != i21) {
            throw new C0872h("EC bytes mismatch");
        }
        if (i12 != i15 + i14) {
            throw new C0872h("RS blocks mismatch");
        }
        if (i10 != ((i18 + i20) * i15) + ((i19 + i21) * i14)) {
            throw new C0872h("Total bytes mismatch");
        }
        if (i13 < i15) {
            iArr[0] = i18;
            iArr2[0] = i20;
        } else {
            iArr[0] = i19;
            iArr2[0] = i21;
        }
    }

    /* JADX INFO: renamed from: r */
    static C1223a m9266r(C1223a c1223a, int i10, int i11, int i12) throws C0872h {
        if (c1223a.m4582j() != i11) {
            throw new C0872h("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i12);
        int i13 = 0;
        int i14 = 0;
        int iMax = 0;
        int iMax2 = 0;
        while (i13 < i12) {
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            int i15 = i10;
            int i16 = i11;
            int i17 = i12;
            m9265q(i15, i16, i17, i13, iArr, iArr2);
            int i18 = iArr[0];
            byte[] bArr = new byte[i18];
            c1223a.m4583l(i14 << 3, bArr, 0, i18);
            byte[] bArrM9263o = m9263o(bArr, iArr2[0]);
            arrayList.add(new C2367a(bArr, bArrM9263o));
            iMax = Math.max(iMax, i18);
            iMax2 = Math.max(iMax2, bArrM9263o.length);
            i14 += iArr[0];
            i13++;
            i10 = i15;
            i11 = i16;
            i12 = i17;
        }
        int i19 = i10;
        if (i11 != i14) {
            throw new C0872h("Data bytes does not match offset");
        }
        C1223a c1223a2 = new C1223a();
        for (int i20 = 0; i20 < iMax; i20++) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] bArrM9240a = ((C2367a) it.next()).m9240a();
                if (i20 < bArrM9240a.length) {
                    c1223a2.m4578c(bArrM9240a[i20], 8);
                }
            }
        }
        for (int i21 = 0; i21 < iMax2; i21++) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] bArrM9241b = ((C2367a) it2.next()).m9241b();
                if (i21 < bArrM9241b.length) {
                    c1223a2.m4578c(bArrM9241b[i21], 8);
                }
            }
        }
        if (i19 == c1223a2.m4582j()) {
            return c1223a2;
        }
        throw new C0872h("Interleaving error: " + i19 + " and " + c1223a2.m4582j() + " differ.");
    }

    /* JADX INFO: renamed from: s */
    private static boolean m9267s(String str) {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i10 = 0; i10 < length; i10 += 2) {
                int i11 = bytes[i10] & 255;
                if ((i11 < 129 || i11 > 159) && (i11 < 224 || i11 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: t */
    private static C2307c m9268t(EnumC2305a enumC2305a, EnumC2306b enumC2306b, C1223a c1223a, C1223a c1223a2) {
        return m9261m(m9257i(enumC2306b, c1223a, c1223a2, m9261m(m9257i(enumC2306b, c1223a, c1223a2, C2307c.m9035e(1)), enumC2305a)), enumC2305a);
    }

    /* JADX INFO: renamed from: u */
    static void m9269u(int i10, C1223a c1223a) throws C0872h {
        int i11 = i10 << 3;
        if (c1223a.m4581h() > i11) {
            throw new C0872h("data bits cannot fit in the QR Code" + c1223a.m4581h() + " > " + i11);
        }
        for (int i12 = 0; i12 < 4 && c1223a.m4581h() < i11; i12++) {
            c1223a.m4576a(false);
        }
        int iM4581h = c1223a.m4581h() & 7;
        if (iM4581h > 0) {
            while (iM4581h < 8) {
                c1223a.m4576a(false);
                iM4581h++;
            }
        }
        int iM4582j = i10 - c1223a.m4582j();
        for (int i13 = 0; i13 < iM4582j; i13++) {
            c1223a.m4578c((i13 & 1) == 0 ? 236 : 17, 8);
        }
        if (c1223a.m4581h() != i11) {
            throw new C0872h("Bits size does not equal capacity");
        }
    }

    /* JADX INFO: renamed from: v */
    private static boolean m9270v(int i10, C2307c c2307c, EnumC2305a enumC2305a) {
        return c2307c.m9038d() - c2307c.m9037c(enumC2305a).m9045d() >= (i10 + 7) / 8;
    }
}
