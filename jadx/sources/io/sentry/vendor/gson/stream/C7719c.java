package io.sentry.vendor.gson.stream;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* JADX INFO: renamed from: io.sentry.vendor.gson.stream.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7719c implements Closeable, Flushable {

    /* JADX INFO: renamed from: p */
    private static final String[] f29932p = new String[128];

    /* JADX INFO: renamed from: q */
    private static final String[] f29933q;

    /* JADX INFO: renamed from: a */
    private final Writer f29934a;

    /* JADX INFO: renamed from: b */
    private int[] f29935b = new int[32];

    /* JADX INFO: renamed from: c */
    private int f29936c = 0;

    /* JADX INFO: renamed from: d */
    private String f29937d;

    /* JADX INFO: renamed from: e */
    private String f29938e;

    /* JADX INFO: renamed from: f */
    private boolean f29939f;

    /* JADX INFO: renamed from: i */
    private boolean f29940i;

    /* JADX INFO: renamed from: n */
    private String f29941n;

    /* JADX INFO: renamed from: o */
    private boolean f29942o;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f29932p[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f29932p;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f29933q = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C7719c(Writer writer) {
        m33552Y0(6);
        this.f29938e = ":";
        this.f29942o = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.f29934a = writer;
    }

    /* JADX INFO: renamed from: C0 */
    private int m33549C0() {
        int i10 = this.f29936c;
        if (i10 != 0) {
            return this.f29935b[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX INFO: renamed from: F */
    private void m33550F() throws IOException {
        if (this.f29937d == null) {
            return;
        }
        this.f29934a.write(10);
        int i10 = this.f29936c;
        for (int i11 = 1; i11 < i10; i11++) {
            this.f29934a.write(this.f29937d);
        }
    }

    /* JADX INFO: renamed from: K1 */
    private void m33551K1() throws IOException {
        if (this.f29941n != null) {
            m33553c();
            m33557k1(this.f29941n);
            this.f29941n = null;
        }
    }

    /* JADX INFO: renamed from: Y0 */
    private void m33552Y0(int i10) {
        int i11 = this.f29936c;
        int[] iArr = this.f29935b;
        if (i11 == iArr.length) {
            this.f29935b = Arrays.copyOf(iArr, i11 * 2);
        }
        int[] iArr2 = this.f29935b;
        int i12 = this.f29936c;
        this.f29936c = i12 + 1;
        iArr2[i12] = i10;
    }

    /* JADX INFO: renamed from: c */
    private void m33553c() throws IOException {
        int iM33549C0 = m33549C0();
        if (iM33549C0 == 5) {
            this.f29934a.write(44);
        } else if (iM33549C0 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m33550F();
        m33554f1(4);
    }

    /* JADX INFO: renamed from: f1 */
    private void m33554f1(int i10) {
        this.f29935b[this.f29936c - 1] = i10;
    }

    /* JADX INFO: renamed from: g */
    private void m33555g() throws IOException {
        int iM33549C0 = m33549C0();
        if (iM33549C0 == 1) {
            m33554f1(2);
            m33550F();
            return;
        }
        if (iM33549C0 == 2) {
            this.f29934a.append(',');
            m33550F();
        } else {
            if (iM33549C0 == 4) {
                this.f29934a.append((CharSequence) this.f29938e);
                m33554f1(5);
                return;
            }
            if (iM33549C0 != 6) {
                if (iM33549C0 != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f29939f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            m33554f1(7);
        }
    }

    /* JADX INFO: renamed from: j */
    private C7719c m33556j(int i10, int i11, char c10) throws IOException {
        int iM33549C0 = m33549C0();
        if (iM33549C0 != i11 && iM33549C0 != i10) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f29941n != null) {
            throw new IllegalStateException("Dangling name: " + this.f29941n);
        }
        this.f29936c--;
        if (iM33549C0 == i11) {
            m33550F();
        }
        this.f29934a.write(c10);
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    /* JADX INFO: renamed from: k1 */
    private void m33557k1(String str) throws IOException {
        String str2;
        String[] strArr = this.f29940i ? f29933q : f29932p;
        this.f29934a.write(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        this.f29934a.write(str, i10, i11 - i10);
                    }
                    this.f29934a.write(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                    this.f29934a.write(str, i10, i11 - i10);
                }
                this.f29934a.write(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            this.f29934a.write(str, i10, length - i10);
        }
        this.f29934a.write(34);
    }

    /* JADX INFO: renamed from: x0 */
    private C7719c m33558x0(int i10, char c10) throws IOException {
        m33555g();
        m33552Y0(i10);
        this.f29934a.write(c10);
        return this;
    }

    /* JADX INFO: renamed from: A */
    public C7719c m33559A(String str) throws IOException {
        if (str == null) {
            return m33564U();
        }
        m33551K1();
        m33555g();
        this.f29934a.append((CharSequence) str);
        return this;
    }

    /* JADX INFO: renamed from: B */
    public C7719c m33560B(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f29941n != null) {
            throw new IllegalStateException();
        }
        if (this.f29936c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f29941n = str;
        return this;
    }

    /* JADX INFO: renamed from: H1 */
    public C7719c m33561H1(Number number) throws IOException {
        if (number == null) {
            return m33564U();
        }
        m33551K1();
        String string = number.toString();
        if (this.f29939f || !(string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            m33555g();
            this.f29934a.append((CharSequence) string);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    /* JADX INFO: renamed from: I1 */
    public C7719c m33562I1(String str) throws IOException {
        if (str == null) {
            return m33564U();
        }
        m33551K1();
        m33555g();
        m33557k1(str);
        return this;
    }

    /* JADX INFO: renamed from: J1 */
    public C7719c m33563J1(boolean z10) throws IOException {
        m33551K1();
        m33555g();
        this.f29934a.write(z10 ? "true" : "false");
        return this;
    }

    /* JADX INFO: renamed from: U */
    public C7719c m33564U() throws IOException {
        if (this.f29941n != null) {
            if (!this.f29942o) {
                this.f29941n = null;
                return this;
            }
            m33551K1();
        }
        m33555g();
        this.f29934a.write("null");
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f29934a.close();
        int i10 = this.f29936c;
        if (i10 > 1 || (i10 == 1 && this.f29935b[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f29936c = 0;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.f29936c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f29934a.flush();
    }

    /* JADX INFO: renamed from: g1 */
    public final void m33565g1(String str) {
        if (str == null || str.length() == 0) {
            this.f29937d = null;
            this.f29938e = ":";
        } else {
            this.f29937d = str;
            this.f29938e = ": ";
        }
    }

    /* JADX INFO: renamed from: h */
    public C7719c m33566h() throws IOException {
        m33551K1();
        return m33558x0(1, '[');
    }

    /* JADX INFO: renamed from: i */
    public C7719c m33567i() throws IOException {
        m33551K1();
        return m33558x0(3, '{');
    }

    /* JADX INFO: renamed from: m */
    public final void m33568m(boolean z10) {
        this.f29939f = z10;
    }

    /* JADX INFO: renamed from: m1 */
    public C7719c m33569m1(double d10) throws IOException {
        m33551K1();
        if (this.f29939f || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
            m33555g();
            this.f29934a.append((CharSequence) Double.toString(d10));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d10);
    }

    /* JADX INFO: renamed from: o */
    public C7719c m33570o() {
        return m33556j(1, 2, ']');
    }

    /* JADX INFO: renamed from: p */
    public C7719c m33571p() {
        return m33556j(3, 5, '}');
    }

    /* JADX INFO: renamed from: q1 */
    public C7719c m33572q1(long j10) throws IOException {
        m33551K1();
        m33555g();
        this.f29934a.write(Long.toString(j10));
        return this;
    }

    /* JADX INFO: renamed from: v */
    public String m33573v() {
        return this.f29937d;
    }

    /* JADX INFO: renamed from: v1 */
    public C7719c m33574v1(Boolean bool) throws IOException {
        if (bool == null) {
            return m33564U();
        }
        m33551K1();
        m33555g();
        this.f29934a.write(bool.booleanValue() ? "true" : "false");
        return this;
    }
}
