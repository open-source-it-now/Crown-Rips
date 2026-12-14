package com.facebook.reactnative.androidsdk;

import android.net.Uri;
import com.facebook.C4335a;
import com.facebook.C4336a0;
import com.facebook.EnumC4458l;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p545s4.AbstractC8962e;
import p545s4.C8960c;
import p545s4.C8963f;
import p545s4.C8964g;
import p545s4.C8967j;
import p545s4.C8968k;
import p545s4.C8970m;
import p545s4.C8971n;

/* JADX INFO: renamed from: com.facebook.reactnative.androidsdk.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5035f {
    /* JADX INFO: renamed from: a */
    public static WritableMap m22014a(C4335a c4335a) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("accessToken", c4335a.m19194m());
        writableMapCreateMap.putString("applicationID", c4335a.m19185c());
        writableMapCreateMap.putString("userID", c4335a.m19195n());
        writableMapCreateMap.putArray("permissions", Arguments.fromJavaArgs((Object[]) m22030q(c4335a.m19192k())));
        writableMapCreateMap.putArray("declinedPermissions", Arguments.fromJavaArgs((Object[]) m22030q(c4335a.m19187f())));
        writableMapCreateMap.putArray("expiredPermissions", Arguments.fromJavaArgs((Object[]) m22030q(c4335a.m19188g())));
        writableMapCreateMap.putString("accessTokenSource", c4335a.m19193l().name());
        writableMapCreateMap.putDouble("expirationTime", c4335a.m19189h().getTime());
        writableMapCreateMap.putDouble("lastRefreshTime", c4335a.m19191j().getTime());
        writableMapCreateMap.putDouble("dataAccessExpirationTime", c4335a.m19186e().getTime());
        return writableMapCreateMap;
    }

    /* JADX INFO: renamed from: b */
    private static void m22015b(AbstractC8962e.a aVar, ReadableMap readableMap) {
        if (readableMap.hasKey("commonParameters")) {
            ReadableMap map = readableMap.getMap("commonParameters");
            aVar.m38370j(map.hasKey("peopleIds") ? m22029p(map.getArray("peopleIds")) : null);
            aVar.m38371k(m22024k(map, "placeId"));
            aVar.m38372l(m22024k(map, "ref"));
            if (map.hasKey("hashtag")) {
                aVar.m38373m(new C8963f.a().m38379e(map.getString("hashtag")).m38375a());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static C4335a m22016c(ReadableMap readableMap) {
        String string = readableMap.getString("accessToken");
        String string2 = readableMap.getString("applicationID");
        String string3 = readableMap.getString("userID");
        Date date = null;
        List listM22029p = (!readableMap.hasKey("permissions") || readableMap.isNull("permissions")) ? null : m22029p(readableMap.getArray("permissions"));
        List listM22029p2 = (!readableMap.hasKey("declinedPermissions") || readableMap.isNull("declinedPermissions")) ? null : m22029p(readableMap.getArray("declinedPermissions"));
        List listM22029p3 = (!readableMap.hasKey("expiredPermissions") || readableMap.isNull("expiredPermissions")) ? null : m22029p(readableMap.getArray("expiredPermissions"));
        EnumC4458l enumC4458lValueOf = (!readableMap.hasKey("accessTokenSource") || readableMap.isNull("accessTokenSource")) ? null : EnumC4458l.valueOf(readableMap.getString("accessTokenSource"));
        Date date2 = (!readableMap.hasKey("expirationTime") || readableMap.isNull("expirationTime")) ? null : new Date((long) readableMap.getDouble("expirationTime"));
        Date date3 = (!readableMap.hasKey("lastRefreshTime") || readableMap.isNull("lastRefreshTime")) ? null : new Date((long) readableMap.getDouble("lastRefreshTime"));
        if (readableMap.hasKey("dataAccessExpirationTime") && !readableMap.isNull("dataAccessExpirationTime")) {
            date = new Date((long) readableMap.getDouble("dataAccessExpirationTime"));
        }
        return new C4335a(string, string2, string3, listM22029p, listM22029p2, listM22029p3, enumC4458lValueOf, date2, date3, date);
    }

    /* JADX INFO: renamed from: d */
    public static C8960c m22017d(ReadableMap readableMap) {
        C8960c.b bVar = new C8960c.b();
        String strM22024k = m22024k(readableMap, "actionType");
        if (strM22024k != null) {
            bVar.m38338k(C8960c.a.valueOf(strM22024k.toUpperCase(Locale.ROOT)));
        }
        String strM22024k2 = m22024k(readableMap, "filters");
        if (strM22024k2 != null) {
            bVar.m38340m(C8960c.e.valueOf(strM22024k2.toUpperCase(Locale.ROOT)));
        }
        bVar.m38341n(readableMap.getString("message"));
        if (readableMap.hasKey("recipients")) {
            bVar.m38343p(m22029p(readableMap.getArray("recipients")));
        }
        bVar.m38345r(m22024k(readableMap, "title"));
        bVar.m38339l(m22024k(readableMap, Constants.ScionAnalytics.MessageType.DATA_MESSAGE));
        bVar.m38342o(m22024k(readableMap, "objectId"));
        if (readableMap.hasKey("suggestions")) {
            bVar.m38344q(m22029p(readableMap.getArray("suggestions")));
        }
        return bVar.m38328a();
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC8962e m22018e(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        String string = readableMap.getString("contentType");
        if (string.equals("link")) {
            return m22019f(readableMap);
        }
        if (string.equals("photo")) {
            return m22021h(readableMap);
        }
        if (string.equals("video")) {
            return m22023j(readableMap);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static C8964g m22019f(ReadableMap readableMap) {
        C8964g.a aVar = new C8964g.a();
        aVar.m38368h(Uri.parse(readableMap.getString("contentUrl")));
        aVar.m38385p(m22024k(readableMap, "quote"));
        m22015b(aVar, readableMap);
        return aVar.m38383n();
    }

    /* JADX INFO: renamed from: g */
    public static C8967j m22020g(ReadableMap readableMap) {
        C8967j.a aVar = new C8967j.a();
        aVar.m38411m(Uri.parse(readableMap.getString("imageUrl")));
        aVar.m38410l(m22024k(readableMap, "caption"));
        if (readableMap.hasKey("userGenerated")) {
            aVar.m38412n(readableMap.getBoolean("userGenerated"));
        }
        return aVar.m38402d();
    }

    /* JADX INFO: renamed from: h */
    public static C8968k m22021h(ReadableMap readableMap) {
        C8968k.a aVar = new C8968k.a();
        aVar.m38423s(m22028o(readableMap.getArray("photos")));
        String strM22024k = m22024k(readableMap, "contentUrl");
        aVar.m38368h(strM22024k != null ? Uri.parse(strM22024k) : null);
        m22015b(aVar, readableMap);
        return aVar.m38420p();
    }

    /* JADX INFO: renamed from: i */
    public static C8970m m22022i(ReadableMap readableMap) {
        C8970m.a aVar = new C8970m.a();
        if (readableMap.hasKey("localUrl")) {
            aVar.m38438h(Uri.parse(readableMap.getString("localUrl")));
        }
        return aVar.m38434d();
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC8962e m22023j(ReadableMap readableMap) {
        C8971n.a aVar = new C8971n.a();
        String strM22024k = m22024k(readableMap, "contentUrl");
        aVar.m38368h(strM22024k != null ? Uri.parse(strM22024k) : null);
        aVar.m38450s(m22024k(readableMap, "contentDescription"));
        aVar.m38451t(m22024k(readableMap, "contentTitle"));
        if (readableMap.hasKey("previewPhoto")) {
            aVar.m38452u(m22020g(readableMap.getMap("previewPhoto")));
        }
        if (readableMap.hasKey("video")) {
            aVar.m38453v(m22022i(readableMap.getMap("video")));
        }
        m22015b(aVar, readableMap);
        return aVar.m38445n();
    }

    /* JADX INFO: renamed from: k */
    public static String m22024k(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str)) {
            return readableMap.getString(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static WritableArray m22025l(List list) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushString((String) it.next());
        }
        return writableArrayCreateArray;
    }

    /* JADX INFO: renamed from: m */
    public static WritableMap m22026m(C4336a0 c4336a0) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        m22027n(writableMapCreateMap, AppMeasurementSdk.ConditionalUserProperty.NAME, c4336a0.m19218h());
        m22027n(writableMapCreateMap, "firstName", c4336a0.m19213c());
        m22027n(writableMapCreateMap, "lastName", c4336a0.m19215e());
        m22027n(writableMapCreateMap, "middleName", c4336a0.m19217g());
        m22027n(writableMapCreateMap, "imageURL", c4336a0.m19219i(100, 100).toString());
        m22027n(writableMapCreateMap, "linkURL", c4336a0.m19216f().toString());
        m22027n(writableMapCreateMap, "userID", c4336a0.m19214d());
        return writableMapCreateMap;
    }

    /* JADX INFO: renamed from: n */
    private static void m22027n(WritableMap writableMap, String str, String str2) {
        if (str2 == null) {
            writableMap.putNull(str);
        } else {
            writableMap.putString(str, str2);
        }
    }

    /* JADX INFO: renamed from: o */
    public static List m22028o(ReadableArray readableArray) {
        ArrayList arrayList = new ArrayList(readableArray.size());
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            arrayList.add(m22020g(readableArray.getMap(i10)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: p */
    public static List m22029p(ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(readableArray.size());
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            arrayList.add(readableArray.getString(i10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    public static String[] m22030q(Set set) {
        String[] strArr = new String[set.size()];
        Iterator it = set.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            strArr[i10] = (String) it.next();
            i10++;
        }
        return strArr;
    }
}
