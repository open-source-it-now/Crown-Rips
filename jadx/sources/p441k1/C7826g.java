package p441k1;

import com.facebook.C4326Q;
import com.facebook.EnumC4334Z;
import com.google.firebase.messaging.Constants;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.C8015K;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;
import p366e3.C6114J;
import p366e3.C6124U;
import p462l8.AbstractC8213r;
import p462l8.C8220y;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: k1.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C7826g {

    /* JADX INFO: renamed from: a */
    public static final C7826g f30270a = new C7826g();

    /* JADX INFO: renamed from: b */
    private static final HashSet f30271b = AbstractC7953V.m34365f(200, 202);

    /* JADX INFO: renamed from: c */
    private static final HashSet f30272c = AbstractC7953V.m34365f(503, 504, 429);

    /* JADX INFO: renamed from: d */
    public static a f30273d;

    /* JADX INFO: renamed from: e */
    public static List f30274e;

    /* JADX INFO: renamed from: f */
    private static int f30275f;

    /* JADX INFO: renamed from: k1.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final String f30276a;

        /* JADX INFO: renamed from: b */
        private final String f30277b;

        /* JADX INFO: renamed from: c */
        private final String f30278c;

        public a(String datasetID, String cloudBridgeURL, String accessKey) {
            Intrinsics.checkNotNullParameter(datasetID, "datasetID");
            Intrinsics.checkNotNullParameter(cloudBridgeURL, "cloudBridgeURL");
            Intrinsics.checkNotNullParameter(accessKey, "accessKey");
            this.f30276a = datasetID;
            this.f30277b = cloudBridgeURL;
            this.f30278c = accessKey;
        }

        /* JADX INFO: renamed from: a */
        public final String m34006a() {
            return this.f30278c;
        }

        /* JADX INFO: renamed from: b */
        public final String m34007b() {
            return this.f30277b;
        }

        /* JADX INFO: renamed from: c */
        public final String m34008c() {
            return this.f30276a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m34617b(this.f30276a, aVar.f30276a) && Intrinsics.m34617b(this.f30277b, aVar.f30277b) && Intrinsics.m34617b(this.f30278c, aVar.f30278c);
        }

        public int hashCode() {
            return (((this.f30276a.hashCode() * 31) + this.f30277b.hashCode()) * 31) + this.f30278c.hashCode();
        }

        public String toString() {
            return "CloudBridgeCredentials(datasetID=" + this.f30276a + ", cloudBridgeURL=" + this.f30277b + ", accessKey=" + this.f30278c + ')';
        }
    }

    /* JADX INFO: renamed from: k1.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8033o implements Function2 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f30279a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List list) {
            super(2);
            this.f30279a = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m34010c(Integer num, List processedEvents) {
            Intrinsics.checkNotNullParameter(processedEvents, "$processedEvents");
            if (CollectionsKt.m34271Y(C7826g.f30271b, num)) {
                return;
            }
            C7826g.f30270a.m34002g(num, processedEvents, 5);
        }

        /* JADX INFO: renamed from: b */
        public final void m34011b(String str, final Integer num) {
            final List list = this.f30279a;
            C6124U.m26056F0(new Runnable() { // from class: k1.h
                @Override // java.lang.Runnable
                public final void run() {
                    C7826g.b.m34010c(num, list);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m34011b((String) obj, (Integer) obj2);
            return Unit.f30640a;
        }
    }

    private C7826g() {
    }

    /* JADX INFO: renamed from: d */
    public static final void m33995d(String datasetID, String url, String accessKey) {
        Intrinsics.checkNotNullParameter(datasetID, "datasetID");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        C7826g c7826g = f30270a;
        c7826g.m34004i(new a(datasetID, url, accessKey));
        c7826g.m34005j(new ArrayList());
    }

    /* JADX INFO: renamed from: k */
    private final List m33996k(C4326Q c4326q) {
        JSONObject jSONObjectM19063q = c4326q.m19063q();
        if (jSONObjectM19063q == null) {
            return null;
        }
        Map mapV = AbstractC7944L.m34346v(C6124U.m26110o(jSONObjectM19063q));
        Object objM19068w = c4326q.m19068w();
        Intrinsics.m34620e(objM19068w, "null cannot be cast to non-null type kotlin.Any");
        mapV.put("custom_events", objM19068w);
        StringBuilder sb2 = new StringBuilder();
        for (String str : mapV.keySet()) {
            sb2.append(str);
            sb2.append(" : ");
            sb2.append(mapV.get(str));
            sb2.append(System.getProperty("line.separator"));
        }
        C6114J.f23131e.m25949c(EnumC4334Z.APP_EVENTS, "CAPITransformerWebRequests", "\nGraph Request data: \n\n%s \n\n", sb2);
        return C7824e.f30247a.m33982e(mapV);
    }

    /* JADX INFO: renamed from: l */
    public static final void m33997l(final C4326Q request) {
        Intrinsics.checkNotNullParameter(request, "request");
        C6124U.m26056F0(new Runnable() { // from class: k1.f
            @Override // java.lang.Runnable
            public final void run() {
                C7826g.m33998m(request);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m33998m(C4326Q request) {
        Intrinsics.checkNotNullParameter(request, "$request");
        String strM19064r = request.m19064r();
        List listSplit$default = strM19064r != null ? StringsKt.split$default(strM19064r, new String[]{"/"}, false, 0, 6, null) : null;
        if (listSplit$default == null || listSplit$default.size() != 2) {
            C6114J.f23131e.m25949c(EnumC4334Z.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n GraphPathComponents Error when logging: \n%s", request);
            return;
        }
        try {
            C7826g c7826g = f30270a;
            String str = c7826g.m34000e().m34007b() + "/capi/" + c7826g.m34000e().m34008c() + "/events";
            List listM33996k = c7826g.m33996k(request);
            if (listM33996k == null) {
                return;
            }
            c7826g.m33999c(listM33996k);
            int iMin = Math.min(c7826g.m34001f().size(), 10);
            List listI0 = CollectionsKt.m34251I0(c7826g.m34001f(), new IntRange(0, iMin - 1));
            c7826g.m34001f().subList(0, iMin).clear();
            JSONArray jSONArray = new JSONArray((Collection) listI0);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, jSONArray);
            linkedHashMap.put("accessKey", c7826g.m34000e().m34006a());
            c7826g.m34003h(str, "POST", new JSONObject(linkedHashMap).toString(), AbstractC7944L.m34330f(AbstractC8213r.m35247a("Content-Type", "application/json")), 60000, new b(listI0));
        } catch (C8220y e10) {
            C6114J.f23131e.m25949c(EnumC4334Z.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n Credentials not initialized Error when logging: \n%s", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m33999c(List list) {
        if (list != null) {
            m34001f().addAll(list);
        }
        int iMax = Math.max(0, m34001f().size() - 1000);
        if (iMax > 0) {
            List listA0 = CollectionsKt.m34275a0(m34001f(), iMax);
            Intrinsics.m34620e(listA0, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.collections.Map<kotlin.String, kotlin.Any>>");
            m34005j(C8015K.m34638c(listA0));
        }
    }

    /* JADX INFO: renamed from: e */
    public final a m34000e() {
        a aVar = f30273d;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.m34635t("credentials");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final List m34001f() {
        List list = f30274e;
        if (list != null) {
            return list;
        }
        Intrinsics.m34635t("transformedEvents");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m34002g(Integer num, List processedEvents, int i10) {
        Intrinsics.checkNotNullParameter(processedEvents, "processedEvents");
        if (CollectionsKt.m34271Y(f30272c, num)) {
            if (f30275f >= i10) {
                m34001f().clear();
                f30275f = 0;
            } else {
                m34001f().addAll(0, processedEvents);
                f30275f++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0117  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    public final void m34003h(String urlStr, String requestMethod, String str, Map map, int i10, Function2 function2) {
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(urlStr, "urlStr");
        Intrinsics.checkNotNullParameter(requestMethod, "requestMethod");
        try {
            URLConnection uRLConnectionOpenConnection = new URL(urlStr).openConnection();
            Intrinsics.m34620e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setRequestMethod(requestMethod);
            if (map != null && (setKeySet = map.keySet()) != null) {
                for (String str2 : setKeySet) {
                    httpURLConnection.setRequestProperty(str2, (String) map.get(str2));
                }
            }
            httpURLConnection.setDoOutput(httpURLConnection.getRequestMethod().equals("POST") || httpURLConnection.getRequestMethod().equals("PUT"));
            httpURLConnection.setConnectTimeout(i10);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(bufferedOutputStream, "UTF-8"));
            bufferedWriter.write(str);
            bufferedWriter.flush();
            bufferedWriter.close();
            bufferedOutputStream.close();
            StringBuilder sb2 = new StringBuilder();
            if (f30271b.contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sb2.append(line);
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC9148c.m39313a(bufferedReader, th);
                            throw th2;
                        }
                    }
                    C6114J.f23131e.m25949c(EnumC4334Z.APP_EVENTS, "CAPITransformerWebRequests", "Connection failed, retrying: \n%s", e.toString());
                    if (function2 != null) {
                        function2.invoke(null, 503);
                    }
                }
                Unit unit = Unit.f30640a;
                AbstractC9148c.m39313a(bufferedReader, null);
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "connResponseSB.toString()");
            C6114J.f23131e.m25949c(EnumC4334Z.APP_EVENTS, "CAPITransformerWebRequests", "\nResponse Received: \n%s\n%s", string, Integer.valueOf(httpURLConnection.getResponseCode()));
            if (function2 != null) {
                function2.invoke(string, Integer.valueOf(httpURLConnection.getResponseCode()));
            }
        } catch (UnknownHostException e10) {
            C6114J.f23131e.m25949c(EnumC4334Z.APP_EVENTS, "CAPITransformerWebRequests", "Connection failed, retrying: \n%s", e10.toString());
            if (function2 != null) {
                function2.invoke(null, 503);
            }
        } catch (IOException e11) {
            C6114J.f23131e.m25949c(EnumC4334Z.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "Send to server failed: \n%s", e11.toString());
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m34004i(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        f30273d = aVar;
    }

    /* JADX INFO: renamed from: j */
    public final void m34005j(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        f30274e = list;
    }
}
