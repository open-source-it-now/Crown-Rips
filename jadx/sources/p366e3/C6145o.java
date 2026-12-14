package p366e3;

import com.facebook.C4306C;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: e3.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6145o {

    /* JADX INFO: renamed from: g */
    public static final a f23295g = new a(null);

    /* JADX INFO: renamed from: h */
    private static C6145o f23296h;

    /* JADX INFO: renamed from: a */
    private final Map f23297a;

    /* JADX INFO: renamed from: b */
    private final Map f23298b;

    /* JADX INFO: renamed from: c */
    private final Map f23299c;

    /* JADX INFO: renamed from: d */
    private final String f23300d;

    /* JADX INFO: renamed from: e */
    private final String f23301e;

    /* JADX INFO: renamed from: f */
    private final String f23302f;

    /* JADX INFO: renamed from: e3.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: c */
        private final C6145o m26299c() {
            return new C6145o(null, AbstractC7944L.m34335k(AbstractC8213r.m35247a(2, null), AbstractC8213r.m35247a(4, null), AbstractC8213r.m35247a(9, null), AbstractC8213r.m35247a(17, null), AbstractC8213r.m35247a(341, null)), AbstractC7944L.m34335k(AbstractC8213r.m35247a(102, null), AbstractC8213r.m35247a(190, null), AbstractC8213r.m35247a(412, null)), null, null, null);
        }

        /* JADX INFO: renamed from: d */
        private final Map m26300d(JSONObject jSONObject) {
            int iOptInt;
            HashSet hashSet;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(FirebaseAnalytics.Param.ITEMS);
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                return null;
            }
            HashMap map = new HashMap();
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null && (iOptInt = jSONObjectOptJSONObject.optInt("code")) != 0) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("subcodes");
                    if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                        hashSet = null;
                    } else {
                        hashSet = new HashSet();
                        int length2 = jSONArrayOptJSONArray2.length();
                        for (int i11 = 0; i11 < length2; i11++) {
                            int iOptInt2 = jSONArrayOptJSONArray2.optInt(i11);
                            if (iOptInt2 != 0) {
                                hashSet.add(Integer.valueOf(iOptInt2));
                            }
                        }
                    }
                    map.put(Integer.valueOf(iOptInt), hashSet);
                }
            }
            return map;
        }

        /* JADX INFO: renamed from: a */
        public final C6145o m26301a(JSONArray jSONArray) {
            String strOptString;
            if (jSONArray == null) {
                return null;
            }
            int length = jSONArray.length();
            Map mapM26300d = null;
            Map mapM26300d2 = null;
            Map mapM26300d3 = null;
            String strOptString2 = null;
            String strOptString3 = null;
            String strOptString4 = null;
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME)) != null) {
                    if (StringsKt.m35022w(strOptString, "other", true)) {
                        strOptString2 = jSONObjectOptJSONObject.optString("recovery_message", null);
                        mapM26300d = m26300d(jSONObjectOptJSONObject);
                    } else if (StringsKt.m35022w(strOptString, "transient", true)) {
                        strOptString3 = jSONObjectOptJSONObject.optString("recovery_message", null);
                        mapM26300d2 = m26300d(jSONObjectOptJSONObject);
                    } else if (StringsKt.m35022w(strOptString, "login_recoverable", true)) {
                        strOptString4 = jSONObjectOptJSONObject.optString("recovery_message", null);
                        mapM26300d3 = m26300d(jSONObjectOptJSONObject);
                    }
                }
            }
            return new C6145o(mapM26300d, mapM26300d2, mapM26300d3, strOptString2, strOptString3, strOptString4);
        }

        /* JADX INFO: renamed from: b */
        public final synchronized C6145o m26302b() {
            C6145o c6145o;
            try {
                if (C6145o.f23296h == null) {
                    C6145o.f23296h = m26299c();
                }
                c6145o = C6145o.f23296h;
                Intrinsics.m34620e(c6145o, "null cannot be cast to non-null type com.facebook.internal.FacebookRequestErrorClassification");
            } catch (Throwable th) {
                throw th;
            }
            return c6145o;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: e3.o$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f23303a;

        static {
            int[] iArr = new int[C4306C.a.values().length];
            try {
                iArr[C4306C.a.OTHER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C4306C.a.LOGIN_RECOVERABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C4306C.a.TRANSIENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f23303a = iArr;
        }
    }

    public C6145o(Map map, Map map2, Map map3, String str, String str2, String str3) {
        this.f23297a = map;
        this.f23298b = map2;
        this.f23299c = map3;
        this.f23300d = str;
        this.f23301e = str2;
        this.f23302f = str3;
    }

    /* JADX INFO: renamed from: c */
    public final C4306C.a m26297c(int i10, int i11, boolean z10) {
        Set set;
        Set set2;
        Set set3;
        if (z10) {
            return C4306C.a.TRANSIENT;
        }
        Map map = this.f23297a;
        if (map != null && map.containsKey(Integer.valueOf(i10)) && ((set3 = (Set) this.f23297a.get(Integer.valueOf(i10))) == null || set3.contains(Integer.valueOf(i11)))) {
            return C4306C.a.OTHER;
        }
        Map map2 = this.f23299c;
        if (map2 != null && map2.containsKey(Integer.valueOf(i10)) && ((set2 = (Set) this.f23299c.get(Integer.valueOf(i10))) == null || set2.contains(Integer.valueOf(i11)))) {
            return C4306C.a.LOGIN_RECOVERABLE;
        }
        Map map3 = this.f23298b;
        return (map3 != null && map3.containsKey(Integer.valueOf(i10)) && ((set = (Set) this.f23298b.get(Integer.valueOf(i10))) == null || set.contains(Integer.valueOf(i11)))) ? C4306C.a.TRANSIENT : C4306C.a.OTHER;
    }

    /* JADX INFO: renamed from: d */
    public final String m26298d(C4306C.a aVar) {
        int i10 = aVar == null ? -1 : b.f23303a[aVar.ordinal()];
        if (i10 == 1) {
            return this.f23300d;
        }
        if (i10 == 2) {
            return this.f23302f;
        }
        if (i10 != 3) {
            return null;
        }
        return this.f23301e;
    }
}
