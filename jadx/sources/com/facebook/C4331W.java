package com.facebook;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import p366e3.C6114J;
import p366e3.C6124U;

/* JADX INFO: renamed from: com.facebook.W */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4331W {

    /* JADX INFO: renamed from: i */
    public static final a f17314i = new a(null);

    /* JADX INFO: renamed from: j */
    private static final String f17315j = C4331W.class.getCanonicalName();

    /* JADX INFO: renamed from: a */
    private final C4326Q f17316a;

    /* JADX INFO: renamed from: b */
    private final HttpURLConnection f17317b;

    /* JADX INFO: renamed from: c */
    private final String f17318c;

    /* JADX INFO: renamed from: d */
    private final JSONObject f17319d;

    /* JADX INFO: renamed from: e */
    private final JSONArray f17320e;

    /* JADX INFO: renamed from: f */
    private final C4306C f17321f;

    /* JADX INFO: renamed from: g */
    private final JSONObject f17322g;

    /* JADX INFO: renamed from: h */
    private final JSONArray f17323h;

    /* JADX INFO: renamed from: com.facebook.W$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        private final C4331W m19161b(C4326Q c4326q, HttpURLConnection httpURLConnection, Object NULL, Object obj) throws JSONException {
            if (NULL instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) NULL;
                C4306C c4306cM18958a = C4306C.f17196u.m18958a(jSONObject, obj, httpURLConnection);
                if (c4306cM18958a != null) {
                    Log.e(C4331W.f17315j, c4306cM18958a.toString());
                    if (c4306cM18958a.m18945c() == 190 && C6124U.m26083a0(c4326q.m19061m())) {
                        if (c4306cM18958a.m18954l() != 493) {
                            C4335a.f17341r.m19210i(null);
                        } else {
                            C4335a.c cVar = C4335a.f17341r;
                            C4335a c4335aM19206e = cVar.m19206e();
                            if (c4335aM19206e != null && !c4335aM19206e.m19196o()) {
                                cVar.m19205d();
                            }
                        }
                    }
                    return new C4331W(c4326q, httpURLConnection, c4306cM18958a);
                }
                Object objM26072P = C6124U.m26072P(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT");
                if (objM26072P instanceof JSONObject) {
                    JSONObject jSONObject2 = (JSONObject) objM26072P;
                    return new C4331W(c4326q, httpURLConnection, jSONObject2.toString(), jSONObject2);
                }
                if (objM26072P instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objM26072P;
                    return new C4331W(c4326q, httpURLConnection, jSONArray.toString(), jSONArray);
                }
                NULL = JSONObject.NULL;
                Intrinsics.checkNotNullExpressionValue(NULL, "NULL");
            }
            if (NULL == JSONObject.NULL) {
                return new C4331W(c4326q, httpURLConnection, NULL.toString(), (JSONObject) null);
            }
            throw new C5106z("Got unexpected object type in response, class: " + NULL.getClass().getSimpleName());
        }

        /* JADX INFO: renamed from: c */
        private final List m19162c(HttpURLConnection httpURLConnection, List list, Object obj) {
            Object obj2;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            if (size == 1) {
                C4326Q c4326q = (C4326Q) list.get(0);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("body", obj);
                    jSONObject.put("code", httpURLConnection != null ? httpURLConnection.getResponseCode() : 200);
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(jSONObject);
                    obj2 = jSONArray;
                } catch (IOException e10) {
                    arrayList.add(new C4331W(c4326q, httpURLConnection, new C4306C(httpURLConnection, e10)));
                    obj2 = obj;
                } catch (JSONException e11) {
                    arrayList.add(new C4331W(c4326q, httpURLConnection, new C4306C(httpURLConnection, e11)));
                    obj2 = obj;
                }
            } else {
                obj2 = obj;
            }
            if (obj2 instanceof JSONArray) {
                JSONArray jSONArray2 = (JSONArray) obj2;
                if (jSONArray2.length() == size) {
                    int length = jSONArray2.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        C4326Q c4326q2 = (C4326Q) list.get(i10);
                        try {
                            Object obj3 = ((JSONArray) obj2).get(i10);
                            Intrinsics.checkNotNullExpressionValue(obj3, "obj");
                            arrayList.add(m19161b(c4326q2, httpURLConnection, obj3, obj));
                        } catch (C5106z e12) {
                            arrayList.add(new C4331W(c4326q2, httpURLConnection, new C4306C(httpURLConnection, e12)));
                        } catch (JSONException e13) {
                            arrayList.add(new C4331W(c4326q2, httpURLConnection, new C4306C(httpURLConnection, e13)));
                        }
                    }
                    return arrayList;
                }
            }
            throw new C5106z("Unexpected number of results");
        }

        /* JADX INFO: renamed from: a */
        public final List m19163a(List requests, HttpURLConnection httpURLConnection, C5106z c5106z) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(requests, 10));
            Iterator it = requests.iterator();
            while (it.hasNext()) {
                arrayList.add(new C4331W((C4326Q) it.next(), httpURLConnection, new C4306C(httpURLConnection, c5106z)));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: d */
        public final List m19164d(InputStream inputStream, HttpURLConnection httpURLConnection, C4330V requests) throws IOException {
            Intrinsics.checkNotNullParameter(requests, "requests");
            String strM26127w0 = C6124U.m26127w0(inputStream);
            C6114J.f23131e.m25949c(EnumC4334Z.INCLUDE_RAW_RESPONSES, "Response", "Response (raw)\n  Size: %d\n  Response:\n%s\n", Integer.valueOf(strM26127w0.length()), strM26127w0);
            return m19165e(strM26127w0, httpURLConnection, requests);
        }

        /* JADX INFO: renamed from: e */
        public final List m19165e(String responseString, HttpURLConnection httpURLConnection, C4330V requests) throws JSONException {
            Intrinsics.checkNotNullParameter(responseString, "responseString");
            Intrinsics.checkNotNullParameter(requests, "requests");
            Object resultObject = new JSONTokener(responseString).nextValue();
            Intrinsics.checkNotNullExpressionValue(resultObject, "resultObject");
            List listM19162c = m19162c(httpURLConnection, requests, resultObject);
            C6114J.f23131e.m25949c(EnumC4334Z.REQUESTS, "Response", "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n", requests.m19148r(), Integer.valueOf(responseString.length()), listM19162c);
            return listM19162c;
        }

        /* JADX INFO: renamed from: f */
        public final List m19166f(HttpURLConnection connection, C4330V requests) {
            List listM19163a;
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(requests, "requests");
            try {
                try {
                    try {
                        if (!C4322M.m18978I()) {
                            Log.e(C4331W.f17315j, "GraphRequest can't be used when Facebook SDK isn't fully initialized");
                            throw new C5106z("GraphRequest can't be used when Facebook SDK isn't fully initialized");
                        }
                        InputStream errorStream = connection.getResponseCode() >= 400 ? connection.getErrorStream() : connection.getInputStream();
                        List listM19164d = m19164d(errorStream, connection, requests);
                        C6124U.m26100j(errorStream);
                        return listM19164d;
                    } catch (Exception e10) {
                        C6114J.f23131e.m25949c(EnumC4334Z.REQUESTS, "Response", "Response <Error>: %s", e10);
                        listM19163a = m19163a(requests, connection, new C5106z(e10));
                        C6124U.m26100j(null);
                        return listM19163a;
                    }
                } catch (C5106z e11) {
                    C6114J.f23131e.m25949c(EnumC4334Z.REQUESTS, "Response", "Response <Error>: %s", e11);
                    listM19163a = m19163a(requests, connection, e11);
                    C6124U.m26100j(null);
                    return listM19163a;
                }
            } catch (Throwable th) {
                C6124U.m26100j(null);
                throw th;
            }
        }

        private a() {
        }
    }

    public C4331W(C4326Q request, HttpURLConnection httpURLConnection, String str, JSONObject jSONObject, JSONArray jSONArray, C4306C c4306c) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.f17316a = request;
        this.f17317b = httpURLConnection;
        this.f17318c = str;
        this.f17319d = jSONObject;
        this.f17320e = jSONArray;
        this.f17321f = c4306c;
        this.f17322g = jSONObject;
        this.f17323h = jSONArray;
    }

    /* JADX INFO: renamed from: b */
    public final C4306C m19158b() {
        return this.f17321f;
    }

    /* JADX INFO: renamed from: c */
    public final JSONObject m19159c() {
        return this.f17319d;
    }

    /* JADX INFO: renamed from: d */
    public final JSONObject m19160d() {
        return this.f17322g;
    }

    public String toString() {
        String str;
        try {
            C8014J c8014j = C8014J.f30729a;
            Locale locale = Locale.US;
            HttpURLConnection httpURLConnection = this.f17317b;
            str = String.format(locale, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(httpURLConnection != null ? httpURLConnection.getResponseCode() : 200)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        } catch (IOException unused) {
            str = "unknown";
        }
        String str2 = "{Response:  responseCode: " + str + ", graphObject: " + this.f17319d + ", error: " + this.f17321f + "}";
        Intrinsics.checkNotNullExpressionValue(str2, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4331W(C4326Q request, HttpURLConnection httpURLConnection, String rawResponse, JSONObject jSONObject) {
        this(request, httpURLConnection, rawResponse, jSONObject, null, null);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4331W(C4326Q request, HttpURLConnection httpURLConnection, String rawResponse, JSONArray graphObjects) {
        this(request, httpURLConnection, rawResponse, null, graphObjects, null);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
        Intrinsics.checkNotNullParameter(graphObjects, "graphObjects");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4331W(C4326Q request, HttpURLConnection httpURLConnection, C4306C error) {
        this(request, httpURLConnection, null, null, null, error);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(error, "error");
    }
}
