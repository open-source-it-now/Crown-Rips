package p441k1;

import com.facebook.EnumC4334Z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6114J;
import p366e3.C6124U;
import p462l8.AbstractC8196a;
import p462l8.AbstractC8213r;
import p462l8.C8206k;

/* JADX INFO: renamed from: k1.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C7824e {

    /* JADX INFO: renamed from: a */
    public static final C7824e f30247a = new C7824e();

    /* JADX INFO: renamed from: b */
    private static final Map f30248b;

    /* JADX INFO: renamed from: c */
    public static final Map f30249c;

    /* JADX INFO: renamed from: d */
    public static final Map f30250d;

    /* JADX INFO: renamed from: k1.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        OPTIONS("data_processing_options"),
        COUNTRY("data_processing_options_country"),
        STATE("data_processing_options_state");


        /* JADX INFO: renamed from: b */
        public static final C9620a f30251b = new C9620a(null);

        /* JADX INFO: renamed from: a */
        private final String f30256a;

        /* JADX INFO: renamed from: k1.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9620a {
            public /* synthetic */ C9620a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final a m33986a(String rawValue) {
                Intrinsics.checkNotNullParameter(rawValue, "rawValue");
                for (a aVar : a.values()) {
                    if (Intrinsics.m34617b(aVar.m33985b(), rawValue)) {
                        return aVar;
                    }
                }
                return null;
            }

            private C9620a() {
            }
        }

        a(String str) {
            this.f30256a = str;
        }

        /* JADX INFO: renamed from: b */
        public final String m33985b() {
            return this.f30256a;
        }
    }

    /* JADX INFO: renamed from: k1.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private EnumC7830k f30257a;

        /* JADX INFO: renamed from: b */
        private EnumC7828i f30258b;

        public b(EnumC7830k enumC7830k, EnumC7828i field) {
            Intrinsics.checkNotNullParameter(field, "field");
            this.f30257a = enumC7830k;
            this.f30258b = field;
        }

        /* JADX INFO: renamed from: a */
        public final EnumC7828i m33987a() {
            return this.f30258b;
        }

        /* JADX INFO: renamed from: b */
        public final EnumC7830k m33988b() {
            return this.f30257a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f30257a == bVar.f30257a && this.f30258b == bVar.f30258b;
        }

        public int hashCode() {
            EnumC7830k enumC7830k = this.f30257a;
            return ((enumC7830k == null ? 0 : enumC7830k.hashCode()) * 31) + this.f30258b.hashCode();
        }

        public String toString() {
            return "SectionCustomEventFieldMapping(section=" + this.f30257a + ", field=" + this.f30258b + ')';
        }
    }

    /* JADX INFO: renamed from: k1.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private EnumC7830k f30259a;

        /* JADX INFO: renamed from: b */
        private EnumC7831l f30260b;

        public c(EnumC7830k section, EnumC7831l enumC7831l) {
            Intrinsics.checkNotNullParameter(section, "section");
            this.f30259a = section;
            this.f30260b = enumC7831l;
        }

        /* JADX INFO: renamed from: a */
        public final EnumC7831l m33989a() {
            return this.f30260b;
        }

        /* JADX INFO: renamed from: b */
        public final EnumC7830k m33990b() {
            return this.f30259a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f30259a == cVar.f30259a && this.f30260b == cVar.f30260b;
        }

        public int hashCode() {
            int iHashCode = this.f30259a.hashCode() * 31;
            EnumC7831l enumC7831l = this.f30260b;
            return iHashCode + (enumC7831l == null ? 0 : enumC7831l.hashCode());
        }

        public String toString() {
            return "SectionFieldMapping(section=" + this.f30259a + ", field=" + this.f30260b + ')';
        }
    }

    /* JADX INFO: renamed from: k1.e$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum d {
        ARRAY,
        BOOL,
        INT;


        /* JADX INFO: renamed from: a */
        public static final a f30261a = new a(null);

        /* JADX INFO: renamed from: k1.e$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final d m33992a(String rawValue) {
                Intrinsics.checkNotNullParameter(rawValue, "rawValue");
                if (Intrinsics.m34617b(rawValue, EnumC7821b.EXT_INFO.m33963b())) {
                    return d.ARRAY;
                }
                if (Intrinsics.m34617b(rawValue, EnumC7821b.URL_SCHEMES.m33963b())) {
                    return d.ARRAY;
                }
                if (Intrinsics.m34617b(rawValue, EnumC7832m.CONTENT_IDS.m34021b())) {
                    return d.ARRAY;
                }
                if (Intrinsics.m34617b(rawValue, EnumC7832m.CONTENTS.m34021b())) {
                    return d.ARRAY;
                }
                if (Intrinsics.m34617b(rawValue, a.OPTIONS.m33985b())) {
                    return d.ARRAY;
                }
                if (Intrinsics.m34617b(rawValue, EnumC7821b.ADV_TE.m33963b())) {
                    return d.BOOL;
                }
                if (Intrinsics.m34617b(rawValue, EnumC7821b.APP_TE.m33963b())) {
                    return d.BOOL;
                }
                if (Intrinsics.m34617b(rawValue, EnumC7832m.EVENT_TIME.m34021b())) {
                    return d.INT;
                }
                return null;
            }

            private a() {
            }
        }
    }

    /* JADX INFO: renamed from: k1.e$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f30266a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f30267b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f30268c;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.BOOL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f30266a = iArr;
            int[] iArr2 = new int[EnumC7830k.values().length];
            try {
                iArr2[EnumC7830k.APP_DATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC7830k.USER_DATA.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f30267b = iArr2;
            int[] iArr3 = new int[EnumC7820a.values().length];
            try {
                iArr3[EnumC7820a.MOBILE_APP_INSTALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[EnumC7820a.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            f30268c = iArr3;
        }
    }

    static {
        EnumC7821b enumC7821b = EnumC7821b.ANON_ID;
        EnumC7830k enumC7830k = EnumC7830k.USER_DATA;
        Pair pairM35247a = AbstractC8213r.m35247a(enumC7821b, new c(enumC7830k, EnumC7831l.ANON_ID));
        Pair pairM35247a2 = AbstractC8213r.m35247a(EnumC7821b.APP_USER_ID, new c(enumC7830k, EnumC7831l.FB_LOGIN_ID));
        Pair pairM35247a3 = AbstractC8213r.m35247a(EnumC7821b.ADVERTISER_ID, new c(enumC7830k, EnumC7831l.MAD_ID));
        Pair pairM35247a4 = AbstractC8213r.m35247a(EnumC7821b.PAGE_ID, new c(enumC7830k, EnumC7831l.PAGE_ID));
        Pair pairM35247a5 = AbstractC8213r.m35247a(EnumC7821b.PAGE_SCOPED_USER_ID, new c(enumC7830k, EnumC7831l.PAGE_SCOPED_USER_ID));
        EnumC7821b enumC7821b2 = EnumC7821b.ADV_TE;
        EnumC7830k enumC7830k2 = EnumC7830k.APP_DATA;
        f30248b = AbstractC7944L.m34336l(pairM35247a, pairM35247a2, pairM35247a3, pairM35247a4, pairM35247a5, AbstractC8213r.m35247a(enumC7821b2, new c(enumC7830k2, EnumC7831l.ADV_TE)), AbstractC8213r.m35247a(EnumC7821b.APP_TE, new c(enumC7830k2, EnumC7831l.APP_TE)), AbstractC8213r.m35247a(EnumC7821b.CONSIDER_VIEWS, new c(enumC7830k2, EnumC7831l.CONSIDER_VIEWS)), AbstractC8213r.m35247a(EnumC7821b.DEVICE_TOKEN, new c(enumC7830k2, EnumC7831l.DEVICE_TOKEN)), AbstractC8213r.m35247a(EnumC7821b.EXT_INFO, new c(enumC7830k2, EnumC7831l.EXT_INFO)), AbstractC8213r.m35247a(EnumC7821b.INCLUDE_DWELL_DATA, new c(enumC7830k2, EnumC7831l.INCLUDE_DWELL_DATA)), AbstractC8213r.m35247a(EnumC7821b.INCLUDE_VIDEO_DATA, new c(enumC7830k2, EnumC7831l.INCLUDE_VIDEO_DATA)), AbstractC8213r.m35247a(EnumC7821b.INSTALL_REFERRER, new c(enumC7830k2, EnumC7831l.INSTALL_REFERRER)), AbstractC8213r.m35247a(EnumC7821b.INSTALLER_PACKAGE, new c(enumC7830k2, EnumC7831l.INSTALLER_PACKAGE)), AbstractC8213r.m35247a(EnumC7821b.RECEIPT_DATA, new c(enumC7830k2, EnumC7831l.RECEIPT_DATA)), AbstractC8213r.m35247a(EnumC7821b.URL_SCHEMES, new c(enumC7830k2, EnumC7831l.URL_SCHEMES)), AbstractC8213r.m35247a(EnumC7821b.ADD_TO_MESSAGING_CUSTOMER_BASE_FOR_WHATSAPP, new c(enumC7830k2, EnumC7831l.ADD_TO_MESSAGING_CUSTOMER_BASE_FOR_WHATSAPP)), AbstractC8213r.m35247a(EnumC7821b.USER_DATA, new c(enumC7830k, null)));
        Pair pairM35247a6 = AbstractC8213r.m35247a(EnumC7832m.EVENT_TIME, new b(null, EnumC7828i.EVENT_TIME));
        Pair pairM35247a7 = AbstractC8213r.m35247a(EnumC7832m.EVENT_NAME, new b(null, EnumC7828i.EVENT_NAME));
        EnumC7832m enumC7832m = EnumC7832m.VALUE_TO_SUM;
        EnumC7830k enumC7830k3 = EnumC7830k.CUSTOM_DATA;
        f30249c = AbstractC7944L.m34336l(pairM35247a6, pairM35247a7, AbstractC8213r.m35247a(enumC7832m, new b(enumC7830k3, EnumC7828i.VALUE_TO_SUM)), AbstractC8213r.m35247a(EnumC7832m.CONTENT_IDS, new b(enumC7830k3, EnumC7828i.CONTENT_IDS)), AbstractC8213r.m35247a(EnumC7832m.CONTENTS, new b(enumC7830k3, EnumC7828i.CONTENTS)), AbstractC8213r.m35247a(EnumC7832m.CONTENT_TYPE, new b(enumC7830k3, EnumC7828i.CONTENT_TYPE)), AbstractC8213r.m35247a(EnumC7832m.CURRENCY, new b(enumC7830k3, EnumC7828i.CURRENCY)), AbstractC8213r.m35247a(EnumC7832m.DESCRIPTION, new b(enumC7830k3, EnumC7828i.DESCRIPTION)), AbstractC8213r.m35247a(EnumC7832m.LEVEL, new b(enumC7830k3, EnumC7828i.LEVEL)), AbstractC8213r.m35247a(EnumC7832m.MAX_RATING_VALUE, new b(enumC7830k3, EnumC7828i.MAX_RATING_VALUE)), AbstractC8213r.m35247a(EnumC7832m.NUM_ITEMS, new b(enumC7830k3, EnumC7828i.NUM_ITEMS)), AbstractC8213r.m35247a(EnumC7832m.PAYMENT_INFO_AVAILABLE, new b(enumC7830k3, EnumC7828i.PAYMENT_INFO_AVAILABLE)), AbstractC8213r.m35247a(EnumC7832m.REGISTRATION_METHOD, new b(enumC7830k3, EnumC7828i.REGISTRATION_METHOD)), AbstractC8213r.m35247a(EnumC7832m.SEARCH_STRING, new b(enumC7830k3, EnumC7828i.SEARCH_STRING)), AbstractC8213r.m35247a(EnumC7832m.SUCCESS, new b(enumC7830k3, EnumC7828i.SUCCESS)), AbstractC8213r.m35247a(EnumC7832m.ORDER_ID, new b(enumC7830k3, EnumC7828i.ORDER_ID)), AbstractC8213r.m35247a(EnumC7832m.AD_TYPE, new b(enumC7830k3, EnumC7828i.AD_TYPE)));
        f30250d = AbstractC7944L.m34336l(AbstractC8213r.m35247a("fb_mobile_achievement_unlocked", EnumC7829j.UNLOCKED_ACHIEVEMENT), AbstractC8213r.m35247a("fb_mobile_activate_app", EnumC7829j.ACTIVATED_APP), AbstractC8213r.m35247a("fb_mobile_add_payment_info", EnumC7829j.ADDED_PAYMENT_INFO), AbstractC8213r.m35247a("fb_mobile_add_to_cart", EnumC7829j.ADDED_TO_CART), AbstractC8213r.m35247a("fb_mobile_add_to_wishlist", EnumC7829j.ADDED_TO_WISHLIST), AbstractC8213r.m35247a("fb_mobile_complete_registration", EnumC7829j.COMPLETED_REGISTRATION), AbstractC8213r.m35247a("fb_mobile_content_view", EnumC7829j.VIEWED_CONTENT), AbstractC8213r.m35247a("fb_mobile_initiated_checkout", EnumC7829j.INITIATED_CHECKOUT), AbstractC8213r.m35247a("fb_mobile_level_achieved", EnumC7829j.ACHIEVED_LEVEL), AbstractC8213r.m35247a("fb_mobile_purchase", EnumC7829j.PURCHASED), AbstractC8213r.m35247a("fb_mobile_rate", EnumC7829j.RATED), AbstractC8213r.m35247a("fb_mobile_search", EnumC7829j.SEARCHED), AbstractC8213r.m35247a("fb_mobile_spent_credits", EnumC7829j.SPENT_CREDITS), AbstractC8213r.m35247a("fb_mobile_tutorial_completion", EnumC7829j.COMPLETED_TUTORIAL));
    }

    private C7824e() {
    }

    /* JADX INFO: renamed from: b */
    private final List m33972b(Map map, List list) {
        if (list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map2 = (Map) it.next();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(map);
            linkedHashMap.putAll(map2);
            arrayList.add(linkedHashMap);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private final List m33973c(Map map, Object obj) {
        if (obj == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        linkedHashMap.put(EnumC7828i.EVENT_NAME.m34013b(), EnumC7833n.MOBILE_APP_INSTALL.m34024b());
        linkedHashMap.put(EnumC7828i.EVENT_TIME.m34013b(), obj);
        return CollectionsKt.m34519e(linkedHashMap);
    }

    /* JADX INFO: renamed from: f */
    private final EnumC7820a m33974f(Map map, Map map2, Map map3, ArrayList arrayList, Map map4) {
        Object obj = map.get(EnumC7833n.EVENT.m34024b());
        EnumC7820a.a aVar = EnumC7820a.f30218a;
        Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.String");
        EnumC7820a enumC7820aM33961a = aVar.m33961a((String) obj);
        if (enumC7820aM33961a != EnumC7820a.OTHER) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                EnumC7821b enumC7821bM33964a = EnumC7821b.f30224b.m33964a(str);
                if (enumC7821bM33964a != null) {
                    f30247a.m33983g(map2, map3, enumC7821bM33964a, value);
                } else {
                    boolean zM34617b = Intrinsics.m34617b(str, EnumC7830k.CUSTOM_EVENTS.m34017b());
                    boolean z10 = value instanceof String;
                    if (enumC7820aM33961a == EnumC7820a.CUSTOM && zM34617b && z10) {
                        Intrinsics.m34620e(value, "null cannot be cast to non-null type kotlin.String");
                        ArrayList arrayListM33978k = m33978k((String) value);
                        if (arrayListM33978k != null) {
                            arrayList.addAll(arrayListM33978k);
                        }
                    } else if (a.f30251b.m33986a(str) != null) {
                        map4.put(str, value);
                    }
                }
            }
        }
        return enumC7820aM33961a;
    }

    /* JADX INFO: renamed from: h */
    private final void m33975h(Map map, EnumC7821b enumC7821b, Object obj) {
        EnumC7831l enumC7831lM33989a;
        String strM34019b;
        c cVar = (c) f30248b.get(enumC7821b);
        if (cVar == null || (enumC7831lM33989a = cVar.m33989a()) == null || (strM34019b = enumC7831lM33989a.m34019b()) == null) {
            return;
        }
        map.put(strM34019b, obj);
    }

    /* JADX INFO: renamed from: i */
    private final void m33976i(Map map, EnumC7821b enumC7821b, Object obj) {
        EnumC7831l enumC7831lM33989a;
        String strM34019b;
        if (enumC7821b == EnumC7821b.USER_DATA) {
            try {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.String");
                map.putAll(C6124U.m26110o(new JSONObject((String) obj)));
                return;
            } catch (JSONException e10) {
                C6114J.f23131e.m25949c(EnumC4334Z.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", obj, e10);
                return;
            }
        }
        c cVar = (c) f30248b.get(enumC7821b);
        if (cVar == null || (enumC7831lM33989a = cVar.m33989a()) == null || (strM34019b = enumC7831lM33989a.m34019b()) == null) {
            return;
        }
        map.put(strM34019b, obj);
    }

    /* JADX INFO: renamed from: j */
    private final String m33977j(String str) {
        String strM34015b;
        Map map = f30250d;
        if (!map.containsKey(str)) {
            return str;
        }
        EnumC7829j enumC7829j = (EnumC7829j) map.get(str);
        return (enumC7829j == null || (strM34015b = enumC7829j.m34015b()) == null) ? "" : strM34015b;
    }

    /* JADX INFO: renamed from: k */
    public static final ArrayList m33978k(String appEvents) {
        Intrinsics.checkNotNullParameter(appEvents, "appEvents");
        ArrayList<Map> arrayList = new ArrayList();
        try {
            Iterator it = C6124U.m26108n(new JSONArray(appEvents)).iterator();
            while (it.hasNext()) {
                arrayList.add(C6124U.m26110o(new JSONObject((String) it.next())));
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Map map : arrayList) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (String str : map.keySet()) {
                    EnumC7832m enumC7832mM34022a = EnumC7832m.f30343b.m34022a(str);
                    b bVar = (b) f30249c.get(enumC7832mM34022a);
                    if (enumC7832mM34022a != null && bVar != null) {
                        EnumC7830k enumC7830kM33988b = bVar.m33988b();
                        if (enumC7830kM33988b == null) {
                            try {
                                String strM34013b = bVar.m33987a().m34013b();
                                if (enumC7832mM34022a == EnumC7832m.EVENT_NAME && ((String) map.get(str)) != null) {
                                    C7824e c7824e = f30247a;
                                    Object obj = map.get(str);
                                    Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.String");
                                    linkedHashMap2.put(strM34013b, c7824e.m33977j((String) obj));
                                } else if (enumC7832mM34022a == EnumC7832m.EVENT_TIME && ((Integer) map.get(str)) != null) {
                                    Object obj2 = map.get(str);
                                    Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.Any");
                                    Object objM33979l = m33979l(str, obj2);
                                    Intrinsics.m34620e(objM33979l, "null cannot be cast to non-null type kotlin.Any");
                                    linkedHashMap2.put(strM34013b, objM33979l);
                                }
                            } catch (ClassCastException e10) {
                                C6114J.f23131e.m25949c(EnumC4334Z.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents ClassCastException: \n %s ", AbstractC8196a.m35224b(e10));
                            }
                        } else if (enumC7830kM33988b == EnumC7830k.CUSTOM_DATA) {
                            String strM34013b2 = bVar.m33987a().m34013b();
                            Object obj3 = map.get(str);
                            Intrinsics.m34620e(obj3, "null cannot be cast to non-null type kotlin.Any");
                            Object objM33979l2 = m33979l(str, obj3);
                            Intrinsics.m34620e(objM33979l2, "null cannot be cast to non-null type kotlin.Any");
                            linkedHashMap.put(strM34013b2, objM33979l2);
                        }
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    linkedHashMap2.put(EnumC7830k.CUSTOM_DATA.m34017b(), linkedHashMap);
                }
                arrayList2.add(linkedHashMap2);
            }
            return arrayList2;
        } catch (JSONException e11) {
            C6114J.f23131e.m25949c(EnumC4334Z.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", appEvents, e11);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.Map] */
    /* JADX INFO: renamed from: l */
    public static final Object m33979l(String field, Object value) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(value, "value");
        d dVarM33992a = d.f30261a.m33992a(field);
        String str = value instanceof String ? (String) value : null;
        if (dVarM33992a == null || str == null) {
            return value;
        }
        int i10 = e.f30266a[dVarM33992a.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    return StringsKt.toIntOrNull(value.toString());
                }
                throw new C8206k();
            }
            Integer intOrNull = StringsKt.toIntOrNull(str.toString());
            if (intOrNull != null) {
                return Boolean.valueOf(intOrNull.intValue() != 0);
            }
            return null;
        }
        try {
            List<??> listM26108n = C6124U.m26108n(new JSONArray(str));
            ArrayList arrayList = new ArrayList();
            for (?? M26108n : listM26108n) {
                try {
                    try {
                        M26108n = C6124U.m26110o(new JSONObject((String) M26108n));
                    } catch (JSONException unused) {
                    }
                } catch (JSONException unused2) {
                    M26108n = C6124U.m26108n(new JSONArray((String) M26108n));
                }
                arrayList.add(M26108n);
            }
            return arrayList;
        } catch (JSONException e10) {
            C6114J.f23131e.m25949c(EnumC4334Z.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", value, e10);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final List m33980a(EnumC7820a eventType, Map userData, Map appData, Map restOfData, List customEvents, Object obj) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(userData, "userData");
        Intrinsics.checkNotNullParameter(appData, "appData");
        Intrinsics.checkNotNullParameter(restOfData, "restOfData");
        Intrinsics.checkNotNullParameter(customEvents, "customEvents");
        Map mapM33981d = m33981d(userData, appData, restOfData);
        int i10 = e.f30268c[eventType.ordinal()];
        if (i10 == 1) {
            return m33973c(mapM33981d, obj);
        }
        if (i10 != 2) {
            return null;
        }
        return m33972b(mapM33981d, customEvents);
    }

    /* JADX INFO: renamed from: d */
    public final Map m33981d(Map userData, Map appData, Map restOfData) {
        Intrinsics.checkNotNullParameter(userData, "userData");
        Intrinsics.checkNotNullParameter(appData, "appData");
        Intrinsics.checkNotNullParameter(restOfData, "restOfData");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(EnumC7833n.ACTION_SOURCE.m34024b(), EnumC7833n.APP.m34024b());
        linkedHashMap.put(EnumC7830k.USER_DATA.m34017b(), userData);
        linkedHashMap.put(EnumC7830k.APP_DATA.m34017b(), appData);
        linkedHashMap.putAll(restOfData);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: e */
    public final List m33982e(Map parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        EnumC7820a enumC7820aM33974f = m33974f(parameters, linkedHashMap, linkedHashMap2, arrayList, linkedHashMap3);
        if (enumC7820aM33974f == EnumC7820a.OTHER) {
            return null;
        }
        return m33980a(enumC7820aM33974f, linkedHashMap, linkedHashMap2, linkedHashMap3, arrayList, parameters.get(EnumC7833n.INSTALL_EVENT_TIME.m34024b()));
    }

    /* JADX INFO: renamed from: g */
    public final void m33983g(Map userData, Map appData, EnumC7821b field, Object value) {
        EnumC7830k enumC7830kM33990b;
        Intrinsics.checkNotNullParameter(userData, "userData");
        Intrinsics.checkNotNullParameter(appData, "appData");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(value, "value");
        c cVar = (c) f30248b.get(field);
        if (cVar == null || (enumC7830kM33990b = cVar.m33990b()) == null) {
            return;
        }
        int i10 = e.f30267b[enumC7830kM33990b.ordinal()];
        if (i10 == 1) {
            m33975h(appData, field, value);
        } else {
            if (i10 != 2) {
                return;
            }
            m33976i(userData, field, value);
        }
    }
}
