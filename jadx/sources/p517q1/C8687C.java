package p517q1;

import android.adservices.common.AdData;
import android.adservices.common.AdSelectionSignals;
import android.adservices.common.AdTechIdentifier;
import android.adservices.customaudience.CustomAudience;
import android.adservices.customaudience.CustomAudienceManager;
import android.adservices.customaudience.JoinCustomAudienceRequest;
import android.adservices.customaudience.TrustedBiddingData;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.p325os.OutcomeReceiver;
import android.util.Log;
import com.facebook.C4322M;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import p096I.AbstractC0907l;
import p415i1.C6810e;
import p430j3.C7754a;
import p490o1.C8396a;

/* JADX INFO: renamed from: q1.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8687C {

    /* JADX INFO: renamed from: a */
    public static final C8687C f32681a = new C8687C();

    /* JADX INFO: renamed from: b */
    private static final String f32682b = "Fledge: " + C8687C.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    private static boolean f32683c;

    /* JADX INFO: renamed from: d */
    private static boolean f32684d;

    /* JADX INFO: renamed from: e */
    private static CustomAudienceManager f32685e;

    /* JADX INFO: renamed from: f */
    private static C8396a f32686f;

    /* JADX INFO: renamed from: g */
    private static String f32687g;

    /* JADX INFO: renamed from: q1.C$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements OutcomeReceiver {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception error) {
            Intrinsics.checkNotNullParameter(error, "error");
            Log.e(C8687C.m37378b(), error.toString());
            C8396a c8396aM37377a = C8687C.m37377a();
            if (c8396aM37377a == null) {
                Intrinsics.m34635t("gpsDebugLogger");
                c8396aM37377a = null;
            }
            Bundle bundle = new Bundle();
            bundle.putString("gps_pa_failed_reason", error.toString());
            Unit unit = Unit.f30640a;
            c8396aM37377a.m36270b("gps_pa_failed", bundle);
        }

        public void onResult(Object result) {
            Intrinsics.checkNotNullParameter(result, "result");
            Log.i(C8687C.m37378b(), "Successfully joined custom audience");
            C8396a c8396aM37377a = C8687C.m37377a();
            if (c8396aM37377a == null) {
                Intrinsics.m34635t("gpsDebugLogger");
                c8396aM37377a = null;
            }
            c8396aM37377a.m36270b("gps_pa_succeed", null);
        }
    }

    private C8687C() {
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C8396a m37377a() {
        if (C7754a.m33777c(C8687C.class)) {
            return null;
        }
        try {
            return f32686f;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8687C.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ String m37378b() {
        if (C7754a.m33777c(C8687C.class)) {
            return null;
        }
        try {
            return f32682b;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8687C.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m37379c() {
        String string;
        if (C7754a.m33777c(C8687C.class)) {
            return;
        }
        try {
            f32684d = true;
            Context contextM19014m = C4322M.m19014m();
            f32686f = new C8396a(contextM19014m);
            f32687g = "https://www." + C4322M.m19023v() + "/privacy_sandbox/pa/logic";
            C8396a c8396a = null;
            try {
                try {
                    CustomAudienceManager customAudienceManager = CustomAudienceManager.get(contextM19014m);
                    f32685e = customAudienceManager;
                    if (customAudienceManager != null) {
                        f32683c = true;
                    }
                    string = null;
                } catch (Exception e10) {
                    string = e10.toString();
                    Log.w(f32682b, "Failed to get CustomAudienceManager: " + e10);
                }
            } catch (Error e11) {
                string = e11.toString();
                Log.w(f32682b, "Failed to get CustomAudienceManager: " + e11);
            }
            if (f32683c) {
                return;
            }
            C8396a c8396a2 = f32686f;
            if (c8396a2 == null) {
                Intrinsics.m34635t("gpsDebugLogger");
            } else {
                c8396a = c8396a2;
            }
            Bundle bundle = new Bundle();
            bundle.putString("gps_pa_failed_reason", string);
            Unit unit = Unit.f30640a;
            c8396a.m36270b("gps_pa_failed", bundle);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8687C.class);
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m37380f(String str, String str2) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            String strM37381g = m37381g(str, str2);
            if (strM37381g == null) {
                return;
            }
            C8396a c8396a = null;
            try {
                OutcomeReceiver outcomeReceiverM3460a = AbstractC0907l.m3460a(new a());
                AbstractC8704q.m37401a();
                AdData.Builder builderM37397a = AbstractC8700m.m37397a();
                StringBuilder sb2 = new StringBuilder();
                String str3 = f32687g;
                if (str3 == null) {
                    Intrinsics.m34635t("baseUri");
                    str3 = null;
                }
                sb2.append(str3);
                sb2.append("/ad");
                Uri uri = Uri.parse(sb2.toString());
                Intrinsics.m34618c(uri, "Uri.parse(this)");
                AdData adDataBuild = builderM37397a.setRenderUri(uri).setMetadata("{'isRealAd': false}").build();
                Intrinsics.checkNotNullExpressionValue(adDataBuild, "Builder()\n              …\n                .build()");
                AbstractC8705r.m37402a();
                TrustedBiddingData.Builder builderM37398a = AbstractC8701n.m37398a();
                StringBuilder sb3 = new StringBuilder();
                String str4 = f32687g;
                if (str4 == null) {
                    Intrinsics.m34635t("baseUri");
                    str4 = null;
                }
                sb3.append(str4);
                sb3.append("?trusted_bidding");
                Uri uri2 = Uri.parse(sb3.toString());
                Intrinsics.m34618c(uri2, "Uri.parse(this)");
                TrustedBiddingData trustedBiddingDataBuild = builderM37398a.setTrustedBiddingUri(uri2).setTrustedBiddingKeys(CollectionsKt.m34519e("")).build();
                Intrinsics.checkNotNullExpressionValue(trustedBiddingDataBuild, "Builder()\n              …\n                .build()");
                AbstractC8706s.m37403a();
                CustomAudience.Builder buyer = AbstractC8702o.m37399a().setName(strM37381g).setBuyer(AdTechIdentifier.fromString("facebook.com"));
                StringBuilder sb4 = new StringBuilder();
                String str5 = f32687g;
                if (str5 == null) {
                    Intrinsics.m34635t("baseUri");
                    str5 = null;
                }
                sb4.append(str5);
                sb4.append("?daily&app_id=");
                sb4.append(str);
                Uri uri3 = Uri.parse(sb4.toString());
                Intrinsics.m34618c(uri3, "Uri.parse(this)");
                CustomAudience.Builder dailyUpdateUri = buyer.setDailyUpdateUri(uri3);
                StringBuilder sb5 = new StringBuilder();
                String str6 = f32687g;
                if (str6 == null) {
                    Intrinsics.m34635t("baseUri");
                    str6 = null;
                }
                sb5.append(str6);
                sb5.append("?bidding");
                Uri uri4 = Uri.parse(sb5.toString());
                Intrinsics.m34618c(uri4, "Uri.parse(this)");
                CustomAudience customAudienceBuild = dailyUpdateUri.setBiddingLogicUri(uri4).setTrustedBiddingData(trustedBiddingDataBuild).setUserBiddingSignals(AdSelectionSignals.fromString("{}")).setAds(CollectionsKt.m34519e(adDataBuild)).build();
                Intrinsics.checkNotNullExpressionValue(customAudienceBuild, "Builder()\n              …(listOf(dummyAd)).build()");
                AbstractC8707t.m37404a();
                JoinCustomAudienceRequest joinCustomAudienceRequestBuild = AbstractC8703p.m37400a().setCustomAudience(customAudienceBuild).build();
                Intrinsics.checkNotNullExpressionValue(joinCustomAudienceRequestBuild, "Builder().setCustomAudience(ca).build()");
                CustomAudienceManager customAudienceManager = f32685e;
                if (customAudienceManager != null) {
                    customAudienceManager.joinCustomAudience(joinCustomAudienceRequestBuild, Executors.newSingleThreadExecutor(), outcomeReceiverM3460a);
                }
            } catch (Error e10) {
                Log.w(f32682b, "Failed to join Custom Audience: " + e10);
                C8396a c8396a2 = f32686f;
                if (c8396a2 == null) {
                    Intrinsics.m34635t("gpsDebugLogger");
                } else {
                    c8396a = c8396a2;
                }
                Bundle bundle = new Bundle();
                bundle.putString("gps_pa_failed_reason", e10.toString());
                Unit unit = Unit.f30640a;
                c8396a.m36270b("gps_pa_failed", bundle);
            } catch (Exception e11) {
                Log.w(f32682b, "Failed to join Custom Audience: " + e11);
                C8396a c8396a3 = f32686f;
                if (c8396a3 == null) {
                    Intrinsics.m34635t("gpsDebugLogger");
                } else {
                    c8396a = c8396a3;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("gps_pa_failed_reason", e11.toString());
                Unit unit2 = Unit.f30640a;
                c8396a.m36270b("gps_pa_failed", bundle2);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: g */
    private final String m37381g(String str, String str2) {
        if (!C7754a.m33777c(this) && str != null && str2 != null) {
            try {
                if (!Intrinsics.m34617b(str2, "_removed_") && !StringsKt.m34864Q(str2, "gps", false, 2, null)) {
                    return str + '@' + str2 + '@' + (System.currentTimeMillis() / ((long) 1000)) + "@1";
                }
                return null;
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m37382d(String str, C6810e c6810e) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (!f32684d) {
                m37379c();
            }
            if (f32683c) {
                String string = null;
                if (c6810e != null) {
                    try {
                        JSONObject jSONObjectM29784c = c6810e.m29784c();
                        if (jSONObjectM29784c != null) {
                            string = jSONObjectM29784c.getString("_eventName");
                        }
                    } catch (JSONException unused) {
                        Log.w(f32682b, "Failed to get event name from event.");
                    }
                }
                m37380f(str, string);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m37383e(String str, String str2) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (!f32684d) {
                m37379c();
            }
            if (f32683c) {
                m37380f(str, str2);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }
}
