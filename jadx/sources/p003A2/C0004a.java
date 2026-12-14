package p003A2;

import android.content.Context;
import android.os.Bundle;
import com.facebook.C4306C;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
import p415i1.C6797P;

/* JADX INFO: renamed from: A2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0004a {

    /* JADX INFO: renamed from: f */
    private static C0004a f2f;

    /* JADX INFO: renamed from: a */
    private final C6797P f3a;

    /* JADX INFO: renamed from: b */
    private String f4b = null;

    /* JADX INFO: renamed from: c */
    private String f5c = null;

    /* JADX INFO: renamed from: d */
    private String f6d = null;

    /* JADX INFO: renamed from: e */
    private ConcurrentHashMap f7e = new ConcurrentHashMap();

    private C0004a(Context context) {
        this.f3a = new C6797P(context);
    }

    /* JADX INFO: renamed from: a */
    private Bundle m8a() {
        Bundle bundle = new Bundle();
        String str = this.f4b;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = this.f6d;
        if (str2 != null) {
            bundle.putString("session_id", str2);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C0004a m9b(Context context) {
        try {
            if (f2f == null) {
                f2f = new C0004a(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2f;
    }

    /* JADX INFO: renamed from: c */
    private Bundle m10c(String str) {
        Bundle bundleM8a = m8a();
        if (str != null) {
            String str2 = (String) this.f7e.getOrDefault(str, null);
            bundleM8a.putString("request_id", str);
            if (str2 != null) {
                bundleM8a.putString("function_type", str2);
                this.f7e.remove(str);
            }
        }
        return bundleM8a;
    }

    /* JADX INFO: renamed from: d */
    private Bundle m11d(String str, String str2) {
        Bundle bundleM8a = m8a();
        bundleM8a.putString("request_id", str);
        bundleM8a.putString("function_type", str2);
        return bundleM8a;
    }

    /* JADX INFO: renamed from: e */
    public void m12e(String str, String str2, JSONObject jSONObject) {
        Bundle bundleM11d = m11d(str2, str);
        bundleM11d.putString("payload", jSONObject.toString());
        this.f3a.m29723g("cloud_games_preparing_request", bundleM11d);
    }

    /* JADX INFO: renamed from: f */
    public void m13f(C4306C c4306c, String str) {
        Bundle bundleM10c = m10c(str);
        bundleM10c.putString("error_code", Integer.toString(c4306c.m18945c()));
        bundleM10c.putString("error_type", c4306c.m18947e());
        bundleM10c.putString("error_message", c4306c.m18946d());
        this.f3a.m29723g("cloud_games_sending_error_response", bundleM10c);
    }

    /* JADX INFO: renamed from: g */
    public void m14g(String str) {
        this.f3a.m29723g("cloud_games_sending_success_response", m10c(str));
    }

    /* JADX INFO: renamed from: h */
    public void m15h(String str, String str2, JSONObject jSONObject) {
        Bundle bundleM11d = m11d(str2, str);
        this.f7e.put(str2, str);
        bundleM11d.putString("payload", jSONObject.toString());
        this.f3a.m29723g("cloud_games_sent_request", bundleM11d);
    }
}
