package p415i1;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.util.Patterns;
import com.appsflyer.AdRevenueScheme;
import com.facebook.C4322M;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.AbstractC7953V;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import p366e3.C6124U;
import p428j1.C7746d;
import p430j3.C7754a;

/* JADX INFO: renamed from: i1.Y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6805Y {

    /* JADX INFO: renamed from: c */
    private static SharedPreferences f27012c;

    /* JADX INFO: renamed from: a */
    public static final C6805Y f27010a = new C6805Y();

    /* JADX INFO: renamed from: b */
    private static final String f27011b = C6805Y.class.getSimpleName();

    /* JADX INFO: renamed from: d */
    private static final AtomicBoolean f27013d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e */
    private static final ConcurrentHashMap f27014e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f */
    private static final ConcurrentHashMap f27015f = new ConcurrentHashMap();

    private C6805Y() {
    }

    /* JADX INFO: renamed from: c */
    public static final String m29755c() {
        if (C7754a.m33777c(C6805Y.class)) {
            return null;
        }
        try {
            if (!f27013d.get()) {
                f27010a.m29757e();
            }
            HashMap map = new HashMap();
            map.putAll(f27014e);
            map.putAll(f27010a.m29756d());
            return C6124U.m26109n0(map);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6805Y.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private final Map m29756d() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            Set setM33734b = C7746d.f30039d.m33734b();
            for (String str : f27015f.keySet()) {
                if (setM33734b.contains(str)) {
                    map.put(str, f27015f.get(str));
                }
            }
            return map;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private final synchronized void m29757e() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = f27013d;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(C4322M.m19014m());
            Intrinsics.checkNotNullExpressionValue(defaultSharedPreferences, "getDefaultSharedPreferen….getApplicationContext())");
            f27012c = defaultSharedPreferences;
            SharedPreferences sharedPreferences = null;
            if (defaultSharedPreferences == null) {
                Intrinsics.m34635t("sharedPreferences");
                defaultSharedPreferences = null;
            }
            String string = defaultSharedPreferences.getString("com.facebook.appevents.UserDataStore.userData", "");
            if (string == null) {
                string = "";
            }
            SharedPreferences sharedPreferences2 = f27012c;
            if (sharedPreferences2 == null) {
                Intrinsics.m34635t("sharedPreferences");
            } else {
                sharedPreferences = sharedPreferences2;
            }
            String string2 = sharedPreferences.getString("com.facebook.appevents.UserDataStore.internalUserData", "");
            if (string2 == null) {
                string2 = "";
            }
            f27014e.putAll(C6124U.m26101j0(string));
            f27015f.putAll(C6124U.m26101j0(string2));
            atomicBoolean.set(true);
            return;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return;
        }
        throw th;
    }

    /* JADX INFO: renamed from: f */
    public static final void m29758f() {
        if (C7754a.m33777c(C6805Y.class)) {
            return;
        }
        try {
            if (f27013d.get()) {
                return;
            }
            f27010a.m29757e();
        } catch (Throwable th) {
            C7754a.m33776b(th, C6805Y.class);
        }
    }

    /* JADX INFO: renamed from: g */
    private final boolean m29759g(String str) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            return new Regex("[A-Fa-f0-9]{64}").m34834d(str);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    private final String m29760h(String str, String str2) {
        String strSubstring;
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            int length = str2.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.m34621f(str2.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            String lowerCase = str2.subSequence(i10, length + 1).toString().toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
            if (Intrinsics.m34617b("em", str)) {
                if (!Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                    Log.e(f27011b, "Setting email failure: this is not a valid email address");
                    return "";
                }
            } else {
                if (Intrinsics.m34617b("ph", str)) {
                    return new Regex("[^0-9]").replace(lowerCase, "");
                }
                if (Intrinsics.m34617b("ge", str)) {
                    if (lowerCase.length() > 0) {
                        strSubstring = lowerCase.substring(0, 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    } else {
                        strSubstring = "";
                    }
                    if (!Intrinsics.m34617b("f", strSubstring) && !Intrinsics.m34617b("m", strSubstring)) {
                        Log.e(f27011b, "Setting gender failure: the supported value for gender is f or m");
                        return "";
                    }
                    return strSubstring;
                }
            }
            return lowerCase;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m29761i(Map ud) {
        String[] strArr;
        List listM34837g;
        if (C7754a.m33777c(C6805Y.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(ud, "ud");
            if (!f27013d.get()) {
                f27010a.m29757e();
            }
            for (Map.Entry entry : ud.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                C6805Y c6805y = f27010a;
                int length = str2.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = Intrinsics.m34621f(str2.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                String strM26063J0 = C6124U.m26063J0(c6805y.m29760h(str, str2.subSequence(i10, length + 1).toString()));
                ConcurrentHashMap concurrentHashMap = f27015f;
                if (concurrentHashMap.containsKey(str)) {
                    String str3 = (String) concurrentHashMap.get(str);
                    if (str3 == null || (listM34837g = new Regex(",").m34837g(str3, 0)) == null || (strArr = (String[]) listM34837g.toArray(new String[0])) == null) {
                        strArr = new String[0];
                    }
                    Set setH = AbstractC7953V.m34367h(Arrays.copyOf(strArr, strArr.length));
                    if (setH.contains(strM26063J0)) {
                        return;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    if (strArr.length == 0) {
                        sb2.append(strM26063J0);
                    } else if (strArr.length < 5) {
                        sb2.append(str3);
                        sb2.append(",");
                        sb2.append(strM26063J0);
                    } else {
                        for (int i11 = 1; i11 < 5; i11++) {
                            sb2.append(strArr[i11]);
                            sb2.append(",");
                        }
                        sb2.append(strM26063J0);
                        setH.remove(strArr[0]);
                    }
                    f27015f.put(str, sb2.toString());
                } else {
                    concurrentHashMap.put(str, strM26063J0);
                }
            }
            f27010a.m29767o("com.facebook.appevents.UserDataStore.internalUserData", C6124U.m26109n0(f27015f));
        } catch (Throwable th) {
            C7754a.m33776b(th, C6805Y.class);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m29762j(final Bundle bundle) {
        if (C7754a.m33777c(C6805Y.class)) {
            return;
        }
        try {
            C6797P.f26979b.m29729c().execute(new Runnable() { // from class: i1.W
                @Override // java.lang.Runnable
                public final void run() {
                    C6805Y.m29765m(bundle);
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, C6805Y.class);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m29763k(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        if (C7754a.m33777c(C6805Y.class)) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            if (str != null) {
                bundle.putString("em", str);
            }
            if (str2 != null) {
                bundle.putString("fn", str2);
            }
            if (str3 != null) {
                bundle.putString("ln", str3);
            }
            if (str4 != null) {
                bundle.putString("ph", str4);
            }
            if (str5 != null) {
                bundle.putString("db", str5);
            }
            if (str6 != null) {
                bundle.putString("ge", str6);
            }
            if (str7 != null) {
                bundle.putString("ct", str7);
            }
            if (str8 != null) {
                bundle.putString("st", str8);
            }
            if (str9 != null) {
                bundle.putString("zp", str9);
            }
            if (str10 != null) {
                bundle.putString(AdRevenueScheme.COUNTRY, str10);
            }
            if (str11 != null) {
                bundle.putString("external_id", str11);
            }
            m29762j(bundle);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6805Y.class);
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m29764l(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i10, Object obj) {
        if (C7754a.m33777c(C6805Y.class)) {
            return;
        }
        try {
            m29763k(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, (i10 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : str11);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6805Y.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m29765m(Bundle bundle) {
        if (C7754a.m33777c(C6805Y.class)) {
            return;
        }
        try {
            if (!f27013d.get()) {
                Log.w(f27011b, "initStore should have been called before calling setUserData");
                f27010a.m29757e();
            }
            C6805Y c6805y = f27010a;
            c6805y.m29766n(bundle);
            c6805y.m29767o("com.facebook.appevents.UserDataStore.userData", C6124U.m26109n0(f27014e));
            c6805y.m29767o("com.facebook.appevents.UserDataStore.internalUserData", C6124U.m26109n0(f27015f));
        } catch (Throwable th) {
            C7754a.m33776b(th, C6805Y.class);
        }
    }

    /* JADX INFO: renamed from: n */
    private final void m29766n(Bundle bundle) {
        if (C7754a.m33777c(this) || bundle == null) {
            return;
        }
        try {
            for (String key : bundle.keySet()) {
                Object obj = bundle.get(key);
                if (obj != null) {
                    String string = obj.toString();
                    if (m29759g(string)) {
                        ConcurrentHashMap concurrentHashMap = f27014e;
                        String lowerCase = string.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
                        concurrentHashMap.put(key, lowerCase);
                    } else {
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        String strM26063J0 = C6124U.m26063J0(m29760h(key, string));
                        if (strM26063J0 != null) {
                            f27014e.put(key, strM26063J0);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: o */
    private final void m29767o(final String str, final String str2) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C4322M.m19022u().execute(new Runnable() { // from class: i1.X
                @Override // java.lang.Runnable
                public final void run() {
                    C6805Y.m29768p(str, str2);
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m29768p(String key, String value) {
        if (C7754a.m33777c(C6805Y.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(key, "$key");
            Intrinsics.checkNotNullParameter(value, "$value");
            if (!f27013d.get()) {
                f27010a.m29757e();
            }
            SharedPreferences sharedPreferences = f27012c;
            if (sharedPreferences == null) {
                Intrinsics.m34635t("sharedPreferences");
                sharedPreferences = null;
            }
            sharedPreferences.edit().putString(key, value).apply();
        } catch (Throwable th) {
            C7754a.m33776b(th, C6805Y.class);
        }
    }
}
