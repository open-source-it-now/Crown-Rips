package p435j8;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: j8.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7786i {

    /* JADX INFO: renamed from: b */
    private static C7786i f30130b = new C7786i();

    /* JADX INFO: renamed from: a */
    private JSONObject f30131a;

    private C7786i() {
        try {
            this.f30131a = new JSONObject("{\"google_analytics_automatic_screen_reporting_enabled\":false,\"analytics_auto_collection_enabled\":true,\"google_analytics_registration_with_ad_network_enabled\":false,\"analytics_default_allow_ad_user_data\":false,\"analytics_default_allow_ad_personalization_signals\":false}");
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    public static C7786i m33853g() {
        return f30130b;
    }

    /* JADX INFO: renamed from: a */
    public boolean m33854a(String str) {
        JSONObject jSONObject = this.f30131a;
        if (jSONObject == null) {
            return false;
        }
        return jSONObject.has(str);
    }

    /* JADX INFO: renamed from: b */
    public WritableMap m33855b() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        JSONObject jSONObject = this.f30131a;
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    AbstractC7789l.m33879g(next, this.f30131a.get(next), writableMapCreateMap);
                } catch (JSONException unused) {
                }
            }
        }
        return writableMapCreateMap;
    }

    /* JADX INFO: renamed from: c */
    public ArrayList m33856c(String str) {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = this.f30131a;
        if (jSONObject != null) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
                if (jSONArrayOptJSONArray != null) {
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                        arrayList.add(jSONArrayOptJSONArray.getString(i10));
                    }
                }
            } catch (JSONException unused) {
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public int m33857d(String str, int i10) {
        JSONObject jSONObject = this.f30131a;
        return jSONObject == null ? i10 : jSONObject.optInt(str, i10);
    }

    /* JADX INFO: renamed from: e */
    public long m33858e(String str, long j10) {
        JSONObject jSONObject = this.f30131a;
        return jSONObject == null ? j10 : jSONObject.optLong(str, j10);
    }

    /* JADX INFO: renamed from: f */
    public String m33859f() {
        return "{\"google_analytics_automatic_screen_reporting_enabled\":false,\"analytics_auto_collection_enabled\":true,\"google_analytics_registration_with_ad_network_enabled\":false,\"analytics_default_allow_ad_user_data\":false,\"analytics_default_allow_ad_personalization_signals\":false}";
    }
}
