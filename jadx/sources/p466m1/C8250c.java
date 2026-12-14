package p466m1;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: m1.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8250c {

    /* JADX INFO: renamed from: i */
    public static final a f31236i = new a(null);

    /* JADX INFO: renamed from: a */
    private final String f31237a;

    /* JADX INFO: renamed from: b */
    private final int f31238b;

    /* JADX INFO: renamed from: c */
    private final int f31239c;

    /* JADX INFO: renamed from: d */
    private final String f31240d;

    /* JADX INFO: renamed from: e */
    private final String f31241e;

    /* JADX INFO: renamed from: f */
    private final String f31242f;

    /* JADX INFO: renamed from: g */
    private final String f31243g;

    /* JADX INFO: renamed from: h */
    private final int f31244h;

    /* JADX INFO: renamed from: m1.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: m1.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b {
        ID(1),
        TEXT(2),
        TAG(4),
        DESCRIPTION(8),
        HINT(16);


        /* JADX INFO: renamed from: a */
        private final int f31251a;

        b(int i10) {
            this.f31251a = i10;
        }

        /* JADX INFO: renamed from: b */
        public final int m35327b() {
            return this.f31251a;
        }
    }

    public C8250c(JSONObject component) throws JSONException {
        Intrinsics.checkNotNullParameter(component, "component");
        String string = component.getString("class_name");
        Intrinsics.checkNotNullExpressionValue(string, "component.getString(PATH_CLASS_NAME_KEY)");
        this.f31237a = string;
        this.f31238b = component.optInt(FirebaseAnalytics.Param.INDEX, -1);
        this.f31239c = component.optInt("id");
        String strOptString = component.optString("text");
        Intrinsics.checkNotNullExpressionValue(strOptString, "component.optString(PATH_TEXT_KEY)");
        this.f31240d = strOptString;
        String strOptString2 = component.optString("tag");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "component.optString(PATH_TAG_KEY)");
        this.f31241e = strOptString2;
        String strOptString3 = component.optString("description");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "component.optString(PATH_DESCRIPTION_KEY)");
        this.f31242f = strOptString3;
        String strOptString4 = component.optString("hint");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "component.optString(PATH_HINT_KEY)");
        this.f31243g = strOptString4;
        this.f31244h = component.optInt("match_bitmask");
    }

    /* JADX INFO: renamed from: a */
    public final String m35318a() {
        return this.f31237a;
    }

    /* JADX INFO: renamed from: b */
    public final String m35319b() {
        return this.f31242f;
    }

    /* JADX INFO: renamed from: c */
    public final String m35320c() {
        return this.f31243g;
    }

    /* JADX INFO: renamed from: d */
    public final int m35321d() {
        return this.f31239c;
    }

    /* JADX INFO: renamed from: e */
    public final int m35322e() {
        return this.f31238b;
    }

    /* JADX INFO: renamed from: f */
    public final int m35323f() {
        return this.f31244h;
    }

    /* JADX INFO: renamed from: g */
    public final String m35324g() {
        return this.f31241e;
    }

    /* JADX INFO: renamed from: h */
    public final String m35325h() {
        return this.f31240d;
    }
}
