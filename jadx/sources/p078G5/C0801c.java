package p078G5;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* JADX INFO: renamed from: G5.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0801c implements Closeable, Flushable {

    /* JADX INFO: renamed from: p */
    private static final String[] f2635p = new String[128];

    /* JADX INFO: renamed from: q */
    private static final String[] f2636q;

    /* JADX INFO: renamed from: a */
    private final Writer f2637a;

    /* JADX INFO: renamed from: b */
    private int[] f2638b = new int[32];

    /* JADX INFO: renamed from: c */
    private int f2639c = 0;

    /* JADX INFO: renamed from: d */
    private String f2640d;

    /* JADX INFO: renamed from: e */
    private String f2641e;

    /* JADX INFO: renamed from: f */
    private boolean f2642f;

    /* JADX INFO: renamed from: i */
    private boolean f2643i;

    /* JADX INFO: renamed from: n */
    private String f2644n;

    /* JADX INFO: renamed from: o */
    private boolean f2645o;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f2635p[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f2635p;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f2636q = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C0801c(Writer writer) {
        m3182f1(6);
        this.f2641e = ":";
        this.f2645o = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.f2637a = writer;
    }

    /* JADX INFO: renamed from: C0 */
    private C0801c m3177C0(int i10, char c10) throws IOException {
        m3183g();
        m3182f1(i10);
        this.f2637a.write(c10);
        return this;
    }

    /* JADX INFO: renamed from: M1 */
    private void m3178M1() throws IOException {
        if (this.f2644n != null) {
            m3181c();
            m3186v1(this.f2644n);
            this.f2644n = null;
        }
    }

    /* JADX INFO: renamed from: U */
    private void m3179U() throws IOException {
        if (this.f2640d == null) {
            return;
        }
        this.f2637a.write(10);
        int i10 = this.f2639c;
        for (int i11 = 1; i11 < i10; i11++) {
            this.f2637a.write(this.f2640d);
        }
    }

    /* JADX INFO: renamed from: Y0 */
    private int m3180Y0() {
        int i10 = this.f2639c;
        if (i10 != 0) {
            return this.f2638b[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX INFO: renamed from: c */
    private void m3181c() throws IOException {
        int iM3180Y0 = m3180Y0();
        if (iM3180Y0 == 5) {
            this.f2637a.write(44);
        } else if (iM3180Y0 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m3179U();
        m3184g1(4);
    }

    /* JADX INFO: renamed from: f1 */
    private void m3182f1(int i10) {
        int i11 = this.f2639c;
        int[] iArr = this.f2638b;
        if (i11 == iArr.length) {
            this.f2638b = Arrays.copyOf(iArr, i11 * 2);
        }
        int[] iArr2 = this.f2638b;
        int i12 = this.f2639c;
        this.f2639c = i12 + 1;
        iArr2[i12] = i10;
    }

    /* JADX INFO: renamed from: g */
    private void m3183g() throws IOException {
        int iM3180Y0 = m3180Y0();
        if (iM3180Y0 == 1) {
            m3184g1(2);
            m3179U();
            return;
        }
        if (iM3180Y0 == 2) {
            this.f2637a.append(',');
            m3179U();
        } else {
            if (iM3180Y0 == 4) {
                this.f2637a.append((CharSequence) this.f2641e);
                m3184g1(5);
                return;
            }
            if (iM3180Y0 != 6) {
                if (iM3180Y0 != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f2642f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            m3184g1(7);
        }
    }

    /* JADX INFO: renamed from: g1 */
    private void m3184g1(int i10) {
        this.f2638b[this.f2639c - 1] = i10;
    }

    /* JADX INFO: renamed from: j */
    private C0801c m3185j(int i10, int i11, char c10) throws IOException {
        int iM3180Y0 = m3180Y0();
        if (iM3180Y0 != i11 && iM3180Y0 != i10) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f2644n != null) {
            throw new IllegalStateException("Dangling name: " + this.f2644n);
        }
        this.f2639c--;
        if (iM3180Y0 == i11) {
            m3179U();
        }
        this.f2637a.write(c10);
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    /* JADX INFO: renamed from: v1 */
    private void m3186v1(String str) throws IOException {
        String str2;
        String[] strArr = this.f2643i ? f2636q : f2635p;
        this.f2637a.write(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        this.f2637a.write(str, i10, i11 - i10);
                    }
                    this.f2637a.write(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                    this.f2637a.write(str, i10, i11 - i10);
                }
                this.f2637a.write(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            this.f2637a.write(str, i10, length - i10);
        }
        this.f2637a.write(34);
    }

    /* JADX INFO: renamed from: A */
    public final boolean m3187A() {
        return this.f2643i;
    }

    /* JADX INFO: renamed from: B */
    public boolean m3188B() {
        return this.f2642f;
    }

    /* JADX INFO: renamed from: F */
    public C0801c mo3189F(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f2644n != null) {
            throw new IllegalStateException();
        }
        if (this.f2639c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f2644n = str;
        return this;
    }

    /* JADX INFO: renamed from: H1 */
    public C0801c mo3190H1(long j10) throws IOException {
        m3178M1();
        m3183g();
        this.f2637a.write(Long.toString(j10));
        return this;
    }

    /* JADX INFO: renamed from: I1 */
    public C0801c mo3191I1(Boolean bool) throws IOException {
        if (bool == null) {
            return mo3204x0();
        }
        m3178M1();
        m3183g();
        this.f2637a.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    /* JADX INFO: renamed from: J1 */
    public C0801c mo3192J1(Number number) throws IOException {
        if (number == null) {
            return mo3204x0();
        }
        m3178M1();
        String string = number.toString();
        if (this.f2642f || !(string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            m3183g();
            this.f2637a.append((CharSequence) string);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    /* JADX INFO: renamed from: K1 */
    public C0801c mo3193K1(String str) throws IOException {
        if (str == null) {
            return mo3204x0();
        }
        m3178M1();
        m3183g();
        m3186v1(str);
        return this;
    }

    /* JADX INFO: renamed from: L1 */
    public C0801c mo3194L1(boolean z10) throws IOException {
        m3178M1();
        m3183g();
        this.f2637a.write(z10 ? "true" : "false");
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f2637a.close();
        int i10 = this.f2639c;
        if (i10 > 1 || (i10 == 1 && this.f2638b[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f2639c = 0;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.f2639c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f2637a.flush();
    }

    /* JADX INFO: renamed from: h */
    public C0801c mo3195h() throws IOException {
        m3178M1();
        return m3177C0(1, '[');
    }

    /* JADX INFO: renamed from: i */
    public C0801c mo3196i() throws IOException {
        m3178M1();
        return m3177C0(3, '{');
    }

    /* JADX INFO: renamed from: k1 */
    public final void m3197k1(boolean z10) {
        this.f2643i = z10;
    }

    /* JADX INFO: renamed from: m */
    public final void m3198m(boolean z10) {
        this.f2642f = z10;
    }

    /* JADX INFO: renamed from: m1 */
    public final void m3199m1(String str) {
        if (str.length() == 0) {
            this.f2640d = null;
            this.f2641e = ":";
        } else {
            this.f2640d = str;
            this.f2641e = ": ";
        }
    }

    /* JADX INFO: renamed from: o */
    public C0801c mo3200o() {
        return m3185j(1, 2, ']');
    }

    /* JADX INFO: renamed from: p */
    public C0801c mo3201p() {
        return m3185j(3, 5, '}');
    }

    /* JADX INFO: renamed from: q1 */
    public final void m3202q1(boolean z10) {
        this.f2645o = z10;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m3203v() {
        return this.f2645o;
    }

    /* JADX INFO: renamed from: x0 */
    public C0801c mo3204x0() throws IOException {
        if (this.f2644n != null) {
            if (!this.f2645o) {
                this.f2644n = null;
                return this;
            }
            m3178M1();
        }
        m3183g();
        this.f2637a.write("null");
        return this;
    }
}
