package p069F8;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8066f;
import kotlin.reflect.InterfaceC8075o;
import p045D8.AbstractC0465d;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: F8.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0711h {

    /* JADX INFO: renamed from: a */
    private static final AbstractC0690a f2315a = AbstractC0693b.m2788a(C0696c.f2285a);

    /* JADX INFO: renamed from: b */
    private static final AbstractC0690a f2316b = AbstractC0693b.m2788a(C0699d.f2288a);

    /* JADX INFO: renamed from: c */
    private static final AbstractC0690a f2317c = AbstractC0693b.m2788a(C0702e.f2302a);

    /* JADX INFO: renamed from: d */
    private static final AbstractC0690a f2318d = AbstractC0693b.m2788a(C0705f.f2307a);

    /* JADX INFO: renamed from: e */
    private static final AbstractC0690a f2319e = AbstractC0693b.m2788a(C0708g.f2312a);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final InterfaceC8075o m2852a(Class it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AbstractC0465d.m1773b(m2864m(it), CollectionsKt.m34527m(), false, CollectionsKt.m34527m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final ConcurrentHashMap m2853b(Class it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new ConcurrentHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final InterfaceC8075o m2854c(Class it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AbstractC0465d.m1773b(m2864m(it), CollectionsKt.m34527m(), true, CollectionsKt.m34527m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final C0684X m2855d(Class it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new C0684X(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final C0744v0 m2856e(Class it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new C0744v0(it);
    }

    /* JADX INFO: renamed from: k */
    public static final InterfaceC8075o m2862k(Class jClass, List arguments, boolean z10) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        if (arguments.isEmpty()) {
            return z10 ? (InterfaceC8075o) f2318d.mo2780a(jClass) : (InterfaceC8075o) f2317c.mo2780a(jClass);
        }
        return m2863l(jClass, arguments, z10);
    }

    /* JADX INFO: renamed from: l */
    private static final InterfaceC8075o m2863l(Class cls, List list, boolean z10) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f2319e.mo2780a(cls);
        Pair pairM35247a = AbstractC8213r.m35247a(list, Boolean.valueOf(z10));
        Object obj = concurrentHashMap.get(pairM35247a);
        if (obj == null) {
            InterfaceC8075o interfaceC8075oM1773b = AbstractC0465d.m1773b(m2864m(cls), list, z10, CollectionsKt.m34527m());
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(pairM35247a, interfaceC8075oM1773b);
            obj = objPutIfAbsent == null ? interfaceC8075oM1773b : objPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(obj, "getOrPut(...)");
        return (InterfaceC8075o) obj;
    }

    /* JADX INFO: renamed from: m */
    public static final C0684X m2864m(Class jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Object objMo2780a = f2315a.mo2780a(jClass);
        Intrinsics.m34620e(objMo2780a, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (C0684X) objMo2780a;
    }

    /* JADX INFO: renamed from: n */
    public static final InterfaceC8066f m2865n(Class jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        return (InterfaceC8066f) f2316b.mo2780a(jClass);
    }
}
