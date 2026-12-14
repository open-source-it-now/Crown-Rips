package p333b6;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.Map;
import p319a6.AbstractC3224a;

/* JADX INFO: renamed from: b6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C3993a extends AbstractC3224a implements InterfaceC3994b {

    /* JADX INFO: renamed from: c */
    private String f16522c;

    /* JADX INFO: renamed from: d */
    private String f16523d;

    /* JADX INFO: renamed from: e */
    private String f16524e;

    /* JADX INFO: renamed from: f */
    private String f16525f;

    public C3993a(String str, String str2, String str3, String str4) {
        this.f16522c = str;
        this.f16523d = str2;
        this.f16524e = str3;
        this.f16525f = str4;
    }

    @Override // p319a6.AbstractC3224a
    /* JADX INFO: renamed from: a */
    public String mo12516a() {
        return FirebaseAnalytics.Event.APP_OPEN;
    }

    @Override // p319a6.AbstractC3224a
    /* JADX INFO: renamed from: b */
    public Map mo12517b() {
        HashMap map = new HashMap(4);
        map.put("app_ns", this.f16524e);
        map.put("device_id", this.f16525f);
        String str = this.f16522c;
        if (str != null) {
            map.put("user_id", str);
            return map;
        }
        String str2 = this.f16523d;
        if (str2 != null) {
            map.put("visitor_id", str2);
        }
        return map;
    }
}
