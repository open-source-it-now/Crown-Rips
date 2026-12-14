package p553t1;

import android.os.Build;
import android.os.Bundle;
import com.facebook.C4322M;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONObject;
import p366e3.C6105A;
import p366e3.C6124U;
import p366e3.C6153w;
import p430j3.C7754a;

/* JADX INFO: renamed from: t1.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9027d {

    /* JADX INFO: renamed from: b */
    private static boolean f33856b;

    /* JADX INFO: renamed from: c */
    private static JSONArray f33857c;

    /* JADX INFO: renamed from: a */
    public static final C9027d f33855a = new C9027d();

    /* JADX INFO: renamed from: d */
    private static String[] f33858d = {"event", "_locale", "_appVersion", "_deviceOS", "_platform", "_deviceModel", "_nativeAppID", "_nativeAppShortVersion", "_timezone", "_carrier", "_deviceOSTypeName", "_deviceOSVersion", "_remainingDiskGB"};

    private C9027d() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m38681a() {
        if (C7754a.m33777c(C9027d.class)) {
            return;
        }
        try {
            f33855a.m38687g();
            if (f33857c != null) {
                f33856b = true;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9027d.class);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m38682b(Bundle params, String event) {
        if (C7754a.m33777c(C9027d.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(event, "event");
            params.putString("event", event);
            StringBuilder sb2 = new StringBuilder();
            C6124U c6124u = C6124U.f23183a;
            Locale localeM26133J = c6124u.m26133J();
            String language = localeM26133J != null ? localeM26133J.getLanguage() : null;
            String str = "";
            if (language == null) {
                language = "";
            }
            sb2.append(language);
            sb2.append('_');
            Locale localeM26133J2 = c6124u.m26133J();
            String country = localeM26133J2 != null ? localeM26133J2.getCountry() : null;
            if (country == null) {
                country = "";
            }
            sb2.append(country);
            params.putString("_locale", sb2.toString());
            String strM26134R = c6124u.m26134R();
            if (strM26134R == null) {
                strM26134R = "";
            }
            params.putString("_appVersion", strM26134R);
            params.putString("_deviceOS", "ANDROID");
            params.putString("_platform", "mobile");
            String str2 = Build.MODEL;
            if (str2 == null) {
                str2 = "";
            }
            params.putString("_deviceModel", str2);
            params.putString("_nativeAppID", C4322M.m19015n());
            String strM26134R2 = c6124u.m26134R();
            if (strM26134R2 != null) {
                str = strM26134R2;
            }
            params.putString("_nativeAppShortVersion", str);
            params.putString("_timezone", c6124u.m26132E());
            params.putString("_carrier", c6124u.m26136z());
            params.putString("_deviceOSTypeName", "ANDROID");
            params.putString("_deviceOSVersion", Build.VERSION.RELEASE);
            params.putLong("_remainingDiskGB", c6124u.m26135x());
        } catch (Throwable th) {
            C7754a.m33776b(th, C9027d.class);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m38683c(JSONObject logic) {
        if (C7754a.m33777c(C9027d.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(logic, "logic");
            Iterator<String> itKeys = logic.keys();
            if (itKeys.hasNext()) {
                return itKeys.next();
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9027d.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m38684d(Bundle bundle) {
        String strOptString;
        if (C7754a.m33777c(C9027d.class)) {
            return null;
        }
        try {
            JSONArray jSONArray = f33857c;
            if (jSONArray == null) {
                return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
            }
            if (jSONArray != null && jSONArray.length() == 0) {
                return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
            }
            JSONArray jSONArray2 = f33857c;
            Intrinsics.m34620e(jSONArray2, "null cannot be cast to non-null type org.json.JSONArray");
            ArrayList arrayList = new ArrayList();
            int length = jSONArray2.length();
            for (int i10 = 0; i10 < length; i10++) {
                String strOptString2 = jSONArray2.optString(i10);
                if (strOptString2 != null) {
                    JSONObject jSONObject = new JSONObject(strOptString2);
                    long jOptLong = jSONObject.optLong("id");
                    if (jOptLong != 0 && (strOptString = jSONObject.optString("rule")) != null && m38686f(strOptString, bundle)) {
                        arrayList.add(Long.valueOf(jOptLong));
                    }
                }
            }
            String string = new JSONArray((Collection) arrayList).toString();
            Intrinsics.checkNotNullExpressionValue(string, "JSONArray(res).toString()");
            return string;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9027d.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final ArrayList m38685e(JSONArray jSONArray) {
        if (C7754a.m33777c(C9027d.class) || jSONArray == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                arrayList.add(jSONArray.get(i10).toString());
            }
            return arrayList;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9027d.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m38686f(String str, Bundle bundle) {
        if (!C7754a.m33777c(C9027d.class) && str != null && bundle != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strM38683c = m38683c(jSONObject);
                if (strM38683c == null) {
                    return false;
                }
                Object obj = jSONObject.get(strM38683c);
                int iHashCode = strM38683c.hashCode();
                if (iHashCode != 3555) {
                    if (iHashCode != 96727) {
                        if (iHashCode == 109267 && strM38683c.equals("not")) {
                            return !m38686f(obj.toString(), bundle);
                        }
                    } else if (strM38683c.equals("and")) {
                        JSONArray jSONArray = (JSONArray) obj;
                        if (jSONArray == null) {
                            return false;
                        }
                        int length = jSONArray.length();
                        for (int i10 = 0; i10 < length; i10++) {
                            if (!m38686f(jSONArray.get(i10).toString(), bundle)) {
                                return false;
                            }
                        }
                        return true;
                    }
                } else if (strM38683c.equals("or")) {
                    JSONArray jSONArray2 = (JSONArray) obj;
                    if (jSONArray2 == null) {
                        return false;
                    }
                    int length2 = jSONArray2.length();
                    for (int i11 = 0; i11 < length2; i11++) {
                        if (m38686f(jSONArray2.get(i11).toString(), bundle)) {
                            return true;
                        }
                    }
                    return false;
                }
                JSONObject jSONObject2 = (JSONObject) obj;
                if (jSONObject2 == null) {
                    return false;
                }
                return m38690j(strM38683c, jSONObject2, bundle);
            } catch (Throwable th) {
                C7754a.m33776b(th, C9027d.class);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    private final void m38687g() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C6153w c6153wM25914v = C6105A.m25914v(C4322M.m19015n(), false);
            if (c6153wM25914v == null) {
                return;
            }
            f33857c = c6153wM25914v.m26347k();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m38688h(Bundle bundle, String event) {
        if (C7754a.m33777c(C9027d.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(event, "event");
            if (!f33856b || bundle == null) {
                return;
            }
            try {
                m38682b(bundle, event);
                bundle.putString("_audiencePropertyIds", m38684d(bundle));
                bundle.putString("cs_maca", "1");
                m38689i(bundle);
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9027d.class);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m38689i(Bundle params) {
        if (C7754a.m33777c(C9027d.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(params, "params");
            for (String str : f33858d) {
                params.remove(str);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9027d.class);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:104:0x01a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:110:0x01bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:111:0x01be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:117:0x01d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:118:0x01da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:129:0x0208 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:130:0x0209 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:135:0x0216 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:136:0x0217 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:5:0x000a, B:8:0x001b, B:11:0x0036, B:20:0x004b, B:27:0x0066, B:28:0x006b, B:30:0x0070, B:33:0x007a, B:35:0x0093, B:38:0x009d, B:42:0x00a9, B:136:0x0217, B:139:0x021e, B:140:0x0222, B:142:0x0228, B:45:0x00b3, B:48:0x00bd, B:50:0x00d6, B:151:0x0257, B:154:0x025e, B:155:0x0262, B:157:0x0268, B:53:0x00e0, B:56:0x00ea, B:58:0x0103, B:108:0x01b3, B:61:0x010d, B:101:0x0197, B:64:0x0117, B:91:0x0171, B:67:0x0121, B:70:0x012b, B:127:0x01f8, B:73:0x0135, B:76:0x013f, B:198:0x0316, B:79:0x0149, B:115:0x01c9, B:82:0x0153, B:85:0x015d, B:122:0x01e5, B:88:0x0167, B:95:0x0183, B:98:0x018d, B:105:0x01a9, B:112:0x01bf, B:119:0x01db, B:124:0x01ee, B:131:0x020a, B:146:0x024a, B:161:0x028a, B:164:0x0294, B:168:0x02b0, B:171:0x02ba, B:173:0x02c3, B:191:0x0301, B:176:0x02cc, B:179:0x02d5, B:181:0x02e3, B:184:0x02ec, B:186:0x02f5, B:193:0x030a, B:200:0x031f, B:203:0x0328, B:23:0x005c), top: B:209:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:138:0x021d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:139:0x021e A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:5:0x000a, B:8:0x001b, B:11:0x0036, B:20:0x004b, B:27:0x0066, B:28:0x006b, B:30:0x0070, B:33:0x007a, B:35:0x0093, B:38:0x009d, B:42:0x00a9, B:136:0x0217, B:139:0x021e, B:140:0x0222, B:142:0x0228, B:45:0x00b3, B:48:0x00bd, B:50:0x00d6, B:151:0x0257, B:154:0x025e, B:155:0x0262, B:157:0x0268, B:53:0x00e0, B:56:0x00ea, B:58:0x0103, B:108:0x01b3, B:61:0x010d, B:101:0x0197, B:64:0x0117, B:91:0x0171, B:67:0x0121, B:70:0x012b, B:127:0x01f8, B:73:0x0135, B:76:0x013f, B:198:0x0316, B:79:0x0149, B:115:0x01c9, B:82:0x0153, B:85:0x015d, B:122:0x01e5, B:88:0x0167, B:95:0x0183, B:98:0x018d, B:105:0x01a9, B:112:0x01bf, B:119:0x01db, B:124:0x01ee, B:131:0x020a, B:146:0x024a, B:161:0x028a, B:164:0x0294, B:168:0x02b0, B:171:0x02ba, B:173:0x02c3, B:191:0x0301, B:176:0x02cc, B:179:0x02d5, B:181:0x02e3, B:184:0x02ec, B:186:0x02f5, B:193:0x030a, B:200:0x031f, B:203:0x0328, B:23:0x005c), top: B:209:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0228 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:5:0x000a, B:8:0x001b, B:11:0x0036, B:20:0x004b, B:27:0x0066, B:28:0x006b, B:30:0x0070, B:33:0x007a, B:35:0x0093, B:38:0x009d, B:42:0x00a9, B:136:0x0217, B:139:0x021e, B:140:0x0222, B:142:0x0228, B:45:0x00b3, B:48:0x00bd, B:50:0x00d6, B:151:0x0257, B:154:0x025e, B:155:0x0262, B:157:0x0268, B:53:0x00e0, B:56:0x00ea, B:58:0x0103, B:108:0x01b3, B:61:0x010d, B:101:0x0197, B:64:0x0117, B:91:0x0171, B:67:0x0121, B:70:0x012b, B:127:0x01f8, B:73:0x0135, B:76:0x013f, B:198:0x0316, B:79:0x0149, B:115:0x01c9, B:82:0x0153, B:85:0x015d, B:122:0x01e5, B:88:0x0167, B:95:0x0183, B:98:0x018d, B:105:0x01a9, B:112:0x01bf, B:119:0x01db, B:124:0x01ee, B:131:0x020a, B:146:0x024a, B:161:0x028a, B:164:0x0294, B:168:0x02b0, B:171:0x02ba, B:173:0x02c3, B:191:0x0301, B:176:0x02cc, B:179:0x02d5, B:181:0x02e3, B:184:0x02ec, B:186:0x02f5, B:193:0x030a, B:200:0x031f, B:203:0x0328, B:23:0x005c), top: B:209:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0268 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:5:0x000a, B:8:0x001b, B:11:0x0036, B:20:0x004b, B:27:0x0066, B:28:0x006b, B:30:0x0070, B:33:0x007a, B:35:0x0093, B:38:0x009d, B:42:0x00a9, B:136:0x0217, B:139:0x021e, B:140:0x0222, B:142:0x0228, B:45:0x00b3, B:48:0x00bd, B:50:0x00d6, B:151:0x0257, B:154:0x025e, B:155:0x0262, B:157:0x0268, B:53:0x00e0, B:56:0x00ea, B:58:0x0103, B:108:0x01b3, B:61:0x010d, B:101:0x0197, B:64:0x0117, B:91:0x0171, B:67:0x0121, B:70:0x012b, B:127:0x01f8, B:73:0x0135, B:76:0x013f, B:198:0x0316, B:79:0x0149, B:115:0x01c9, B:82:0x0153, B:85:0x015d, B:122:0x01e5, B:88:0x0167, B:95:0x0183, B:98:0x018d, B:105:0x01a9, B:112:0x01bf, B:119:0x01db, B:124:0x01ee, B:131:0x020a, B:146:0x024a, B:161:0x028a, B:164:0x0294, B:168:0x02b0, B:171:0x02ba, B:173:0x02c3, B:191:0x0301, B:176:0x02cc, B:179:0x02d5, B:181:0x02e3, B:184:0x02ec, B:186:0x02f5, B:193:0x030a, B:200:0x031f, B:203:0x0328, B:23:0x005c), top: B:209:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:190:0x0300 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:191:0x0301 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:5:0x000a, B:8:0x001b, B:11:0x0036, B:20:0x004b, B:27:0x0066, B:28:0x006b, B:30:0x0070, B:33:0x007a, B:35:0x0093, B:38:0x009d, B:42:0x00a9, B:136:0x0217, B:139:0x021e, B:140:0x0222, B:142:0x0228, B:45:0x00b3, B:48:0x00bd, B:50:0x00d6, B:151:0x0257, B:154:0x025e, B:155:0x0262, B:157:0x0268, B:53:0x00e0, B:56:0x00ea, B:58:0x0103, B:108:0x01b3, B:61:0x010d, B:101:0x0197, B:64:0x0117, B:91:0x0171, B:67:0x0121, B:70:0x012b, B:127:0x01f8, B:73:0x0135, B:76:0x013f, B:198:0x0316, B:79:0x0149, B:115:0x01c9, B:82:0x0153, B:85:0x015d, B:122:0x01e5, B:88:0x0167, B:95:0x0183, B:98:0x018d, B:105:0x01a9, B:112:0x01bf, B:119:0x01db, B:124:0x01ee, B:131:0x020a, B:146:0x024a, B:161:0x028a, B:164:0x0294, B:168:0x02b0, B:171:0x02ba, B:173:0x02c3, B:191:0x0301, B:176:0x02cc, B:179:0x02d5, B:181:0x02e3, B:184:0x02ec, B:186:0x02f5, B:193:0x030a, B:200:0x031f, B:203:0x0328, B:23:0x005c), top: B:209:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:197:0x0315 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:198:0x0316 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:5:0x000a, B:8:0x001b, B:11:0x0036, B:20:0x004b, B:27:0x0066, B:28:0x006b, B:30:0x0070, B:33:0x007a, B:35:0x0093, B:38:0x009d, B:42:0x00a9, B:136:0x0217, B:139:0x021e, B:140:0x0222, B:142:0x0228, B:45:0x00b3, B:48:0x00bd, B:50:0x00d6, B:151:0x0257, B:154:0x025e, B:155:0x0262, B:157:0x0268, B:53:0x00e0, B:56:0x00ea, B:58:0x0103, B:108:0x01b3, B:61:0x010d, B:101:0x0197, B:64:0x0117, B:91:0x0171, B:67:0x0121, B:70:0x012b, B:127:0x01f8, B:73:0x0135, B:76:0x013f, B:198:0x0316, B:79:0x0149, B:115:0x01c9, B:82:0x0153, B:85:0x015d, B:122:0x01e5, B:88:0x0167, B:95:0x0183, B:98:0x018d, B:105:0x01a9, B:112:0x01bf, B:119:0x01db, B:124:0x01ee, B:131:0x020a, B:146:0x024a, B:161:0x028a, B:164:0x0294, B:168:0x02b0, B:171:0x02ba, B:173:0x02c3, B:191:0x0301, B:176:0x02cc, B:179:0x02d5, B:181:0x02e3, B:184:0x02ec, B:186:0x02f5, B:193:0x030a, B:200:0x031f, B:203:0x0328, B:23:0x005c), top: B:209:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:211:0x0248 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:? A[LOOP:0: B:140:0x0222->B:212:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0288 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:? A[LOOP:1: B:155:0x0262->B:215:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x005c A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:5:0x000a, B:8:0x001b, B:11:0x0036, B:20:0x004b, B:27:0x0066, B:28:0x006b, B:30:0x0070, B:33:0x007a, B:35:0x0093, B:38:0x009d, B:42:0x00a9, B:136:0x0217, B:139:0x021e, B:140:0x0222, B:142:0x0228, B:45:0x00b3, B:48:0x00bd, B:50:0x00d6, B:151:0x0257, B:154:0x025e, B:155:0x0262, B:157:0x0268, B:53:0x00e0, B:56:0x00ea, B:58:0x0103, B:108:0x01b3, B:61:0x010d, B:101:0x0197, B:64:0x0117, B:91:0x0171, B:67:0x0121, B:70:0x012b, B:127:0x01f8, B:73:0x0135, B:76:0x013f, B:198:0x0316, B:79:0x0149, B:115:0x01c9, B:82:0x0153, B:85:0x015d, B:122:0x01e5, B:88:0x0167, B:95:0x0183, B:98:0x018d, B:105:0x01a9, B:112:0x01bf, B:119:0x01db, B:124:0x01ee, B:131:0x020a, B:146:0x024a, B:161:0x028a, B:164:0x0294, B:168:0x02b0, B:171:0x02ba, B:173:0x02c3, B:191:0x0301, B:176:0x02cc, B:179:0x02d5, B:181:0x02e3, B:184:0x02ec, B:186:0x02f5, B:193:0x030a, B:200:0x031f, B:203:0x0328, B:23:0x005c), top: B:209:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x0065 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x0181 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:94:0x0182 A[RETURN] */
    /* JADX INFO: renamed from: j */
    public static final boolean m38690j(String variable, JSONObject values, Bundle bundle) {
        Object obj;
        String lowerCase;
        String lowerCase2;
        String lowerCase3;
        String lowerCase4;
        if (C7754a.m33777c(C9027d.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(variable, "variable");
            Intrinsics.checkNotNullParameter(values, "values");
            String strM38683c = m38683c(values);
            if (strM38683c == null) {
                return false;
            }
            String string = values.get(strM38683c).toString();
            ArrayList<String> arrayListM38685e = m38685e(values.optJSONArray(strM38683c));
            if (Intrinsics.m34617b(strM38683c, "exists")) {
                return bundle != null && bundle.containsKey(variable) == Boolean.parseBoolean(string);
            }
            if (bundle != null) {
                String lowerCase5 = variable.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase5, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                obj = bundle.get(lowerCase5);
                if (obj == null) {
                    if (bundle != null) {
                        obj = bundle.get(variable);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        return false;
                    }
                }
            } else {
                if (bundle != null) {
                    obj = bundle.get(variable);
                } else {
                    obj = null;
                }
                if (obj == null) {
                    return false;
                }
            }
            switch (strM38683c.hashCode()) {
                case -1729128927:
                    if (strM38683c.equals("i_not_contains")) {
                        String string2 = obj.toString();
                        Locale locale = Locale.ROOT;
                        String lowerCase6 = string2.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase6, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        String lowerCase7 = string.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase7, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        return !StringsKt.m34864Q(lowerCase6, lowerCase7, false, 2, null);
                    }
                    return false;
                case -1179774633:
                    if (!strM38683c.equals("is_any")) {
                        return false;
                    }
                    if (arrayListM38685e == null) {
                        return false;
                    }
                    return arrayListM38685e.contains(obj.toString());
                case -1039699439:
                    if (!strM38683c.equals("not_in")) {
                        return false;
                    }
                    if (arrayListM38685e == null) {
                        return false;
                    }
                    return arrayListM38685e.contains(obj.toString());
                case -969266188:
                    if (strM38683c.equals("starts_with")) {
                        return StringsKt.m35015K(obj.toString(), string, false, 2, null);
                    }
                    return false;
                case -966353971:
                    if (strM38683c.equals("regex_match")) {
                        return new Regex(string).m34834d(obj.toString());
                    }
                    return false;
                case -665609109:
                    if (!strM38683c.equals("is_not_any")) {
                        return false;
                    }
                    if (arrayListM38685e == null) {
                        return false;
                    }
                    return arrayListM38685e.contains(obj.toString());
                case -567445985:
                    if (strM38683c.equals("contains")) {
                        return StringsKt.m34864Q(obj.toString(), string, false, 2, null);
                    }
                    return false;
                case -327990090:
                    if (!strM38683c.equals("i_str_neq")) {
                        return false;
                    }
                    String string3 = obj.toString();
                    Locale locale2 = Locale.ROOT;
                    String lowerCase8 = string3.toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase8, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    String lowerCase9 = string.toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase9, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    return !Intrinsics.m34617b(lowerCase8, lowerCase9);
                case -159812115:
                    if (!strM38683c.equals("i_is_any")) {
                        return false;
                    }
                    if (arrayListM38685e != null || arrayListM38685e.isEmpty()) {
                        return false;
                    }
                    for (String str : arrayListM38685e) {
                        Locale locale3 = Locale.ROOT;
                        lowerCase = str.toLowerCase(locale3);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        lowerCase2 = obj.toString().toLowerCase(locale3);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        if (Intrinsics.m34617b(lowerCase, lowerCase2)) {
                            return true;
                        }
                    }
                    return false;
                case -92753547:
                    if (!strM38683c.equals("i_str_not_in")) {
                        return false;
                    }
                    if (arrayListM38685e == null) {
                        return false;
                    }
                    if (arrayListM38685e.isEmpty()) {
                        return true;
                    }
                    for (String str2 : arrayListM38685e) {
                        Locale locale4 = Locale.ROOT;
                        lowerCase3 = str2.toLowerCase(locale4);
                        Intrinsics.checkNotNullExpressionValue(lowerCase3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        lowerCase4 = obj.toString().toLowerCase(locale4);
                        Intrinsics.checkNotNullExpressionValue(lowerCase4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        if (Intrinsics.m34617b(lowerCase3, lowerCase4)) {
                            return false;
                        }
                    }
                    return true;
                case 60:
                    if (!strM38683c.equals("<")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) < Double.parseDouble(string)) {
                        return true;
                    }
                    return false;
                case 61:
                    if (!strM38683c.equals("=")) {
                        return false;
                    }
                    return Intrinsics.m34617b(obj.toString(), string);
                case 62:
                    if (!strM38683c.equals(">")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) > Double.parseDouble(string)) {
                        return true;
                    }
                    return false;
                case 1084:
                    if (!strM38683c.equals("!=")) {
                        return false;
                    }
                    if (Intrinsics.m34617b(obj.toString(), string)) {
                        return false;
                    }
                    return true;
                case 1921:
                    if (!strM38683c.equals("<=")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) <= Double.parseDouble(string)) {
                        return true;
                    }
                    return false;
                case 1952:
                    if (!strM38683c.equals("==")) {
                        return false;
                    }
                    return Intrinsics.m34617b(obj.toString(), string);
                case 1983:
                    if (!strM38683c.equals(">=")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) >= Double.parseDouble(string)) {
                        return true;
                    }
                    return false;
                case 3244:
                    if (!strM38683c.equals("eq")) {
                        return false;
                    }
                    return Intrinsics.m34617b(obj.toString(), string);
                case 3294:
                    if (!strM38683c.equals("ge")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) >= Double.parseDouble(string)) {
                        return true;
                    }
                    return false;
                case 3309:
                    if (!strM38683c.equals("gt")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) > Double.parseDouble(string)) {
                        return true;
                    }
                    return false;
                case 3365:
                    if (!strM38683c.equals("in")) {
                        return false;
                    }
                    if (arrayListM38685e == null) {
                        return false;
                    }
                    return arrayListM38685e.contains(obj.toString());
                case 3449:
                    if (!strM38683c.equals("le")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) <= Double.parseDouble(string)) {
                        return true;
                    }
                    return false;
                case 3464:
                    if (!strM38683c.equals("lt")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) < Double.parseDouble(string)) {
                        return true;
                    }
                    return false;
                case 3511:
                    if (!strM38683c.equals("ne")) {
                        return false;
                    }
                    if (Intrinsics.m34617b(obj.toString(), string)) {
                        return true;
                    }
                    return false;
                case 102680:
                    if (!strM38683c.equals("gte")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) >= Double.parseDouble(string)) {
                        return true;
                    }
                    return false;
                case 107485:
                    if (!strM38683c.equals("lte")) {
                        return false;
                    }
                    if (Double.parseDouble(obj.toString()) <= Double.parseDouble(string)) {
                        return true;
                    }
                    return false;
                case 108954:
                    if (!strM38683c.equals("neq")) {
                        return false;
                    }
                    if (Intrinsics.m34617b(obj.toString(), string)) {
                        return true;
                    }
                    return false;
                case 127966736:
                    if (!strM38683c.equals("i_str_eq")) {
                        return false;
                    }
                    String string4 = obj.toString();
                    Locale locale5 = Locale.ROOT;
                    String lowerCase10 = string4.toLowerCase(locale5);
                    Intrinsics.checkNotNullExpressionValue(lowerCase10, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    String lowerCase11 = string.toLowerCase(locale5);
                    Intrinsics.checkNotNullExpressionValue(lowerCase11, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    return Intrinsics.m34617b(lowerCase10, lowerCase11);
                case 127966857:
                    if (!strM38683c.equals("i_str_in")) {
                        return false;
                    }
                    if (arrayListM38685e != null) {
                        return false;
                    }
                    while (r8.hasNext()) {
                        Locale locale6 = Locale.ROOT;
                        lowerCase = str.toLowerCase(locale6);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        lowerCase2 = obj.toString().toLowerCase(locale6);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        if (Intrinsics.m34617b(lowerCase, lowerCase2)) {
                            return true;
                        }
                    }
                    return false;
                case 363990325:
                    if (!strM38683c.equals("i_contains")) {
                        return false;
                    }
                    String string5 = obj.toString();
                    Locale locale7 = Locale.ROOT;
                    String lowerCase12 = string5.toLowerCase(locale7);
                    Intrinsics.checkNotNullExpressionValue(lowerCase12, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    String lowerCase13 = string.toLowerCase(locale7);
                    Intrinsics.checkNotNullExpressionValue(lowerCase13, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    return StringsKt.m34864Q(lowerCase12, lowerCase13, false, 2, null);
                case 1091487233:
                    if (!strM38683c.equals("i_is_not_any")) {
                        return false;
                    }
                    if (arrayListM38685e == null) {
                        return false;
                    }
                    if (arrayListM38685e.isEmpty()) {
                        return true;
                    }
                    while (r8.hasNext()) {
                        Locale locale8 = Locale.ROOT;
                        lowerCase3 = str2.toLowerCase(locale8);
                        Intrinsics.checkNotNullExpressionValue(lowerCase3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        lowerCase4 = obj.toString().toLowerCase(locale8);
                        Intrinsics.checkNotNullExpressionValue(lowerCase4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        if (Intrinsics.m34617b(lowerCase3, lowerCase4)) {
                            return false;
                        }
                    }
                    return true;
                case 1918401035:
                    return strM38683c.equals("not_contains") && !StringsKt.m34864Q(obj.toString(), string, false, 2, null);
                case 1961112862:
                    if (!strM38683c.equals("i_starts_with")) {
                        return false;
                    }
                    String string6 = obj.toString();
                    Locale locale9 = Locale.ROOT;
                    String lowerCase14 = string6.toLowerCase(locale9);
                    Intrinsics.checkNotNullExpressionValue(lowerCase14, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    String lowerCase15 = string.toLowerCase(locale9);
                    Intrinsics.checkNotNullExpressionValue(lowerCase15, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    return StringsKt.m35015K(lowerCase14, lowerCase15, false, 2, null);
                default:
                    return false;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9027d.class);
            return false;
        }
    }
}
