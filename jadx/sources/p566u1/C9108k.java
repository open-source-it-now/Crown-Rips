package p566u1;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.facebook.C4322M;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Currency;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6105A;
import p366e3.C6149s;
import p366e3.C6152v;
import p366e3.C6153w;
import p415i1.C6797P;
import p415i1.C6798Q;
import p415i1.C6821p;
import p415i1.EnumC6799S;
import p542s1.C8907a;
import p542s1.C8922p;
import p542s1.C8923q;
import p542s1.C8925s;
import p542s1.C8927u;

/* JADX INFO: renamed from: u1.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9108k {

    /* JADX INFO: renamed from: a */
    public static final C9108k f34246a = new C9108k();

    /* JADX INFO: renamed from: b */
    private static final String f34247b = C9108k.class.getCanonicalName();

    /* JADX INFO: renamed from: c */
    private static final C6797P f34248c = new C6797P(C4322M.m19014m());

    /* JADX INFO: renamed from: u1.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private BigDecimal f34249a;

        /* JADX INFO: renamed from: b */
        private Currency f34250b;

        /* JADX INFO: renamed from: c */
        private Bundle f34251c;

        /* JADX INFO: renamed from: d */
        private C6798Q f34252d;

        public a(BigDecimal purchaseAmount, Currency currency, Bundle param, C6798Q operationalData) {
            Intrinsics.checkNotNullParameter(purchaseAmount, "purchaseAmount");
            Intrinsics.checkNotNullParameter(currency, "currency");
            Intrinsics.checkNotNullParameter(param, "param");
            Intrinsics.checkNotNullParameter(operationalData, "operationalData");
            this.f34249a = purchaseAmount;
            this.f34250b = currency;
            this.f34251c = param;
            this.f34252d = operationalData;
        }

        /* JADX INFO: renamed from: a */
        public final Currency m39187a() {
            return this.f34250b;
        }

        /* JADX INFO: renamed from: b */
        public final C6798Q m39188b() {
            return this.f34252d;
        }

        /* JADX INFO: renamed from: c */
        public final Bundle m39189c() {
            return this.f34251c;
        }

        /* JADX INFO: renamed from: d */
        public final BigDecimal m39190d() {
            return this.f34249a;
        }
    }

    private C9108k() {
    }

    /* JADX INFO: renamed from: a */
    public static final synchronized Bundle m39176a(List purchaseLoggingParametersList) {
        a aVar;
        Intrinsics.checkNotNullParameter(purchaseLoggingParametersList, "purchaseLoggingParametersList");
        aVar = (a) purchaseLoggingParametersList.get(0);
        return C8925s.m38185f(CollectionsKt.m34519e(new C8907a("fb_mobile_purchase", aVar.m39190d().doubleValue(), aVar.m39187a())), System.currentTimeMillis(), true, CollectionsKt.m34519e(new Pair(aVar.m39189c(), aVar.m39188b())));
    }

    /* JADX INFO: renamed from: b */
    private final List m39177b(String str, String str2, Map map, C8927u.a aVar) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject(str2);
            Bundle bundle = new Bundle(1);
            C6798Q c6798q = new C6798Q();
            if (aVar != null) {
                C6798Q.f26981b.m29738a(EnumC6799S.IAPParameters, "fb_iap_sdk_supported_library_versions", aVar.m38201b(), bundle, c6798q);
            }
            C6798Q.a aVar2 = C6798Q.f26981b;
            EnumC6799S enumC6799S = EnumC6799S.IAPParameters;
            String string = jSONObject.getString("productId");
            Intrinsics.checkNotNullExpressionValue(string, "purchaseJSON.getString(C…stants.GP_IAP_PRODUCT_ID)");
            aVar2.m29738a(enumC6799S, "fb_iap_product_id", string, bundle, c6798q);
            String string2 = jSONObject.getString("productId");
            Intrinsics.checkNotNullExpressionValue(string2, "purchaseJSON.getString(C…stants.GP_IAP_PRODUCT_ID)");
            aVar2.m29738a(enumC6799S, "fb_content_id", string2, bundle, c6798q);
            aVar2.m29738a(enumC6799S, "android_dynamic_ads_content_id", "client_implicit", bundle, c6798q);
            String string3 = jSONObject.getString("purchaseTime");
            Intrinsics.checkNotNullExpressionValue(string3, "purchaseJSON.getString(C…nts.GP_IAP_PURCHASE_TIME)");
            aVar2.m29738a(enumC6799S, "fb_iap_purchase_time", string3, bundle, c6798q);
            String string4 = jSONObject.getString("purchaseToken");
            Intrinsics.checkNotNullExpressionValue(string4, "purchaseJSON.getString(C…ts.GP_IAP_PURCHASE_TOKEN)");
            aVar2.m29738a(enumC6799S, "fb_iap_purchase_token", string4, bundle, c6798q);
            String strOptString = jSONObject.optString("packageName");
            Intrinsics.checkNotNullExpressionValue(strOptString, "purchaseJSON.optString(C…ants.GP_IAP_PACKAGE_NAME)");
            aVar2.m29738a(enumC6799S, "fb_iap_package_name", strOptString, bundle, c6798q);
            String strOptString2 = jSONObject2.optString("title");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "skuDetailsJSON.optString(Constants.GP_IAP_TITLE)");
            aVar2.m29738a(enumC6799S, "fb_iap_product_title", strOptString2, bundle, c6798q);
            String strOptString3 = jSONObject2.optString("description");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "skuDetailsJSON.optString…tants.GP_IAP_DESCRIPTION)");
            aVar2.m29738a(enumC6799S, "fb_iap_product_description", strOptString3, bundle, c6798q);
            String type = jSONObject2.optString("type");
            Intrinsics.checkNotNullExpressionValue(type, "type");
            aVar2.m29738a(enumC6799S, "fb_iap_product_type", type, bundle, c6798q);
            String strM38184e = C8925s.m38184e();
            if (strM38184e != null) {
                aVar2.m29738a(enumC6799S, "fb_iap_client_library_version", strM38184e, bundle, c6798q);
            }
            for (Map.Entry entry : map.entrySet()) {
                C6798Q.f26981b.m29738a(EnumC6799S.IAPParameters, (String) entry.getKey(), (String) entry.getValue(), bundle, c6798q);
            }
            if (jSONObject2.has("price_amount_micros")) {
                return CollectionsKt.m34533s(m39179d(type, bundle, c6798q, jSONObject, jSONObject2));
            }
            if (jSONObject2.has("subscriptionOfferDetails") || jSONObject2.has("oneTimePurchaseOfferDetails")) {
                return m39180e(type, bundle, c6798q, jSONObject2);
            }
            return null;
        } catch (JSONException e10) {
            Log.e(f34247b, "Error parsing in-app purchase/subscription data.", e10);
            return null;
        } catch (Exception e11) {
            Log.e(f34247b, "Failed to get purchase logging parameters,", e11);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private final List m39178c(String str, String str2, C8927u.a aVar) {
        return m39177b(str, str2, new HashMap(), aVar);
    }

    /* JADX INFO: renamed from: d */
    private final a m39179d(String str, Bundle bundle, C6798Q c6798q, JSONObject jSONObject, JSONObject jSONObject2) {
        Bundle bundle2;
        C6798Q c6798q2;
        if (Intrinsics.m34617b(str, C8927u.b.SUBS.m38203b())) {
            C6798Q.a aVar = C6798Q.f26981b;
            EnumC6799S enumC6799S = EnumC6799S.IAPParameters;
            String string = Boolean.toString(jSONObject.optBoolean("autoRenewing", false));
            Intrinsics.checkNotNullExpressionValue(string, "toString(\n              …      )\n                )");
            bundle2 = bundle;
            c6798q2 = c6798q;
            aVar.m29738a(enumC6799S, "fb_iap_subs_auto_renewing", string, bundle2, c6798q2);
            String strOptString = jSONObject2.optString("subscriptionPeriod");
            Intrinsics.checkNotNullExpressionValue(strOptString, "skuDetailsJSON.optString…_IAP_SUBSCRIPTION_PERIOD)");
            aVar.m29738a(enumC6799S, "fb_iap_subs_period", strOptString, bundle2, c6798q2);
            String strOptString2 = jSONObject2.optString("freeTrialPeriod");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "skuDetailsJSON.optString…GP_IAP_FREE_TRIAL_PERIOD)");
            aVar.m29738a(enumC6799S, "fb_free_trial_period", strOptString2, bundle2, c6798q2);
            String introductoryPriceCycles = jSONObject2.optString("introductoryPriceCycles");
            Intrinsics.checkNotNullExpressionValue(introductoryPriceCycles, "introductoryPriceCycles");
            if (introductoryPriceCycles.length() > 0) {
                aVar.m29738a(enumC6799S, "fb_intro_price_cycles", introductoryPriceCycles, bundle2, c6798q2);
            }
            String introductoryPricePeriod = jSONObject2.optString("introductoryPricePeriod");
            Intrinsics.checkNotNullExpressionValue(introductoryPricePeriod, "introductoryPricePeriod");
            if (introductoryPricePeriod.length() > 0) {
                aVar.m29738a(enumC6799S, "fb_intro_period", introductoryPricePeriod, bundle2, c6798q2);
            }
            String introductoryPriceAmountMicros = jSONObject2.optString("introductoryPriceAmountMicros");
            Intrinsics.checkNotNullExpressionValue(introductoryPriceAmountMicros, "introductoryPriceAmountMicros");
            if (introductoryPriceAmountMicros.length() > 0) {
                aVar.m29738a(enumC6799S, "fb_intro_price_amount_micros", introductoryPriceAmountMicros, bundle2, c6798q2);
            }
        } else {
            bundle2 = bundle;
            c6798q2 = c6798q;
        }
        BigDecimal bigDecimal = new BigDecimal(jSONObject2.getLong("price_amount_micros") / 1000000.0d);
        Currency currency = Currency.getInstance(jSONObject2.getString("price_currency_code"));
        Intrinsics.checkNotNullExpressionValue(currency, "getInstance(skuDetailsJS…RICE_CURRENCY_CODE_V2V4))");
        return new a(bigDecimal, currency, bundle2, c6798q2);
    }

    /* JADX INFO: renamed from: e */
    private final List m39180e(String str, Bundle bundle, C6798Q c6798q, JSONObject jSONObject) throws JSONException {
        if (!Intrinsics.m34617b(str, C8927u.b.SUBS.m38203b())) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("oneTimePurchaseOfferDetails");
            if (jSONObject2 == null) {
                return null;
            }
            BigDecimal bigDecimal = new BigDecimal(jSONObject2.getLong("priceAmountMicros") / 1000000.0d);
            Currency currency = Currency.getInstance(jSONObject2.getString("priceCurrencyCode"));
            Intrinsics.checkNotNullExpressionValue(currency, "getInstance(oneTimePurch…RICE_CURRENCY_CODE_V5V7))");
            return CollectionsKt.m34533s(new a(bigDecimal, currency, bundle, c6798q));
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONArray("subscriptionOfferDetails");
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObject3 = jSONObject.getJSONArray("subscriptionOfferDetails").getJSONObject(i10);
            if (jSONObject3 == null) {
                return null;
            }
            Bundle bundle2 = new Bundle(bundle);
            C6798Q c6798qM29735c = c6798q.m29735c();
            String basePlanId = jSONObject3.getString("basePlanId");
            C6798Q.a aVar = C6798Q.f26981b;
            EnumC6799S enumC6799S = EnumC6799S.IAPParameters;
            Intrinsics.checkNotNullExpressionValue(basePlanId, "basePlanId");
            aVar.m29738a(enumC6799S, "fb_iap_base_plan", basePlanId, bundle2, c6798qM29735c);
            JSONArray jSONArray2 = jSONObject3.getJSONArray("pricingPhases");
            JSONObject jSONObject4 = jSONArray2.getJSONObject(jSONArray2.length() - 1);
            if (jSONObject4 == null) {
                return null;
            }
            String strOptString = jSONObject4.optString("billingPeriod");
            Intrinsics.checkNotNullExpressionValue(strOptString, "subscriptionJSON.optStri…IOD\n                    )");
            aVar.m29738a(enumC6799S, "fb_iap_subs_period", strOptString, bundle2, c6798qM29735c);
            if (!jSONObject4.has("recurrenceMode") || jSONObject4.getInt("recurrenceMode") == 3) {
                aVar.m29738a(enumC6799S, "fb_iap_subs_auto_renewing", "false", bundle2, c6798qM29735c);
            } else {
                aVar.m29738a(enumC6799S, "fb_iap_subs_auto_renewing", "true", bundle2, c6798qM29735c);
            }
            BigDecimal bigDecimal2 = new BigDecimal(jSONObject4.getLong("priceAmountMicros") / 1000000.0d);
            Currency currency2 = Currency.getInstance(jSONObject4.getString("priceCurrencyCode"));
            Intrinsics.checkNotNullExpressionValue(currency2, "getInstance(subscription…RICE_CURRENCY_CODE_V5V7))");
            arrayList.add(new a(bigDecimal2, currency2, bundle2, c6798qM29735c));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static final synchronized Bundle m39181f(List purchaseLoggingParametersList, String eventName) {
        ArrayList arrayList;
        long jCurrentTimeMillis;
        ArrayList arrayList2;
        try {
            Intrinsics.checkNotNullParameter(purchaseLoggingParametersList, "purchaseLoggingParametersList");
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            arrayList = new ArrayList();
            Iterator it = purchaseLoggingParametersList.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                arrayList.add(new C8907a(eventName, aVar.m39190d().doubleValue(), aVar.m39187a()));
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            arrayList2 = new ArrayList(CollectionsKt.m34538x(purchaseLoggingParametersList, 10));
            Iterator it2 = purchaseLoggingParametersList.iterator();
            while (it2.hasNext()) {
                a aVar2 = (a) it2.next();
                arrayList2.add(new Pair(aVar2.m39189c(), aVar2.m39188b()));
            }
        } catch (Throwable th) {
            throw th;
        }
        return C8925s.m38185f(arrayList, jCurrentTimeMillis, true, arrayList2);
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m39182g() {
        C6153w c6153wM25899f = C6105A.m25899f(C4322M.m19015n());
        return c6153wM25899f != null && C4322M.m19018q() && c6153wM25899f.m26346j();
    }

    /* JADX INFO: renamed from: h */
    public static final void m39183h() {
        Context contextM19014m = C4322M.m19014m();
        String strM19015n = C4322M.m19015n();
        if (C4322M.m19018q()) {
            if (contextM19014m instanceof Application) {
                C6821p.f27062b.m29835a((Application) contextM19014m, strM19015n);
            } else {
                Log.w(f34247b, "Automatic logging of basic events will not happen, because FacebookSdk.getApplicationContext() returns object that is not instance of android.app.Application. Make sure you call FacebookSdk.sdkInitialize() from Application class and pass application context.");
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m39184i(String str, long j10) {
        Context contextM19014m = C4322M.m19014m();
        C6153w c6153wM25914v = C6105A.m25914v(C4322M.m19015n(), false);
        if (c6153wM25914v == null || !c6153wM25914v.m26337a() || j10 <= 0) {
            return;
        }
        C6797P c6797p = new C6797P(contextM19014m);
        Bundle bundle = new Bundle(1);
        bundle.putCharSequence("fb_aa_time_spent_view_name", str);
        c6797p.m29719c("fb_aa_time_spent_on_view", j10, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b8  */
    /* JADX INFO: renamed from: j */
    public static final void m39185j(String purchase, String skuDetails, boolean z10, C8927u.a aVar, boolean z11) {
        List listM39178c;
        String str;
        String str2;
        Bundle bundleM39176a;
        Intrinsics.checkNotNullParameter(purchase, "purchase");
        Intrinsics.checkNotNullParameter(skuDetails, "skuDetails");
        if (!m39182g() || (listM39178c = f34246a.m39178c(purchase, skuDetails, aVar)) == null || listM39178c.isEmpty()) {
            return;
        }
        if (!z10 || !C6152v.m26323d("app_events_if_auto_log_subs", C4322M.m19015n(), false)) {
            if (z11) {
                str2 = "fb_mobile_purchase_restored";
            } else {
                str = "fb_mobile_purchase";
            }
            if (!z10 && C6149s.m26313g(C6149s.b.AndroidManualImplicitSubsDedupe)) {
                bundleM39176a = m39181f(listM39178c, str);
            } else if (z10 && C6149s.m26313g(C6149s.b.AndroidManualImplicitPurchaseDedupe)) {
                bundleM39176a = m39176a(listM39178c);
            } else {
                bundleM39176a = null;
            }
            C8922p.f33426a.m38147a(bundleM39176a, ((a) listM39178c.get(0)).m39189c(), ((a) listM39178c.get(0)).m39188b());
            if (Intrinsics.m34617b(str, "fb_mobile_purchase")) {
                f34248c.m29726j(((a) listM39178c.get(0)).m39190d(), ((a) listM39178c.get(0)).m39187a(), ((a) listM39178c.get(0)).m39189c(), ((a) listM39178c.get(0)).m39188b());
            } else {
                f34248c.m29725i(str, ((a) listM39178c.get(0)).m39190d(), ((a) listM39178c.get(0)).m39187a(), ((a) listM39178c.get(0)).m39189c(), ((a) listM39178c.get(0)).m39188b());
            }
        }
        if (z11) {
            str2 = "SubscriptionRestore";
        } else {
            str2 = C8923q.f33431a.m38171m(skuDetails) ? "StartTrial" : "Subscribe";
        }
        str = str2;
        if (!z10) {
            if (z10) {
                bundleM39176a = null;
            } else {
                bundleM39176a = null;
            }
        } else if (z10) {
            bundleM39176a = null;
        } else {
            bundleM39176a = null;
        }
        C8922p.f33426a.m38147a(bundleM39176a, ((a) listM39178c.get(0)).m39189c(), ((a) listM39178c.get(0)).m39188b());
        if (Intrinsics.m34617b(str, "fb_mobile_purchase")) {
            f34248c.m29725i(str, ((a) listM39178c.get(0)).m39190d(), ((a) listM39178c.get(0)).m39187a(), ((a) listM39178c.get(0)).m39189c(), ((a) listM39178c.get(0)).m39188b());
        } else {
            f34248c.m29726j(((a) listM39178c.get(0)).m39190d(), ((a) listM39178c.get(0)).m39187a(), ((a) listM39178c.get(0)).m39189c(), ((a) listM39178c.get(0)).m39188b());
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m39186k(String str, String str2, boolean z10, C8927u.a aVar, boolean z11, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        m39185j(str, str2, z10, aVar, z11);
    }
}
