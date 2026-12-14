package p366e3;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.facebook.C4322M;
import com.facebook.C4326Q;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p380f3.C6451a;
import p380f3.C6452b;

/* JADX INFO: renamed from: e3.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6152v {

    /* JADX INFO: renamed from: a */
    public static final C6152v f23371a = new C6152v();

    /* JADX INFO: renamed from: b */
    private static final AtomicBoolean f23372b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    private static final ConcurrentLinkedQueue f23373c = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: d */
    private static final Map f23374d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    private static volatile Long f23375e;

    /* JADX INFO: renamed from: f */
    private static volatile C6452b f23376f;

    /* JADX INFO: renamed from: e3.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo26319a();
    }

    private C6152v() {
    }

    /* JADX INFO: renamed from: c */
    private final JSONObject m26322c(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("platform", "android");
        bundle.putString("sdk_version", C4322M.m18974E());
        bundle.putString("fields", "gatekeepers");
        C4326Q.c cVar = C4326Q.f17270n;
        C8014J c8014j = C8014J.f30729a;
        String str2 = String.format("app/%s", Arrays.copyOf(new Object[]{"mobile_sdk_gk"}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        C4326Q c4326qM19111x = cVar.m19111x(null, str2, null);
        c4326qM19111x.m19056J(bundle);
        JSONObject jSONObjectM19160d = c4326qM19111x.m19059k().m19160d();
        return jSONObjectM19160d == null ? new JSONObject() : jSONObjectM19160d;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m26323d(String name, String str, boolean z10) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(name, "name");
        Map mapM26333f = f23371a.m26333f(str);
        return (mapM26333f.containsKey(name) && (bool = (Boolean) mapM26333f.get(name)) != null) ? bool.booleanValue() : z10;
    }

    /* JADX INFO: renamed from: e */
    private final synchronized JSONObject m26324e(String str) {
        return (JSONObject) f23374d.get(str);
    }

    /* JADX INFO: renamed from: g */
    private final boolean m26325g(Long l10) {
        return l10 != null && System.currentTimeMillis() - l10.longValue() < 3600000;
    }

    /* JADX INFO: renamed from: i */
    public static final synchronized void m26326i(a aVar) {
        if (aVar != null) {
            try {
                f23373c.add(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        final String strM19015n = C4322M.m19015n();
        C6152v c6152v = f23371a;
        if (c6152v.m26325g(f23375e) && c6152v.m26324e(strM19015n) != null) {
            c6152v.m26329l();
            return;
        }
        final Context contextM19014m = C4322M.m19014m();
        C8014J c8014j = C8014J.f30729a;
        final String str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{strM19015n}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        if (contextM19014m == null) {
            return;
        }
        JSONObject jSONObject = null;
        String string = contextM19014m.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).getString(str, null);
        if (!C6124U.m26091e0(string)) {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e10) {
                C6124U.m26103k0("FacebookSDK", e10);
            }
            if (jSONObject != null) {
                m26328k(strM19015n, jSONObject);
            }
        }
        Executor executorM19022u = C4322M.m19022u();
        if (executorM19022u == null) {
            return;
        }
        if (f23372b.compareAndSet(false, true)) {
            executorM19022u.execute(new Runnable() { // from class: e3.t
                @Override // java.lang.Runnable
                public final void run() {
                    C6152v.m26327j(strM19015n, contextM19014m, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m26327j(String applicationId, Context context, String gateKeepersKey) {
        Intrinsics.checkNotNullParameter(applicationId, "$applicationId");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(gateKeepersKey, "$gateKeepersKey");
        C6152v c6152v = f23371a;
        JSONObject jSONObjectM26322c = c6152v.m26322c(applicationId);
        if (jSONObjectM26322c.length() != 0) {
            m26328k(applicationId, jSONObjectM26322c);
            context.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(gateKeepersKey, jSONObjectM26322c.toString()).apply();
            f23375e = Long.valueOf(System.currentTimeMillis());
        }
        c6152v.m26329l();
        f23372b.set(false);
    }

    /* JADX INFO: renamed from: k */
    public static final synchronized JSONObject m26328k(String applicationId, JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONArray jSONArrayOptJSONArray;
        try {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            JSONObject jSONObjectM26324e = f23371a.m26324e(applicationId);
            jSONObject2 = jSONObjectM26324e != null ? new JSONObject(jSONObjectM26324e.toString()) : new JSONObject();
            JSONObject jSONObjectOptJSONObject = (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) == null) ? null : jSONArrayOptJSONArray.optJSONObject(0);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("gatekeepers");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
            }
            int length = jSONArrayOptJSONArray2.length();
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i10);
                    jSONObject2.put(jSONObject3.getString("key"), jSONObject3.getBoolean("value"));
                } catch (JSONException e10) {
                    C6124U.m26103k0("FacebookSDK", e10);
                }
            }
            f23371a.m26332o(applicationId, jSONObject2);
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: l */
    private final void m26329l() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = f23373c;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            final a aVar = (a) concurrentLinkedQueue.poll();
            if (aVar != null) {
                handler.post(new Runnable() { // from class: e3.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        C6152v.m26330m(aVar);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m26330m(a aVar) {
        aVar.mo26319a();
    }

    /* JADX INFO: renamed from: n */
    public static final JSONObject m26331n(String applicationId, boolean z10) {
        JSONObject jSONObjectM26324e;
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        if (!z10 && (jSONObjectM26324e = f23371a.m26324e(applicationId)) != null) {
            return jSONObjectM26324e;
        }
        JSONObject jSONObjectM26322c = f23371a.m26322c(applicationId);
        Context contextM19014m = C4322M.m19014m();
        C8014J c8014j = C8014J.f30729a;
        String str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{applicationId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        contextM19014m.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(str, jSONObjectM26322c.toString()).apply();
        return m26328k(applicationId, jSONObjectM26322c);
    }

    /* JADX INFO: renamed from: o */
    private final synchronized void m26332o(String str, JSONObject jSONObject) {
        f23374d.put(str, jSONObject);
    }

    /* JADX INFO: renamed from: f */
    public final Map m26333f(String str) {
        m26334h();
        if (str == null || m26324e(str) == null) {
            return new HashMap();
        }
        C6452b c6452b = f23376f;
        List<C6451a> listM27462a = c6452b != null ? c6452b.m27462a(str) : null;
        if (listM27462a != null) {
            HashMap map = new HashMap();
            for (C6451a c6451a : listM27462a) {
                map.put(c6451a.m27460a(), Boolean.valueOf(c6451a.m27461b()));
            }
            return map;
        }
        HashMap map2 = new HashMap();
        JSONObject jSONObjectM26324e = m26324e(str);
        if (jSONObjectM26324e == null) {
            jSONObjectM26324e = new JSONObject();
        }
        Iterator<String> itKeys = jSONObjectM26324e.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Intrinsics.checkNotNullExpressionValue(key, "key");
            map2.put(key, Boolean.valueOf(jSONObjectM26324e.optBoolean(key)));
        }
        C6452b c6452b2 = f23376f;
        if (c6452b2 == null) {
            c6452b2 = new C6452b();
        }
        ArrayList arrayList = new ArrayList(map2.size());
        for (Map.Entry entry : map2.entrySet()) {
            arrayList.add(new C6451a((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
        }
        c6452b2.m27463b(str, arrayList);
        f23376f = c6452b2;
        return map2;
    }

    /* JADX INFO: renamed from: h */
    public final void m26334h() {
        m26326i(null);
    }
}
