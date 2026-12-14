package p441k1;

import android.content.SharedPreferences;
import com.facebook.C4322M;
import com.facebook.C4326Q;
import com.facebook.C4331W;
import com.facebook.EnumC4332X;
import com.facebook.EnumC4334Z;
import com.google.firebase.messaging.Constants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6114J;
import p366e3.C6124U;
import p430j3.C7754a;
import p462l8.AbstractC8196a;

/* JADX INFO: renamed from: k1.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C7823d {

    /* JADX INFO: renamed from: a */
    public static final C7823d f30244a = new C7823d();

    /* JADX INFO: renamed from: b */
    private static final String f30245b = C7823d.class.getCanonicalName();

    /* JADX INFO: renamed from: c */
    private static boolean f30246c;

    private C7823d() {
    }

    /* JADX INFO: renamed from: b */
    public static final void m33966b() {
        try {
            C4326Q c4326q = new C4326Q(null, C4322M.m19015n() + "/cloudbridge_settings", null, EnumC4332X.GET, new C4326Q.b() { // from class: k1.c
                @Override // com.facebook.C4326Q.b
                /* JADX INFO: renamed from: a */
                public final void mo19030a(C4331W c4331w) {
                    C7823d.m33967c(c4331w);
                }
            }, null, 32, null);
            C6114J.a aVar = C6114J.f23131e;
            EnumC4334Z enumC4334Z = EnumC4334Z.APP_EVENTS;
            String str = f30245b;
            Intrinsics.m34620e(str, "null cannot be cast to non-null type kotlin.String");
            aVar.m25949c(enumC4334Z, str, " \n\nCreating Graph Request: \n=============\n%s\n\n ", c4326q);
            c4326q.m19060l();
        } catch (JSONException e10) {
            C6114J.a aVar2 = C6114J.f23131e;
            EnumC4334Z enumC4334Z2 = EnumC4334Z.APP_EVENTS;
            String str2 = f30245b;
            Intrinsics.m34620e(str2, "null cannot be cast to non-null type kotlin.String");
            aVar2.m25949c(enumC4334Z2, str2, " \n\nGraph Request Exception: \n=============\n%s\n\n ", AbstractC8196a.m35224b(e10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m33967c(C4331W response) {
        Intrinsics.checkNotNullParameter(response, "response");
        f30244a.m33969d(response);
    }

    /* JADX INFO: renamed from: e */
    public static final Map m33968e() {
        if (C7754a.m33777c(C7823d.class)) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = C4322M.m19014m().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
            if (sharedPreferences == null) {
                return null;
            }
            EnumC7834o enumC7834o = EnumC7834o.DATASETID;
            String string = sharedPreferences.getString(enumC7834o.m34026b(), null);
            EnumC7834o enumC7834o2 = EnumC7834o.URL;
            String string2 = sharedPreferences.getString(enumC7834o2.m34026b(), null);
            EnumC7834o enumC7834o3 = EnumC7834o.ACCESSKEY;
            String string3 = sharedPreferences.getString(enumC7834o3.m34026b(), null);
            if (string != null && !StringsKt.m34894f0(string) && string2 != null && !StringsKt.m34894f0(string2) && string3 != null && !StringsKt.m34894f0(string3)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(enumC7834o2.m34026b(), string2);
                linkedHashMap.put(enumC7834o.m34026b(), string);
                linkedHashMap.put(enumC7834o3.m34026b(), string3);
                return linkedHashMap;
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, C7823d.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m33969d(C4331W response) {
        Object obj;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.m19158b() != null) {
            C6114J.a aVar = C6114J.f23131e;
            EnumC4334Z enumC4334Z = EnumC4334Z.APP_EVENTS;
            String str = f30245b;
            Intrinsics.m34620e(str, "null cannot be cast to non-null type kotlin.String");
            aVar.m25949c(enumC4334Z, str, " \n\nGraph Response Error: \n================\nResponse Error: %s\nResponse Error Exception: %s\n\n ", response.m19158b().toString(), String.valueOf(response.m19158b().m18950h()));
            Map mapM33968e = m33968e();
            if (mapM33968e != null) {
                URL url = new URL(String.valueOf(mapM33968e.get(EnumC7834o.URL.m34026b())));
                C7826g.m33995d(String.valueOf(mapM33968e.get(EnumC7834o.DATASETID.m34026b())), url.getProtocol() + "://" + url.getHost(), String.valueOf(mapM33968e.get(EnumC7834o.ACCESSKEY.m34026b())));
                f30246c = true;
                return;
            }
            return;
        }
        C6114J.a aVar2 = C6114J.f23131e;
        EnumC4334Z enumC4334Z2 = EnumC4334Z.APP_EVENTS;
        String TAG = f30245b;
        Intrinsics.m34620e(TAG, "null cannot be cast to non-null type kotlin.String");
        aVar2.m25949c(enumC4334Z2, TAG, " \n\nGraph Response Received: \n================\n%s\n\n ", response);
        JSONObject jSONObjectM19159c = response.m19159c();
        if (jSONObjectM19159c != null) {
            try {
                obj = jSONObjectM19159c.get(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
            } catch (NullPointerException e10) {
                C6114J.a aVar3 = C6114J.f23131e;
                EnumC4334Z enumC4334Z3 = EnumC4334Z.APP_EVENTS;
                String TAG2 = f30245b;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                aVar3.m25949c(enumC4334Z3, TAG2, "CloudBridge Settings API response is not a valid json: \n%s ", AbstractC8196a.m35224b(e10));
                return;
            } catch (JSONException e11) {
                C6114J.a aVar4 = C6114J.f23131e;
                EnumC4334Z enumC4334Z4 = EnumC4334Z.APP_EVENTS;
                String TAG3 = f30245b;
                Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                aVar4.m25949c(enumC4334Z4, TAG3, "CloudBridge Settings API response is not a valid json: \n%s ", AbstractC8196a.m35224b(e11));
                return;
            }
        } else {
            obj = null;
        }
        Intrinsics.m34620e(obj, "null cannot be cast to non-null type org.json.JSONArray");
        Map mapM26110o = C6124U.m26110o(new JSONObject((String) CollectionsKt.firstOrNull(C6124U.m26108n((JSONArray) obj))));
        String str2 = (String) mapM26110o.get(EnumC7834o.URL.m34026b());
        String str3 = (String) mapM26110o.get(EnumC7834o.DATASETID.m34026b());
        String str4 = (String) mapM26110o.get(EnumC7834o.ACCESSKEY.m34026b());
        if (str2 == null || str3 == null || str4 == null) {
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            aVar2.m25948b(enumC4334Z2, TAG, "CloudBridge Settings API response doesn't have valid data");
            return;
        }
        try {
            C7826g.m33995d(str3, str2, str4);
            m33971g(mapM26110o);
            EnumC7834o enumC7834o = EnumC7834o.ENABLED;
            if (mapM26110o.get(enumC7834o.m34026b()) != null) {
                Object obj2 = mapM26110o.get(enumC7834o.m34026b());
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                zBooleanValue = ((Boolean) obj2).booleanValue();
            } else {
                zBooleanValue = false;
            }
            f30246c = zBooleanValue;
        } catch (MalformedURLException e12) {
            C6114J.a aVar5 = C6114J.f23131e;
            EnumC4334Z enumC4334Z5 = EnumC4334Z.APP_EVENTS;
            String TAG4 = f30245b;
            Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
            aVar5.m25949c(enumC4334Z5, TAG4, "CloudBridge Settings API response doesn't have valid url\n %s ", AbstractC8196a.m35224b(e12));
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m33970f() {
        return f30246c;
    }

    /* JADX INFO: renamed from: g */
    public final void m33971g(Map map) {
        SharedPreferences sharedPreferences = C4322M.m19014m().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
        if (sharedPreferences == null) {
            return;
        }
        if (map == null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.clear();
            editorEdit.apply();
            return;
        }
        EnumC7834o enumC7834o = EnumC7834o.DATASETID;
        Object obj = map.get(enumC7834o.m34026b());
        EnumC7834o enumC7834o2 = EnumC7834o.URL;
        Object obj2 = map.get(enumC7834o2.m34026b());
        EnumC7834o enumC7834o3 = EnumC7834o.ACCESSKEY;
        Object obj3 = map.get(enumC7834o3.m34026b());
        if (obj == null || obj2 == null || obj3 == null) {
            return;
        }
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        editorEdit2.putString(enumC7834o.m34026b(), obj.toString());
        editorEdit2.putString(enumC7834o2.m34026b(), obj2.toString());
        editorEdit2.putString(enumC7834o3.m34026b(), obj3.toString());
        editorEdit2.apply();
        C6114J.f23131e.m25949c(EnumC4334Z.APP_EVENTS, f30245b.toString(), " \n\nSaving Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", obj, obj2, obj3);
    }
}
