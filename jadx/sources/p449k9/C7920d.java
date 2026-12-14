package p449k9;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: k9.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7920d {

    /* JADX INFO: renamed from: e */
    public static final a f30503e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final C7922f f30504f;

    /* JADX INFO: renamed from: g */
    private static final Pattern f30505g;

    /* JADX INFO: renamed from: a */
    private final String f30506a;

    /* JADX INFO: renamed from: b */
    private transient C7919c f30507b;

    /* JADX INFO: renamed from: c */
    private transient C7920d f30508c;

    /* JADX INFO: renamed from: d */
    private transient C7922f f30509d;

    /* JADX INFO: renamed from: k9.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C7920d m34170a(C7922f shortName) {
            Intrinsics.checkNotNullParameter(shortName, "shortName");
            String strM34183b = shortName.m34183b();
            Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
            return new C7920d(strM34183b, C7919c.f30500d.m34155i(), shortName, null);
        }

        private a() {
        }
    }

    static {
        C7922f c7922fM34182k = C7922f.m34182k("<root>");
        Intrinsics.checkNotNullExpressionValue(c7922fM34182k, "special(...)");
        f30504f = c7922fM34182k;
        Pattern patternCompile = Pattern.compile("\\.");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        f30505g = patternCompile;
    }

    public /* synthetic */ C7920d(String str, C7920d c7920d, C7922f c7922f, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, c7920d, c7922f);
    }

    /* JADX INFO: renamed from: c */
    private final void m34157c() {
        int iM34158d = m34158d(this.f30506a);
        if (iM34158d < 0) {
            this.f30509d = C7922f.m34179e(this.f30506a);
            this.f30508c = C7919c.f30500d.m34155i();
            return;
        }
        String strSubstring = this.f30506a.substring(iM34158d + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        this.f30509d = C7922f.m34179e(strSubstring);
        String strSubstring2 = this.f30506a.substring(0, iM34158d);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        this.f30508c = new C7920d(strSubstring2);
    }

    /* JADX INFO: renamed from: d */
    private final int m34158d(String str) {
        int length = str.length() - 1;
        boolean z10 = false;
        while (length >= 0) {
            char cCharAt = str.charAt(length);
            if (cCharAt == '.' && !z10) {
                return length;
            }
            if (cCharAt == '`') {
                z10 = !z10;
            } else if (cCharAt == '\\') {
                length--;
            }
            length--;
        }
        return -1;
    }

    /* JADX INFO: renamed from: i */
    private static final List m34159i(C7920d c7920d) {
        if (c7920d.m34162e()) {
            return new ArrayList();
        }
        List listM34159i = m34159i(c7920d.m34164g());
        listM34159i.add(c7920d.m34166j());
        return listM34159i;
    }

    /* JADX INFO: renamed from: a */
    public final String m34160a() {
        return this.f30506a;
    }

    /* JADX INFO: renamed from: b */
    public final C7920d m34161b(C7922f name) {
        String strM34183b;
        Intrinsics.checkNotNullParameter(name, "name");
        if (m34162e()) {
            strM34183b = name.m34183b();
        } else {
            strM34183b = this.f30506a + '.' + name.m34183b();
        }
        Intrinsics.m34619d(strM34183b);
        return new C7920d(strM34183b, this, name);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m34162e() {
        return this.f30506a.length() == 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7920d) && Intrinsics.m34617b(this.f30506a, ((C7920d) obj).f30506a);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m34163f() {
        return this.f30507b != null || StringsKt.m34888c0(m34160a(), '<', 0, false, 6, null) < 0;
    }

    /* JADX INFO: renamed from: g */
    public final C7920d m34164g() {
        C7920d c7920d = this.f30508c;
        if (c7920d != null) {
            return c7920d;
        }
        if (m34162e()) {
            throw new IllegalStateException("root");
        }
        m34157c();
        C7920d c7920d2 = this.f30508c;
        Intrinsics.m34619d(c7920d2);
        return c7920d2;
    }

    /* JADX INFO: renamed from: h */
    public final List m34165h() {
        return m34159i(this);
    }

    public int hashCode() {
        return this.f30506a.hashCode();
    }

    /* JADX INFO: renamed from: j */
    public final C7922f m34166j() {
        C7922f c7922f = this.f30509d;
        if (c7922f != null) {
            return c7922f;
        }
        if (m34162e()) {
            throw new IllegalStateException("root");
        }
        m34157c();
        C7922f c7922f2 = this.f30509d;
        Intrinsics.m34619d(c7922f2);
        return c7922f2;
    }

    /* JADX INFO: renamed from: k */
    public final C7922f m34167k() {
        return m34162e() ? f30504f : m34166j();
    }

    /* JADX INFO: renamed from: l */
    public final boolean m34168l(C7922f segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        if (m34162e()) {
            return false;
        }
        int iC0 = StringsKt.m34888c0(this.f30506a, '.', 0, false, 6, null);
        if (iC0 == -1) {
            iC0 = this.f30506a.length();
        }
        int i10 = iC0;
        String strM34183b = segment.m34183b();
        Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
        return i10 == strM34183b.length() && StringsKt.m35025z(this.f30506a, 0, strM34183b, 0, i10, false, 16, null);
    }

    /* JADX INFO: renamed from: m */
    public final C7919c m34169m() {
        C7919c c7919c = this.f30507b;
        if (c7919c != null) {
            return c7919c;
        }
        C7919c c7919c2 = new C7919c(this);
        this.f30507b = c7919c2;
        return c7919c2;
    }

    public String toString() {
        if (!m34162e()) {
            return this.f30506a;
        }
        String strM34183b = f30504f.m34183b();
        Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
        return strM34183b;
    }

    public C7920d(String fqName, C7919c safe) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(safe, "safe");
        this.f30506a = fqName;
        this.f30507b = safe;
    }

    public C7920d(String fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f30506a = fqName;
    }

    private C7920d(String str, C7920d c7920d, C7922f c7922f) {
        this.f30506a = str;
        this.f30508c = c7920d;
        this.f30509d = c7922f;
    }
}
