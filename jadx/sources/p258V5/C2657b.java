package p258V5;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: V5.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2657b {

    /* JADX INFO: renamed from: a */
    private String f9387a;

    /* JADX INFO: renamed from: b */
    private int f9388b;

    public C2657b(String str, int i10) {
        this.f9387a = str;
        this.f9388b = i10;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m10277a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("containerId", this.f9387a);
        jSONObject.put("limit", this.f9388b);
        return jSONObject;
    }
}
