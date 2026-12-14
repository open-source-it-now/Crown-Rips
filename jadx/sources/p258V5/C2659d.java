package p258V5;

import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: V5.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2659d {

    /* JADX INFO: renamed from: a */
    private Date f9408a;

    /* JADX INFO: renamed from: b */
    private String f9409b;

    /* JADX INFO: renamed from: c */
    private EnumC2663h f9410c;

    /* JADX INFO: renamed from: d */
    private String f9411d;

    /* JADX INFO: renamed from: e */
    private String f9412e;

    /* JADX INFO: renamed from: f */
    private C2660e f9413f;

    public C2659d(Date date, String str, EnumC2663h enumC2663h, C2660e c2660e, String str2, String str3) {
        this.f9408a = date;
        this.f9409b = str;
        this.f9410c = enumC2663h;
        this.f9413f = c2660e;
        this.f9411d = str2;
        this.f9412e = str3;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m10299a() throws JSONException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("timestamp", simpleDateFormat.format(this.f9408a));
        jSONObject.put("uuid", this.f9409b);
        jSONObject.put("eventType", this.f9410c.toString());
        jSONObject.put("context", this.f9413f.m10300a());
        jSONObject.put("customerId", this.f9411d);
        jSONObject.put("visitorId", this.f9412e);
        return jSONObject;
    }
}
