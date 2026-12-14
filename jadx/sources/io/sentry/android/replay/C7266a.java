package io.sentry.android.replay;

import android.support.v4.media.session.AbstractC3267b;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.C6950H;
import io.sentry.C7410e;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC7733y1;
import io.sentry.rrweb.AbstractC7616b;
import io.sentry.rrweb.C7615a;
import io.sentry.rrweb.C7623i;
import io.sentry.util.network.AbstractC7692a;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: io.sentry.android.replay.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7266a implements InterfaceC7733y1 {

    /* JADX INFO: renamed from: d */
    public static final b f28543d = new b(null);

    /* JADX INFO: renamed from: e */
    public static final int f28544e = 8;

    /* JADX INFO: renamed from: f */
    private static final Lazy f28545f = AbstractC8202g.m35229b(EnumC8205j.NONE, a.f28550a);

    /* JADX INFO: renamed from: g */
    private static final HashSet f28546g;

    /* JADX INFO: renamed from: a */
    private C7725w3 f28547a;

    /* JADX INFO: renamed from: b */
    private String f28548b;

    /* JADX INFO: renamed from: c */
    private final Map f28549c;

    /* JADX INFO: renamed from: io.sentry.android.replay.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final a f28550a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Regex invoke() {
            return new Regex("_[a-z]");
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final Regex m31535b() {
            return (Regex) C7266a.f28545f.getValue();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class c implements C7725w3.a {

        /* JADX INFO: renamed from: a */
        private final C7725w3.a f28551a;

        public c(C7725w3.a aVar) {
            this.f28551a = aVar;
        }

        /* JADX INFO: renamed from: b */
        private final AbstractC7692a m31536b(C7410e c7410e, C6950H c6950h) {
            if (!Intrinsics.m34617b(c7410e.m32113s(), "http") && !Intrinsics.m34617b(c7410e.m32106l(), "http")) {
                return null;
            }
            c6950h.m30440c("sentry:replayNetworkDetails");
            return null;
        }

        @Override // io.sentry.C7725w3.a
        /* JADX INFO: renamed from: a */
        public C7410e mo31537a(C7410e breadcrumb, C6950H hint) {
            Intrinsics.checkNotNullParameter(breadcrumb, "breadcrumb");
            Intrinsics.checkNotNullParameter(hint, "hint");
            C7725w3.a aVar = this.f28551a;
            if (aVar != null) {
                breadcrumb = aVar.mo31537a(breadcrumb, hint);
            }
            if (breadcrumb != null) {
                m31536b(breadcrumb, hint);
            }
            return breadcrumb;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends LinkedHashMap {
        d() {
        }

        /* JADX INFO: renamed from: a */
        public /* bridge */ boolean m31538a(C7410e c7410e) {
            return super.containsKey(c7410e);
        }

        /* JADX INFO: renamed from: c */
        public /* bridge */ AbstractC7692a m31539c(C7410e c7410e) {
            AbstractC3267b.m12643a(super.get(c7410e));
            return null;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof C7410e) {
                return m31538a((C7410e) obj);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            return false;
        }

        /* JADX INFO: renamed from: d */
        public /* bridge */ Set m31540d() {
            return super.entrySet();
        }

        /* JADX INFO: renamed from: e */
        public /* bridge */ Set m31541e() {
            return super.keySet();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set entrySet() {
            return m31540d();
        }

        /* JADX INFO: renamed from: f */
        public /* bridge */ AbstractC7692a m31542f(C7410e c7410e, AbstractC7692a abstractC7692a) {
            AbstractC3267b.m12643a(super.getOrDefault(c7410e, abstractC7692a));
            return null;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (!(obj instanceof C7410e)) {
                return null;
            }
            m31539c((C7410e) obj);
            return null;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            if (!(obj instanceof C7410e)) {
                return obj2;
            }
            AbstractC3267b.m12643a(obj2);
            m31542f((C7410e) obj, null);
            return null;
        }

        /* JADX INFO: renamed from: h */
        public /* bridge */ int m31543h() {
            return super.size();
        }

        /* JADX INFO: renamed from: j */
        public /* bridge */ Collection m31544j() {
            return super.values();
        }

        /* JADX INFO: renamed from: k */
        public /* bridge */ AbstractC7692a m31545k(C7410e c7410e) {
            AbstractC3267b.m12643a(super.remove(c7410e));
            return null;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set keySet() {
            return m31541e();
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            return false;
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry entry) {
            return size() > 32;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return m31543h();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection values() {
            return m31544j();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (!(obj instanceof C7410e)) {
                return null;
            }
            m31545k((C7410e) obj);
            return null;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class e extends AbstractC8033o implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final e f28553a = new e();

        e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(MatchResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String upperCase = String.valueOf(StringsKt.m35028i1(it.getValue())).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return upperCase;
        }
    }

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("status_code");
        hashSet.add(FirebaseAnalytics.Param.METHOD);
        hashSet.add("response_content_length");
        hashSet.add("request_content_length");
        hashSet.add("http.response_content_length");
        hashSet.add("http.request_content_length");
        f28546g = hashSet;
    }

    public C7266a() {
        this.f28549c = Collections.synchronizedMap(new d());
    }

    /* JADX INFO: renamed from: c */
    private final boolean m31530c(C7410e c7410e) {
        Object obj = c7410e.m32108n().get(ImagesContract.URL);
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || str.length() == 0) {
            return false;
        }
        Map mapM32108n = c7410e.m32108n();
        Intrinsics.checkNotNullExpressionValue(mapM32108n, "getData(...)");
        if (!mapM32108n.containsKey("http.start_timestamp")) {
            return false;
        }
        Map mapM32108n2 = c7410e.m32108n();
        Intrinsics.checkNotNullExpressionValue(mapM32108n2, "getData(...)");
        return mapM32108n2.containsKey("http.end_timestamp");
    }

    /* JADX INFO: renamed from: d */
    private final String m31531d(String str) {
        return f28543d.m31535b().m34835e(str, e.f28553a);
    }

    /* JADX INFO: renamed from: e */
    private final C7623i m31532e(C7410e c7410e) {
        double dLongValue;
        double dLongValue2;
        Object obj = c7410e.m32108n().get("http.start_timestamp");
        Object obj2 = c7410e.m32108n().get("http.end_timestamp");
        C7623i c7623i = new C7623i();
        c7623i.m33140f(c7410e.m32112r().getTime());
        c7623i.m33210s("resource.http");
        Object obj3 = c7410e.m32108n().get(ImagesContract.URL);
        Intrinsics.m34620e(obj3, "null cannot be cast to non-null type kotlin.String");
        c7623i.m33208q((String) obj3);
        if (obj instanceof Double) {
            dLongValue = ((Number) obj).doubleValue();
        } else {
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.Long");
            dLongValue = ((Long) obj).longValue();
        }
        c7623i.m33212u(dLongValue / 1000.0d);
        if (obj2 instanceof Double) {
            dLongValue2 = ((Number) obj2).doubleValue();
        } else {
            Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.Long");
            dLongValue2 = ((Long) obj2).longValue();
        }
        c7623i.m33209r(dLongValue2 / 1000.0d);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AbstractC3267b.m12643a(this.f28549c.remove(c7410e));
        Map mapM32108n = c7410e.m32108n();
        Intrinsics.checkNotNullExpressionValue(mapM32108n, "getData(...)");
        for (Map.Entry entry : mapM32108n.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (f28546g.contains(str)) {
                Intrinsics.m34619d(str);
                linkedHashMap.put(m31531d(StringsKt.m34867R0(StringsKt.m35009E(str, "content_length", "body_size", false, 4, null), ".", null, 2, null)), value);
            }
        }
        c7623i.m33206o(linkedHashMap);
        return c7623i;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d1  */
    @Override // io.sentry.InterfaceC7733y1
    /* JADX INFO: renamed from: a */
    public AbstractC7616b mo30599a(C7410e breadcrumb) {
        String strM32110p;
        EnumC7422f3 enumC7422f3M32109o;
        Object obj;
        String strU0;
        Intrinsics.checkNotNullParameter(breadcrumb, "breadcrumb");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (Intrinsics.m34617b(breadcrumb.m32106l(), "http")) {
            if (m31530c(breadcrumb)) {
                return m31532e(breadcrumb);
            }
            return null;
        }
        String strM32106l = "navigation";
        if (Intrinsics.m34617b(breadcrumb.m32113s(), "navigation") && Intrinsics.m34617b(breadcrumb.m32106l(), "app.lifecycle")) {
            strM32106l = "app." + breadcrumb.m32108n().get("state");
        } else if (Intrinsics.m34617b(breadcrumb.m32113s(), "navigation") && Intrinsics.m34617b(breadcrumb.m32106l(), "device.orientation")) {
            strM32106l = breadcrumb.m32106l();
            Intrinsics.m34619d(strM32106l);
            Object obj2 = breadcrumb.m32108n().get("position");
            if (!Intrinsics.m34617b(obj2, "landscape") && !Intrinsics.m34617b(obj2, "portrait")) {
                return null;
            }
            linkedHashMap.put("position", obj2);
        } else {
            if (!Intrinsics.m34617b(breadcrumb.m32113s(), "navigation")) {
                if (Intrinsics.m34617b(breadcrumb.m32106l(), "ui.click")) {
                    Object obj3 = breadcrumb.m32108n().get("view.id");
                    if (obj3 == null && (obj3 = breadcrumb.m32108n().get("view.tag")) == null) {
                        obj3 = breadcrumb.m32108n().get("view.class");
                    }
                    strM32110p = obj3 instanceof String ? (String) obj3 : null;
                    if (strM32110p == null) {
                        return null;
                    }
                    Map mapM32108n = breadcrumb.m32108n();
                    Intrinsics.checkNotNullExpressionValue(mapM32108n, "getData(...)");
                    linkedHashMap.putAll(mapM32108n);
                    strM32106l = "ui.tap";
                    enumC7422f3M32109o = null;
                } else if (Intrinsics.m34617b(breadcrumb.m32113s(), "system") && Intrinsics.m34617b(breadcrumb.m32106l(), "network.event")) {
                    if (!Intrinsics.m34617b(breadcrumb.m32108n().get("action"), "NETWORK_LOST")) {
                        Map mapM32108n2 = breadcrumb.m32108n();
                        Intrinsics.checkNotNullExpressionValue(mapM32108n2, "getData(...)");
                        if (mapM32108n2.containsKey("network_type")) {
                            Object obj4 = breadcrumb.m32108n().get("network_type");
                            String str = obj4 instanceof String ? (String) obj4 : null;
                            obj = (str == null || str.length() == 0) ? "offline" : breadcrumb.m32108n().get("network_type");
                        }
                        return null;
                    }
                    linkedHashMap.put("state", obj);
                    if (Intrinsics.m34617b(this.f28548b, linkedHashMap.get("state"))) {
                        return null;
                    }
                    Object obj5 = linkedHashMap.get("state");
                    this.f28548b = obj5 instanceof String ? (String) obj5 : null;
                    strM32106l = "device.connectivity";
                } else if (Intrinsics.m34617b(breadcrumb.m32108n().get("action"), "BATTERY_CHANGED")) {
                    Map mapM32108n3 = breadcrumb.m32108n();
                    Intrinsics.checkNotNullExpressionValue(mapM32108n3, "getData(...)");
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry entry : mapM32108n3.entrySet()) {
                        String str2 = (String) entry.getKey();
                        if (Intrinsics.m34617b(str2, FirebaseAnalytics.Param.LEVEL) || Intrinsics.m34617b(str2, "charging")) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    linkedHashMap.putAll(linkedHashMap2);
                    strM32106l = "device.battery";
                } else {
                    strM32106l = breadcrumb.m32106l();
                    strM32110p = breadcrumb.m32110p();
                    enumC7422f3M32109o = breadcrumb.m32109o();
                    Map mapM32108n4 = breadcrumb.m32108n();
                    Intrinsics.checkNotNullExpressionValue(mapM32108n4, "getData(...)");
                    linkedHashMap.putAll(mapM32108n4);
                }
                if (strM32106l == null && strM32106l.length() != 0) {
                    C7615a c7615a = new C7615a();
                    c7615a.m33140f(breadcrumb.m32112r().getTime());
                    c7615a.m33123r(breadcrumb.m32112r().getTime() / 1000.0d);
                    c7615a.m33124s("default");
                    c7615a.m33125t(strM32106l);
                    c7615a.m33129x(strM32110p);
                    c7615a.m33128w(enumC7422f3M32109o);
                    c7615a.m33126u(linkedHashMap);
                    return c7615a;
                }
            }
            if (Intrinsics.m34617b(breadcrumb.m32108n().get("state"), "resumed")) {
                Object obj6 = breadcrumb.m32108n().get("screen");
                String str3 = obj6 instanceof String ? (String) obj6 : null;
                if (str3 != null) {
                    strU0 = StringsKt.m34873U0(str3, '.', null, 2, null);
                } else {
                    strU0 = null;
                }
            } else {
                Map mapM32108n5 = breadcrumb.m32108n();
                Intrinsics.checkNotNullExpressionValue(mapM32108n5, "getData(...)");
                if (mapM32108n5.containsKey("to")) {
                    Object obj7 = breadcrumb.m32108n().get("to");
                    if (obj7 instanceof String) {
                        strU0 = (String) obj7;
                    } else {
                        strU0 = null;
                    }
                } else {
                    strU0 = null;
                }
            }
            if (strU0 == null) {
                return null;
            }
            linkedHashMap.put("to", strU0);
        }
        strM32110p = null;
        enumC7422f3M32109o = null;
        return strM32106l == null ? null : null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7266a(C7725w3 options) {
        this();
        Intrinsics.checkNotNullParameter(options, "options");
        this.f28547a = options;
        if (options == null) {
            return;
        }
        options.setBeforeBreadcrumb(new c(options.getBeforeBreadcrumb()));
    }
}
