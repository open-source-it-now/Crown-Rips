package p078G5;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import p030C5.AbstractC0316e;

/* JADX INFO: renamed from: G5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0799a implements Closeable {

    /* JADX INFO: renamed from: a */
    private final Reader f2609a;

    /* JADX INFO: renamed from: o */
    private long f2617o;

    /* JADX INFO: renamed from: p */
    private int f2618p;

    /* JADX INFO: renamed from: q */
    private String f2619q;

    /* JADX INFO: renamed from: r */
    private int[] f2620r;

    /* JADX INFO: renamed from: t */
    private String[] f2622t;

    /* JADX INFO: renamed from: u */
    private int[] f2623u;

    /* JADX INFO: renamed from: b */
    private boolean f2610b = false;

    /* JADX INFO: renamed from: c */
    private final char[] f2611c = new char[UserVerificationMethods.USER_VERIFY_ALL];

    /* JADX INFO: renamed from: d */
    private int f2612d = 0;

    /* JADX INFO: renamed from: e */
    private int f2613e = 0;

    /* JADX INFO: renamed from: f */
    private int f2614f = 0;

    /* JADX INFO: renamed from: i */
    private int f2615i = 0;

    /* JADX INFO: renamed from: n */
    int f2616n = 0;

    /* JADX INFO: renamed from: s */
    private int f2621s = 1;

    /* JADX INFO: renamed from: G5.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC0316e {
        a() {
        }

        @Override // p030C5.AbstractC0316e
        /* JADX INFO: renamed from: a */
        public void mo1202a(C0799a c0799a) throws IOException {
            int iM3165h = c0799a.f2616n;
            if (iM3165h == 0) {
                iM3165h = c0799a.m3165h();
            }
            if (iM3165h == 13) {
                c0799a.f2616n = 9;
                return;
            }
            if (iM3165h == 12) {
                c0799a.f2616n = 8;
                return;
            }
            if (iM3165h == 14) {
                c0799a.f2616n = 10;
                return;
            }
            throw new IllegalStateException("Expected a name but was " + c0799a.m3174x0() + c0799a.m3168p());
        }
    }

    static {
        AbstractC0316e.f1230a = new a();
    }

    public C0799a(Reader reader) {
        int[] iArr = new int[32];
        this.f2620r = iArr;
        iArr[0] = 6;
        this.f2622t = new String[32];
        this.f2623u = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.f2609a = reader;
    }

    /* JADX INFO: renamed from: A */
    private int m3146A(boolean z10) throws IOException {
        char[] cArr = this.f2611c;
        int i10 = this.f2612d;
        int i11 = this.f2613e;
        while (true) {
            if (i10 == i11) {
                this.f2612d = i10;
                if (!m3156i(1)) {
                    if (!z10) {
                        return -1;
                    }
                    throw new EOFException("End of input" + m3168p());
                }
                i10 = this.f2612d;
                i11 = this.f2613e;
            }
            int i12 = i10 + 1;
            char c10 = cArr[i10];
            if (c10 == '\n') {
                this.f2614f++;
                this.f2615i = i12;
            } else if (c10 != ' ' && c10 != '\r' && c10 != '\t') {
                if (c10 == '/') {
                    this.f2612d = i12;
                    if (i12 == i11) {
                        this.f2612d = i10;
                        boolean zM3156i = m3156i(2);
                        this.f2612d++;
                        if (!zM3156i) {
                        }
                        return c10;
                    }
                    m3152c();
                    int i13 = this.f2612d;
                    char c11 = cArr[i13];
                    if (c11 == '*') {
                        this.f2612d = i13 + 1;
                        if (!m3158m1("*/")) {
                            throw m3149H1("Unterminated comment");
                        }
                        i10 = this.f2612d + 2;
                        i11 = this.f2613e;
                    } else {
                        if (c11 != '/') {
                            return c10;
                        }
                        this.f2612d = i13 + 1;
                        m3160q1();
                        i10 = this.f2612d;
                        i11 = this.f2613e;
                    }
                } else {
                    if (c10 != '#') {
                        this.f2612d = i12;
                        return c10;
                    }
                    this.f2612d = i12;
                    m3152c();
                    m3160q1();
                    i10 = this.f2612d;
                    i11 = this.f2613e;
                }
            }
            i10 = i12;
        }
    }

    /* JADX INFO: renamed from: C0 */
    private int m3147C0() {
        String str;
        String str2;
        int i10;
        char c10 = this.f2611c[this.f2612d];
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
            if (this.f2612d + i11 >= this.f2613e && !m3156i(i11 + 1)) {
                return 0;
            }
            char c11 = this.f2611c[this.f2612d + i11];
            if (c11 != str.charAt(i11) && c11 != str2.charAt(i11)) {
                return 0;
            }
        }
        if ((this.f2612d + length < this.f2613e || m3156i(length + 1)) && m3159o(this.f2611c[this.f2612d + length])) {
            return 0;
        }
        this.f2612d += length;
        this.f2616n = i10;
        return i10;
    }

    /* JADX INFO: renamed from: F */
    private String m3148F(char c10) throws IOException {
        int i10;
        char[] cArr = this.f2611c;
        StringBuilder sb2 = null;
        do {
            int i11 = this.f2612d;
            int i12 = this.f2613e;
            while (true) {
                int i13 = i12;
                i10 = i11;
                while (true) {
                    if (i11 < i13) {
                        int i14 = i11 + 1;
                        char c11 = cArr[i11];
                        if (c11 == c10) {
                            this.f2612d = i14;
                            int i15 = (i14 - i10) - 1;
                            if (sb2 == null) {
                                return new String(cArr, i10, i15);
                            }
                            sb2.append(cArr, i10, i15);
                            return sb2.toString();
                        }
                        if (c11 == '\\') {
                            this.f2612d = i14;
                            int i16 = i14 - i10;
                            int i17 = i16 - 1;
                            if (sb2 == null) {
                                sb2 = new StringBuilder(Math.max(i16 * 2, 16));
                            }
                            sb2.append(cArr, i10, i17);
                            sb2.append(m3155g1());
                            i11 = this.f2612d;
                            i12 = this.f2613e;
                        } else {
                            if (c11 == '\n') {
                                this.f2614f++;
                                this.f2615i = i14;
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
            this.f2612d = i11;
        } while (m3156i(1));
        throw m3149H1("Unterminated string");
    }

    /* JADX INFO: renamed from: H1 */
    private IOException m3149H1(String str) throws C0802d {
        throw new C0802d(str + m3168p());
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX INFO: renamed from: U */
    private String m3150U() throws IOException {
        String string;
        StringBuilder sb2 = null;
        int i10 = 0;
        while (true) {
            int i11 = 0;
            while (true) {
                int i12 = this.f2612d;
                if (i12 + i11 < this.f2613e) {
                    char c10 = this.f2611c[i12 + i11];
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
                        m3152c();
                    }
                    i10 = i11;
                } else if (i11 >= this.f2611c.length) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i11, 16));
                    }
                    sb2.append(this.f2611c, this.f2612d, i11);
                    this.f2612d += i11;
                    if (!m3156i(1)) {
                    }
                } else if (!m3156i(i11 + 1)) {
                    i10 = i11;
                }
                if (sb2 == null) {
                    string = new String(this.f2611c, this.f2612d, i10);
                } else {
                    sb2.append(this.f2611c, this.f2612d, i10);
                    string = sb2.toString();
                }
                this.f2612d += i10;
                return string;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:85:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00da  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e1  */
    /* JADX INFO: renamed from: Y0 */
    private int m3151Y0() {
        char c10;
        int i10;
        char[] cArr = this.f2611c;
        int i11 = this.f2612d;
        int i12 = this.f2613e;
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
                            if (!m3159o(c10)) {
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
                if (!m3156i(i14 + 1)) {
                    i10 = i13;
                    break;
                }
                i11 = this.f2612d;
                i12 = this.f2613e;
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
            this.f2617o = j10;
            this.f2612d += i14;
            this.f2616n = 15;
            return 15;
        }
        if (c11 != 2 && c11 != 4 && c11 != 7) {
            return i10;
        }
        this.f2618p = i14;
        this.f2616n = 16;
        return 16;
    }

    /* JADX INFO: renamed from: c */
    private void m3152c() throws IOException {
        if (!this.f2610b) {
            throw m3149H1("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* JADX INFO: renamed from: f1 */
    private void m3153f1(int i10) {
        int i11 = this.f2621s;
        int[] iArr = this.f2620r;
        if (i11 == iArr.length) {
            int i12 = i11 * 2;
            this.f2620r = Arrays.copyOf(iArr, i12);
            this.f2623u = Arrays.copyOf(this.f2623u, i12);
            this.f2622t = (String[]) Arrays.copyOf(this.f2622t, i12);
        }
        int[] iArr2 = this.f2620r;
        int i13 = this.f2621s;
        this.f2621s = i13 + 1;
        iArr2[i13] = i10;
    }

    /* JADX INFO: renamed from: g */
    private void m3154g() throws IOException {
        m3146A(true);
        int i10 = this.f2612d;
        int i11 = i10 - 1;
        this.f2612d = i11;
        if (i10 + 4 <= this.f2613e || m3156i(5)) {
            char[] cArr = this.f2611c;
            if (cArr[i11] == ')' && cArr[i10] == ']' && cArr[i10 + 1] == '}' && cArr[i10 + 2] == '\'' && cArr[i10 + 3] == '\n') {
                this.f2612d += 5;
            }
        }
    }

    /* JADX INFO: renamed from: g1 */
    private char m3155g1() throws IOException {
        int i10;
        if (this.f2612d == this.f2613e && !m3156i(1)) {
            throw m3149H1("Unterminated escape sequence");
        }
        char[] cArr = this.f2611c;
        int i11 = this.f2612d;
        int i12 = i11 + 1;
        this.f2612d = i12;
        char c10 = cArr[i11];
        if (c10 == '\n') {
            this.f2614f++;
            this.f2615i = i12;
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
            throw m3149H1("Invalid escape sequence");
        }
        if (i11 + 5 > this.f2613e && !m3156i(4)) {
            throw m3149H1("Unterminated escape sequence");
        }
        int i13 = this.f2612d;
        int i14 = i13 + 4;
        char c11 = 0;
        while (i13 < i14) {
            char c12 = this.f2611c[i13];
            char c13 = (char) (c11 << 4);
            if (c12 >= '0' && c12 <= '9') {
                i10 = c12 - '0';
            } else if (c12 >= 'a' && c12 <= 'f') {
                i10 = c12 - 'W';
            } else {
                if (c12 < 'A' || c12 > 'F') {
                    throw new NumberFormatException("\\u" + new String(this.f2611c, this.f2612d, 4));
                }
                i10 = c12 - '7';
            }
            c11 = (char) (c13 + i10);
            i13++;
        }
        this.f2612d += 4;
        return c11;
    }

    /* JADX INFO: renamed from: i */
    private boolean m3156i(int i10) throws IOException {
        int i11;
        int i12;
        char[] cArr = this.f2611c;
        int i13 = this.f2615i;
        int i14 = this.f2612d;
        this.f2615i = i13 - i14;
        int i15 = this.f2613e;
        if (i15 != i14) {
            int i16 = i15 - i14;
            this.f2613e = i16;
            System.arraycopy(cArr, i14, cArr, 0, i16);
        } else {
            this.f2613e = 0;
        }
        this.f2612d = 0;
        do {
            Reader reader = this.f2609a;
            int i17 = this.f2613e;
            int i18 = reader.read(cArr, i17, cArr.length - i17);
            if (i18 == -1) {
                return false;
            }
            i11 = this.f2613e + i18;
            this.f2613e = i11;
            if (this.f2614f == 0 && (i12 = this.f2615i) == 0 && i11 > 0 && cArr[0] == 65279) {
                this.f2612d++;
                this.f2615i = i12 + 1;
                i10++;
            }
        } while (i11 < i10);
        return true;
    }

    /* JADX INFO: renamed from: k1 */
    private void m3157k1(char c10) throws IOException {
        char[] cArr = this.f2611c;
        do {
            int i10 = this.f2612d;
            int i11 = this.f2613e;
            while (i10 < i11) {
                int i12 = i10 + 1;
                char c11 = cArr[i10];
                if (c11 == c10) {
                    this.f2612d = i12;
                    return;
                }
                if (c11 == '\\') {
                    this.f2612d = i12;
                    m3155g1();
                    i10 = this.f2612d;
                    i11 = this.f2613e;
                } else {
                    if (c11 == '\n') {
                        this.f2614f++;
                        this.f2615i = i12;
                    }
                    i10 = i12;
                }
            }
            this.f2612d = i10;
        } while (m3156i(1));
        throw m3149H1("Unterminated string");
    }

    /* JADX INFO: renamed from: m1 */
    private boolean m3158m1(String str) {
        int length = str.length();
        while (true) {
            if (this.f2612d + length > this.f2613e && !m3156i(length)) {
                return false;
            }
            char[] cArr = this.f2611c;
            int i10 = this.f2612d;
            if (cArr[i10] != '\n') {
                for (int i11 = 0; i11 < length; i11++) {
                    if (this.f2611c[this.f2612d + i11] == str.charAt(i11)) {
                    }
                }
                return true;
            }
            this.f2614f++;
            this.f2615i = i10 + 1;
            this.f2612d++;
        }
    }

    /* JADX INFO: renamed from: o */
    private boolean m3159o(char c10) throws IOException {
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
        m3152c();
        return false;
    }

    /* JADX INFO: renamed from: q1 */
    private void m3160q1() {
        char c10;
        do {
            if (this.f2612d >= this.f2613e && !m3156i(1)) {
                return;
            }
            char[] cArr = this.f2611c;
            int i10 = this.f2612d;
            int i11 = i10 + 1;
            this.f2612d = i11;
            c10 = cArr[i10];
            if (c10 == '\n') {
                this.f2614f++;
                this.f2615i = i11;
                return;
            }
        } while (c10 != '\r');
    }

    /* JADX INFO: renamed from: v1 */
    private void m3161v1() throws IOException {
        do {
            int i10 = 0;
            while (true) {
                int i11 = this.f2612d;
                if (i11 + i10 < this.f2613e) {
                    char c10 = this.f2611c[i11 + i10];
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
                        m3152c();
                    }
                    this.f2612d += i10;
                    return;
                }
                this.f2612d = i11 + i10;
            }
        } while (m3156i(1));
    }

    /* JADX INFO: renamed from: B */
    public void m3162B() throws IOException {
        int iM3165h = this.f2616n;
        if (iM3165h == 0) {
            iM3165h = m3165h();
        }
        if (iM3165h == 7) {
            this.f2616n = 0;
            int[] iArr = this.f2623u;
            int i10 = this.f2621s - 1;
            iArr[i10] = iArr[i10] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + m3174x0() + m3168p());
    }

    /* JADX INFO: renamed from: I */
    public String m3163I() throws IOException {
        String str;
        int iM3165h = this.f2616n;
        if (iM3165h == 0) {
            iM3165h = m3165h();
        }
        if (iM3165h == 10) {
            str = m3150U();
        } else if (iM3165h == 8) {
            str = m3148F('\'');
        } else if (iM3165h == 9) {
            str = m3148F('\"');
        } else if (iM3165h == 11) {
            str = this.f2619q;
            this.f2619q = null;
        } else if (iM3165h == 15) {
            str = Long.toString(this.f2617o);
        } else {
            if (iM3165h != 16) {
                throw new IllegalStateException("Expected a string but was " + m3174x0() + m3168p());
            }
            str = new String(this.f2611c, this.f2612d, this.f2618p);
            this.f2612d += this.f2618p;
        }
        this.f2616n = 0;
        int[] iArr = this.f2623u;
        int i10 = this.f2621s - 1;
        iArr[i10] = iArr[i10] + 1;
        return str;
    }

    /* JADX INFO: renamed from: O */
    public void m3164O() throws IOException {
        int i10 = 0;
        do {
            int iM3165h = this.f2616n;
            if (iM3165h == 0) {
                iM3165h = m3165h();
            }
            if (iM3165h == 3) {
                m3153f1(1);
            } else {
                if (iM3165h == 1) {
                    m3153f1(3);
                } else if (iM3165h == 4 || iM3165h == 2) {
                    this.f2621s--;
                    i10--;
                } else if (iM3165h == 14 || iM3165h == 10) {
                    m3161v1();
                } else if (iM3165h == 8 || iM3165h == 12) {
                    m3157k1('\'');
                } else if (iM3165h == 9 || iM3165h == 13) {
                    m3157k1('\"');
                } else if (iM3165h == 16) {
                    this.f2612d += this.f2618p;
                }
                this.f2616n = 0;
            }
            i10++;
            this.f2616n = 0;
        } while (i10 != 0);
        int[] iArr = this.f2623u;
        int i11 = this.f2621s;
        int i12 = i11 - 1;
        iArr[i12] = iArr[i12] + 1;
        this.f2622t[i11 - 1] = "null";
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f2616n = 0;
        this.f2620r[0] = 8;
        this.f2621s = 1;
        this.f2609a.close();
    }

    /* JADX INFO: renamed from: h */
    int m3165h() throws IOException {
        int iM3146A;
        int[] iArr = this.f2620r;
        int i10 = this.f2621s;
        int i11 = iArr[i10 - 1];
        if (i11 == 1) {
            iArr[i10 - 1] = 2;
        } else if (i11 == 2) {
            int iM3146A2 = m3146A(true);
            if (iM3146A2 != 44) {
                if (iM3146A2 != 59) {
                    if (iM3146A2 != 93) {
                        throw m3149H1("Unterminated array");
                    }
                    this.f2616n = 4;
                    return 4;
                }
                m3152c();
            }
        } else {
            if (i11 == 3 || i11 == 5) {
                iArr[i10 - 1] = 4;
                if (i11 == 5 && (iM3146A = m3146A(true)) != 44) {
                    if (iM3146A != 59) {
                        if (iM3146A != 125) {
                            throw m3149H1("Unterminated object");
                        }
                        this.f2616n = 2;
                        return 2;
                    }
                    m3152c();
                }
                int iM3146A3 = m3146A(true);
                if (iM3146A3 == 34) {
                    this.f2616n = 13;
                    return 13;
                }
                if (iM3146A3 == 39) {
                    m3152c();
                    this.f2616n = 12;
                    return 12;
                }
                if (iM3146A3 == 125) {
                    if (i11 == 5) {
                        throw m3149H1("Expected name");
                    }
                    this.f2616n = 2;
                    return 2;
                }
                m3152c();
                this.f2612d--;
                if (!m3159o((char) iM3146A3)) {
                    throw m3149H1("Expected name");
                }
                this.f2616n = 14;
                return 14;
            }
            if (i11 == 4) {
                iArr[i10 - 1] = 5;
                int iM3146A4 = m3146A(true);
                if (iM3146A4 != 58) {
                    if (iM3146A4 != 61) {
                        throw m3149H1("Expected ':'");
                    }
                    m3152c();
                    if (this.f2612d < this.f2613e || m3156i(1)) {
                        char[] cArr = this.f2611c;
                        int i12 = this.f2612d;
                        if (cArr[i12] == '>') {
                            this.f2612d = i12 + 1;
                        }
                    }
                }
            } else if (i11 == 6) {
                if (this.f2610b) {
                    m3154g();
                }
                this.f2620r[this.f2621s - 1] = 7;
            } else if (i11 == 7) {
                if (m3146A(false) == -1) {
                    this.f2616n = 17;
                    return 17;
                }
                m3152c();
                this.f2612d--;
            } else if (i11 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM3146A5 = m3146A(true);
        if (iM3146A5 == 34) {
            this.f2616n = 9;
            return 9;
        }
        if (iM3146A5 == 39) {
            m3152c();
            this.f2616n = 8;
            return 8;
        }
        if (iM3146A5 != 44 && iM3146A5 != 59) {
            if (iM3146A5 == 91) {
                this.f2616n = 3;
                return 3;
            }
            if (iM3146A5 != 93) {
                if (iM3146A5 == 123) {
                    this.f2616n = 1;
                    return 1;
                }
                this.f2612d--;
                int iM3147C0 = m3147C0();
                if (iM3147C0 != 0) {
                    return iM3147C0;
                }
                int iM3151Y0 = m3151Y0();
                if (iM3151Y0 != 0) {
                    return iM3151Y0;
                }
                if (!m3159o(this.f2611c[this.f2612d])) {
                    throw m3149H1("Expected value");
                }
                m3152c();
                this.f2616n = 10;
                return 10;
            }
            if (i11 == 1) {
                this.f2616n = 4;
                return 4;
            }
        }
        if (i11 != 1 && i11 != 2) {
            throw m3149H1("Unexpected value");
        }
        m3152c();
        this.f2612d--;
        this.f2616n = 7;
        return 7;
    }

    public boolean hasNext() throws IOException {
        int iM3165h = this.f2616n;
        if (iM3165h == 0) {
            iM3165h = m3165h();
        }
        return (iM3165h == 2 || iM3165h == 4) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m3166j() {
        return this.f2610b;
    }

    /* JADX INFO: renamed from: m */
    public final void m3167m(boolean z10) {
        this.f2610b = z10;
    }

    public double nextDouble() throws IOException {
        int iM3165h = this.f2616n;
        if (iM3165h == 0) {
            iM3165h = m3165h();
        }
        if (iM3165h == 15) {
            this.f2616n = 0;
            int[] iArr = this.f2623u;
            int i10 = this.f2621s - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f2617o;
        }
        if (iM3165h == 16) {
            this.f2619q = new String(this.f2611c, this.f2612d, this.f2618p);
            this.f2612d += this.f2618p;
        } else if (iM3165h == 8 || iM3165h == 9) {
            this.f2619q = m3148F(iM3165h == 8 ? '\'' : '\"');
        } else if (iM3165h == 10) {
            this.f2619q = m3150U();
        } else if (iM3165h != 11) {
            throw new IllegalStateException("Expected a double but was " + m3174x0() + m3168p());
        }
        this.f2616n = 11;
        double d10 = Double.parseDouble(this.f2619q);
        if (!this.f2610b && (Double.isNaN(d10) || Double.isInfinite(d10))) {
            throw new C0802d("JSON forbids NaN and infinities: " + d10 + m3168p());
        }
        this.f2619q = null;
        this.f2616n = 0;
        int[] iArr2 = this.f2623u;
        int i11 = this.f2621s - 1;
        iArr2[i11] = iArr2[i11] + 1;
        return d10;
    }

    public int nextInt() throws IOException {
        int iM3165h = this.f2616n;
        if (iM3165h == 0) {
            iM3165h = m3165h();
        }
        if (iM3165h == 15) {
            long j10 = this.f2617o;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f2616n = 0;
                int[] iArr = this.f2623u;
                int i11 = this.f2621s - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new NumberFormatException("Expected an int but was " + this.f2617o + m3168p());
        }
        if (iM3165h == 16) {
            this.f2619q = new String(this.f2611c, this.f2612d, this.f2618p);
            this.f2612d += this.f2618p;
        } else {
            if (iM3165h != 8 && iM3165h != 9 && iM3165h != 10) {
                throw new IllegalStateException("Expected an int but was " + m3174x0() + m3168p());
            }
            if (iM3165h == 10) {
                this.f2619q = m3150U();
            } else {
                this.f2619q = m3148F(iM3165h == 8 ? '\'' : '\"');
            }
            try {
                int i12 = Integer.parseInt(this.f2619q);
                this.f2616n = 0;
                int[] iArr2 = this.f2623u;
                int i13 = this.f2621s - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        }
        this.f2616n = 11;
        double d10 = Double.parseDouble(this.f2619q);
        int i14 = (int) d10;
        if (i14 != d10) {
            throw new NumberFormatException("Expected an int but was " + this.f2619q + m3168p());
        }
        this.f2619q = null;
        this.f2616n = 0;
        int[] iArr3 = this.f2623u;
        int i15 = this.f2621s - 1;
        iArr3[i15] = iArr3[i15] + 1;
        return i14;
    }

    public long nextLong() throws IOException {
        int iM3165h = this.f2616n;
        if (iM3165h == 0) {
            iM3165h = m3165h();
        }
        if (iM3165h == 15) {
            this.f2616n = 0;
            int[] iArr = this.f2623u;
            int i10 = this.f2621s - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f2617o;
        }
        if (iM3165h == 16) {
            this.f2619q = new String(this.f2611c, this.f2612d, this.f2618p);
            this.f2612d += this.f2618p;
        } else {
            if (iM3165h != 8 && iM3165h != 9 && iM3165h != 10) {
                throw new IllegalStateException("Expected a long but was " + m3174x0() + m3168p());
            }
            if (iM3165h == 10) {
                this.f2619q = m3150U();
            } else {
                this.f2619q = m3148F(iM3165h == 8 ? '\'' : '\"');
            }
            try {
                long j10 = Long.parseLong(this.f2619q);
                this.f2616n = 0;
                int[] iArr2 = this.f2623u;
                int i11 = this.f2621s - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return j10;
            } catch (NumberFormatException unused) {
            }
        }
        this.f2616n = 11;
        double d10 = Double.parseDouble(this.f2619q);
        long j11 = (long) d10;
        if (j11 != d10) {
            throw new NumberFormatException("Expected a long but was " + this.f2619q + m3168p());
        }
        this.f2619q = null;
        this.f2616n = 0;
        int[] iArr3 = this.f2623u;
        int i12 = this.f2621s - 1;
        iArr3[i12] = iArr3[i12] + 1;
        return j11;
    }

    /* JADX INFO: renamed from: p */
    String m3168p() {
        return " at line " + (this.f2614f + 1) + " column " + ((this.f2612d - this.f2615i) + 1) + " path " + m3170t();
    }

    /* JADX INFO: renamed from: q */
    public void m3169q() throws IOException {
        int iM3165h = this.f2616n;
        if (iM3165h == 0) {
            iM3165h = m3165h();
        }
        if (iM3165h != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + m3174x0() + m3168p());
        }
        int i10 = this.f2621s;
        int i11 = i10 - 1;
        this.f2621s = i11;
        this.f2622t[i11] = null;
        int[] iArr = this.f2623u;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f2616n = 0;
    }

    /* JADX INFO: renamed from: t */
    public String m3170t() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('$');
        int i10 = this.f2621s;
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = this.f2620r[i11];
            if (i12 == 1 || i12 == 2) {
                sb2.append('[');
                sb2.append(this.f2623u[i11]);
                sb2.append(']');
            } else if (i12 == 3 || i12 == 4 || i12 == 5) {
                sb2.append('.');
                String str = this.f2622t[i11];
                if (str != null) {
                    sb2.append(str);
                }
            }
        }
        return sb2.toString();
    }

    public String toString() {
        return getClass().getSimpleName() + m3168p();
    }

    /* JADX INFO: renamed from: u */
    public void m3171u() throws IOException {
        int iM3165h = this.f2616n;
        if (iM3165h == 0) {
            iM3165h = m3165h();
        }
        if (iM3165h == 1) {
            m3153f1(3);
            this.f2616n = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + m3174x0() + m3168p());
        }
    }

    /* JADX INFO: renamed from: v */
    public boolean m3172v() throws IOException {
        int iM3165h = this.f2616n;
        if (iM3165h == 0) {
            iM3165h = m3165h();
        }
        if (iM3165h == 5) {
            this.f2616n = 0;
            int[] iArr = this.f2623u;
            int i10 = this.f2621s - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iM3165h == 6) {
            this.f2616n = 0;
            int[] iArr2 = this.f2623u;
            int i11 = this.f2621s - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + m3174x0() + m3168p());
    }

    /* JADX INFO: renamed from: w */
    public void m3173w() throws IOException {
        int iM3165h = this.f2616n;
        if (iM3165h == 0) {
            iM3165h = m3165h();
        }
        if (iM3165h != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + m3174x0() + m3168p());
        }
        int i10 = this.f2621s;
        this.f2621s = i10 - 1;
        int[] iArr = this.f2623u;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f2616n = 0;
    }

    /* JADX INFO: renamed from: x0 */
    public EnumC0800b m3174x0() throws IOException {
        int iM3165h = this.f2616n;
        if (iM3165h == 0) {
            iM3165h = m3165h();
        }
        switch (iM3165h) {
            case 1:
                return EnumC0800b.BEGIN_OBJECT;
            case 2:
                return EnumC0800b.END_OBJECT;
            case 3:
                return EnumC0800b.BEGIN_ARRAY;
            case 4:
                return EnumC0800b.END_ARRAY;
            case 5:
            case 6:
                return EnumC0800b.BOOLEAN;
            case 7:
                return EnumC0800b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return EnumC0800b.STRING;
            case 12:
            case 13:
            case 14:
                return EnumC0800b.NAME;
            case 15:
            case 16:
                return EnumC0800b.NUMBER;
            case 17:
                return EnumC0800b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: z */
    public void m3175z() throws IOException {
        int iM3165h = this.f2616n;
        if (iM3165h == 0) {
            iM3165h = m3165h();
        }
        if (iM3165h == 3) {
            m3153f1(1);
            this.f2623u[this.f2621s - 1] = 0;
            this.f2616n = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + m3174x0() + m3168p());
        }
    }

    /* JADX INFO: renamed from: z0 */
    public String m3176z0() throws IOException {
        String strM3148F;
        int iM3165h = this.f2616n;
        if (iM3165h == 0) {
            iM3165h = m3165h();
        }
        if (iM3165h == 14) {
            strM3148F = m3150U();
        } else if (iM3165h == 12) {
            strM3148F = m3148F('\'');
        } else {
            if (iM3165h != 13) {
                throw new IllegalStateException("Expected a name but was " + m3174x0() + m3168p());
            }
            strM3148F = m3148F('\"');
        }
        this.f2616n = 0;
        this.f2622t[this.f2621s - 1] = strM3148F;
        return strM3148F;
    }
}
