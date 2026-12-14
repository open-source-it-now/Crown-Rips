package p449k9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: k9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7918b {

    /* JADX INFO: renamed from: d */
    public static final a f30495d = new a(null);

    /* JADX INFO: renamed from: a */
    private final C7919c f30496a;

    /* JADX INFO: renamed from: b */
    private final C7919c f30497b;

    /* JADX INFO: renamed from: c */
    private final boolean f30498c;

    /* JADX INFO: renamed from: k9.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ C7918b m34144b(a aVar, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return aVar.m34145a(str, z10);
        }

        /* JADX INFO: renamed from: a */
        public final C7918b m34145a(String string, boolean z10) {
            String strE;
            String str;
            Intrinsics.checkNotNullParameter(string, "string");
            int iC0 = StringsKt.m34888c0(string, '`', 0, false, 6, null);
            if (iC0 == -1) {
                iC0 = string.length();
            }
            int iJ0 = StringsKt.m34899j0(string, "/", iC0, false, 4, null);
            if (iJ0 == -1) {
                strE = StringsKt.m35009E(string, "`", "", false, 4, null);
                str = "";
            } else {
                String strSubstring = string.substring(0, iJ0);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strD = StringsKt.m35008D(strSubstring, '/', '.', false, 4, null);
                String strSubstring2 = string.substring(iJ0 + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                strE = StringsKt.m35009E(strSubstring2, "`", "", false, 4, null);
                str = strD;
            }
            return new C7918b(new C7919c(str), new C7919c(strE), z10);
        }

        /* JADX INFO: renamed from: c */
        public final C7918b m34146c(C7919c topLevelFqName) {
            Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
            return new C7918b(topLevelFqName.m34150d(), topLevelFqName.m34152f());
        }

        private a() {
        }
    }

    public C7918b(C7919c packageFqName, C7919c relativeClassName, boolean z10) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(relativeClassName, "relativeClassName");
        this.f30496a = packageFqName;
        this.f30497b = relativeClassName;
        this.f30498c = z10;
        relativeClassName.m34149c();
    }

    /* JADX INFO: renamed from: c */
    private static final String m34133c(C7919c c7919c) {
        String strM34147a = c7919c.m34147a();
        if (!StringsKt.m34862P(strM34147a, '/', false, 2, null)) {
            return strM34147a;
        }
        return '`' + strM34147a + '`';
    }

    /* JADX INFO: renamed from: k */
    public static final C7918b m34134k(C7919c c7919c) {
        return f30495d.m34146c(c7919c);
    }

    /* JADX INFO: renamed from: a */
    public final C7919c m34135a() {
        if (this.f30496a.m34149c()) {
            return this.f30497b;
        }
        return new C7919c(this.f30496a.m34147a() + '.' + this.f30497b.m34147a());
    }

    /* JADX INFO: renamed from: b */
    public final String m34136b() {
        if (this.f30496a.m34149c()) {
            return m34133c(this.f30497b);
        }
        return StringsKt.m35008D(this.f30496a.m34147a(), '.', '/', false, 4, null) + "/" + m34133c(this.f30497b);
    }

    /* JADX INFO: renamed from: d */
    public final C7918b m34137d(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new C7918b(this.f30496a, this.f30497b.m34148b(name), this.f30498c);
    }

    /* JADX INFO: renamed from: e */
    public final C7918b m34138e() {
        C7919c c7919cM34150d = this.f30497b.m34150d();
        if (c7919cM34150d.m34149c()) {
            return null;
        }
        return new C7918b(this.f30496a, c7919cM34150d, this.f30498c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7918b)) {
            return false;
        }
        C7918b c7918b = (C7918b) obj;
        return Intrinsics.m34617b(this.f30496a, c7918b.f30496a) && Intrinsics.m34617b(this.f30497b, c7918b.f30497b) && this.f30498c == c7918b.f30498c;
    }

    /* JADX INFO: renamed from: f */
    public final C7919c m34139f() {
        return this.f30496a;
    }

    /* JADX INFO: renamed from: g */
    public final C7919c m34140g() {
        return this.f30497b;
    }

    /* JADX INFO: renamed from: h */
    public final C7922f m34141h() {
        return this.f30497b.m34152f();
    }

    public int hashCode() {
        return (((this.f30496a.hashCode() * 31) + this.f30497b.hashCode()) * 31) + Boolean.hashCode(this.f30498c);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m34142i() {
        return this.f30498c;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m34143j() {
        return !this.f30497b.m34150d().m34149c();
    }

    public String toString() {
        if (!this.f30496a.m34149c()) {
            return m34136b();
        }
        return '/' + m34136b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7918b(C7919c packageFqName, C7922f topLevelName) {
        this(packageFqName, C7919c.f30499c.m34156a(topLevelName), false);
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(topLevelName, "topLevelName");
    }
}
