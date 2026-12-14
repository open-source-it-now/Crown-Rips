package p258V5;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: V5.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2660e {

    /* JADX INFO: renamed from: a */
    private String f9414a;

    /* JADX INFO: renamed from: b */
    private String f9415b;

    public C2660e(String str, String str2) {
        this.f9414a = str;
        this.f9415b = str2;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m10300a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("messageId", this.f9414a);
        jSONObject.put("containerId", this.f9415b);
        return jSONObject;
    }
}
