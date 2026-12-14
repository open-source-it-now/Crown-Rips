package p321a8;

import android.util.Log;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p200Q7.C2079d;
import p635z7.AbstractC9502d;

/* JADX INFO: renamed from: a8.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3236g {

    /* JADX INFO: renamed from: a */
    public static final C3236g f11507a = new C3236g();

    /* JADX INFO: renamed from: b */
    private static final String f11508b;

    static {
        String simpleName = C3236g.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        f11508b = simpleName;
    }

    private C3236g() {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12555a(C2079d update, JSONObject jSONObject) {
        JSONObject jSONObjectM40365e;
        Intrinsics.checkNotNullParameter(update, "update");
        if (jSONObject == null || (jSONObjectM40365e = AbstractC9502d.f35492b.m40368a(update.m8049i()).m40365e()) == null) {
            return true;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            Iterator<String> itKeys = jSONObjectM40365e.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.m34619d(next);
                String lowerCase = next.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                jSONObject2.put(lowerCase, jSONObjectM40365e.get(next));
            }
            Iterator<String> itKeys2 = jSONObject.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                if (jSONObject2.has(next2) && !Intrinsics.m34617b(jSONObject.get(next2), jSONObject2.get(next2))) {
                    return false;
                }
            }
            return true;
        } catch (Exception e10) {
            Log.e(f11508b, "Error filtering manifest using server data", e10);
            return true;
        }
    }
}
