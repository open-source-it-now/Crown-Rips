package p629z1;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.C4322M;
import com.facebook.C4326Q;
import com.facebook.C5106z;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6124U;
import p366e3.C6125V;
import p366e3.C6132b;
import p366e3.C6149s;
import p415i1.C6821p;
import p415i1.C6825t;
import p430j3.C7754a;

/* JADX INFO: renamed from: z1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9479a {

    /* JADX INFO: renamed from: g */
    private static final String f35457g = "z1.a";

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f35458h = 0;

    /* JADX INFO: renamed from: a */
    private String f35459a;

    /* JADX INFO: renamed from: b */
    private Uri f35460b;

    /* JADX INFO: renamed from: c */
    private JSONObject f35461c;

    /* JADX INFO: renamed from: d */
    private Bundle f35462d;

    /* JADX INFO: renamed from: e */
    private String f35463e;

    /* JADX INFO: renamed from: f */
    private JSONObject f35464f;

    /* JADX INFO: renamed from: z1.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f35465a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f35466b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ b f35467c;

        a(Context context, String str, b bVar) {
            this.f35465a = context;
            this.f35466b = str;
            this.f35467c = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                C9479a.m40312e(this.f35465a, this.f35466b, this.f35467c);
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
            }
        }
    }

    /* JADX INFO: renamed from: z1.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo21997a(C9479a c9479a);
    }

    private C9479a() {
    }

    /* JADX INFO: renamed from: b */
    private static C9479a m40309b(String str) {
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("version");
            if (jSONObject.getJSONObject("bridge_args").getString(FirebaseAnalytics.Param.METHOD).equals("applink") && string.equals("2")) {
                C9479a c9479a = new C9479a();
                JSONObject jSONObject2 = jSONObject.getJSONObject("method_args");
                c9479a.f35461c = jSONObject2;
                if (jSONObject2.has("ref")) {
                    c9479a.f35459a = c9479a.f35461c.getString("ref");
                } else if (c9479a.f35461c.has("referer_data")) {
                    JSONObject jSONObject3 = c9479a.f35461c.getJSONObject("referer_data");
                    if (jSONObject3.has("fb_ref")) {
                        c9479a.f35459a = jSONObject3.getString("fb_ref");
                    }
                }
                if (c9479a.f35461c.has("target_url")) {
                    Uri uri = Uri.parse(c9479a.f35461c.getString("target_url"));
                    c9479a.f35460b = uri;
                    c9479a.f35464f = m40313f(uri);
                }
                if (c9479a.f35461c.has("extras")) {
                    JSONObject jSONObject4 = c9479a.f35461c.getJSONObject("extras");
                    if (jSONObject4.has("deeplink_context")) {
                        JSONObject jSONObject5 = jSONObject4.getJSONObject("deeplink_context");
                        if (jSONObject5.has("promo_code")) {
                            c9479a.f35463e = jSONObject5.getString("promo_code");
                        }
                    }
                }
                c9479a.f35462d = m40314h(c9479a.f35461c);
                return c9479a;
            }
        } catch (C5106z e10) {
            C6124U.m26107m0(f35457g, "Unable to parse AppLink JSON", e10);
        } catch (JSONException e11) {
            C6124U.m26107m0(f35457g, "Unable to parse AppLink JSON", e11);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static void m40310c(Context context, String str, b bVar) {
        C6125V.m26149m(context, "context");
        C6125V.m26149m(bVar, "completionHandler");
        if (str == null) {
            str = C6124U.m26064K(context);
        }
        C6125V.m26149m(str, "applicationId");
        C4322M.m19022u().execute(new a(context.getApplicationContext(), str, bVar));
    }

    /* JADX INFO: renamed from: d */
    public static void m40311d(Context context, b bVar) {
        m40310c(context, null, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5 A[Catch: JSONException -> 0x00b0, Exception -> 0x00d2, TRY_ENTER, TryCatch #4 {JSONException -> 0x00b0, blocks: (B:27:0x009f, B:30:0x00a5, B:31:0x00a8, B:33:0x00ac), top: B:61:0x009f, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ac A[Catch: JSONException -> 0x00b0, Exception -> 0x00d2, TRY_LEAVE, TryCatch #4 {JSONException -> 0x00b0, blocks: (B:27:0x009f, B:30:0x00a5, B:31:0x00a8, B:33:0x00ac), top: B:61:0x009f, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf A[Catch: JSONException -> 0x00ca, Exception -> 0x00d2, TRY_ENTER, TryCatch #1 {JSONException -> 0x00ca, blocks: (B:37:0x00b9, B:40:0x00bf, B:41:0x00c2, B:43:0x00c6), top: B:55:0x00b9, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c6 A[Catch: JSONException -> 0x00ca, Exception -> 0x00d2, TRY_LEAVE, TryCatch #1 {JSONException -> 0x00ca, blocks: (B:37:0x00b9, B:40:0x00bf, B:41:0x00c2, B:43:0x00c6), top: B:55:0x00b9, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public static void m40312e(Context context, String str, b bVar) {
        JSONObject jSONObject;
        Bundle bundle;
        JSONObject jSONObject2;
        Bundle bundle2;
        String strM29864o;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("event", "DEFERRED_APP_LINK");
            C6124U.m26058G0(jSONObject3, C6132b.m26218k(context), C6821p.m29822c(context), C4322M.m18971B(context), context);
            C6124U.m26060H0(jSONObject3, C4322M.m19014m());
            jSONObject3.put("application_package_name", context.getPackageName());
            if (C6149s.m26313g(C6149s.b.ReferrerForDeepLink) && (strM29864o = C6825t.m29864o()) != null) {
                jSONObject3.put("install_referrer", strM29864o);
            }
            String str2 = String.format("%s/activities", str);
            C9479a c9479aM40309b = null;
            try {
                JSONObject jSONObjectM19159c = C4326Q.m19032B(null, str2, jSONObject3, null).m19059k().m19159c();
                if (jSONObjectM19159c != null) {
                    String strOptString = jSONObjectM19159c.optString("applink_args");
                    long jOptLong = jSONObjectM19159c.optLong("click_time", -1L);
                    String strOptString2 = jSONObjectM19159c.optString("applink_class");
                    String strOptString3 = jSONObjectM19159c.optString("applink_url");
                    if (!TextUtils.isEmpty(strOptString) && (c9479aM40309b = m40309b(strOptString)) != null) {
                        if (jOptLong != -1) {
                            try {
                                JSONObject jSONObject4 = c9479aM40309b.f35461c;
                                if (jSONObject4 != null) {
                                    jSONObject4.put("com.facebook.platform.APPLINK_TAP_TIME_UTC", jOptLong);
                                }
                                Bundle bundle3 = c9479aM40309b.f35462d;
                                if (bundle3 != null) {
                                    bundle3.putString("com.facebook.platform.APPLINK_TAP_TIME_UTC", Long.toString(jOptLong));
                                    if (strOptString2 != null) {
                                        try {
                                            jSONObject = c9479aM40309b.f35461c;
                                            if (jSONObject != null) {
                                                jSONObject.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                            }
                                            bundle = c9479aM40309b.f35462d;
                                            if (bundle != null) {
                                                bundle.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                                if (strOptString3 != null) {
                                                    try {
                                                        jSONObject2 = c9479aM40309b.f35461c;
                                                        if (jSONObject2 != null) {
                                                            jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                        }
                                                        bundle2 = c9479aM40309b.f35462d;
                                                        if (bundle2 != null) {
                                                            bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                        }
                                                    } catch (JSONException unused) {
                                                        C6124U.m26105l0(f35457g, "Unable to put app link URL in AppLinkData.arguments");
                                                    }
                                                }
                                            } else if (strOptString3 != null) {
                                                jSONObject2 = c9479aM40309b.f35461c;
                                                if (jSONObject2 != null) {
                                                    jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                }
                                                bundle2 = c9479aM40309b.f35462d;
                                                if (bundle2 != null) {
                                                    bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                }
                                            }
                                        } catch (JSONException unused2) {
                                            C6124U.m26105l0(f35457g, "Unable to put app link class name in AppLinkData.arguments");
                                        }
                                    } else if (strOptString3 != null) {
                                        jSONObject2 = c9479aM40309b.f35461c;
                                        if (jSONObject2 != null) {
                                            jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                        bundle2 = c9479aM40309b.f35462d;
                                        if (bundle2 != null) {
                                            bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                    }
                                } else if (strOptString2 != null) {
                                    jSONObject = c9479aM40309b.f35461c;
                                    if (jSONObject != null) {
                                        jSONObject.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                    }
                                    bundle = c9479aM40309b.f35462d;
                                    if (bundle != null) {
                                        bundle.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                        if (strOptString3 != null) {
                                            jSONObject2 = c9479aM40309b.f35461c;
                                            if (jSONObject2 != null) {
                                                jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                            }
                                            bundle2 = c9479aM40309b.f35462d;
                                            if (bundle2 != null) {
                                                bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                            }
                                        }
                                    } else if (strOptString3 != null) {
                                        jSONObject2 = c9479aM40309b.f35461c;
                                        if (jSONObject2 != null) {
                                            jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                        bundle2 = c9479aM40309b.f35462d;
                                        if (bundle2 != null) {
                                            bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                    }
                                } else if (strOptString3 != null) {
                                    jSONObject2 = c9479aM40309b.f35461c;
                                    if (jSONObject2 != null) {
                                        jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                    bundle2 = c9479aM40309b.f35462d;
                                    if (bundle2 != null) {
                                        bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                }
                            } catch (JSONException unused3) {
                                C6124U.m26105l0(f35457g, "Unable to put tap time in AppLinkData.arguments");
                            }
                        } else if (strOptString2 != null) {
                            jSONObject = c9479aM40309b.f35461c;
                            if (jSONObject != null) {
                                jSONObject.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                            }
                            bundle = c9479aM40309b.f35462d;
                            if (bundle != null) {
                                bundle.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                if (strOptString3 != null) {
                                    jSONObject2 = c9479aM40309b.f35461c;
                                    if (jSONObject2 != null) {
                                        jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                    bundle2 = c9479aM40309b.f35462d;
                                    if (bundle2 != null) {
                                        bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                }
                            } else if (strOptString3 != null) {
                                jSONObject2 = c9479aM40309b.f35461c;
                                if (jSONObject2 != null) {
                                    jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                }
                                bundle2 = c9479aM40309b.f35462d;
                                if (bundle2 != null) {
                                    bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                }
                            }
                        } else if (strOptString3 != null) {
                            jSONObject2 = c9479aM40309b.f35461c;
                            if (jSONObject2 != null) {
                                jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                            }
                            bundle2 = c9479aM40309b.f35462d;
                            if (bundle2 != null) {
                                bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                            }
                        }
                    }
                }
            } catch (Exception unused4) {
                C6124U.m26105l0(f35457g, "Unable to fetch deferred applink from server");
            }
            bVar.mo21997a(c9479aM40309b);
        } catch (JSONException e10) {
            throw new C5106z("An error occurred while preparing deferred app link", e10);
        }
    }

    /* JADX INFO: renamed from: f */
    private static JSONObject m40313f(Uri uri) {
        if (C7754a.m33777c(C9479a.class) || uri == null) {
            return null;
        }
        try {
            String queryParameter = uri.getQueryParameter("al_applink_data");
            if (queryParameter == null) {
                return null;
            }
            try {
                return new JSONObject(queryParameter);
            } catch (JSONException unused) {
                return null;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9479a.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    private static Bundle m40314h(JSONObject jSONObject) throws JSONException {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONObject) {
                bundle.putBundle(next, m40314h((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                int i10 = 0;
                if (jSONArray.length() == 0) {
                    bundle.putStringArray(next, new String[0]);
                } else {
                    Object obj2 = jSONArray.get(0);
                    if (obj2 instanceof JSONObject) {
                        Bundle[] bundleArr = new Bundle[jSONArray.length()];
                        while (i10 < jSONArray.length()) {
                            bundleArr[i10] = m40314h(jSONArray.getJSONObject(i10));
                            i10++;
                        }
                        bundle.putParcelableArray(next, bundleArr);
                    } else {
                        if (obj2 instanceof JSONArray) {
                            throw new C5106z("Nested arrays are not supported.");
                        }
                        String[] strArr = new String[jSONArray.length()];
                        while (i10 < jSONArray.length()) {
                            strArr[i10] = jSONArray.get(i10).toString();
                            i10++;
                        }
                        bundle.putStringArray(next, strArr);
                    }
                }
            } else {
                bundle.putString(next, obj.toString());
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: g */
    public Uri m40315g() {
        return this.f35460b;
    }
}
