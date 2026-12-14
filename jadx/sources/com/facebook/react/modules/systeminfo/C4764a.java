package com.facebook.react.modules.systeminfo;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.facebook.react.AbstractC4684l;
import com.facebook.react.AbstractC4774n;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p110J1.AbstractC1026a;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: com.facebook.react.modules.systeminfo.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4764a {

    /* JADX INFO: renamed from: a */
    public static final C4764a f18955a = new C4764a();

    /* JADX INFO: renamed from: b */
    private static final String f18956b = C4764a.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    private static String f18957c;

    private C4764a() {
    }

    /* JADX INFO: renamed from: a */
    public static final String m20705a(int i10) {
        return "adb reverse tcp:" + i10 + " tcp:" + i10;
    }

    /* JADX INFO: renamed from: b */
    public static final String m20706b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return m20705a(f18955a.m20707d(context));
    }

    /* JADX INFO: renamed from: d */
    private final int m20707d(Context context) {
        return context.getResources().getInteger(AbstractC4684l.f18815a);
    }

    /* JADX INFO: renamed from: e */
    public static final String m20708e() {
        if (f18955a.m20714k()) {
            String str = Build.MODEL;
            Intrinsics.m34619d(str);
            return str;
        }
        return Build.MODEL + " - " + Build.VERSION.RELEASE + " - API " + Build.VERSION.SDK_INT;
    }

    /* JADX INFO: renamed from: f */
    public static final Map m20709f(Context context) {
        String packageName;
        String string;
        if (context != null) {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i10 = applicationInfo.labelRes;
            packageName = context.getPackageName();
            if (i10 == 0) {
                string = applicationInfo.nonLocalizedLabel.toString();
            } else {
                string = context.getString(i10);
                Intrinsics.m34619d(string);
            }
        } else {
            packageName = null;
            string = null;
        }
        return AbstractC7944L.m34336l(AbstractC8213r.m35247a("appDisplayName", string), AbstractC8213r.m35247a("appIdentifier", packageName), AbstractC8213r.m35247a("platform", "android"), AbstractC8213r.m35247a("deviceName", Build.MANUFACTURER + " " + Build.MODEL), AbstractC8213r.m35247a("reactNativeVersion", f18955a.m20711h()));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX INFO: renamed from: g */
    private final synchronized String m20710g() {
        BufferedReader bufferedReader;
        Throwable th;
        Process processExec;
        Exception e10;
        String str;
        String str2 = f18957c;
        if (str2 != null) {
            Intrinsics.m34619d(str2);
            return str2;
        }
        try {
            try {
                processExec = Runtime.getRuntime().exec(new String[]{"/system/bin/getprop", "metro.host"});
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream(), Charset.forName("UTF-8")));
                    String str3 = "";
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            str3 = line;
                        } catch (Exception e11) {
                            e10 = e11;
                            AbstractC1026a.m3945G(f18956b, "Failed to query for metro.host prop:", e10);
                            f18957c = "";
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (processExec != null) {
                            }
                            str = f18957c;
                            if (str == null) {
                                str = "";
                            }
                            return str;
                        }
                    }
                    f18957c = str3;
                    bufferedReader.close();
                } catch (Exception e12) {
                    bufferedReader = null;
                    e10 = e12;
                } catch (Throwable th2) {
                    bufferedReader = null;
                    th = th2;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (processExec != null) {
                        processExec.destroy();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e13) {
            bufferedReader = null;
            e10 = e13;
            processExec = null;
        } catch (Throwable th4) {
            bufferedReader = null;
            th = th4;
            processExec = null;
        }
        processExec.destroy();
        str = f18957c;
        if (str == null) {
            str = "";
        }
        return str;
    }

    /* JADX INFO: renamed from: h */
    private final String m20711h() {
        String str;
        Map map = C4765b.f18959b;
        Object obj = map.get("major");
        Object obj2 = map.get("minor");
        Object obj3 = map.get("patch");
        Object obj4 = map.get("prerelease");
        if (obj4 != null) {
            str = "-" + obj4;
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        return obj + "." + obj2 + "." + obj3 + str;
    }

    /* JADX INFO: renamed from: i */
    public static final String m20712i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C4764a c4764a = f18955a;
        return c4764a.m20713j(context, c4764a.m20707d(context));
    }

    /* JADX INFO: renamed from: j */
    private final String m20713j(Context context, int i10) {
        String strM20710g;
        if (m20710g().length() > 0) {
            strM20710g = m20710g();
        } else if (m20714k()) {
            strM20710g = "10.0.3.2";
        } else {
            strM20710g = m20715l() ? "10.0.2.2" : "localhost";
        }
        C8014J c8014j = C8014J.f30729a;
        String str = String.format(Locale.US, "%s:%d", Arrays.copyOf(new Object[]{strM20710g, Integer.valueOf(i10)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: k */
    private final boolean m20714k() {
        String FINGERPRINT = Build.FINGERPRINT;
        Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
        return StringsKt.m34864Q(FINGERPRINT, "vbox", false, 2, null);
    }

    /* JADX INFO: renamed from: l */
    private final boolean m20715l() {
        String FINGERPRINT = Build.FINGERPRINT;
        Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
        if (StringsKt.m34864Q(FINGERPRINT, "generic", false, 2, null)) {
            return true;
        }
        Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
        return StringsKt.m35015K(FINGERPRINT, "google/sdk_gphone", false, 2, null);
    }

    /* JADX INFO: renamed from: c */
    public final String m20716c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getString(AbstractC4774n.f18986L) + ":" + m20707d(context);
    }
}
