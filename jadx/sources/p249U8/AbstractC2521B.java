package p249U8;

import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import p449k9.C7919c;
import p462l8.AbstractC8213r;
import p462l8.C8200e;

/* JADX INFO: renamed from: U8.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2521B {

    /* JADX INFO: renamed from: a */
    private static final C7919c f8961a;

    /* JADX INFO: renamed from: b */
    private static final C7919c f8962b;

    /* JADX INFO: renamed from: c */
    private static final C7919c f8963c;

    /* JADX INFO: renamed from: d */
    private static final C7919c f8964d;

    /* JADX INFO: renamed from: e */
    private static final String f8965e;

    /* JADX INFO: renamed from: f */
    private static final C7919c[] f8966f;

    /* JADX INFO: renamed from: g */
    private static final InterfaceC2530K f8967g;

    /* JADX INFO: renamed from: h */
    private static final C2522C f8968h;

    static {
        C7919c c7919c = new C7919c("org.jspecify.nullness");
        f8961a = c7919c;
        C7919c c7919c2 = new C7919c("org.jspecify.annotations");
        f8962b = c7919c2;
        C7919c c7919c3 = new C7919c("io.reactivex.rxjava3.annotations");
        f8963c = c7919c3;
        C7919c c7919c4 = new C7919c("org.checkerframework.checker.nullness.compatqual");
        f8964d = c7919c4;
        String strM34147a = c7919c3.m34147a();
        f8965e = strM34147a;
        f8966f = new C7919c[]{new C7919c(strM34147a + ".Nullable"), new C7919c(strM34147a + ".NonNull")};
        C7919c c7919c5 = new C7919c("org.jetbrains.annotations");
        C2522C.a aVar = C2522C.f8969d;
        Pair pairM35247a = AbstractC8213r.m35247a(c7919c5, aVar.m9804a());
        Pair pairM35247a2 = AbstractC8213r.m35247a(new C7919c("androidx.annotation"), aVar.m9804a());
        Pair pairM35247a3 = AbstractC8213r.m35247a(new C7919c("android.support.annotation"), aVar.m9804a());
        Pair pairM35247a4 = AbstractC8213r.m35247a(new C7919c("android.annotation"), aVar.m9804a());
        Pair pairM35247a5 = AbstractC8213r.m35247a(new C7919c("com.android.annotations"), aVar.m9804a());
        Pair pairM35247a6 = AbstractC8213r.m35247a(new C7919c("org.eclipse.jdt.annotation"), aVar.m9804a());
        Pair pairM35247a7 = AbstractC8213r.m35247a(new C7919c("org.checkerframework.checker.nullness.qual"), aVar.m9804a());
        Pair pairM35247a8 = AbstractC8213r.m35247a(c7919c4, aVar.m9804a());
        Pair pairM35247a9 = AbstractC8213r.m35247a(new C7919c("javax.annotation"), aVar.m9804a());
        Pair pairM35247a10 = AbstractC8213r.m35247a(new C7919c("edu.umd.cs.findbugs.annotations"), aVar.m9804a());
        Pair pairM35247a11 = AbstractC8213r.m35247a(new C7919c("io.reactivex.annotations"), aVar.m9804a());
        C7919c c7919c6 = new C7919c("androidx.annotation.RecentlyNullable");
        EnumC2534O enumC2534O = EnumC2534O.WARN;
        Pair pairM35247a12 = AbstractC8213r.m35247a(c7919c6, new C2522C(enumC2534O, null, null, 4, null));
        Pair pairM35247a13 = AbstractC8213r.m35247a(new C7919c("androidx.annotation.RecentlyNonNull"), new C2522C(enumC2534O, null, null, 4, null));
        Pair pairM35247a14 = AbstractC8213r.m35247a(new C7919c("lombok"), aVar.m9804a());
        C8200e c8200e = new C8200e(2, 1);
        EnumC2534O enumC2534O2 = EnumC2534O.STRICT;
        f8967g = new C2532M(AbstractC7944L.m34336l(pairM35247a, pairM35247a2, pairM35247a3, pairM35247a4, pairM35247a5, pairM35247a6, pairM35247a7, pairM35247a8, pairM35247a9, pairM35247a10, pairM35247a11, pairM35247a12, pairM35247a13, pairM35247a14, AbstractC8213r.m35247a(c7919c, new C2522C(enumC2534O, c8200e, enumC2534O2)), AbstractC8213r.m35247a(c7919c2, new C2522C(enumC2534O, new C8200e(2, 1), enumC2534O2)), AbstractC8213r.m35247a(c7919c3, new C2522C(enumC2534O, new C8200e(1, 8), enumC2534O2))));
        f8968h = new C2522C(enumC2534O, null, null, 4, null);
    }

    /* JADX INFO: renamed from: a */
    public static final C2526G m9792a(C8200e configuredKotlinVersion) {
        Intrinsics.checkNotNullParameter(configuredKotlinVersion, "configuredKotlinVersion");
        C2522C c2522c = f8968h;
        EnumC2534O enumC2534OM9802c = (c2522c.m9803d() == null || c2522c.m9803d().compareTo(configuredKotlinVersion) > 0) ? c2522c.m9802c() : c2522c.m9801b();
        return new C2526G(enumC2534OM9802c, m9794c(enumC2534OM9802c), null, 4, null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C2526G m9793b(C8200e c8200e, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c8200e = C8200e.f31124f;
        }
        return m9792a(c8200e);
    }

    /* JADX INFO: renamed from: c */
    public static final EnumC2534O m9794c(EnumC2534O globalReportLevel) {
        Intrinsics.checkNotNullParameter(globalReportLevel, "globalReportLevel");
        if (globalReportLevel == EnumC2534O.WARN) {
            return null;
        }
        return globalReportLevel;
    }

    /* JADX INFO: renamed from: d */
    public static final EnumC2534O m9795d(C7919c annotationFqName) {
        Intrinsics.checkNotNullParameter(annotationFqName, "annotationFqName");
        return m9799h(annotationFqName, InterfaceC2530K.f9040a.m9842a(), null, 4, null);
    }

    /* JADX INFO: renamed from: e */
    public static final C7919c m9796e() {
        return f8962b;
    }

    /* JADX INFO: renamed from: f */
    public static final C7919c[] m9797f() {
        return f8966f;
    }

    /* JADX INFO: renamed from: g */
    public static final EnumC2534O m9798g(C7919c annotation, InterfaceC2530K configuredReportLevels, C8200e configuredKotlinVersion) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        Intrinsics.checkNotNullParameter(configuredReportLevels, "configuredReportLevels");
        Intrinsics.checkNotNullParameter(configuredKotlinVersion, "configuredKotlinVersion");
        EnumC2534O enumC2534O = (EnumC2534O) configuredReportLevels.mo9841a(annotation);
        if (enumC2534O != null) {
            return enumC2534O;
        }
        C2522C c2522c = (C2522C) f8967g.mo9841a(annotation);
        if (c2522c == null) {
            return EnumC2534O.IGNORE;
        }
        return (c2522c.m9803d() == null || c2522c.m9803d().compareTo(configuredKotlinVersion) > 0) ? c2522c.m9802c() : c2522c.m9801b();
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ EnumC2534O m9799h(C7919c c7919c, InterfaceC2530K interfaceC2530K, C8200e c8200e, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            c8200e = new C8200e(1, 7, 20);
        }
        return m9798g(c7919c, interfaceC2530K, c8200e);
    }
}
