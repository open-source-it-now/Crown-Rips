package io.sentry.vendor.gson.stream;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;

/* JADX INFO: renamed from: io.sentry.vendor.gson.stream.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7717a implements Closeable {

    /* JADX INFO: renamed from: a */
    private final Reader f29917a;

    /* JADX INFO: renamed from: o */
    private long f29925o;

    /* JADX INFO: renamed from: p */
    private int f29926p;

    /* JADX INFO: renamed from: q */
    private String f29927q;

    /* JADX INFO: renamed from: r */
    private int[] f29928r;

    /* JADX INFO: renamed from: t */
    private String[] f29930t;

    /* JADX INFO: renamed from: u */
    private int[] f29931u;

    /* JADX INFO: renamed from: b */
    private boolean f29918b = false;

    /* JADX INFO: renamed from: c */
    private final char[] f29919c = new char[UserVerificationMethods.USER_VERIFY_ALL];

    /* JADX INFO: renamed from: d */
    private int f29920d = 0;

    /* JADX INFO: renamed from: e */
    private int f29921e = 0;

    /* JADX INFO: renamed from: f */
    private int f29922f = 0;

    /* JADX INFO: renamed from: i */
    private int f29923i = 0;

    /* JADX INFO: renamed from: n */
    int f29924n = 0;

    /* JADX INFO: renamed from: s */
    private int f29929s = 1;

    public C7717a(Reader reader) {
        int[] iArr = new int[32];
        this.f29928r = iArr;
        iArr[0] = 6;
        this.f29930t = new String[32];
        this.f29931u = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.f29917a = reader;
    }

    /* JADX INFO: renamed from: B */
    private String m33520B(char c10) throws IOException {
        int i10;
        char[] cArr = this.f29919c;
        StringBuilder sb2 = null;
        do {
            int i11 = this.f29920d;
            int i12 = this.f29921e;
            while (true) {
                int i13 = i12;
                i10 = i11;
                while (true) {
                    if (i11 < i13) {
                        int i14 = i11 + 1;
                        char c11 = cArr[i11];
                        if (c11 == c10) {
                            this.f29920d = i14;
                            int i15 = (i14 - i10) - 1;
                            if (sb2 == null) {
                                return new String(cArr, i10, i15);
                            }
                            sb2.append(cArr, i10, i15);
                            return sb2.toString();
                        }
                        if (c11 == '\\') {
                            this.f29920d = i14;
                            int i16 = i14 - i10;
                            int i17 = i16 - 1;
                            if (sb2 == null) {
                                sb2 = new StringBuilder(Math.max(i16 * 2, 16));
                            }
                            sb2.append(cArr, i10, i17);
                            sb2.append(m33524Y0());
                            i11 = this.f29920d;
                            i12 = this.f29921e;
                        } else {
                            if (c11 == '\n') {
                                this.f29922f++;
                                this.f29923i = i14;
                            }
                            i11 = i14;
                        }
                    }
                }
            }
            if (sb2 == null) {
                sb2 = new StringBuilder(Math.max((i11 - i10) * 2, 16));
            }
            sb2.append(cArr, i10, i11 - i10);
            this.f29920d = i11;
        } while (m33529i(1));
        throw m33533q1("Unterminated string");
    }

    /* JADX INFO: renamed from: C0 */
    private void m33521C0(int i10) {
        int i11 = this.f29929s;
        int[] iArr = this.f29928r;
        if (i11 == iArr.length) {
            int i12 = i11 * 2;
            this.f29928r = Arrays.copyOf(iArr, i12);
            this.f29931u = Arrays.copyOf(this.f29931u, i12);
            this.f29930t = (String[]) Arrays.copyOf(this.f29930t, i12);
        }
        int[] iArr2 = this.f29928r;
        int i13 = this.f29929s;
        this.f29929s = i13 + 1;
        iArr2[i13] = i10;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX INFO: renamed from: F */
    private String m33522F() throws IOException {
        String string;
        StringBuilder sb2 = null;
        int i10 = 0;
        while (true) {
            int i11 = 0;
            while (true) {
                int i12 = this.f29920d;
                if (i12 + i11 < this.f29921e) {
                    char c10 = this.f29919c[i12 + i11];
                    if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                        if (c10 != '#') {
                            if (c10 != ',') {
                                if (c10 != '/' && c10 != '=') {
                                    if (c10 != '{' && c10 != '}' && c10 != ':') {
                                        if (c10 != ';') {
                                            switch (c10) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i11++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        m33525c();
                    }
                    i10 = i11;
                } else if (i11 >= this.f29919c.length) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i11, 16));
                    }
                    sb2.append(this.f29919c, this.f29920d, i11);
                    this.f29920d += i11;
                    if (!m33529i(1)) {
                    }
                } else if (!m33529i(i11 + 1)) {
                    i10 = i11;
                }
                if (sb2 == null) {
                    string = new String(this.f29919c, this.f29920d, i10);
                } else {
                    sb2.append(this.f29919c, this.f29920d, i10);
                    string = sb2.toString();
                }
                this.f29920d += i10;
                return string;
            }
        }
    }

    /* JADX INFO: renamed from: U */
    private int m33523U() {
        String str;
        String str2;
        int i10;
        char c10 = this.f29919c[this.f29920d];
        if (c10 == 't' || c10 == 'T') {
            str = "true";
            str2 = "TRUE";
            i10 = 5;
        } else if (c10 == 'f' || c10 == 'F') {
            str = "false";
            str2 = "FALSE";
            i10 = 6;
        } else {
            if (c10 != 'n' && c10 != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i10 = 7;
        }
        int length = str.length();
        for (int i11 = 1; i11 < length; i11++) {
            if (this.f29920d + i11 >= this.f29921e && !m33529i(i11 + 1)) {
                return 0;
            }
            char c11 = this.f29919c[this.f29920d + i11];
            if (c11 != str.charAt(i11) && c11 != str2.charAt(i11)) {
                return 0;
            }
        }
        if ((this.f29920d + length < this.f29921e || m33529i(length + 1)) && m33530j(this.f29919c[this.f29920d + length])) {
            return 0;
        }
        this.f29920d += length;
        this.f29924n = i10;
        return i10;
    }

    /* JADX INFO: renamed from: Y0 */
    private char m33524Y0() throws IOException {
        int i10;
        if (this.f29920d == this.f29921e && !m33529i(1)) {
            throw m33533q1("Unterminated escape sequence");
        }
        char[] cArr = this.f29919c;
        int i11 = this.f29920d;
        int i12 = i11 + 1;
        this.f29920d = i12;
        char c10 = cArr[i11];
        if (c10 == '\n') {
            this.f29922f++;
            this.f29923i = i12;
            return c10;
        }
        if (c10 == '\"' || c10 == '\'' || c10 == '/' || c10 == '\\') {
            return c10;
        }
        if (c10 == 'b') {
            return '\b';
        }
        if (c10 == 'f') {
            return '\f';
        }
        if (c10 == 'n') {
            return '\n';
        }
        if (c10 == 'r') {
            return '\r';
        }
        if (c10 == 't') {
            return '\t';
        }
        if (c10 != 'u') {
            throw m33533q1("Invalid escape sequence");
        }
        if (i11 + 5 > this.f29921e && !m33529i(4)) {
            throw m33533q1("Unterminated escape sequence");
        }
        int i13 = this.f29920d;
        int i14 = i13 + 4;
        char c11 = 0;
        while (i13 < i14) {
            char c12 = this.f29919c[i13];
            char c13 = (char) (c11 << 4);
            if (c12 >= '0' && c12 <= '9') {
                i10 = c12 - '0';
            } else if (c12 >= 'a' && c12 <= 'f') {
                i10 = c12 - 'W';
            } else {
                if (c12 < 'A' || c12 > 'F') {
                    throw new NumberFormatException("\\u" + new String(this.f29919c, this.f29920d, 4));
                }
                i10 = c12 - '7';
            }
            c11 = (char) (c13 + i10);
            i13++;
        }
        this.f29920d += 4;
        return c11;
    }

    /* JADX INFO: renamed from: c */
    private void m33525c() throws IOException {
        if (!this.f29918b) {
            throw m33533q1("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* JADX INFO: renamed from: f1 */
    private void m33526f1(char c10) throws IOException {
        char[] cArr = this.f29919c;
        do {
            int i10 = this.f29920d;
            int i11 = this.f29921e;
            while (i10 < i11) {
                int i12 = i10 + 1;
                char c11 = cArr[i10];
                if (c11 == c10) {
                    this.f29920d = i12;
                    return;
                }
                if (c11 == '\\') {
                    this.f29920d = i12;
                    m33524Y0();
                    i10 = this.f29920d;
                    i11 = this.f29921e;
                } else {
                    if (c11 == '\n') {
                        this.f29922f++;
                        this.f29923i = i12;
                    }
                    i10 = i12;
                }
            }
            this.f29920d = i10;
        } while (m33529i(1));
        throw m33533q1("Unterminated string");
    }

    /* JADX INFO: renamed from: g */
    private void m33527g() throws IOException {
        m33534v(true);
        int i10 = this.f29920d;
        int i11 = i10 - 1;
        this.f29920d = i11;
        if (i10 + 4 <= this.f29921e || m33529i(5)) {
            char[] cArr = this.f29919c;
            if (cArr[i11] == ')' && cArr[i10] == ']' && cArr[i10 + 1] == '}' && cArr[i10 + 2] == '\'' && cArr[i10 + 3] == '\n') {
                this.f29920d += 5;
            }
        }
    }

    /* JADX INFO: renamed from: g1 */
    private boolean m33528g1(String str) {
        int length = str.length();
        while (true) {
            if (this.f29920d + length > this.f29921e && !m33529i(length)) {
                return false;
            }
            char[] cArr = this.f29919c;
            int i10 = this.f29920d;
            if (cArr[i10] != '\n') {
                for (int i11 = 0; i11 < length; i11++) {
                    if (this.f29919c[this.f29920d + i11] == str.charAt(i11)) {
                    }
                }
                return true;
            }
            this.f29922f++;
            this.f29923i = i10 + 1;
            this.f29920d++;
        }
    }

    /* JADX INFO: renamed from: i */
    private boolean m33529i(int i10) throws IOException {
        int i11;
        int i12;
        char[] cArr = this.f29919c;
        int i13 = this.f29923i;
        int i14 = this.f29920d;
        this.f29923i = i13 - i14;
        int i15 = this.f29921e;
        if (i15 != i14) {
            int i16 = i15 - i14;
            this.f29921e = i16;
            System.arraycopy(cArr, i14, cArr, 0, i16);
        } else {
            this.f29921e = 0;
        }
        this.f29920d = 0;
        do {
            Reader reader = this.f29917a;
            int i17 = this.f29921e;
            int i18 = reader.read(cArr, i17, cArr.length - i17);
            if (i18 == -1) {
                return false;
            }
            i11 = this.f29921e + i18;
            this.f29921e = i11;
            if (this.f29922f == 0 && (i12 = this.f29923i) == 0 && i11 > 0 && cArr[0] == 65279) {
                this.f29920d++;
                this.f29923i = i12 + 1;
                i10++;
            }
        } while (i11 < i10);
        return true;
    }

    /* JADX INFO: renamed from: j */
    private boolean m33530j(char c10) throws IOException {
        if (c10 == '\t' || c10 == '\n' || c10 == '\f' || c10 == '\r' || c10 == ' ') {
            return false;
        }
        if (c10 != '#') {
            if (c10 == ',') {
                return false;
            }
            if (c10 != '/' && c10 != '=') {
                if (c10 == '{' || c10 == '}' || c10 == ':') {
                    return false;
                }
                if (c10 != ';') {
                    switch (c10) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m33525c();
        return false;
    }

    /* JADX INFO: renamed from: k1 */
    private void m33531k1() {
        char c10;
        do {
            if (this.f29920d >= this.f29921e && !m33529i(1)) {
                return;
            }
            char[] cArr = this.f29919c;
            int i10 = this.f29920d;
            int i11 = i10 + 1;
            this.f29920d = i11;
            c10 = cArr[i10];
            if (c10 == '\n') {
                this.f29922f++;
                this.f29923i = i11;
                return;
            }
        } while (c10 != '\r');
    }

    /* JADX INFO: renamed from: m1 */
    private void m33532m1() throws IOException {
        do {
            int i10 = 0;
            while (true) {
                int i11 = this.f29920d;
                if (i11 + i10 < this.f29921e) {
                    char c10 = this.f29919c[i11 + i10];
                    if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                        if (c10 != '#') {
                            if (c10 != ',') {
                                if (c10 != '/' && c10 != '=') {
                                    if (c10 != '{' && c10 != '}' && c10 != ':') {
                                        if (c10 != ';') {
                                            switch (c10) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i10++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        m33525c();
                    }
                    this.f29920d += i10;
                    return;
                }
                this.f29920d = i11 + i10;
            }
        } while (m33529i(1));
    }

    /* JADX INFO: renamed from: q1 */
    private IOException m33533q1(String str) throws C7720d {
        throw new C7720d(str + m33541o());
    }

    /* JADX INFO: renamed from: v */
    private int m33534v(boolean z10) throws IOException {
        char[] cArr = this.f29919c;
        int i10 = this.f29920d;
        int i11 = this.f29921e;
        while (true) {
            if (i10 == i11) {
                this.f29920d = i10;
                if (!m33529i(1)) {
                    if (!z10) {
                        return -1;
                    }
                    throw new EOFException("End of input" + m33541o());
                }
                i10 = this.f29920d;
                i11 = this.f29921e;
            }
            int i12 = i10 + 1;
            char c10 = cArr[i10];
            if (c10 == '\n') {
                this.f29922f++;
                this.f29923i = i12;
            } else if (c10 != ' ' && c10 != '\r' && c10 != '\t') {
                if (c10 == '/') {
                    this.f29920d = i12;
                    if (i12 == i11) {
                        this.f29920d = i10;
                        boolean zM33529i = m33529i(2);
                        this.f29920d++;
                        if (!zM33529i) {
                        }
                        return c10;
                    }
                    m33525c();
                    int i13 = this.f29920d;
                    char c11 = cArr[i13];
                    if (c11 == '*') {
                        this.f29920d = i13 + 1;
                        if (!m33528g1("*/")) {
                            throw m33533q1("Unterminated comment");
                        }
                        i10 = this.f29920d + 2;
                        i11 = this.f29921e;
                    } else {
                        if (c11 != '/') {
                            return c10;
                        }
                        this.f29920d = i13 + 1;
                        m33531k1();
                        i10 = this.f29920d;
                        i11 = this.f29921e;
                    }
                } else {
                    if (c10 != '#') {
                        this.f29920d = i12;
                        return c10;
                    }
                    this.f29920d = i12;
                    m33525c();
                    m33531k1();
                    i10 = this.f29920d;
                    i11 = this.f29921e;
                }
            }
            i10 = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:85:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00da  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e1  */
    /* JADX INFO: renamed from: x0 */
    private int m33535x0() {
        char c10;
        int i10;
        char[] cArr = this.f29919c;
        int i11 = this.f29920d;
        int i12 = this.f29921e;
        int i13 = 0;
        int i14 = 0;
        char c11 = 0;
        boolean z10 = false;
        int i15 = 1;
        long j10 = 0;
        while (true) {
            char c12 = 2;
            if (i11 + i14 != i12) {
                c10 = cArr[i11 + i14];
                i10 = i13;
                if (c10 != '+') {
                    if (c10 != 'E' || c10 == 'e') {
                        if (c11 == 2 && c11 != 4) {
                            return i10;
                        }
                        c11 = 5;
                    } else if (c10 == '-') {
                        c12 = 6;
                        if (c11 == 0) {
                            c11 = 1;
                            z10 = true;
                        } else if (c11 != 5) {
                            return i10;
                        }
                    } else if (c10 != '.') {
                        if (c10 < '0' || c10 > '9') {
                            if (!m33530j(c10)) {
                                break;
                            }
                            return i10;
                        }
                        if (c11 == 1 || c11 == 0) {
                            j10 = -(c10 - '0');
                        } else if (c11 == 2) {
                            if (j10 == 0) {
                                return i10;
                            }
                            long j11 = (10 * j10) - ((long) (c10 - '0'));
                            i15 &= (j10 > -922337203685477580L || (j10 == -922337203685477580L && j11 < j10)) ? 1 : i10;
                            j10 = j11;
                        } else if (c11 == 3) {
                            c11 = 4;
                        } else if (c11 == 5 || c11 == 6) {
                            c11 = 7;
                        }
                    } else {
                        if (c11 != 2) {
                            return i10;
                        }
                        c11 = 3;
                    }
                    i14++;
                    i13 = i10;
                } else {
                    c12 = 6;
                    if (c11 != 5) {
                        return i10;
                    }
                }
                c11 = c12;
                i14++;
                i13 = i10;
            } else {
                if (i14 == cArr.length) {
                    return i13;
                }
                if (!m33529i(i14 + 1)) {
                    i10 = i13;
                    break;
                }
                i11 = this.f29920d;
                i12 = this.f29921e;
                c10 = cArr[i11 + i14];
                i10 = i13;
                if (c10 != '+') {
                    if (c10 != 'E') {
                        if (c11 == 2) {
                        }
                        c11 = 5;
                    } else {
                        if (c11 == 2) {
                        }
                        c11 = 5;
                    }
                    i14++;
                    i13 = i10;
                } else {
                    c12 = 6;
                    if (c11 != 5) {
                        return i10;
                    }
                }
                c11 = c12;
                i14++;
                i13 = i10;
            }
        }
        if (c11 == 2 && i15 != 0 && ((j10 != Long.MIN_VALUE || z10) && (j10 != 0 || !z10))) {
            if (!z10) {
                j10 = -j10;
            }
            this.f29925o = j10;
            this.f29920d += i14;
            this.f29924n = 15;
            return 15;
        }
        if (c11 != 2 && c11 != 4 && c11 != 7) {
            return i10;
        }
        this.f29926p = i14;
        this.f29924n = 16;
        return 16;
    }

    /* JADX INFO: renamed from: A */
    public void m33536A() throws IOException {
        int iM33539h = this.f29924n;
        if (iM33539h == 0) {
            iM33539h = m33539h();
        }
        if (iM33539h == 7) {
            this.f29924n = 0;
            int[] iArr = this.f29931u;
            int i10 = this.f29929s - 1;
            iArr[i10] = iArr[i10] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + peek() + m33541o());
    }

    /* JADX INFO: renamed from: I */
    public String m33537I() throws IOException {
        String str;
        int iM33539h = this.f29924n;
        if (iM33539h == 0) {
            iM33539h = m33539h();
        }
        if (iM33539h == 10) {
            str = m33522F();
        } else if (iM33539h == 8) {
            str = m33520B('\'');
        } else if (iM33539h == 9) {
            str = m33520B('\"');
        } else if (iM33539h == 11) {
            str = this.f29927q;
            this.f29927q = null;
        } else if (iM33539h == 15) {
            str = Long.toString(this.f29925o);
        } else {
            if (iM33539h != 16) {
                throw new IllegalStateException("Expected a string but was " + peek() + m33541o());
            }
            str = new String(this.f29919c, this.f29920d, this.f29926p);
            this.f29920d += this.f29926p;
        }
        this.f29924n = 0;
        int[] iArr = this.f29931u;
        int i10 = this.f29929s - 1;
        iArr[i10] = iArr[i10] + 1;
        return str;
    }

    /* JADX INFO: renamed from: O */
    public void m33538O() throws IOException {
        int i10 = 0;
        do {
            int iM33539h = this.f29924n;
            if (iM33539h == 0) {
                iM33539h = m33539h();
            }
            if (iM33539h == 3) {
                m33521C0(1);
            } else {
                if (iM33539h == 1) {
                    m33521C0(3);
                } else if (iM33539h == 4 || iM33539h == 2) {
                    this.f29929s--;
                    i10--;
                } else if (iM33539h == 14 || iM33539h == 10) {
                    m33532m1();
                } else if (iM33539h == 8 || iM33539h == 12) {
                    m33526f1('\'');
                } else if (iM33539h == 9 || iM33539h == 13) {
                    m33526f1('\"');
                } else if (iM33539h == 16) {
                    this.f29920d += this.f29926p;
                }
                this.f29924n = 0;
            }
            i10++;
            this.f29924n = 0;
        } while (i10 != 0);
        int[] iArr = this.f29931u;
        int i11 = this.f29929s;
        int i12 = i11 - 1;
        iArr[i12] = iArr[i12] + 1;
        this.f29930t[i11 - 1] = "null";
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f29924n = 0;
        this.f29928r[0] = 8;
        this.f29929s = 1;
        this.f29917a.close();
    }

    /* JADX INFO: renamed from: h */
    int m33539h() throws IOException {
        int iM33534v;
        int[] iArr = this.f29928r;
        int i10 = this.f29929s;
        int i11 = iArr[i10 - 1];
        if (i11 == 1) {
            iArr[i10 - 1] = 2;
        } else if (i11 == 2) {
            int iM33534v2 = m33534v(true);
            if (iM33534v2 != 44) {
                if (iM33534v2 != 59) {
                    if (iM33534v2 != 93) {
                        throw m33533q1("Unterminated array");
                    }
                    this.f29924n = 4;
                    return 4;
                }
                m33525c();
            }
        } else {
            if (i11 == 3 || i11 == 5) {
                iArr[i10 - 1] = 4;
                if (i11 == 5 && (iM33534v = m33534v(true)) != 44) {
                    if (iM33534v != 59) {
                        if (iM33534v != 125) {
                            throw m33533q1("Unterminated object");
                        }
                        this.f29924n = 2;
                        return 2;
                    }
                    m33525c();
                }
                int iM33534v3 = m33534v(true);
                if (iM33534v3 == 34) {
                    this.f29924n = 13;
                    return 13;
                }
                if (iM33534v3 == 39) {
                    m33525c();
                    this.f29924n = 12;
                    return 12;
                }
                if (iM33534v3 == 125) {
                    if (i11 == 5) {
                        throw m33533q1("Expected name");
                    }
                    this.f29924n = 2;
                    return 2;
                }
                m33525c();
                this.f29920d--;
                if (!m33530j((char) iM33534v3)) {
                    throw m33533q1("Expected name");
                }
                this.f29924n = 14;
                return 14;
            }
            if (i11 == 4) {
                iArr[i10 - 1] = 5;
                int iM33534v4 = m33534v(true);
                if (iM33534v4 != 58) {
                    if (iM33534v4 != 61) {
                        throw m33533q1("Expected ':'");
                    }
                    m33525c();
                    if (this.f29920d < this.f29921e || m33529i(1)) {
                        char[] cArr = this.f29919c;
                        int i12 = this.f29920d;
                        if (cArr[i12] == '>') {
                            this.f29920d = i12 + 1;
                        }
                    }
                }
            } else if (i11 == 6) {
                if (this.f29918b) {
                    m33527g();
                }
                this.f29928r[this.f29929s - 1] = 7;
            } else if (i11 == 7) {
                if (m33534v(false) == -1) {
                    this.f29924n = 17;
                    return 17;
                }
                m33525c();
                this.f29920d--;
            } else if (i11 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM33534v5 = m33534v(true);
        if (iM33534v5 == 34) {
            this.f29924n = 9;
            return 9;
        }
        if (iM33534v5 == 39) {
            m33525c();
            this.f29924n = 8;
            return 8;
        }
        if (iM33534v5 != 44 && iM33534v5 != 59) {
            if (iM33534v5 == 91) {
                this.f29924n = 3;
                return 3;
            }
            if (iM33534v5 != 93) {
                if (iM33534v5 == 123) {
                    this.f29924n = 1;
                    return 1;
                }
                this.f29920d--;
                int iM33523U = m33523U();
                if (iM33523U != 0) {
                    return iM33523U;
                }
                int iM33535x0 = m33535x0();
                if (iM33535x0 != 0) {
                    return iM33535x0;
                }
                if (!m33530j(this.f29919c[this.f29920d])) {
                    throw m33533q1("Expected value");
                }
                m33525c();
                this.f29924n = 10;
                return 10;
            }
            if (i11 == 1) {
                this.f29924n = 4;
                return 4;
            }
        }
        if (i11 != 1 && i11 != 2) {
            throw m33533q1("Unexpected value");
        }
        m33525c();
        this.f29920d--;
        this.f29924n = 7;
        return 7;
    }

    public boolean hasNext() throws IOException {
        int iM33539h = this.f29924n;
        if (iM33539h == 0) {
            iM33539h = m33539h();
        }
        return (iM33539h == 2 || iM33539h == 4) ? false : true;
    }

    /* JADX INFO: renamed from: m */
    public final void m33540m(boolean z10) {
        this.f29918b = z10;
    }

    public double nextDouble() throws IOException {
        int iM33539h = this.f29924n;
        if (iM33539h == 0) {
            iM33539h = m33539h();
        }
        if (iM33539h == 15) {
            this.f29924n = 0;
            int[] iArr = this.f29931u;
            int i10 = this.f29929s - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f29925o;
        }
        if (iM33539h == 16) {
            this.f29927q = new String(this.f29919c, this.f29920d, this.f29926p);
            this.f29920d += this.f29926p;
        } else if (iM33539h == 8 || iM33539h == 9) {
            this.f29927q = m33520B(iM33539h == 8 ? '\'' : '\"');
        } else if (iM33539h == 10) {
            this.f29927q = m33522F();
        } else if (iM33539h != 11) {
            throw new IllegalStateException("Expected a double but was " + peek() + m33541o());
        }
        this.f29924n = 11;
        double d10 = Double.parseDouble(this.f29927q);
        if (!this.f29918b && (Double.isNaN(d10) || Double.isInfinite(d10))) {
            throw new C7720d("JSON forbids NaN and infinities: " + d10 + m33541o());
        }
        this.f29927q = null;
        this.f29924n = 0;
        int[] iArr2 = this.f29931u;
        int i11 = this.f29929s - 1;
        iArr2[i11] = iArr2[i11] + 1;
        return d10;
    }

    public int nextInt() throws IOException {
        int iM33539h = this.f29924n;
        if (iM33539h == 0) {
            iM33539h = m33539h();
        }
        if (iM33539h == 15) {
            long j10 = this.f29925o;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f29924n = 0;
                int[] iArr = this.f29931u;
                int i11 = this.f29929s - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new NumberFormatException("Expected an int but was " + this.f29925o + m33541o());
        }
        if (iM33539h == 16) {
            this.f29927q = new String(this.f29919c, this.f29920d, this.f29926p);
            this.f29920d += this.f29926p;
        } else {
            if (iM33539h != 8 && iM33539h != 9 && iM33539h != 10) {
                throw new IllegalStateException("Expected an int but was " + peek() + m33541o());
            }
            if (iM33539h == 10) {
                this.f29927q = m33522F();
            } else {
                this.f29927q = m33520B(iM33539h == 8 ? '\'' : '\"');
            }
            try {
                int i12 = Integer.parseInt(this.f29927q);
                this.f29924n = 0;
                int[] iArr2 = this.f29931u;
                int i13 = this.f29929s - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        }
        this.f29924n = 11;
        double d10 = Double.parseDouble(this.f29927q);
        int i14 = (int) d10;
        if (i14 != d10) {
            throw new NumberFormatException("Expected an int but was " + this.f29927q + m33541o());
        }
        this.f29927q = null;
        this.f29924n = 0;
        int[] iArr3 = this.f29931u;
        int i15 = this.f29929s - 1;
        iArr3[i15] = iArr3[i15] + 1;
        return i14;
    }

    public long nextLong() throws IOException {
        int iM33539h = this.f29924n;
        if (iM33539h == 0) {
            iM33539h = m33539h();
        }
        if (iM33539h == 15) {
            this.f29924n = 0;
            int[] iArr = this.f29931u;
            int i10 = this.f29929s - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f29925o;
        }
        if (iM33539h == 16) {
            this.f29927q = new String(this.f29919c, this.f29920d, this.f29926p);
            this.f29920d += this.f29926p;
        } else {
            if (iM33539h != 8 && iM33539h != 9 && iM33539h != 10) {
                throw new IllegalStateException("Expected a long but was " + peek() + m33541o());
            }
            if (iM33539h == 10) {
                this.f29927q = m33522F();
            } else {
                this.f29927q = m33520B(iM33539h == 8 ? '\'' : '\"');
            }
            try {
                long j10 = Long.parseLong(this.f29927q);
                this.f29924n = 0;
                int[] iArr2 = this.f29931u;
                int i11 = this.f29929s - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return j10;
            } catch (NumberFormatException unused) {
            }
        }
        this.f29924n = 11;
        double d10 = Double.parseDouble(this.f29927q);
        long j11 = (long) d10;
        if (j11 != d10) {
            throw new NumberFormatException("Expected a long but was " + this.f29927q + m33541o());
        }
        this.f29927q = null;
        this.f29924n = 0;
        int[] iArr3 = this.f29931u;
        int i12 = this.f29929s - 1;
        iArr3[i12] = iArr3[i12] + 1;
        return j11;
    }

    /* JADX INFO: renamed from: o */
    String m33541o() {
        return " at line " + (this.f29922f + 1) + " column " + ((this.f29920d - this.f29923i) + 1) + " path " + m33544t();
    }

    /* JADX INFO: renamed from: p */
    public boolean m33542p() throws IOException {
        int iM33539h = this.f29924n;
        if (iM33539h == 0) {
            iM33539h = m33539h();
        }
        if (iM33539h == 5) {
            this.f29924n = 0;
            int[] iArr = this.f29931u;
            int i10 = this.f29929s - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iM33539h == 6) {
            this.f29924n = 0;
            int[] iArr2 = this.f29931u;
            int i11 = this.f29929s - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + peek() + m33541o());
    }

    public EnumC7718b peek() throws IOException {
        int iM33539h = this.f29924n;
        if (iM33539h == 0) {
            iM33539h = m33539h();
        }
        switch (iM33539h) {
            case 1:
                return EnumC7718b.BEGIN_OBJECT;
            case 2:
                return EnumC7718b.END_OBJECT;
            case 3:
                return EnumC7718b.BEGIN_ARRAY;
            case 4:
                return EnumC7718b.END_ARRAY;
            case 5:
            case 6:
                return EnumC7718b.BOOLEAN;
            case 7:
                return EnumC7718b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return EnumC7718b.STRING;
            case 12:
            case 13:
            case 14:
                return EnumC7718b.NAME;
            case 15:
            case 16:
                return EnumC7718b.NUMBER;
            case 17:
                return EnumC7718b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: q */
    public void m33543q() throws IOException {
        int iM33539h = this.f29924n;
        if (iM33539h == 0) {
            iM33539h = m33539h();
        }
        if (iM33539h != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + peek() + m33541o());
        }
        int i10 = this.f29929s;
        int i11 = i10 - 1;
        this.f29929s = i11;
        this.f29930t[i11] = null;
        int[] iArr = this.f29931u;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f29924n = 0;
    }

    /* JADX INFO: renamed from: t */
    public String m33544t() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('$');
        int i10 = this.f29929s;
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = this.f29928r[i11];
            if (i12 == 1 || i12 == 2) {
                sb2.append('[');
                sb2.append(this.f29931u[i11]);
                sb2.append(']');
            } else if (i12 == 3 || i12 == 4 || i12 == 5) {
                sb2.append('.');
                String str = this.f29930t[i11];
                if (str != null) {
                    sb2.append(str);
                }
            }
        }
        return sb2.toString();
    }

    public String toString() {
        return getClass().getSimpleName() + m33541o();
    }

    /* JADX INFO: renamed from: u */
    public void m33545u() throws IOException {
        int iM33539h = this.f29924n;
        if (iM33539h == 0) {
            iM33539h = m33539h();
        }
        if (iM33539h == 1) {
            m33521C0(3);
            this.f29924n = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + peek() + m33541o());
        }
    }

    /* JADX INFO: renamed from: w */
    public void m33546w() throws IOException {
        int iM33539h = this.f29924n;
        if (iM33539h == 0) {
            iM33539h = m33539h();
        }
        if (iM33539h != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + peek() + m33541o());
        }
        int i10 = this.f29929s;
        this.f29929s = i10 - 1;
        int[] iArr = this.f29931u;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f29924n = 0;
    }

    /* JADX INFO: renamed from: z */
    public void m33547z() throws IOException {
        int iM33539h = this.f29924n;
        if (iM33539h == 0) {
            iM33539h = m33539h();
        }
        if (iM33539h == 3) {
            m33521C0(1);
            this.f29931u[this.f29929s - 1] = 0;
            this.f29924n = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + peek() + m33541o());
        }
    }

    /* JADX INFO: renamed from: z0 */
    public String m33548z0() throws IOException {
        String strM33520B;
        int iM33539h = this.f29924n;
        if (iM33539h == 0) {
            iM33539h = m33539h();
        }
        if (iM33539h == 14) {
            strM33520B = m33522F();
        } else if (iM33539h == 12) {
            strM33520B = m33520B('\'');
        } else {
            if (iM33539h != 13) {
                throw new IllegalStateException("Expected a name but was " + peek() + m33541o());
            }
            strM33520B = m33520B('\"');
        }
        this.f29924n = 0;
        this.f29930t[this.f29929s - 1] = strM33520B;
        return strM33520B;
    }
}
