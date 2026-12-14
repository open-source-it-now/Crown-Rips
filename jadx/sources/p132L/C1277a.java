package p132L;

import android.text.SpannableStringBuilder;
import com.google.android.gms.common.ConnectionResult;
import java.util.Locale;

/* JADX INFO: renamed from: L.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1277a {

    /* JADX INFO: renamed from: d */
    static final InterfaceC1279c f4216d;

    /* JADX INFO: renamed from: e */
    private static final String f4217e;

    /* JADX INFO: renamed from: f */
    private static final String f4218f;

    /* JADX INFO: renamed from: g */
    static final C1277a f4219g;

    /* JADX INFO: renamed from: h */
    static final C1277a f4220h;

    /* JADX INFO: renamed from: a */
    private final boolean f4221a;

    /* JADX INFO: renamed from: b */
    private final int f4222b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1279c f4223c;

    /* JADX INFO: renamed from: L.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private boolean f4224a;

        /* JADX INFO: renamed from: b */
        private int f4225b;

        /* JADX INFO: renamed from: c */
        private InterfaceC1279c f4226c;

        public a() {
            m4801c(C1277a.m4792e(Locale.getDefault()));
        }

        /* JADX INFO: renamed from: b */
        private static C1277a m4800b(boolean z10) {
            return z10 ? C1277a.f4220h : C1277a.f4219g;
        }

        /* JADX INFO: renamed from: c */
        private void m4801c(boolean z10) {
            this.f4224a = z10;
            this.f4226c = C1277a.f4216d;
            this.f4225b = 2;
        }

        /* JADX INFO: renamed from: a */
        public C1277a m4802a() {
            return (this.f4225b == 2 && this.f4226c == C1277a.f4216d) ? m4800b(this.f4224a) : new C1277a(this.f4224a, this.f4225b, this.f4226c);
        }
    }

    /* JADX INFO: renamed from: L.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b {

        /* JADX INFO: renamed from: f */
        private static final byte[] f4227f = new byte[1792];

        /* JADX INFO: renamed from: a */
        private final CharSequence f4228a;

        /* JADX INFO: renamed from: b */
        private final boolean f4229b;

        /* JADX INFO: renamed from: c */
        private final int f4230c;

        /* JADX INFO: renamed from: d */
        private int f4231d;

        /* JADX INFO: renamed from: e */
        private char f4232e;

        static {
            for (int i10 = 0; i10 < 1792; i10++) {
                f4227f[i10] = Character.getDirectionality(i10);
            }
        }

        b(CharSequence charSequence, boolean z10) {
            this.f4228a = charSequence;
            this.f4229b = z10;
            this.f4230c = charSequence.length();
        }

        /* JADX INFO: renamed from: c */
        private static byte m4803c(char c10) {
            return c10 < 1792 ? f4227f[c10] : Character.getDirectionality(c10);
        }

        /* JADX INFO: renamed from: f */
        private byte m4804f() {
            char cCharAt;
            int i10 = this.f4231d;
            do {
                int i11 = this.f4231d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f4228a;
                int i12 = i11 - 1;
                this.f4231d = i12;
                cCharAt = charSequence.charAt(i12);
                this.f4232e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f4231d = i10;
            this.f4232e = ';';
            return (byte) 13;
        }

        /* JADX INFO: renamed from: g */
        private byte m4805g() {
            char cCharAt;
            do {
                int i10 = this.f4231d;
                if (i10 >= this.f4230c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f4228a;
                this.f4231d = i10 + 1;
                cCharAt = charSequence.charAt(i10);
                this.f4232e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        /* JADX INFO: renamed from: h */
        private byte m4806h() {
            char cCharAt;
            int i10 = this.f4231d;
            while (true) {
                int i11 = this.f4231d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f4228a;
                int i12 = i11 - 1;
                this.f4231d = i12;
                char cCharAt2 = charSequence.charAt(i12);
                this.f4232e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i13 = this.f4231d;
                        if (i13 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.f4228a;
                        int i14 = i13 - 1;
                        this.f4231d = i14;
                        cCharAt = charSequence2.charAt(i14);
                        this.f4232e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f4231d = i10;
            this.f4232e = '>';
            return (byte) 13;
        }

        /* JADX INFO: renamed from: i */
        private byte m4807i() {
            char cCharAt;
            int i10 = this.f4231d;
            while (true) {
                int i11 = this.f4231d;
                if (i11 >= this.f4230c) {
                    this.f4231d = i10;
                    this.f4232e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f4228a;
                this.f4231d = i11 + 1;
                char cCharAt2 = charSequence.charAt(i11);
                this.f4232e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i12 = this.f4231d;
                        if (i12 >= this.f4230c) {
                            break;
                        }
                        CharSequence charSequence2 = this.f4228a;
                        this.f4231d = i12 + 1;
                        cCharAt = charSequence2.charAt(i12);
                        this.f4232e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        byte m4808a() {
            char cCharAt = this.f4228a.charAt(this.f4231d - 1);
            this.f4232e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f4228a, this.f4231d);
                this.f4231d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f4231d--;
            byte bM4803c = m4803c(this.f4232e);
            if (this.f4229b) {
                char c10 = this.f4232e;
                if (c10 == '>') {
                    return m4806h();
                }
                if (c10 == ';') {
                    return m4804f();
                }
            }
            return bM4803c;
        }

        /* JADX INFO: renamed from: b */
        byte m4809b() {
            char cCharAt = this.f4228a.charAt(this.f4231d);
            this.f4232e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f4228a, this.f4231d);
                this.f4231d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f4231d++;
            byte bM4803c = m4803c(this.f4232e);
            if (this.f4229b) {
                char c10 = this.f4232e;
                if (c10 == '<') {
                    return m4807i();
                }
                if (c10 == '&') {
                    return m4805g();
                }
            }
            return bM4803c;
        }

        /* JADX INFO: renamed from: d */
        int m4810d() {
            this.f4231d = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (this.f4231d < this.f4230c && i10 == 0) {
                byte bM4809b = m4809b();
                if (bM4809b != 0) {
                    if (bM4809b == 1 || bM4809b == 2) {
                        if (i12 == 0) {
                            return 1;
                        }
                    } else if (bM4809b != 9) {
                        switch (bM4809b) {
                            case 14:
                            case 15:
                                i12++;
                                i11 = -1;
                                continue;
                            case 16:
                            case 17:
                                i12++;
                                i11 = 1;
                                continue;
                            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                                i12--;
                                i11 = 0;
                                continue;
                        }
                    }
                } else if (i12 == 0) {
                    return -1;
                }
                i10 = i12;
            }
            if (i10 == 0) {
                return 0;
            }
            if (i11 != 0) {
                return i11;
            }
            while (this.f4231d > 0) {
                switch (m4808a()) {
                    case 14:
                    case 15:
                        if (i10 == i12) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i10 == i12) {
                            return 1;
                        }
                        break;
                    case ConnectionResult.SERVICE_UPDATING /* 18 */:
                        i12++;
                        continue;
                    default:
                        continue;
                }
                i12--;
            }
            return 0;
        }

        /* JADX INFO: renamed from: e */
        int m4811e() {
            this.f4231d = this.f4230c;
            int i10 = 0;
            while (true) {
                int i11 = i10;
                while (this.f4231d > 0) {
                    byte bM4808a = m4808a();
                    if (bM4808a == 0) {
                        if (i10 == 0) {
                            return -1;
                        }
                        if (i11 == 0) {
                        }
                    } else if (bM4808a == 1 || bM4808a == 2) {
                        if (i10 == 0) {
                            return 1;
                        }
                        if (i11 == 0) {
                        }
                    } else if (bM4808a != 9) {
                        switch (bM4808a) {
                            case 14:
                            case 15:
                                if (i11 == i10) {
                                    return -1;
                                }
                                i10--;
                                break;
                            case 16:
                            case 17:
                                if (i11 == i10) {
                                    return 1;
                                }
                                i10--;
                                break;
                            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                                i10++;
                                break;
                            default:
                                if (i11 != 0) {
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                }
                return 0;
            }
        }
    }

    static {
        InterfaceC1279c interfaceC1279c = AbstractC1280d.f4240c;
        f4216d = interfaceC1279c;
        f4217e = Character.toString((char) 8206);
        f4218f = Character.toString((char) 8207);
        f4219g = new C1277a(false, 2, interfaceC1279c);
        f4220h = new C1277a(true, 2, interfaceC1279c);
    }

    C1277a(boolean z10, int i10, InterfaceC1279c interfaceC1279c) {
        this.f4221a = z10;
        this.f4222b = i10;
        this.f4223c = interfaceC1279c;
    }

    /* JADX INFO: renamed from: a */
    private static int m4789a(CharSequence charSequence) {
        return new b(charSequence, false).m4810d();
    }

    /* JADX INFO: renamed from: b */
    private static int m4790b(CharSequence charSequence) {
        return new b(charSequence, false).m4811e();
    }

    /* JADX INFO: renamed from: c */
    public static C1277a m4791c() {
        return new a().m4802a();
    }

    /* JADX INFO: renamed from: e */
    static boolean m4792e(Locale locale) {
        return AbstractC1281e.m4822a(locale) == 1;
    }

    /* JADX INFO: renamed from: f */
    private String m4793f(CharSequence charSequence, InterfaceC1279c interfaceC1279c) {
        boolean zIsRtl = interfaceC1279c.isRtl(charSequence, 0, charSequence.length());
        if (!this.f4221a && (zIsRtl || m4790b(charSequence) == 1)) {
            return f4217e;
        }
        if (this.f4221a) {
            return (!zIsRtl || m4790b(charSequence) == -1) ? f4218f : "";
        }
        return "";
    }

    /* JADX INFO: renamed from: g */
    private String m4794g(CharSequence charSequence, InterfaceC1279c interfaceC1279c) {
        boolean zIsRtl = interfaceC1279c.isRtl(charSequence, 0, charSequence.length());
        if (!this.f4221a && (zIsRtl || m4789a(charSequence) == 1)) {
            return f4217e;
        }
        if (this.f4221a) {
            return (!zIsRtl || m4789a(charSequence) == -1) ? f4218f : "";
        }
        return "";
    }

    /* JADX INFO: renamed from: d */
    public boolean m4795d() {
        return (this.f4222b & 2) != 0;
    }

    /* JADX INFO: renamed from: h */
    public CharSequence m4796h(CharSequence charSequence) {
        return m4797i(charSequence, this.f4223c, true);
    }

    /* JADX INFO: renamed from: i */
    public CharSequence m4797i(CharSequence charSequence, InterfaceC1279c interfaceC1279c, boolean z10) {
        if (charSequence == null) {
            return null;
        }
        boolean zIsRtl = interfaceC1279c.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (m4795d() && z10) {
            spannableStringBuilder.append((CharSequence) m4794g(charSequence, zIsRtl ? AbstractC1280d.f4239b : AbstractC1280d.f4238a));
        }
        if (zIsRtl != this.f4221a) {
            spannableStringBuilder.append(zIsRtl ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z10) {
            spannableStringBuilder.append((CharSequence) m4793f(charSequence, zIsRtl ? AbstractC1280d.f4239b : AbstractC1280d.f4238a));
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: j */
    public String m4798j(String str) {
        return m4799k(str, this.f4223c, true);
    }

    /* JADX INFO: renamed from: k */
    public String m4799k(String str, InterfaceC1279c interfaceC1279c, boolean z10) {
        if (str == null) {
            return null;
        }
        return m4797i(str, interfaceC1279c, z10).toString();
    }
}
