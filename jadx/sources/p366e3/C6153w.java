package p366e3;

import android.net.Uri;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: e3.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6153w {

    /* JADX INFO: renamed from: H */
    public static final a f23377H = new a(null);

    /* JADX INFO: renamed from: A */
    private final JSONArray f23378A;

    /* JADX INFO: renamed from: B */
    private final String f23379B;

    /* JADX INFO: renamed from: C */
    private final List f23380C;

    /* JADX INFO: renamed from: D */
    private final List f23381D;

    /* JADX INFO: renamed from: E */
    private final List f23382E;

    /* JADX INFO: renamed from: F */
    private final List f23383F;

    /* JADX INFO: renamed from: G */
    private final Long f23384G;

    /* JADX INFO: renamed from: a */
    private final boolean f23385a;

    /* JADX INFO: renamed from: b */
    private final String f23386b;

    /* JADX INFO: renamed from: c */
    private final boolean f23387c;

    /* JADX INFO: renamed from: d */
    private final int f23388d;

    /* JADX INFO: renamed from: e */
    private final EnumSet f23389e;

    /* JADX INFO: renamed from: f */
    private final Map f23390f;

    /* JADX INFO: renamed from: g */
    private final boolean f23391g;

    /* JADX INFO: renamed from: h */
    private final C6145o f23392h;

    /* JADX INFO: renamed from: i */
    private final String f23393i;

    /* JADX INFO: renamed from: j */
    private final String f23394j;

    /* JADX INFO: renamed from: k */
    private final boolean f23395k;

    /* JADX INFO: renamed from: l */
    private final boolean f23396l;

    /* JADX INFO: renamed from: m */
    private final JSONArray f23397m;

    /* JADX INFO: renamed from: n */
    private final String f23398n;

    /* JADX INFO: renamed from: o */
    private final boolean f23399o;

    /* JADX INFO: renamed from: p */
    private final boolean f23400p;

    /* JADX INFO: renamed from: q */
    private final String f23401q;

    /* JADX INFO: renamed from: r */
    private final String f23402r;

    /* JADX INFO: renamed from: s */
    private final String f23403s;

    /* JADX INFO: renamed from: t */
    private final JSONArray f23404t;

    /* JADX INFO: renamed from: u */
    private final JSONArray f23405u;

    /* JADX INFO: renamed from: v */
    private final Map f23406v;

    /* JADX INFO: renamed from: w */
    private final JSONArray f23407w;

    /* JADX INFO: renamed from: x */
    private final JSONArray f23408x;

    /* JADX INFO: renamed from: y */
    private final JSONArray f23409y;

    /* JADX INFO: renamed from: z */
    private final JSONArray f23410z;

    /* JADX INFO: renamed from: e3.w$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final b m26363a(String applicationId, String actionName, String featureName) {
            Map mapM26343g;
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(actionName, "actionName");
            Intrinsics.checkNotNullParameter(featureName, "featureName");
            if (actionName.length() == 0 || featureName.length() == 0) {
                return null;
            }
            C6153w c6153wM25899f = C6105A.m25899f(applicationId);
            Map map = (c6153wM25899f == null || (mapM26343g = c6153wM25899f.m26343g()) == null) ? null : (Map) mapM26343g.get(actionName);
            if (map != null) {
                return (b) map.get(featureName);
            }
            return null;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: e3.w$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: e */
        public static final a f23411e = new a(null);

        /* JADX INFO: renamed from: a */
        private final String f23412a;

        /* JADX INFO: renamed from: b */
        private final String f23413b;

        /* JADX INFO: renamed from: c */
        private final Uri f23414c;

        /* JADX INFO: renamed from: d */
        private final int[] f23415d;

        /* JADX INFO: renamed from: e3.w$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: b */
            private final int[] m26367b(JSONArray jSONArray) {
                if (jSONArray == null) {
                    return null;
                }
                int length = jSONArray.length();
                int[] iArr = new int[length];
                for (int i10 = 0; i10 < length; i10++) {
                    int i11 = -1;
                    int iOptInt = jSONArray.optInt(i10, -1);
                    if (iOptInt == -1) {
                        String versionString = jSONArray.optString(i10);
                        if (!C6124U.m26091e0(versionString)) {
                            try {
                                Intrinsics.checkNotNullExpressionValue(versionString, "versionString");
                                i11 = Integer.parseInt(versionString);
                            } catch (NumberFormatException e10) {
                                C6124U.m26103k0("FacebookSDK", e10);
                            }
                            iOptInt = i11;
                        }
                    }
                    iArr[i10] = iOptInt;
                }
                return iArr;
            }

            /* JADX INFO: renamed from: a */
            public final b m26368a(JSONObject dialogConfigJSON) {
                Intrinsics.checkNotNullParameter(dialogConfigJSON, "dialogConfigJSON");
                String dialogNameWithFeature = dialogConfigJSON.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
                if (C6124U.m26091e0(dialogNameWithFeature)) {
                    return null;
                }
                Intrinsics.checkNotNullExpressionValue(dialogNameWithFeature, "dialogNameWithFeature");
                List listSplit$default = StringsKt.split$default(dialogNameWithFeature, new String[]{"|"}, false, 0, 6, null);
                if (listSplit$default.size() != 2) {
                    return null;
                }
                String str = (String) CollectionsKt.m34288j0(listSplit$default);
                String str2 = (String) CollectionsKt.m34299u0(listSplit$default);
                if (C6124U.m26091e0(str) || C6124U.m26091e0(str2)) {
                    return null;
                }
                String strOptString = dialogConfigJSON.optString(ImagesContract.URL);
                return new b(str, str2, C6124U.m26091e0(strOptString) ? null : Uri.parse(strOptString), m26367b(dialogConfigJSON.optJSONArray("versions")), null);
            }

            private a() {
            }
        }

        public /* synthetic */ b(String str, String str2, Uri uri, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, uri, iArr);
        }

        /* JADX INFO: renamed from: a */
        public final String m26364a() {
            return this.f23412a;
        }

        /* JADX INFO: renamed from: b */
        public final String m26365b() {
            return this.f23413b;
        }

        /* JADX INFO: renamed from: c */
        public final int[] m26366c() {
            return this.f23415d;
        }

        private b(String str, String str2, Uri uri, int[] iArr) {
            this.f23412a = str;
            this.f23413b = str2;
            this.f23414c = uri;
            this.f23415d = iArr;
        }
    }

    public C6153w(boolean z10, String nuxContent, boolean z11, int i10, EnumSet smartLoginOptions, Map dialogConfigurations, boolean z12, C6145o errorClassification, String smartLoginBookmarkIconURL, String smartLoginMenuIconURL, boolean z13, boolean z14, JSONArray jSONArray, String sdkUpdateMessage, boolean z15, boolean z16, String str, String str2, String str3, JSONArray jSONArray2, JSONArray jSONArray3, Map map, JSONArray jSONArray4, JSONArray jSONArray5, JSONArray jSONArray6, JSONArray jSONArray7, JSONArray jSONArray8, String str4, List list, List list2, List list3, List list4, Long l10) {
        Intrinsics.checkNotNullParameter(nuxContent, "nuxContent");
        Intrinsics.checkNotNullParameter(smartLoginOptions, "smartLoginOptions");
        Intrinsics.checkNotNullParameter(dialogConfigurations, "dialogConfigurations");
        Intrinsics.checkNotNullParameter(errorClassification, "errorClassification");
        Intrinsics.checkNotNullParameter(smartLoginBookmarkIconURL, "smartLoginBookmarkIconURL");
        Intrinsics.checkNotNullParameter(smartLoginMenuIconURL, "smartLoginMenuIconURL");
        Intrinsics.checkNotNullParameter(sdkUpdateMessage, "sdkUpdateMessage");
        this.f23385a = z10;
        this.f23386b = nuxContent;
        this.f23387c = z11;
        this.f23388d = i10;
        this.f23389e = smartLoginOptions;
        this.f23390f = dialogConfigurations;
        this.f23391g = z12;
        this.f23392h = errorClassification;
        this.f23393i = smartLoginBookmarkIconURL;
        this.f23394j = smartLoginMenuIconURL;
        this.f23395k = z13;
        this.f23396l = z14;
        this.f23397m = jSONArray;
        this.f23398n = sdkUpdateMessage;
        this.f23399o = z15;
        this.f23400p = z16;
        this.f23401q = str;
        this.f23402r = str2;
        this.f23403s = str3;
        this.f23404t = jSONArray2;
        this.f23405u = jSONArray3;
        this.f23406v = map;
        this.f23407w = jSONArray4;
        this.f23408x = jSONArray5;
        this.f23409y = jSONArray6;
        this.f23410z = jSONArray7;
        this.f23378A = jSONArray8;
        this.f23379B = str4;
        this.f23380C = list;
        this.f23381D = list2;
        this.f23382E = list3;
        this.f23383F = list4;
        this.f23384G = l10;
    }

    /* JADX INFO: renamed from: A */
    public final String m26335A() {
        return this.f23379B;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m26336B() {
        return this.f23385a;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m26337a() {
        return this.f23391g;
    }

    /* JADX INFO: renamed from: b */
    public final JSONArray m26338b() {
        return this.f23378A;
    }

    /* JADX INFO: renamed from: c */
    public final JSONArray m26339c() {
        return this.f23407w;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m26340d() {
        return this.f23396l;
    }

    /* JADX INFO: renamed from: e */
    public final List m26341e() {
        return this.f23380C;
    }

    /* JADX INFO: renamed from: f */
    public final Long m26342f() {
        return this.f23384G;
    }

    /* JADX INFO: renamed from: g */
    public final Map m26343g() {
        return this.f23390f;
    }

    /* JADX INFO: renamed from: h */
    public final C6145o m26344h() {
        return this.f23392h;
    }

    /* JADX INFO: renamed from: i */
    public final JSONArray m26345i() {
        return this.f23397m;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m26346j() {
        return this.f23395k;
    }

    /* JADX INFO: renamed from: k */
    public final JSONArray m26347k() {
        return this.f23405u;
    }

    /* JADX INFO: renamed from: l */
    public final String m26348l() {
        return this.f23386b;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m26349m() {
        return this.f23387c;
    }

    /* JADX INFO: renamed from: n */
    public final List m26350n() {
        return this.f23382E;
    }

    /* JADX INFO: renamed from: o */
    public final JSONArray m26351o() {
        return this.f23404t;
    }

    /* JADX INFO: renamed from: p */
    public final List m26352p() {
        return this.f23381D;
    }

    /* JADX INFO: renamed from: q */
    public final String m26353q() {
        return this.f23401q;
    }

    /* JADX INFO: renamed from: r */
    public final JSONArray m26354r() {
        return this.f23408x;
    }

    /* JADX INFO: renamed from: s */
    public final String m26355s() {
        return this.f23403s;
    }

    /* JADX INFO: renamed from: t */
    public final JSONArray m26356t() {
        return this.f23410z;
    }

    /* JADX INFO: renamed from: u */
    public final String m26357u() {
        return this.f23398n;
    }

    /* JADX INFO: renamed from: v */
    public final JSONArray m26358v() {
        return this.f23409y;
    }

    /* JADX INFO: renamed from: w */
    public final int m26359w() {
        return this.f23388d;
    }

    /* JADX INFO: renamed from: x */
    public final EnumSet m26360x() {
        return this.f23389e;
    }

    /* JADX INFO: renamed from: y */
    public final String m26361y() {
        return this.f23402r;
    }

    /* JADX INFO: renamed from: z */
    public final List m26362z() {
        return this.f23383F;
    }
}
