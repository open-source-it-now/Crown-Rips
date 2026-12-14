package p553t1;

import android.os.Bundle;
import com.appsflyer.AdRevenueScheme;
import com.facebook.C4322M;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.AbstractC7953V;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import p366e3.C6105A;
import p366e3.C6153w;
import p430j3.C7754a;
import p462l8.AbstractC8202g;

/* JADX INFO: renamed from: t1.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9028e {

    /* JADX INFO: renamed from: b */
    private static boolean f33860b;

    /* JADX INFO: renamed from: d */
    private static HashSet f33862d;

    /* JADX INFO: renamed from: a */
    public static final C9028e f33859a = new C9028e();

    /* JADX INFO: renamed from: c */
    private static final Lazy f33861c = AbstractC8202g.m35228a(a.f33863a);

    /* JADX INFO: renamed from: t1.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final a f33863a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashSet invoke() {
            return AbstractC7953V.m34365f("_currency", "_valueToSum", "fb_availability", "fb_body_style", "fb_checkin_date", "fb_checkout_date", "fb_city", "fb_condition_of_vehicle", "fb_content_ids", "fb_content_type", "fb_contents", "fb_country", "fb_currency", "fb_delivery_category", "fb_departing_arrival_date", "fb_departing_departure_date", "fb_destination_airport", "fb_destination_ids", "fb_dma_code", "fb_drivetrain", "fb_exterior_color", "fb_fuel_type", "fb_hotel_score", "fb_interior_color", "fb_lease_end_date", "fb_lease_start_date", "fb_listing_type", "fb_make", "fb_mileage.unit", "fb_mileage.value", "fb_model", "fb_neighborhood", "fb_num_adults", "fb_num_children", "fb_num_infants", "fb_num_items", "fb_order_id", "fb_origin_airport", "fb_postal_code", "fb_predicted_ltv", "fb_preferred_baths_range", "fb_preferred_beds_range", "fb_preferred_neighborhoods", "fb_preferred_num_stops", "fb_preferred_price_range", "fb_preferred_star_ratings", "fb_price", "fb_property_type", "fb_region", "fb_returning_arrival_date", "fb_returning_departure_date", "fb_state_of_vehicle", "fb_suggested_destinations", "fb_suggested_home_listings", "fb_suggested_hotels", "fb_suggested_jobs", "fb_suggested_local_service_businesses", "fb_suggested_location_based_items", "fb_suggested_vehicles", "fb_transmission", "fb_travel_class", "fb_travel_end", "fb_travel_start", "fb_trim", "fb_user_bucket", "fb_value", "fb_vin", "fb_year", "lead_event_source", "predicted_ltv", "product_catalog_id", "app_user_id", "appVersion", "_eventName", "_eventName_md5", "_implicitlyLogged", "_inBackground", "_isTimedEvent", "_logTime", "_session_id", "_ui", "_valueToUpdate", "_is_fb_codeless", "_is_suggested_event", "_fb_pixel_referral_id", "fb_pixel_id", "trace_id", "subscription_id", "event_id", "_restrictedParams", "_onDeviceParams", "purchase_valid_result_type", "core_lib_included", "login_lib_included", "share_lib_included", "place_lib_included", "messenger_lib_included", "applinks_lib_included", "marketing_lib_included", "_codeless_action", "sdk_initialized", "billing_client_lib_included", "billing_service_lib_included", "user_data_keys", "device_push_token", "fb_mobile_pckg_fp", "fb_mobile_app_cert_hash", "aggregate_id", "anonymous_id", "campaign_ids", "add_to_messaging_customer_base_for_whatsapp", "fb_post_attachment", "receipt_data", AdRevenueScheme.AD_TYPE, "fb_content", "fb_content_id", "fb_description", "fb_level", "fb_max_rating_value", "fb_payment_info_available", "fb_registration_method", "fb_success", "pm", "_audiencePropertyIds", "cs_maca");
        }
    }

    private C9028e() {
    }

    /* JADX INFO: renamed from: a */
    private final HashSet m38691a(JSONArray jSONArray) {
        if (!C7754a.m33777c(this) && jSONArray != null) {
            try {
                if (jSONArray.length() != 0) {
                    HashSet hashSet = new HashSet();
                    int length = jSONArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        String string = jSONArray.getString(i10);
                        Intrinsics.checkNotNullExpressionValue(string, "jsonArray.getString(i)");
                        hashSet.add(string);
                    }
                    return hashSet;
                }
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final void m38692b() {
        if (C7754a.m33777c(C9028e.class)) {
            return;
        }
        try {
            f33860b = true;
            f33859a.m38694e();
        } catch (Throwable th) {
            C7754a.m33776b(th, C9028e.class);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m38693d() {
        if (C7754a.m33777c(C9028e.class)) {
            return false;
        }
        try {
            return f33860b;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9028e.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m38694e() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C6153w c6153wM25914v = C6105A.m25914v(C4322M.m19015n(), false);
            if (c6153wM25914v == null) {
                return;
            }
            HashSet hashSetM38691a = m38691a(c6153wM25914v.m26351o());
            if (hashSetM38691a == null) {
                hashSetM38691a = m38696c();
            }
            f33862d = hashSetM38691a;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m38695f(Bundle bundle) {
        if (C7754a.m33777c(C9028e.class)) {
            return;
        }
        try {
            if (f33860b && bundle != null && !bundle.isEmpty() && f33862d != null) {
                ArrayList<String> arrayList = new ArrayList();
                Set<String> setKeySet = bundle.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "parameters.keySet()");
                for (String param : setKeySet) {
                    HashSet hashSet = f33862d;
                    Intrinsics.m34619d(hashSet);
                    if (!hashSet.contains(param)) {
                        Intrinsics.checkNotNullExpressionValue(param, "param");
                        arrayList.add(param);
                    }
                }
                boolean z10 = false;
                for (String str : arrayList) {
                    if (bundle.containsKey(str)) {
                        bundle.remove(str);
                        z10 = true;
                    }
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cd", z10);
                bundle.putString("pm_metadata", jSONObject.toString());
                bundle.putString("pm", "1");
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9028e.class);
        }
    }

    /* JADX INFO: renamed from: c */
    public final HashSet m38696c() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            return (HashSet) f33861c.getValue();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m38697g(Bundle bundle) {
        if (C7754a.m33777c(this) || bundle == null) {
            return false;
        }
        try {
            return bundle.containsKey("pm") && Intrinsics.m34617b(bundle.get("pm"), "1");
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }
}
