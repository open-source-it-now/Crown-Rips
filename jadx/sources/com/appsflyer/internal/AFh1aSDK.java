package com.appsflyer.internal;

import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import p462l8.AbstractC8209n;
import p462l8.C8208m;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AFh1aSDK {
    public AFi1zSDK AFAdRevenueData;
    public final AFh1bSDK getCurrencyIso4217Code;
    public final AFh1dSDK getMonetizationNetwork;

    public AFh1aSDK(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "");
        this.AFAdRevenueData = getCurrencyIso4217Code(jSONObject);
        this.getCurrencyIso4217Code = getMonetizationNetwork(jSONObject);
        this.getMonetizationNetwork = getMediationNetwork(jSONObject);
    }

    private static AFi1zSDK getCurrencyIso4217Code(JSONObject jSONObject) {
        Object objM35233b;
        AFi1zSDK aFi1zSDK;
        List listM;
        try {
            C8208m.a aVar = C8208m.f31136b;
            JSONObject mediationNetwork = getMediationNetwork(jSONObject, "r_debugger");
            if (mediationNetwork != null) {
                long j10 = mediationNetwork.getLong("ttl");
                int i10 = mediationNetwork.getInt("counter");
                String strOptString = mediationNetwork.optString("app_ver", "");
                String strOptString2 = mediationNetwork.optString("sdk_ver", "");
                float fOptDouble = (float) mediationNetwork.optDouble("ratio", 1.0d);
                JSONArray jSONArrayOptJSONArray = mediationNetwork.optJSONArray("tags");
                if (jSONArrayOptJSONArray != null) {
                    Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "");
                    listM = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i11 = 0; i11 < length; i11++) {
                        String string = jSONArrayOptJSONArray.getString(i11);
                        Intrinsics.checkNotNullExpressionValue(string, "");
                        listM.add(string);
                    }
                } else {
                    listM = CollectionsKt.m34527m();
                }
                List list = listM;
                Intrinsics.checkNotNullExpressionValue(strOptString, "");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "");
                aFi1zSDK = new AFi1zSDK(j10, fOptDouble, list, i10, strOptString, strOptString2);
            } else {
                aFi1zSDK = null;
            }
            objM35233b = C8208m.m35233b(aFi1zSDK);
        } catch (Throwable th) {
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
        }
        return (AFi1zSDK) (C8208m.m35237f(objM35233b) ? null : objM35233b);
    }

    private static AFh1dSDK getMediationNetwork(JSONObject jSONObject) {
        Object objM35233b;
        try {
            C8208m.a aVar = C8208m.f31136b;
            JSONObject mediationNetwork = getMediationNetwork(jSONObject, "meta_data");
            objM35233b = C8208m.m35233b(mediationNetwork != null ? new AFh1dSDK(mediationNetwork.optDouble("send_rate", 1.0d)) : null);
        } catch (Throwable th) {
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
        }
        return (AFh1dSDK) (C8208m.m35237f(objM35233b) ? null : objM35233b);
    }

    private static AFh1bSDK getMonetizationNetwork(JSONObject jSONObject) {
        Object objM35233b;
        try {
            C8208m.a aVar = C8208m.f31136b;
            JSONObject mediationNetwork = getMediationNetwork(jSONObject, "exc_mngr");
            objM35233b = C8208m.m35233b(mediationNetwork != null ? new AFh1bSDK(mediationNetwork.getString("sdk_ver"), mediationNetwork.optInt("min", -1), mediationNetwork.optInt("expire", -1), mediationNetwork.optLong("ttl", -1L)) : null);
        } catch (Throwable th) {
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
        }
        return (AFh1bSDK) (C8208m.m35237f(objM35233b) ? null : objM35233b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.m34617b(AFh1aSDK.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.m34620e(obj, "");
        AFh1aSDK aFh1aSDK = (AFh1aSDK) obj;
        return Intrinsics.m34617b(this.getCurrencyIso4217Code, aFh1aSDK.getCurrencyIso4217Code) && Intrinsics.m34617b(this.getMonetizationNetwork, aFh1aSDK.getMonetizationNetwork) && Intrinsics.m34617b(this.AFAdRevenueData, aFh1aSDK.AFAdRevenueData);
    }

    public final int hashCode() {
        AFh1bSDK aFh1bSDK = this.getCurrencyIso4217Code;
        int iHashCode = (aFh1bSDK != null ? aFh1bSDK.hashCode() : 0) * 31;
        AFh1dSDK aFh1dSDK = this.getMonetizationNetwork;
        int iHashCode2 = (iHashCode + (aFh1dSDK != null ? aFh1dSDK.hashCode() : 0)) * 31;
        AFi1zSDK aFi1zSDK = this.AFAdRevenueData;
        return iHashCode2 + (aFi1zSDK != null ? aFi1zSDK.hashCode() : 0);
    }

    private static JSONObject getMediationNetwork(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject;
        if (!jSONObject.has(str) || (jSONObjectOptJSONObject = jSONObject.getJSONArray(str).optJSONObject(0).optJSONObject(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optJSONObject("v1");
    }
}
