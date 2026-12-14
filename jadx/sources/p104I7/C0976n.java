package p104I7;

import android.util.Base64;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: I7.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0976n {

    /* JADX INFO: renamed from: c */
    private static char f3039c = 65535;

    /* JADX INFO: renamed from: a */
    private final CharBuffer f3040a;

    /* JADX INFO: renamed from: b */
    private final List f3041b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0976n(String str) {
        this(Collections.singletonList(str));
        Objects.requireNonNull(str, "input must not be null");
    }

    /* JADX INFO: renamed from: A */
    private int m3636A() {
        return this.f3040a.length();
    }

    /* JADX INFO: renamed from: C */
    private char m3637C() {
        return m3652l() ? this.f3040a.charAt(0) : f3039c;
    }

    /* JADX INFO: renamed from: D */
    private int m3638D() {
        return this.f3040a.position();
    }

    /* JADX INFO: renamed from: E */
    private void m3639E() {
        while (m3646f(" \t")) {
            m3641a();
        }
    }

    /* JADX INFO: renamed from: F */
    private void m3640F() {
        while (m3645e(' ')) {
            m3641a();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m3641a() {
        CharBuffer charBuffer = this.f3040a;
        charBuffer.position(charBuffer.position() + 1);
    }

    /* JADX INFO: renamed from: b */
    private void m3642b(String str) {
        if (m3652l()) {
            throw m3647g(String.format(str, Integer.valueOf(m3638D()), this.f3040a));
        }
    }

    /* JADX INFO: renamed from: c */
    private void m3643c() {
        CharBuffer charBuffer = this.f3040a;
        charBuffer.position(charBuffer.position() - 1);
    }

    /* JADX INFO: renamed from: d */
    private static String m3644d(String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < 0 || cCharAt > 127) {
                throw new C0975m(String.format("Invalid character in field line at position %d: '%c' (0x%04x) (input: %s)", Integer.valueOf(i10), Character.valueOf(cCharAt), Integer.valueOf(cCharAt), str), str, i10);
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: e */
    private boolean m3645e(char c10) {
        return m3652l() && this.f3040a.charAt(0) == c10;
    }

    /* JADX INFO: renamed from: f */
    private boolean m3646f(String str) {
        return m3652l() && str.indexOf(this.f3040a.charAt(0)) >= 0;
    }

    /* JADX INFO: renamed from: g */
    private C0975m m3647g(String str) {
        return new C0975m(str, this.f3040a);
    }

    /* JADX INFO: renamed from: h */
    private C0975m m3648h(String str, Throwable th) {
        return new C0975m(str, this.f3040a, th);
    }

    /* JADX INFO: renamed from: i */
    private static String m3649i(char c10) {
        String str;
        if (c10 == '\t') {
            str = "HTAB";
        } else {
            str = "'" + c10 + "'";
        }
        return String.format("%s (\\u%04x)", str, Integer.valueOf(c10));
    }

    /* JADX INFO: renamed from: j */
    private char m3650j() {
        return this.f3040a.get();
    }

    /* JADX INFO: renamed from: k */
    private char m3651k() {
        return m3652l() ? m3650j() : f3039c;
    }

    /* JADX INFO: renamed from: l */
    private boolean m3652l() {
        return this.f3040a.hasRemaining();
    }

    /* JADX INFO: renamed from: m */
    private C0963a m3653m() {
        char cM3651k = m3651k();
        if (cM3651k == f3039c) {
            throw m3647g("Missing data in Boolean");
        }
        if (cM3651k != '?') {
            m3643c();
            throw m3647g(String.format("Boolean must start with question mark, got '%c'", Character.valueOf(cM3651k)));
        }
        char cM3651k2 = m3651k();
        if (cM3651k2 == f3039c) {
            throw m3647g("Missing data in Boolean");
        }
        if (cM3651k2 == '0' || cM3651k2 == '1') {
            return C0963a.m3595e(cM3651k2 == '1');
        }
        m3643c();
        throw m3647g(String.format("Expected '0' or '1' in Boolean, found '%c'", Character.valueOf(cM3651k2)));
    }

    /* JADX INFO: renamed from: n */
    private C0964b m3654n() {
        if (m3651k() != ':') {
            throw m3647g("Byte Sequence must start with colon: " + ((Object) this.f3040a));
        }
        StringBuilder sb2 = new StringBuilder(m3636A());
        boolean z10 = false;
        while (m3652l() && !z10) {
            char cM3650j = m3650j();
            if (cM3650j == ':') {
                z10 = true;
            } else {
                if (!m3666z(cM3650j)) {
                    throw m3647g("Invalid Byte Sequence Character '" + cM3650j + "' at position " + m3638D());
                }
                sb2.append(cM3650j);
            }
        }
        if (z10) {
            try {
                return C0964b.m3601e(Base64.decode(sb2.toString(), 0));
            } catch (IllegalArgumentException e10) {
                throw m3648h(e10.getMessage(), e10);
            }
        }
        throw m3647g("Byte Sequence must end with COLON: '" + ((Object) sb2) + "'");
    }

    /* JADX INFO: renamed from: o */
    private List m3655o() {
        if (m3651k() != '(') {
            throw m3647g("Inner List must start with '(': " + ((Object) this.f3040a));
        }
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        while (m3652l() && !z10) {
            m3640F();
            if (m3637C() == ')') {
                m3641a();
                z10 = true;
            } else {
                arrayList.add(m3662v());
                char cM3637C = m3637C();
                if (cM3637C == f3039c) {
                    throw m3647g("Missing data in Inner List");
                }
                if (cM3637C != ' ' && cM3637C != ')') {
                    throw m3647g("Expected SP or ')' in Inner List, got: " + m3649i(cM3637C));
                }
            }
        }
        if (z10) {
            return arrayList;
        }
        throw m3647g("Inner List must end with ')': " + ((Object) this.f3040a));
    }

    /* JADX INFO: renamed from: p */
    private InterfaceC0971i m3656p() {
        int i10;
        StringBuilder sb2 = new StringBuilder(20);
        if (m3645e('-')) {
            m3641a();
            i10 = -1;
        } else {
            i10 = 1;
        }
        if (!m3646f("0123456789")) {
            throw m3647g("Illegal start for Integer or Decimal: '" + ((Object) this.f3040a) + "'");
        }
        boolean z10 = false;
        boolean z11 = false;
        while (m3652l() && !z10) {
            char cM3637C = m3637C();
            if (AbstractC0980r.m3679d(cM3637C)) {
                sb2.append(cM3637C);
                m3641a();
            } else if (z11 || cM3637C != '.') {
                z10 = true;
            } else {
                if (sb2.length() > 12) {
                    throw m3647g("Illegal position for decimal point in Decimal after '" + ((Object) sb2) + "'");
                }
                sb2.append(cM3637C);
                m3641a();
                z11 = true;
            }
            if (sb2.length() > (z11 ? 16 : 15)) {
                m3643c();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(z11 ? "Decimal" : "Integer");
                sb3.append(" too long: ");
                sb3.append(sb2.length());
                sb3.append(" characters");
                throw m3647g(sb3.toString());
            }
        }
        if (!z11) {
            return C0968f.m3614e(((long) i10) * Long.parseLong(sb2.toString()));
        }
        int iIndexOf = sb2.indexOf(".");
        int length = (sb2.length() - iIndexOf) - 1;
        if (length < 1) {
            m3643c();
            throw m3647g("Decimal must not end in '.'");
        }
        if (length == 1) {
            sb2.append("00");
        } else if (length == 2) {
            sb2.append("0");
        } else if (length > 3) {
            m3643c();
            throw m3647g("Maximum number of fractional digits is 3, found: " + length + ", in: " + ((Object) sb2));
        }
        sb2.deleteCharAt(iIndexOf);
        return C0965c.m3604e(((long) i10) * Long.parseLong(sb2.toString()));
    }

    /* JADX INFO: renamed from: q */
    private InterfaceC0969g m3657q() {
        if (!m3652l()) {
            throw m3647g("Empty string found when parsing Bare Item");
        }
        char cM3637C = m3637C();
        if (AbstractC0980r.m3679d(cM3637C) || cM3637C == '-') {
            return m3656p();
        }
        if (cM3637C == '\"') {
            return m3658r();
        }
        if (cM3637C == '?') {
            return m3653m();
        }
        if (cM3637C == '*' || AbstractC0980r.m3678c(cM3637C)) {
            return m3659s();
        }
        if (cM3637C == ':') {
            return m3654n();
        }
        throw m3647g("Unexpected start character in Bare Item: " + m3649i(cM3637C));
    }

    /* JADX INFO: renamed from: r */
    private C0977o m3658r() {
        if (m3651k() != '\"') {
            throw m3647g("String must start with double quote: '" + ((Object) this.f3040a) + "'");
        }
        StringBuilder sb2 = new StringBuilder(m3636A());
        while (m3652l()) {
            if (this.f3041b.contains(Integer.valueOf(m3638D()))) {
                throw m3647g("String crosses field line boundary at position " + m3638D());
            }
            char cM3650j = m3650j();
            if (cM3650j == '\\') {
                char cM3651k = m3651k();
                if (cM3651k == f3039c) {
                    throw m3647g("Incomplete escape sequence at position " + m3638D());
                }
                if (cM3651k != '\"' && cM3651k != '\\') {
                    m3643c();
                    throw m3647g("Invalid escape sequence character '" + cM3651k + "' at position " + m3638D());
                }
                sb2.append(cM3651k);
            } else {
                if (cM3650j == '\"') {
                    return C0977o.m3669f(sb2.toString());
                }
                if (cM3650j < ' ' || cM3650j >= 127) {
                    throw m3647g("Invalid character in String at position " + m3638D());
                }
                sb2.append(cM3650j);
            }
        }
        throw m3647g("Closing DQUOTE missing");
    }

    /* JADX INFO: renamed from: s */
    private C0978p m3659s() {
        char cM3651k = m3651k();
        if (cM3651k != '*' && !AbstractC0980r.m3678c(cM3651k)) {
            throw m3647g("Token must start with ALPHA or *: '" + ((Object) this.f3040a) + "'");
        }
        StringBuilder sb2 = new StringBuilder(m3636A());
        sb2.append(cM3651k);
        boolean z10 = false;
        while (m3652l() && !z10) {
            char cM3637C = m3637C();
            if (cM3637C <= ' ' || cM3637C >= 127 || "\"(),;<=>?@[\\]{}".indexOf(cM3637C) >= 0) {
                z10 = true;
            } else {
                m3641a();
                sb2.append(cM3637C);
            }
        }
        return C0978p.m3673f(sb2.toString());
    }

    /* JADX INFO: renamed from: t */
    private C0966d m3660t() {
        InterfaceC0970h interfaceC0970hMo3597b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z10 = false;
        while (m3652l() && !z10) {
            String strM3664x = m3664x();
            if (m3637C() == '=') {
                m3641a();
                interfaceC0970hMo3597b = m3663w();
            } else {
                interfaceC0970hMo3597b = C0963a.m3595e(true).mo3597b(m3665y());
            }
            linkedHashMap.put(strM3664x, interfaceC0970hMo3597b);
            m3639E();
            if (m3652l()) {
                char cM3650j = m3650j();
                if (cM3650j != ',') {
                    m3643c();
                    throw m3647g("Expected COMMA in Dictionary, found: " + m3649i(cM3650j));
                }
                m3639E();
                if (!m3652l()) {
                    throw m3647g("Found trailing COMMA in Dictionary");
                }
            } else {
                z10 = true;
            }
        }
        return C0966d.m3608f(linkedHashMap);
    }

    /* JADX INFO: renamed from: u */
    private C0967e m3661u() {
        List listM3655o = m3655o();
        return C0967e.m3611e(listM3655o).m3613f(m3665y());
    }

    /* JADX INFO: renamed from: v */
    private InterfaceC0969g m3662v() {
        return m3657q().mo3597b(m3665y());
    }

    /* JADX INFO: renamed from: w */
    private InterfaceC0970h m3663w() {
        return m3637C() == '(' ? m3661u() : m3662v();
    }

    /* JADX INFO: renamed from: x */
    private String m3664x() {
        char cM3651k = m3651k();
        if (cM3651k == f3039c) {
            throw m3647g("Missing data in Key");
        }
        if (cM3651k != '*' && !AbstractC0980r.m3680e(cM3651k)) {
            m3643c();
            throw m3647g("Key must start with LCALPHA or '*': " + m3649i(cM3651k));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(cM3651k);
        boolean z10 = false;
        while (m3652l() && !z10) {
            char cM3637C = m3637C();
            if (AbstractC0980r.m3680e(cM3637C) || AbstractC0980r.m3679d(cM3637C) || cM3637C == '_' || cM3637C == '-' || cM3637C == '.' || cM3637C == '*') {
                sb2.append(cM3637C);
                m3641a();
            } else {
                z10 = true;
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: y */
    private C0973k m3665y() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z10 = false;
        while (m3652l() && !z10) {
            if (m3637C() != ';') {
                z10 = true;
            } else {
                m3641a();
                m3640F();
                String strM3664x = m3664x();
                InterfaceC0969g interfaceC0969gM3595e = C0963a.m3595e(true);
                if (m3637C() == '=') {
                    m3641a();
                    interfaceC0969gM3595e = m3657q();
                }
                linkedHashMap.put(strM3664x, interfaceC0969gM3595e);
            }
        }
        return C0973k.m3622p(linkedHashMap);
    }

    /* JADX INFO: renamed from: z */
    private static boolean m3666z(char c10) {
        return AbstractC0980r.m3678c(c10) || AbstractC0980r.m3679d(c10) || c10 == '+' || c10 == '/' || c10 == '=';
    }

    /* JADX INFO: renamed from: B */
    public C0966d m3667B() {
        m3640F();
        C0966d c0966dM3660t = m3660t();
        m3640F();
        m3642b("Extra characters in string parsed as Dictionary");
        return c0966dM3660t;
    }

    public C0976n(Iterable iterable) {
        List arrayList = Collections.EMPTY_LIST;
        Objects.requireNonNull(iterable, "fieldLines must not be null");
        Iterator it = iterable.iterator();
        String strM3644d = null;
        StringBuilder sb2 = null;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (strM3644d == null) {
                strM3644d = m3644d(str);
            } else {
                if (sb2 == null) {
                    sb2 = new StringBuilder();
                    sb2.append(strM3644d);
                }
                arrayList = arrayList.size() == 0 ? new ArrayList() : arrayList;
                arrayList.add(Integer.valueOf(sb2.length()));
                sb2.append(",");
                sb2.append(m3644d(str));
            }
        }
        if (strM3644d == null && sb2 == null) {
            throw new C0975m("Empty input", "", 0);
        }
        this.f3040a = CharBuffer.wrap(sb2 != null ? sb2 : strM3644d);
        this.f3041b = arrayList;
    }
}
