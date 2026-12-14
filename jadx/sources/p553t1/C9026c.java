package p553t1;

import com.facebook.C4322M;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p366e3.C6152v;
import p430j3.C7754a;
import p578v1.C9208f;

/* JADX INFO: renamed from: t1.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9026c {

    /* JADX INFO: renamed from: a */
    public static final C9026c f33852a = new C9026c();

    /* JADX INFO: renamed from: b */
    private static boolean f33853b;

    /* JADX INFO: renamed from: c */
    private static boolean f33854c;

    private C9026c() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m38677a() {
        if (C7754a.m33777c(C9026c.class)) {
            return;
        }
        try {
            f33853b = true;
            f33854c = C6152v.m26323d("FBSDKFeatureIntegritySample", C4322M.m19015n(), false);
        } catch (Throwable th) {
            C7754a.m33776b(th, C9026c.class);
        }
    }

    /* JADX INFO: renamed from: b */
    private final String m38678b(String str) {
        String str2;
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i10 = 0; i10 < 30; i10++) {
                fArr[i10] = 0.0f;
            }
            String[] strArrM39541q = C9208f.m39541q(C9208f.a.MTML_INTEGRITY_DETECT, new float[][]{fArr}, new String[]{str});
            return (strArrM39541q == null || (str2 = strArrM39541q[0]) == null) ? DevicePublicKeyStringDef.NONE : str2;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m38679c(Map parameters) {
        if (C7754a.m33777c(C9026c.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            if (!f33853b || parameters.isEmpty()) {
                return;
            }
            try {
                List<String> listT0 = CollectionsKt.m34262T0(parameters.keySet());
                JSONObject jSONObject = new JSONObject();
                for (String str : listT0) {
                    Object obj = parameters.get(str);
                    if (obj == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    String str2 = (String) obj;
                    C9026c c9026c = f33852a;
                    if (c9026c.m38680d(str) || c9026c.m38680d(str2)) {
                        parameters.remove(str);
                        if (!f33854c) {
                            str2 = "";
                        }
                        jSONObject.put(str, str2);
                    }
                }
                if (jSONObject.length() != 0) {
                    String string = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "restrictiveParamJson.toString()");
                    parameters.put("_onDeviceParams", string);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9026c.class);
        }
    }

    /* JADX INFO: renamed from: d */
    private final boolean m38680d(String str) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            return !Intrinsics.m34617b(DevicePublicKeyStringDef.NONE, m38678b(str));
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }
}
