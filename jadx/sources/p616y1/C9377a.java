package p616y1;

import android.util.Patterns;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.io.FileInputStream;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p430j3.C7754a;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: y1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9377a {

    /* JADX INFO: renamed from: a */
    public static final C9377a f35198a = new C9377a();

    /* JADX INFO: renamed from: b */
    private static Map f35199b;

    /* JADX INFO: renamed from: c */
    private static Map f35200c;

    /* JADX INFO: renamed from: d */
    private static Map f35201d;

    /* JADX INFO: renamed from: e */
    private static JSONObject f35202e;

    /* JADX INFO: renamed from: f */
    private static boolean f35203f;

    private C9377a() {
    }

    /* JADX INFO: renamed from: a */
    public static final float[] m39956a(JSONObject viewHierarchy, String appName) {
        if (C7754a.m33777c(C9377a.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(viewHierarchy, "viewHierarchy");
            Intrinsics.checkNotNullParameter(appName, "appName");
            if (!f35203f) {
                return null;
            }
            float[] fArr = new float[30];
            for (int i10 = 0; i10 < 30; i10++) {
                fArr[i10] = 0.0f;
            }
            try {
                String lowerCase = appName.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
                JSONObject jSONObject = new JSONObject(viewHierarchy.optJSONObject("view").toString());
                String screenName = viewHierarchy.optString("screenname");
                JSONArray jSONArray = new JSONArray();
                C9377a c9377a = f35198a;
                c9377a.m39965j(jSONObject, jSONArray);
                c9377a.m39968m(fArr, c9377a.m39964i(jSONObject));
                JSONObject jSONObjectM39957b = c9377a.m39957b(jSONObject);
                if (jSONObjectM39957b == null) {
                    return null;
                }
                Intrinsics.checkNotNullExpressionValue(screenName, "screenName");
                String string = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "viewTree.toString()");
                c9377a.m39968m(fArr, c9377a.m39963h(jSONObjectM39957b, jSONArray, screenName, string, lowerCase));
            } catch (JSONException unused) {
            }
            return fArr;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9377a.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private final JSONObject m39957b(JSONObject jSONObject) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return jSONObject;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "children.getJSONObject(i)");
                JSONObject jSONObjectM39957b = m39957b(jSONObject2);
                if (jSONObjectM39957b != null) {
                    return jSONObjectM39957b;
                }
            }
        } catch (JSONException unused) {
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final String m39958c(String buttonText, String activityName, String appName) {
        if (C7754a.m33777c(C9377a.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            Intrinsics.checkNotNullParameter(appName, "appName");
            String lowerCase = (appName + " | " + activityName + ", " + buttonText).toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
            return lowerCase;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9377a.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m39959d(File file) {
        if (C7754a.m33777c(C9377a.class)) {
            return;
        }
        try {
            try {
                f35202e = new JSONObject();
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                f35202e = new JSONObject(new String(bArr, Charsets.UTF_8));
                f35199b = AbstractC7944L.m34336l(AbstractC8213r.m35247a("ENGLISH", "1"), AbstractC8213r.m35247a("GERMAN", "2"), AbstractC8213r.m35247a("SPANISH", "3"), AbstractC8213r.m35247a("JAPANESE", "4"));
                f35200c = AbstractC7944L.m34336l(AbstractC8213r.m35247a("VIEW_CONTENT", "0"), AbstractC8213r.m35247a("SEARCH", "1"), AbstractC8213r.m35247a("ADD_TO_CART", "2"), AbstractC8213r.m35247a("ADD_TO_WISHLIST", "3"), AbstractC8213r.m35247a("INITIATE_CHECKOUT", "4"), AbstractC8213r.m35247a("ADD_PAYMENT_INFO", "5"), AbstractC8213r.m35247a("PURCHASE", "6"), AbstractC8213r.m35247a("LEAD", "7"), AbstractC8213r.m35247a("COMPLETE_REGISTRATION", "8"));
                f35201d = AbstractC7944L.m34336l(AbstractC8213r.m35247a("BUTTON_TEXT", "1"), AbstractC8213r.m35247a("PAGE_TITLE", "2"), AbstractC8213r.m35247a("RESOLVED_DOCUMENT_LINK", "3"), AbstractC8213r.m35247a("BUTTON_ID", "4"));
                f35203f = true;
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9377a.class);
        }
    }

    /* JADX INFO: renamed from: e */
    private final boolean m39960e(JSONObject jSONObject) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            return ((jSONObject.optInt("classtypebitmask") & 1) << 5) > 0;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m39961f() {
        if (C7754a.m33777c(C9377a.class)) {
            return false;
        }
        try {
            return f35203f;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9377a.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    private final boolean m39962g(String[] strArr, String[] strArr2) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (StringsKt.m34864Q(str2, str, false, 2, null)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    private final float[] m39963h(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, String str3) {
        float f10;
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i10 = 0; i10 < 30; i10++) {
                fArr[i10] = 0.0f;
            }
            int length = jSONArray.length();
            float f11 = 1.0f;
            fArr[3] = length > 1 ? length - 1.0f : 0.0f;
            try {
                int length2 = jSONArray.length();
                int i11 = 0;
                while (i11 < length2) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                    f10 = f11;
                    try {
                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "siblings.getJSONObject(i)");
                        if (m39960e(jSONObject2)) {
                            fArr[9] = fArr[9] + f10;
                        }
                        i11++;
                        f11 = f10;
                    } catch (JSONException unused) {
                    }
                }
            } catch (JSONException unused2) {
            }
            f10 = f11;
            fArr[13] = -1.0f;
            fArr[14] = -1.0f;
            String str4 = str + '|' + str3;
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            m39969n(jSONObject, sb3, sb2);
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "hintSB.toString()");
            String string2 = sb3.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "textSB.toString()");
            fArr[15] = m39967l("ENGLISH", "COMPLETE_REGISTRATION", "BUTTON_TEXT", string2) ? f10 : 0.0f;
            fArr[16] = m39967l("ENGLISH", "COMPLETE_REGISTRATION", "PAGE_TITLE", str4) ? f10 : 0.0f;
            fArr[17] = m39967l("ENGLISH", "COMPLETE_REGISTRATION", "BUTTON_ID", string) ? f10 : 0.0f;
            fArr[18] = StringsKt.m34864Q(str2, "password", false, 2, null) ? f10 : 0.0f;
            fArr[19] = m39966k("(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)", str2) ? f10 : 0.0f;
            fArr[20] = m39966k("(?i)(sign in)|login|signIn", str2) ? f10 : 0.0f;
            fArr[21] = m39966k("(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)", str2) ? f10 : 0.0f;
            fArr[22] = m39967l("ENGLISH", "PURCHASE", "BUTTON_TEXT", string2) ? f10 : 0.0f;
            fArr[24] = m39967l("ENGLISH", "PURCHASE", "PAGE_TITLE", str4) ? f10 : 0.0f;
            fArr[25] = m39966k("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart", string2) ? f10 : 0.0f;
            fArr[27] = m39966k("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy", str4) ? f10 : 0.0f;
            fArr[28] = m39967l("ENGLISH", "LEAD", "BUTTON_TEXT", string2) ? f10 : 0.0f;
            fArr[29] = m39967l("ENGLISH", "LEAD", "PAGE_TITLE", str4) ? f10 : 0.0f;
            return fArr;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    private final float[] m39964i(JSONObject jSONObject) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i10 = 0; i10 < 30; i10++) {
                fArr[i10] = 0.0f;
            }
            String strOptString = jSONObject.optString("text");
            Intrinsics.checkNotNullExpressionValue(strOptString, "node.optString(TEXT_KEY)");
            String lowerCase = strOptString.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
            String strOptString2 = jSONObject.optString("hint");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "node.optString(HINT_KEY)");
            String lowerCase2 = strOptString2.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase()");
            String strOptString3 = jSONObject.optString("classname");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "node.optString(CLASS_NAME_KEY)");
            String lowerCase3 = strOptString3.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "this as java.lang.String).toLowerCase()");
            int iOptInt = jSONObject.optInt("inputtype", -1);
            String[] strArr = {lowerCase, lowerCase2};
            if (m39962g(new String[]{"$", "amount", FirebaseAnalytics.Param.PRICE, "total"}, strArr)) {
                fArr[0] = fArr[0] + 1.0f;
            }
            if (m39962g(new String[]{"password", "pwd"}, strArr)) {
                fArr[1] = fArr[1] + 1.0f;
            }
            if (m39962g(new String[]{"tel", "phone"}, strArr)) {
                fArr[2] = fArr[2] + 1.0f;
            }
            if (m39962g(new String[]{FirebaseAnalytics.Event.SEARCH}, strArr)) {
                fArr[4] = fArr[4] + 1.0f;
            }
            if (iOptInt >= 0) {
                fArr[5] = fArr[5] + 1.0f;
            }
            if (iOptInt == 2 || iOptInt == 3) {
                fArr[6] = fArr[6] + 1.0f;
            }
            if (iOptInt == 32 || Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                fArr[7] = fArr[7] + 1.0f;
            }
            if (StringsKt.m34864Q(lowerCase3, "checkbox", false, 2, null)) {
                fArr[8] = fArr[8] + 1.0f;
            }
            if (m39962g(new String[]{"complete", "confirm", "done", "submit"}, new String[]{lowerCase})) {
                fArr[10] = fArr[10] + 1.0f;
            }
            if (StringsKt.m34864Q(lowerCase3, "radio", false, 2, null) && StringsKt.m34864Q(lowerCase3, "button", false, 2, null)) {
                fArr[12] = fArr[12] + 1.0f;
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
                int length = jSONArrayOptJSONArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i11);
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "childViews.getJSONObject(i)");
                    m39968m(fArr, m39964i(jSONObject2));
                }
            } catch (JSONException unused) {
            }
            return fArr;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    private final boolean m39965j(JSONObject jSONObject, JSONArray jSONArray) {
        boolean z10;
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return true;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            int length = jSONArrayOptJSONArray.length();
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    z10 = false;
                    break;
                }
                if (jSONArrayOptJSONArray.getJSONObject(i10).optBoolean("is_interacted")) {
                    z10 = true;
                    break;
                }
                i10++;
            }
            boolean z11 = z10;
            JSONArray jSONArray2 = new JSONArray();
            if (z10) {
                int length2 = jSONArrayOptJSONArray.length();
                for (int i11 = 0; i11 < length2; i11++) {
                    jSONArray.put(jSONArrayOptJSONArray.getJSONObject(i11));
                }
                return z11;
            }
            int length3 = jSONArrayOptJSONArray.length();
            for (int i12 = 0; i12 < length3; i12++) {
                JSONObject child = jSONArrayOptJSONArray.getJSONObject(i12);
                Intrinsics.checkNotNullExpressionValue(child, "child");
                if (m39965j(child, jSONArray)) {
                    jSONArray2.put(child);
                    z11 = true;
                }
            }
            jSONObject.put("childviews", jSONArray2);
            return z11;
        } catch (JSONException unused) {
            return false;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: k */
    private final boolean m39966k(String str, String str2) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            return Pattern.compile(str).matcher(str2).find();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: l */
    private final boolean m39967l(String str, String str2, String str3, String str4) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            JSONObject jSONObject = f35202e;
            String strOptString = null;
            Map map = null;
            strOptString = null;
            strOptString = null;
            strOptString = null;
            strOptString = null;
            if (jSONObject == null) {
                Intrinsics.m34635t("rules");
                jSONObject = null;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("rulesForLanguage");
            if (jSONObjectOptJSONObject3 != null) {
                Map map2 = f35199b;
                if (map2 == null) {
                    Intrinsics.m34635t("languageInfo");
                    map2 = null;
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject((String) map2.get(str));
                if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("rulesForEvent")) != null) {
                    Map map3 = f35200c;
                    if (map3 == null) {
                        Intrinsics.m34635t("eventInfo");
                        map3 = null;
                    }
                    JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject.optJSONObject((String) map3.get(str2));
                    if (jSONObjectOptJSONObject5 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject5.optJSONObject("positiveRules")) != null) {
                        Map map4 = f35201d;
                        if (map4 == null) {
                            Intrinsics.m34635t("textTypeInfo");
                        } else {
                            map = map4;
                        }
                        strOptString = jSONObjectOptJSONObject2.optString((String) map.get(str3));
                    }
                }
            }
            if (strOptString == null) {
                return false;
            }
            return m39966k(strOptString, str4);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: m */
    private final void m39968m(float[] fArr, float[] fArr2) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            int length = fArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                fArr[i10] = fArr[i10] + fArr2[i10];
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: n */
    private final void m39969n(JSONObject jSONObject, StringBuilder sb2, StringBuilder sb3) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            String strOptString = jSONObject.optString("text", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "view.optString(TEXT_KEY, \"\")");
            String lowerCase = strOptString.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
            String strOptString2 = jSONObject.optString("hint", "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "view.optString(HINT_KEY, \"\")");
            String lowerCase2 = strOptString2.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase()");
            if (lowerCase.length() > 0) {
                sb2.append(lowerCase);
                sb2.append(" ");
            }
            if (lowerCase2.length() > 0) {
                sb3.append(lowerCase2);
                sb3.append(" ");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    JSONObject currentChildView = jSONArrayOptJSONArray.getJSONObject(i10);
                    Intrinsics.checkNotNullExpressionValue(currentChildView, "currentChildView");
                    m39969n(currentChildView, sb2, sb3);
                } catch (JSONException unused) {
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }
}
