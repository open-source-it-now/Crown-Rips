package p096I;

import android.os.Build;
import android.os.ext.SdkExtensions;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0896a {

    /* JADX INFO: renamed from: a */
    public static final C0896a f2892a = new C0896a();

    /* JADX INFO: renamed from: b */
    public static final int f2893b;

    /* JADX INFO: renamed from: c */
    public static final int f2894c;

    /* JADX INFO: renamed from: d */
    public static final int f2895d;

    /* JADX INFO: renamed from: e */
    public static final int f2896e;

    /* JADX INFO: renamed from: I.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f2897a = new a();

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final int m3436a(int i10) {
            return SdkExtensions.getExtensionVersion(i10);
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        f2893b = i10 >= 30 ? a.f2897a.m3436a(30) : 0;
        f2894c = i10 >= 30 ? a.f2897a.m3436a(31) : 0;
        f2895d = i10 >= 30 ? a.f2897a.m3436a(33) : 0;
        f2896e = i10 >= 30 ? a.f2897a.m3436a(1000000) : 0;
    }

    private C0896a() {
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m3432a(String codename, String buildCodename) {
        Intrinsics.checkNotNullParameter(codename, "codename");
        Intrinsics.checkNotNullParameter(buildCodename, "buildCodename");
        if (Intrinsics.m34617b("REL", buildCodename)) {
            return false;
        }
        Integer numM3433b = m3433b(buildCodename);
        Integer numM3433b2 = m3433b(codename);
        if (numM3433b != null && numM3433b2 != null) {
            return numM3433b.intValue() >= numM3433b2.intValue();
        }
        if (numM3433b != null || numM3433b2 != null) {
            return numM3433b != null;
        }
        Locale locale = Locale.ROOT;
        String upperCase = buildCodename.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String upperCase2 = codename.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        return upperCase.compareTo(upperCase2) >= 0;
    }

    /* JADX INFO: renamed from: b */
    private static final Integer m3433b(String str) {
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return Intrinsics.m34617b(upperCase, "BAKLAVA") ? 0 : null;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m3434c() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            return true;
        }
        if (i10 < 30) {
            return false;
        }
        String CODENAME = Build.VERSION.CODENAME;
        Intrinsics.checkNotNullExpressionValue(CODENAME, "CODENAME");
        return m3432a("S", CODENAME);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m3435d() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            return true;
        }
        if (i10 < 34) {
            return false;
        }
        String CODENAME = Build.VERSION.CODENAME;
        Intrinsics.checkNotNullExpressionValue(CODENAME, "CODENAME");
        return m3432a("VanillaIceCream", CODENAME);
    }
}
