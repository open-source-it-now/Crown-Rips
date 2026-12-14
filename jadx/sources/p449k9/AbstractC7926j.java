package p449k9;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: k9.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7926j {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final C7918b m34215k(String str) {
        C7919c c7919cM34192b = C7925i.f30578a.m34192b();
        C7922f c7922fM34180f = C7922f.m34180f(str);
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        return new C7918b(c7919cM34192b, c7922fM34180f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final C7918b m34216l(String str) {
        C7919c c7919cM34196f = C7925i.f30578a.m34196f();
        C7922f c7922fM34180f = C7922f.m34180f(str);
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        return new C7918b(c7919cM34196f, c7922fM34180f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final C7918b m34217m(String str) {
        C7919c c7919cM34193c = C7925i.f30578a.m34193c();
        C7922f c7922fM34180f = C7922f.m34180f(str);
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        return new C7918b(c7919cM34193c, c7922fM34180f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final C7918b m34218n(String str) {
        C7919c c7919cM34194d = C7925i.f30578a.m34194d();
        C7922f c7922fM34180f = C7922f.m34180f(str);
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        return new C7918b(c7919cM34194d, c7922fM34180f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final C7918b m34219o(String str) {
        C7919c c7919cM34195e = C7925i.f30578a.m34195e();
        C7922f c7922fM34180f = C7922f.m34180f(str);
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        return new C7918b(c7919cM34195e, c7922fM34180f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final Map m34220p(Map map) {
        Set<Map.Entry> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            Pair pairM35247a = AbstractC8213r.m35247a(entry.getValue(), entry.getKey());
            linkedHashMap.put(pairM35247a.m34239c(), pairM35247a.m34240d());
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final C7918b m34221q(C7922f c7922f) {
        C7925i c7925i = C7925i.f30578a;
        C7919c c7919cM34139f = c7925i.m34191a().m34139f();
        C7922f c7922fM34180f = C7922f.m34180f(c7922f.m34185d() + c7925i.m34191a().m34141h().m34185d());
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        return new C7918b(c7919cM34139f, c7922fM34180f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final C7918b m34222r(String str) {
        C7919c c7919cM34197g = C7925i.f30578a.m34197g();
        C7922f c7922fM34180f = C7922f.m34180f(str);
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        return new C7918b(c7919cM34197g, c7922fM34180f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final C7918b m34223s(String str) {
        C7919c c7919cM34198h = C7925i.f30578a.m34198h();
        C7922f c7922fM34180f = C7922f.m34180f(str);
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        return new C7918b(c7919cM34198h, c7922fM34180f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final C7918b m34224t(C7918b c7918b) {
        C7919c c7919cM34196f = C7925i.f30578a.m34196f();
        C7922f c7922fM34180f = C7922f.m34180f('U' + c7918b.m34141h().m34185d());
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        return new C7918b(c7919cM34196f, c7922fM34180f);
    }
}
