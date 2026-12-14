package p249U8;

import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7953V;
import p105I8.C0995o;
import p449k9.C7919c;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: U8.J */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2529J {

    /* JADX INFO: renamed from: a */
    private static final C7919c f9015a;

    /* JADX INFO: renamed from: b */
    private static final C7919c f9016b;

    /* JADX INFO: renamed from: c */
    private static final C7919c f9017c;

    /* JADX INFO: renamed from: d */
    private static final C7919c f9018d;

    /* JADX INFO: renamed from: e */
    private static final C7919c f9019e;

    /* JADX INFO: renamed from: f */
    private static final C7919c f9020f;

    /* JADX INFO: renamed from: g */
    private static final C7919c f9021g;

    /* JADX INFO: renamed from: h */
    private static final C7919c f9022h;

    /* JADX INFO: renamed from: i */
    private static final C7919c f9023i;

    /* JADX INFO: renamed from: j */
    private static final C7919c f9024j;

    /* JADX INFO: renamed from: k */
    private static final C7919c f9025k;

    /* JADX INFO: renamed from: l */
    private static final C7919c f9026l;

    /* JADX INFO: renamed from: m */
    private static final C7919c f9027m;

    /* JADX INFO: renamed from: n */
    private static final C7919c f9028n;

    /* JADX INFO: renamed from: o */
    private static final C7919c f9029o;

    /* JADX INFO: renamed from: p */
    private static final C7919c f9030p;

    /* JADX INFO: renamed from: q */
    private static final Set f9031q;

    /* JADX INFO: renamed from: r */
    private static final Set f9032r;

    /* JADX INFO: renamed from: s */
    private static final Set f9033s;

    /* JADX INFO: renamed from: t */
    private static final Set f9034t;

    /* JADX INFO: renamed from: u */
    private static final Set f9035u;

    /* JADX INFO: renamed from: v */
    private static final Set f9036v;

    /* JADX INFO: renamed from: w */
    private static final Set f9037w;

    /* JADX INFO: renamed from: x */
    private static final Map f9038x;

    /* JADX INFO: renamed from: y */
    private static final C7919c f9039y;

    static {
        C7919c c7919c = new C7919c("org.jspecify.nullness.Nullable");
        f9015a = c7919c;
        C7919c c7919c2 = new C7919c("org.jspecify.nullness.NullMarked");
        f9016b = c7919c2;
        C7919c c7919c3 = new C7919c("org.jspecify.nullness.NullnessUnspecified");
        f9017c = c7919c3;
        C7919c c7919c4 = new C7919c("org.jspecify.annotations.NonNull");
        f9018d = c7919c4;
        C7919c c7919c5 = new C7919c("org.jspecify.annotations.Nullable");
        f9019e = c7919c5;
        C7919c c7919c6 = new C7919c("org.jspecify.annotations.NullMarked");
        f9020f = c7919c6;
        C7919c c7919c7 = new C7919c("org.jspecify.annotations.NullnessUnspecified");
        f9021g = c7919c7;
        C7919c c7919c8 = new C7919c("org.jspecify.annotations.NullUnmarked");
        f9022h = c7919c8;
        f9023i = new C7919c("javax.annotation.meta.TypeQualifier");
        f9024j = new C7919c("javax.annotation.meta.TypeQualifierNickname");
        f9025k = new C7919c("javax.annotation.meta.TypeQualifierDefault");
        C7919c c7919c9 = new C7919c("javax.annotation.Nonnull");
        f9026l = c7919c9;
        C7919c c7919c10 = new C7919c("javax.annotation.Nullable");
        f9027m = c7919c10;
        C7919c c7919c11 = new C7919c("javax.annotation.CheckForNull");
        f9028n = c7919c11;
        f9029o = new C7919c("javax.annotation.ParametersAreNonnullByDefault");
        f9030p = new C7919c("javax.annotation.ParametersAreNullableByDefault");
        f9031q = AbstractC7953V.m34369j(c7919c9, c7919c11);
        Set setJ = AbstractC7953V.m34369j(AbstractC2528I.f9003l, c7919c4, new C7919c("android.annotation.NonNull"), new C7919c("androidx.annotation.NonNull"), new C7919c("androidx.annotation.RecentlyNonNull"), new C7919c("android.support.annotation.NonNull"), new C7919c("com.android.annotations.NonNull"), new C7919c("org.checkerframework.checker.nullness.compatqual.NonNullDecl"), new C7919c("org.checkerframework.checker.nullness.qual.NonNull"), new C7919c("edu.umd.cs.findbugs.annotations.NonNull"), new C7919c("io.reactivex.annotations.NonNull"), new C7919c("io.reactivex.rxjava3.annotations.NonNull"), new C7919c("org.eclipse.jdt.annotation.NonNull"), new C7919c("lombok.NonNull"));
        f9032r = setJ;
        Set setJ2 = AbstractC7953V.m34369j(AbstractC2528I.f9004m, c7919c, c7919c5, c7919c10, c7919c11, new C7919c("android.annotation.Nullable"), new C7919c("androidx.annotation.Nullable"), new C7919c("androidx.annotation.RecentlyNullable"), new C7919c("android.support.annotation.Nullable"), new C7919c("com.android.annotations.Nullable"), new C7919c("org.checkerframework.checker.nullness.compatqual.NullableDecl"), new C7919c("org.checkerframework.checker.nullness.qual.Nullable"), new C7919c("edu.umd.cs.findbugs.annotations.Nullable"), new C7919c("edu.umd.cs.findbugs.annotations.PossiblyNull"), new C7919c("edu.umd.cs.findbugs.annotations.CheckForNull"), new C7919c("io.reactivex.annotations.Nullable"), new C7919c("io.reactivex.rxjava3.annotations.Nullable"), new C7919c("org.eclipse.jdt.annotation.Nullable"));
        f9033s = setJ2;
        f9034t = AbstractC7953V.m34369j(c7919c3, c7919c7);
        f9035u = AbstractC7953V.m34373n(AbstractC7953V.m34373n(AbstractC7953V.m34373n(AbstractC7953V.m34373n(AbstractC7953V.m34372m(AbstractC7953V.m34372m(new LinkedHashSet(), setJ), setJ2), c7919c9), c7919c2), c7919c6), c7919c8);
        f9036v = AbstractC7953V.m34369j(AbstractC2528I.f9006o, AbstractC2528I.f9007p);
        f9037w = AbstractC7953V.m34369j(AbstractC2528I.f9005n, AbstractC2528I.f9008q);
        f9038x = AbstractC7944L.m34336l(AbstractC8213r.m35247a(AbstractC2528I.f8995d, C0995o.a.f3152H), AbstractC8213r.m35247a(AbstractC2528I.f8997f, C0995o.a.f3160L), AbstractC8213r.m35247a(AbstractC2528I.f8999h, C0995o.a.f3234y), AbstractC8213r.m35247a(AbstractC2528I.f9000i, C0995o.a.f3168P));
        f9039y = new C7919c("kotlin.annotations.jvm.UnderMigration");
    }

    /* JADX INFO: renamed from: a */
    public static final Set m9825a() {
        return f9031q;
    }

    /* JADX INFO: renamed from: b */
    public static final Set m9826b() {
        return f9034t;
    }

    /* JADX INFO: renamed from: c */
    public static final C7919c m9827c() {
        return f9026l;
    }

    /* JADX INFO: renamed from: d */
    public static final C7919c m9828d() {
        return f9029o;
    }

    /* JADX INFO: renamed from: e */
    public static final C7919c m9829e() {
        return f9030p;
    }

    /* JADX INFO: renamed from: f */
    public static final C7919c m9830f() {
        return f9023i;
    }

    /* JADX INFO: renamed from: g */
    public static final C7919c m9831g() {
        return f9025k;
    }

    /* JADX INFO: renamed from: h */
    public static final C7919c m9832h() {
        return f9024j;
    }

    /* JADX INFO: renamed from: i */
    public static final C7919c m9833i() {
        return f9020f;
    }

    /* JADX INFO: renamed from: j */
    public static final C7919c m9834j() {
        return f9022h;
    }

    /* JADX INFO: renamed from: k */
    public static final C7919c m9835k() {
        return f9016b;
    }

    /* JADX INFO: renamed from: l */
    public static final Set m9836l() {
        return f9037w;
    }

    /* JADX INFO: renamed from: m */
    public static final Set m9837m() {
        return f9032r;
    }

    /* JADX INFO: renamed from: n */
    public static final Set m9838n() {
        return f9033s;
    }

    /* JADX INFO: renamed from: o */
    public static final Set m9839o() {
        return f9036v;
    }

    /* JADX INFO: renamed from: p */
    public static final C7919c m9840p() {
        return f9039y;
    }
}
