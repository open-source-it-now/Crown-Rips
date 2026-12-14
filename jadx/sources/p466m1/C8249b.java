package p466m1;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: m1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8249b {

    /* JADX INFO: renamed from: e */
    public static final a f31231e = new a(null);

    /* JADX INFO: renamed from: a */
    private final String f31232a;

    /* JADX INFO: renamed from: b */
    private final String f31233b;

    /* JADX INFO: renamed from: c */
    private final List f31234c;

    /* JADX INFO: renamed from: d */
    private final String f31235d;

    /* JADX INFO: renamed from: m1.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C8249b(JSONObject component) throws JSONException {
        Intrinsics.checkNotNullParameter(component, "component");
        String string = component.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
        Intrinsics.checkNotNullExpressionValue(string, "component.getString(PARAMETER_NAME_KEY)");
        this.f31232a = string;
        String strOptString = component.optString("value");
        Intrinsics.checkNotNullExpressionValue(strOptString, "component.optString(PARAMETER_VALUE_KEY)");
        this.f31233b = strOptString;
        String strOptString2 = component.optString("path_type", "absolute");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "component.optString(Cons…tants.PATH_TYPE_ABSOLUTE)");
        this.f31235d = strOptString2;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = component.optJSONArray("path");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i10);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonPathArray.getJSONObject(i)");
                arrayList.add(new C8250c(jSONObject));
            }
        }
        this.f31234c = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final String m35314a() {
        return this.f31232a;
    }

    /* JADX INFO: renamed from: b */
    public final List m35315b() {
        return this.f31234c;
    }

    /* JADX INFO: renamed from: c */
    public final String m35316c() {
        return this.f31235d;
    }

    /* JADX INFO: renamed from: d */
    public final String m35317d() {
        return this.f31233b;
    }
}
