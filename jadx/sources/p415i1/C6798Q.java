package p415i1;

import android.os.Bundle;
import com.facebook.C5106z;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7953V;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: i1.Q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6798Q {

    /* JADX INFO: renamed from: b */
    public static final a f26981b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final Set f26982c;

    /* JADX INFO: renamed from: d */
    private static final Set f26983d;

    /* JADX INFO: renamed from: e */
    private static final Map f26984e;

    /* JADX INFO: renamed from: a */
    private final Map f26985a = new LinkedHashMap();

    /* JADX INFO: renamed from: i1.Q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: i1.Q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public /* synthetic */ class C9612a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f26986a;

            static {
                int[] iArr = new int[EnumC6800T.values().length];
                try {
                    iArr[EnumC6800T.CustomData.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC6800T.OperationalData.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC6800T.CustomAndOperationalData.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f26986a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m29738a(EnumC6799S typeOfParameter, String key, String value, Bundle customEventsParams, C6798Q operationalData) {
            Intrinsics.checkNotNullParameter(typeOfParameter, "typeOfParameter");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(customEventsParams, "customEventsParams");
            Intrinsics.checkNotNullParameter(operationalData, "operationalData");
            int i10 = C9612a.f26986a[m29741d(typeOfParameter, key).ordinal()];
            if (i10 == 1) {
                customEventsParams.putCharSequence(key, value);
                return;
            }
            if (i10 == 2) {
                operationalData.m29734b(typeOfParameter, key, value);
            } else {
                if (i10 != 3) {
                    return;
                }
                operationalData.m29734b(typeOfParameter, key, value);
                customEventsParams.putCharSequence(key, value);
            }
        }

        /* JADX INFO: renamed from: b */
        public final Pair m29739b(EnumC6799S typeOfParameter, String key, String value, Bundle bundle, C6798Q c6798q) {
            Intrinsics.checkNotNullParameter(typeOfParameter, "typeOfParameter");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            int i10 = C9612a.f26986a[m29741d(typeOfParameter, key).ordinal()];
            if (i10 == 1) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putCharSequence(key, value);
            } else if (i10 == 2) {
                if (c6798q == null) {
                    c6798q = new C6798Q();
                }
                c6798q.m29734b(typeOfParameter, key, value);
            } else if (i10 == 3) {
                if (c6798q == null) {
                    c6798q = new C6798Q();
                }
                if (bundle == null) {
                    bundle = new Bundle();
                }
                c6798q.m29734b(typeOfParameter, key, value);
                bundle.putCharSequence(key, value);
            }
            return new Pair(bundle, c6798q);
        }

        /* JADX INFO: renamed from: c */
        public final Object m29740c(EnumC6799S typeOfParameter, String key, Bundle bundle, C6798Q c6798q) {
            Intrinsics.checkNotNullParameter(typeOfParameter, "typeOfParameter");
            Intrinsics.checkNotNullParameter(key, "key");
            Object objM29736d = c6798q != null ? c6798q.m29736d(typeOfParameter, key) : null;
            return objM29736d == null ? bundle != null ? bundle.getCharSequence(key) : null : objM29736d;
        }

        /* JADX INFO: renamed from: d */
        public final EnumC6800T m29741d(EnumC6799S typeOfParameter, String parameter) {
            Intrinsics.checkNotNullParameter(typeOfParameter, "typeOfParameter");
            Intrinsics.checkNotNullParameter(parameter, "parameter");
            Pair pair = (Pair) C6798Q.f26984e.get(typeOfParameter);
            Set set = pair != null ? (Set) pair.m34239c() : null;
            Pair pair2 = (Pair) C6798Q.f26984e.get(typeOfParameter);
            Set set2 = pair2 != null ? (Set) pair2.m34240d() : null;
            if (set == null || !set.contains(parameter)) {
                return (set2 == null || !set2.contains(parameter)) ? EnumC6800T.CustomData : EnumC6800T.CustomAndOperationalData;
            }
            return EnumC6800T.OperationalData;
        }

        private a() {
        }
    }

    static {
        Set setJ = AbstractC7953V.m34369j("fb_iap_package_name", "fb_iap_subs_auto_renewing", "fb_free_trial_period", "fb_intro_price_amount_micros", "fb_intro_price_cycles", "fb_iap_base_plan", "is_implicit_purchase_logging_enabled", "fb_iap_sdk_supported_library_versions", "is_autolog_app_events_enabled", "fb_iap_client_library_version", "fb_iap_subs_period", "fb_iap_purchase_token", "fb_iap_non_deduped_event_time", "fb_iap_actual_dedup_result", "fb_iap_actual_dedup_key_used", "fb_iap_test_dedup_result", "fb_iap_test_dedup_key_used");
        f26982c = setJ;
        Set setJ2 = AbstractC7953V.m34369j("fb_iap_product_id", "fb_iap_product_type", "fb_iap_purchase_time");
        f26983d = setJ2;
        f26984e = AbstractC7944L.m34330f(AbstractC8213r.m35247a(EnumC6799S.IAPParameters, new Pair(setJ, setJ2)));
    }

    /* JADX INFO: renamed from: b */
    public final void m29734b(EnumC6799S type, String key, Object value) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            C6810e.f27028f.m29789a(key);
            if (!(value instanceof String) && !(value instanceof Number)) {
                C8014J c8014j = C8014J.f30729a;
                String str = String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{value, key}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                throw new C5106z(str);
            }
            if (!this.f26985a.containsKey(type)) {
                this.f26985a.put(type, new LinkedHashMap());
            }
            Map map = (Map) this.f26985a.get(type);
            if (map != null) {
                map.put(key, value);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final C6798Q m29735c() {
        C6798Q c6798q = new C6798Q();
        for (EnumC6799S enumC6799S : this.f26985a.keySet()) {
            Map map = (Map) this.f26985a.get(enumC6799S);
            if (map != null) {
                for (String str : map.keySet()) {
                    Object obj = map.get(str);
                    if (obj != null) {
                        c6798q.m29734b(enumC6799S, str, obj);
                    }
                }
            }
        }
        return c6798q;
    }

    /* JADX INFO: renamed from: d */
    public final Object m29736d(EnumC6799S type, String key) {
        Map map;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.f26985a.containsKey(type) && (map = (Map) this.f26985a.get(type)) != null) {
            return map.get(key);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final JSONObject m29737e() {
        JSONObject jSONObject;
        try {
            Map map = this.f26985a;
            LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7944L.m34329e(map.size()));
            for (Object obj : map.entrySet()) {
                linkedHashMap.put(((EnumC6799S) ((Map.Entry) obj).getKey()).m29743b(), ((Map.Entry) obj).getValue());
            }
            jSONObject = new JSONObject(AbstractC7944L.m34344t(linkedHashMap));
        } catch (Exception unused) {
            jSONObject = null;
        }
        return jSONObject == null ? new JSONObject() : jSONObject;
    }
}
