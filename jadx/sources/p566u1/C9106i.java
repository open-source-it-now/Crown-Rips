package p566u1;

import android.content.Context;
import com.facebook.EnumC4334Z;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6114J;
import p366e3.C6124U;
import p366e3.C6132b;
import p415i1.C6821p;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: u1.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9106i {

    /* JADX INFO: renamed from: a */
    public static final C9106i f34237a = new C9106i();

    /* JADX INFO: renamed from: b */
    private static final Map f34238b = AbstractC7944L.m34335k(AbstractC8213r.m35247a(a.MOBILE_INSTALL_EVENT, "MOBILE_APP_INSTALL"), AbstractC8213r.m35247a(a.CUSTOM_APP_EVENTS, "CUSTOM_APP_EVENTS"));

    /* JADX INFO: renamed from: u1.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        MOBILE_INSTALL_EVENT,
        CUSTOM_APP_EVENTS
    }

    private C9106i() {
    }

    /* JADX INFO: renamed from: a */
    public static final JSONObject m39162a(a activityType, C6132b c6132b, String str, boolean z10, Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", f34238b.get(activityType));
        String strM29839e = C6821p.f27062b.m29839e();
        if (strM29839e != null) {
            jSONObject.put("app_user_id", strM29839e);
        }
        C6124U.m26058G0(jSONObject, c6132b, str, z10, context);
        try {
            C6124U.m26060H0(jSONObject, context);
        } catch (Exception e10) {
            C6114J.f23131e.m25949c(EnumC4334Z.APP_EVENTS, "AppEvents", "Fetching extended device info parameters failed: '%s'", e10.toString());
        }
        JSONObject jSONObjectM26052D = C6124U.m26052D();
        if (jSONObjectM26052D != null) {
            Iterator<String> itKeys = jSONObjectM26052D.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObjectM26052D.get(next));
            }
        }
        jSONObject.put("application_package_name", context.getPackageName());
        return jSONObject;
    }
}
