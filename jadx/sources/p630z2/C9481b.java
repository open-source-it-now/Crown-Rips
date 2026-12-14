package p630z2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import com.facebook.C4306C;
import com.facebook.C4326Q;
import com.facebook.C4331W;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.net.HttpURLConnection;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p003A2.C0004a;

/* JADX INFO: renamed from: z2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9481b {

    /* JADX INFO: renamed from: a */
    private static C9481b f35469a;

    /* JADX INFO: renamed from: b */
    private static ConcurrentHashMap f35470b;

    /* JADX INFO: renamed from: c */
    private static C0004a f35471c;

    /* JADX INFO: renamed from: z2.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            CompletableFuture completableFuture;
            try {
                JSONObject jSONObject = new JSONObject(intent.getStringExtra("returnPayload"));
                String string = jSONObject.getString("requestID");
                if (!C9481b.f35470b.containsKey(string) || (completableFuture = (CompletableFuture) C9481b.f35470b.remove(string)) == null) {
                    return;
                }
                completableFuture.complete(C9481b.m40324i(jSONObject, string));
            } catch (JSONException unused) {
            }
        }
    }

    private C9481b(Context context) {
        IntentFilter intentFilter = new IntentFilter("com.facebook.gamingservices.DAEMON_RESPONSE");
        HandlerThread handlerThread = new HandlerThread("com.facebook.gamingservices.DAEMON_RESPONSE_HANDLER");
        handlerThread.start();
        context.registerReceiver(new b(), intentFilter, null, new Handler(handlerThread.getLooper()));
        f35470b = new ConcurrentHashMap();
        f35471c = C0004a.m9b(context);
    }

    /* JADX INFO: renamed from: c */
    private static C4331W m40319c(String str) {
        return m40320d(new C4306C(20, "UNSUPPORTED_FORMAT", "The response format is invalid."), str);
    }

    /* JADX INFO: renamed from: d */
    static C4331W m40320d(C4306C c4306c, String str) {
        f35471c.m13f(c4306c, str);
        return new C4331W(new C4326Q(), null, c4306c);
    }

    /* JADX INFO: renamed from: e */
    private static C4331W m40321e(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
        return jSONObjectOptJSONObject != null ? m40320d(new C4306C(jSONObjectOptJSONObject.optInt("code"), jSONObjectOptJSONObject.optString("type"), jSONObjectOptJSONObject.optString("message")), str) : m40319c(str);
    }

    /* JADX INFO: renamed from: f */
    private static C4331W m40322f(JSONObject jSONObject, String str) {
        if (jSONObject.optJSONObject(FirebaseAnalytics.Param.SUCCESS) != null) {
            f35471c.m14g(str);
            return new C4331W(new C4326Q(), (HttpURLConnection) null, "", jSONObject.optJSONObject(FirebaseAnalytics.Param.SUCCESS));
        }
        if (jSONObject.optJSONArray(FirebaseAnalytics.Param.SUCCESS) == null) {
            return m40319c(str);
        }
        f35471c.m14g(str);
        return new C4331W(new C4326Q(), (HttpURLConnection) null, "", jSONObject.optJSONArray(FirebaseAnalytics.Param.SUCCESS));
    }

    /* JADX INFO: renamed from: g */
    static synchronized C9481b m40323g(Context context) {
        try {
            if (f35469a == null) {
                f35469a = new C9481b(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f35469a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static C4331W m40324i(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(FirebaseAnalytics.Param.SUCCESS)) {
            return !jSONObject.isNull(Constants.IPC_BUNDLE_KEY_SEND_ERROR) ? m40321e(jSONObject, str) : m40319c(str);
        }
        return m40322f(jSONObject, str);
    }

    /* JADX INFO: renamed from: h */
    synchronized ConcurrentHashMap m40325h() {
        return f35470b;
    }
}
