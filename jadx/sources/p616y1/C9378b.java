package p616y1;

import android.content.SharedPreferences;
import android.view.View;
import com.facebook.C4322M;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6124U;
import p430j3.C7754a;
import p466m1.C8253f;

/* JADX INFO: renamed from: y1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9378b {

    /* JADX INFO: renamed from: c */
    private static SharedPreferences f35206c;

    /* JADX INFO: renamed from: a */
    public static final C9378b f35204a = new C9378b();

    /* JADX INFO: renamed from: b */
    private static final Map f35205b = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    private static final AtomicBoolean f35207d = new AtomicBoolean(false);

    private C9378b() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m39970a(String pathID, String predictedEvent) {
        if (C7754a.m33777c(C9378b.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(pathID, "pathID");
            Intrinsics.checkNotNullParameter(predictedEvent, "predictedEvent");
            if (!f35207d.get()) {
                f35204a.m39972c();
            }
            Map map = f35205b;
            map.put(pathID, predictedEvent);
            SharedPreferences sharedPreferences = f35206c;
            if (sharedPreferences == null) {
                Intrinsics.m34635t("shardPreferences");
                sharedPreferences = null;
            }
            sharedPreferences.edit().putString("SUGGESTED_EVENTS_HISTORY", C6124U.m26109n0(AbstractC7944L.m34344t(map))).apply();
        } catch (Throwable th) {
            C7754a.m33776b(th, C9378b.class);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m39971b(View view, String text) {
        if (C7754a.m33777c(C9378b.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(text, "text");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("text", text);
                JSONArray jSONArray = new JSONArray();
                while (view != null) {
                    jSONArray.put(view.getClass().getSimpleName());
                    view = C8253f.m35348j(view);
                }
                jSONObject.put("classname", jSONArray);
            } catch (JSONException unused) {
            }
            return C6124U.m26063J0(jSONObject.toString());
        } catch (Throwable th) {
            C7754a.m33776b(th, C9378b.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m39972c() {
        String str = "";
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = f35207d;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences sharedPreferences = C4322M.m19014m().getSharedPreferences("com.facebook.internal.SUGGESTED_EVENTS_HISTORY", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getApplicationContext()\n…RE, Context.MODE_PRIVATE)");
            f35206c = sharedPreferences;
            Map map = f35205b;
            if (sharedPreferences == null) {
                Intrinsics.m34635t("shardPreferences");
                sharedPreferences = null;
            }
            String string = sharedPreferences.getString("SUGGESTED_EVENTS_HISTORY", "");
            if (string != null) {
                str = string;
            }
            map.putAll(C6124U.m26101j0(str));
            atomicBoolean.set(true);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m39973d(String pathID) {
        if (C7754a.m33777c(C9378b.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(pathID, "pathID");
            Map map = f35205b;
            if (map.containsKey(pathID)) {
                return (String) map.get(pathID);
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9378b.class);
            return null;
        }
    }
}
