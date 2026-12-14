package com.facebook;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6111G;
import p366e3.C6114J;
import p366e3.C6120P;
import p366e3.C6124U;
import p366e3.C6125V;

/* JADX INFO: renamed from: com.facebook.Q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4326Q {

    /* JADX INFO: renamed from: n */
    public static final c f17270n = new c(null);

    /* JADX INFO: renamed from: o */
    public static final String f17271o = C4326Q.class.getSimpleName();

    /* JADX INFO: renamed from: p */
    private static final String f17272p;

    /* JADX INFO: renamed from: q */
    private static String f17273q;

    /* JADX INFO: renamed from: r */
    private static final Pattern f17274r;

    /* JADX INFO: renamed from: s */
    private static volatile String f17275s;

    /* JADX INFO: renamed from: a */
    private C4335a f17276a;

    /* JADX INFO: renamed from: b */
    private String f17277b;

    /* JADX INFO: renamed from: c */
    private JSONObject f17278c;

    /* JADX INFO: renamed from: d */
    private String f17279d;

    /* JADX INFO: renamed from: e */
    private String f17280e;

    /* JADX INFO: renamed from: f */
    private boolean f17281f;

    /* JADX INFO: renamed from: g */
    private Bundle f17282g;

    /* JADX INFO: renamed from: h */
    private Object f17283h;

    /* JADX INFO: renamed from: i */
    private String f17284i;

    /* JADX INFO: renamed from: j */
    private b f17285j;

    /* JADX INFO: renamed from: k */
    private EnumC4332X f17286k;

    /* JADX INFO: renamed from: l */
    private boolean f17287l;

    /* JADX INFO: renamed from: m */
    private String f17288m;

    /* JADX INFO: renamed from: com.facebook.Q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final C4326Q f17289a;

        /* JADX INFO: renamed from: b */
        private final Object f17290b;

        public a(C4326Q request, Object obj) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.f17289a = request;
            this.f17290b = obj;
        }

        /* JADX INFO: renamed from: a */
        public final C4326Q m19070a() {
            return this.f17289a;
        }

        /* JADX INFO: renamed from: b */
        public final Object m19071b() {
            return this.f17290b;
        }
    }

    /* JADX INFO: renamed from: com.facebook.Q$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo19030a(C4331W c4331w);
    }

    /* JADX INFO: renamed from: com.facebook.Q$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: C */
        public final String m19072C(Object obj) {
            if (obj instanceof String) {
                return (String) obj;
            }
            if ((obj instanceof Boolean) || (obj instanceof Number)) {
                return obj.toString();
            }
            if (!(obj instanceof Date)) {
                throw new IllegalArgumentException("Unsupported parameter type.");
            }
            String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
            Intrinsics.checkNotNullExpressionValue(str, "iso8601DateFormat.format(value)");
            return str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX INFO: renamed from: D */
        public final void m19073D(JSONObject jSONObject, String str, e eVar) {
            boolean z10;
            if (m19093u(str)) {
                int iD0 = StringsKt.m34890d0(str, ":", 0, false, 6, null);
                int iD1 = StringsKt.m34890d0(str, "?", 0, false, 6, null);
                if (iD0 <= 3 || (iD1 != -1 && iD0 >= iD1)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Object value = jSONObject.opt(key);
                boolean z11 = z10 && StringsKt.m35022w(key, "image", true);
                Intrinsics.checkNotNullExpressionValue(key, "key");
                Intrinsics.checkNotNullExpressionValue(value, "value");
                m19074E(key, value, eVar, z11);
            }
        }

        /* JADX INFO: renamed from: E */
        private final void m19074E(String str, Object obj, e eVar, boolean z10) {
            Class<?> cls = obj.getClass();
            if (JSONObject.class.isAssignableFrom(cls)) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) obj;
                if (z10) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        C8014J c8014j = C8014J.f30729a;
                        String str2 = String.format("%s[%s]", Arrays.copyOf(new Object[]{str, next}, 2));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
                        Object objOpt = jSONObject.opt(next);
                        Intrinsics.checkNotNullExpressionValue(objOpt, "jsonObject.opt(propertyName)");
                        m19074E(str2, objOpt, eVar, z10);
                    }
                    return;
                }
                if (jSONObject.has("id")) {
                    String strOptString = jSONObject.optString("id");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"id\")");
                    m19074E(str, strOptString, eVar, z10);
                    return;
                } else if (jSONObject.has(ImagesContract.URL)) {
                    String strOptString2 = jSONObject.optString(ImagesContract.URL);
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(\"url\")");
                    m19074E(str, strOptString2, eVar, z10);
                    return;
                } else {
                    if (jSONObject.has("fbsdk:create_object")) {
                        String string = jSONObject.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
                        m19074E(str, string, eVar, z10);
                        return;
                    }
                    return;
                }
            }
            if (JSONArray.class.isAssignableFrom(cls)) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type org.json.JSONArray");
                JSONArray jSONArray = (JSONArray) obj;
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    C8014J c8014j2 = C8014J.f30729a;
                    String str3 = String.format(Locale.ROOT, "%s[%d]", Arrays.copyOf(new Object[]{str, Integer.valueOf(i10)}, 2));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(locale, format, *args)");
                    Object objOpt2 = jSONArray.opt(i10);
                    Intrinsics.checkNotNullExpressionValue(objOpt2, "jsonArray.opt(i)");
                    m19074E(str3, objOpt2, eVar, z10);
                }
                return;
            }
            if (String.class.isAssignableFrom(cls) || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls)) {
                eVar.mo19114a(str, obj.toString());
                return;
            }
            if (Date.class.isAssignableFrom(cls)) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type java.util.Date");
                String str4 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
                Intrinsics.checkNotNullExpressionValue(str4, "iso8601DateFormat.format(date)");
                eVar.mo19114a(str, str4);
                return;
            }
            C6124U.m26105l0(C4326Q.f17271o, "The type of property " + str + " in the graph object is unknown. It won't be sent in the request.");
        }

        /* JADX INFO: renamed from: F */
        private final void m19075F(C4330V c4330v, C6114J c6114j, int i10, URL url, OutputStream outputStream, boolean z10) throws JSONException, IOException {
            g gVar = new g(outputStream, c6114j, z10);
            if (i10 != 1) {
                String strM19088p = m19088p(c4330v);
                if (strM19088p.length() == 0) {
                    throw new C5106z("App ID was not specified at the request or Settings.");
                }
                gVar.mo19114a("batch_app_id", strM19088p);
                HashMap map = new HashMap();
                m19079K(gVar, c4330v, map);
                if (c6114j != null) {
                    c6114j.m25941b("  Attachments:\n");
                }
                m19077I(map, gVar);
                return;
            }
            C4326Q c4326qM19144l = c4330v.get(0);
            HashMap map2 = new HashMap();
            for (String key : c4326qM19144l.m19066u().keySet()) {
                Object obj = c4326qM19144l.m19066u().get(key);
                if (m19094v(obj)) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    map2.put(key, new a(c4326qM19144l, obj));
                }
            }
            if (c6114j != null) {
                c6114j.m25941b("  Parameters:\n");
            }
            m19078J(c4326qM19144l.m19066u(), gVar, c4326qM19144l);
            if (c6114j != null) {
                c6114j.m25941b("  Attachments:\n");
            }
            m19077I(map2, gVar);
            JSONObject jSONObjectM19063q = c4326qM19144l.m19063q();
            if (jSONObjectM19063q != null) {
                String path = url.getPath();
                Intrinsics.checkNotNullExpressionValue(path, "url.path");
                m19073D(jSONObjectM19063q, path, gVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: H */
        public static final void m19076H(ArrayList callbacks, C4330V requests) {
            Intrinsics.checkNotNullParameter(callbacks, "$callbacks");
            Intrinsics.checkNotNullParameter(requests, "$requests");
            Iterator it = callbacks.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                b bVar = (b) pair.first;
                Object obj = pair.second;
                Intrinsics.checkNotNullExpressionValue(obj, "pair.second");
                bVar.mo19030a((C4331W) obj);
            }
            Iterator it2 = requests.m19147q().iterator();
            while (it2.hasNext()) {
                ((C4330V.a) it2.next()).mo19156a(requests);
            }
        }

        /* JADX INFO: renamed from: I */
        private final void m19077I(Map map, g gVar) throws IOException {
            for (Map.Entry entry : map.entrySet()) {
                if (C4326Q.f17270n.m19094v(((a) entry.getValue()).m19071b())) {
                    gVar.m19127j((String) entry.getKey(), ((a) entry.getValue()).m19071b(), ((a) entry.getValue()).m19070a());
                }
            }
        }

        /* JADX INFO: renamed from: J */
        private final void m19078J(Bundle bundle, g gVar, C4326Q c4326q) throws IOException {
            for (String key : bundle.keySet()) {
                Object obj = bundle.get(key);
                if (m19095w(obj)) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    gVar.m19127j(key, obj, c4326q);
                }
            }
        }

        /* JADX INFO: renamed from: K */
        private final void m19079K(g gVar, Collection collection, Map map) throws JSONException, IOException {
            JSONArray jSONArray = new JSONArray();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((C4326Q) it.next()).m19033C(jSONArray, map);
            }
            gVar.m19129l("batch", jSONArray, collection);
        }

        /* JADX INFO: renamed from: M */
        private final void m19080M(HttpURLConnection httpURLConnection, boolean z10) {
            if (!z10) {
                httpURLConnection.setRequestProperty("Content-Type", m19089q());
            } else {
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
            }
        }

        /* JADX INFO: renamed from: g */
        private final HttpURLConnection m19087g(URL url) throws IOException {
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            Intrinsics.m34620e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setRequestProperty("User-Agent", m19090r());
            httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().toString());
            httpURLConnection.setChunkedStreamingMode(0);
            return httpURLConnection;
        }

        /* JADX INFO: renamed from: p */
        private final String m19088p(C4330V c4330v) {
            String strM19145m = c4330v.m19145m();
            if (strM19145m != null && !c4330v.isEmpty()) {
                return strM19145m;
            }
            Iterator<E> it = c4330v.iterator();
            while (it.hasNext()) {
                C4335a c4335aM19061m = ((C4326Q) it.next()).m19061m();
                if (c4335aM19061m != null) {
                    return c4335aM19061m.m19185c();
                }
            }
            String str = C4326Q.f17273q;
            return (str == null || str.length() <= 0) ? C4322M.m19015n() : str;
        }

        /* JADX INFO: renamed from: q */
        private final String m19089q() {
            C8014J c8014j = C8014J.f30729a;
            String str = String.format("multipart/form-data; boundary=%s", Arrays.copyOf(new Object[]{C4326Q.f17272p}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            return str;
        }

        /* JADX INFO: renamed from: r */
        private final String m19090r() {
            if (C4326Q.f17275s == null) {
                C8014J c8014j = C8014J.f30729a;
                String str = String.format("%s.%s", Arrays.copyOf(new Object[]{"FBAndroidSDK", "18.3.0"}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                C4326Q.f17275s = str;
                String strM25935a = C6111G.m25935a();
                if (!C6124U.m26091e0(strM25935a)) {
                    String str2 = String.format(Locale.ROOT, "%s/%s", Arrays.copyOf(new Object[]{C4326Q.f17275s, strM25935a}, 2));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(locale, format, *args)");
                    C4326Q.f17275s = str2;
                }
            }
            return C4326Q.f17275s;
        }

        /* JADX INFO: renamed from: s */
        private final boolean m19091s(C4330V c4330v) {
            for (C4330V.a aVar : c4330v.m19147q()) {
            }
            Iterator<E> it = c4330v.iterator();
            while (it.hasNext()) {
                ((C4326Q) it.next()).m19062o();
            }
            return false;
        }

        /* JADX INFO: renamed from: t */
        private final boolean m19092t(C4330V c4330v) {
            Iterator<E> it = c4330v.iterator();
            while (it.hasNext()) {
                C4326Q c4326q = (C4326Q) it.next();
                Iterator<String> it2 = c4326q.m19066u().keySet().iterator();
                while (it2.hasNext()) {
                    if (m19094v(c4326q.m19066u().get(it2.next()))) {
                        return false;
                    }
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: u */
        private final boolean m19093u(String str) {
            Matcher matcher = C4326Q.f17274r.matcher(str);
            if (matcher.matches()) {
                str = matcher.group(1);
                Intrinsics.checkNotNullExpressionValue(str, "matcher.group(1)");
            }
            return StringsKt.m35015K(str, "me/", false, 2, null) || StringsKt.m35015K(str, "/me/", false, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: v */
        public final boolean m19094v(Object obj) {
            return (obj instanceof Bitmap) || (obj instanceof byte[]) || (obj instanceof Uri) || (obj instanceof ParcelFileDescriptor) || (obj instanceof f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: w */
        public final boolean m19095w(Object obj) {
            return (obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof Date);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: z */
        public static final void m19096z(d dVar, C4331W response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (dVar != null) {
                dVar.m19113a(response.m19159c(), response);
            }
        }

        /* JADX INFO: renamed from: A */
        public final C4326Q m19097A(C4335a c4335a, String str, JSONObject jSONObject, b bVar) {
            C4326Q c4326q = new C4326Q(c4335a, str, null, EnumC4332X.POST, bVar, null, 32, null);
            c4326q.m19053G(jSONObject);
            return c4326q;
        }

        /* JADX INFO: renamed from: B */
        public final C4326Q m19098B(C4335a c4335a, String str, Bundle bundle, b bVar) {
            return new C4326Q(c4335a, str, bundle, EnumC4332X.POST, bVar, null, 32, null);
        }

        /* JADX INFO: renamed from: G */
        public final void m19099G(final C4330V requests, List responses) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            Intrinsics.checkNotNullParameter(responses, "responses");
            int size = requests.size();
            final ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < size; i10++) {
                C4326Q c4326qM19144l = requests.get(i10);
                if (c4326qM19144l.m19062o() != null) {
                    arrayList.add(new Pair(c4326qM19144l.m19062o(), responses.get(i10)));
                }
            }
            if (arrayList.size() > 0) {
                Runnable runnable = new Runnable() { // from class: com.facebook.S
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4326Q.c.m19076H(arrayList, requests);
                    }
                };
                Handler handlerM19146n = requests.m19146n();
                if (handlerM19146n != null) {
                    handlerM19146n.post(runnable);
                } else {
                    runnable.run();
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:53:? A[SYNTHETIC] */
        /* JADX INFO: renamed from: L */
        public final void m19100L(C4330V requests, HttpURLConnection connection) throws Throwable {
            Throwable th;
            OutputStream outputStream;
            URL url;
            c cVar;
            OutputStream c4346f0;
            C4330V c4330v;
            Intrinsics.checkNotNullParameter(requests, "requests");
            Intrinsics.checkNotNullParameter(connection, "connection");
            C6114J c6114j = new C6114J(EnumC4334Z.REQUESTS, "Request");
            int size = requests.size();
            boolean zM19092t = m19092t(requests);
            OutputStream outputStream2 = null;
            EnumC4332X enumC4332XM19065t = size == 1 ? requests.get(0).m19065t() : null;
            if (enumC4332XM19065t == null) {
                enumC4332XM19065t = EnumC4332X.POST;
            }
            connection.setRequestMethod(enumC4332XM19065t.name());
            m19080M(connection, zM19092t);
            URL url2 = connection.getURL();
            c6114j.m25941b("Request:\n");
            c6114j.m25943d("Id", requests.m19148r());
            Intrinsics.checkNotNullExpressionValue(url2, "url");
            c6114j.m25943d("URL", url2);
            String requestMethod = connection.getRequestMethod();
            Intrinsics.checkNotNullExpressionValue(requestMethod, "connection.requestMethod");
            c6114j.m25943d("Method", requestMethod);
            String requestProperty = connection.getRequestProperty("User-Agent");
            Intrinsics.checkNotNullExpressionValue(requestProperty, "connection.getRequestProperty(\"User-Agent\")");
            c6114j.m25943d("User-Agent", requestProperty);
            String requestProperty2 = connection.getRequestProperty("Content-Type");
            Intrinsics.checkNotNullExpressionValue(requestProperty2, "connection.getRequestProperty(\"Content-Type\")");
            c6114j.m25943d("Content-Type", requestProperty2);
            connection.setConnectTimeout(requests.m19151u());
            connection.setReadTimeout(requests.m19151u());
            if (enumC4332XM19065t != EnumC4332X.POST) {
                c6114j.m25944e();
                return;
            }
            connection.setDoOutput(true);
            try {
                OutputStream bufferedOutputStream = new BufferedOutputStream(connection.getOutputStream());
                if (zM19092t) {
                    try {
                        bufferedOutputStream = new GZIPOutputStream(bufferedOutputStream);
                    } catch (Throwable th2) {
                        th = th2;
                        outputStream2 = bufferedOutputStream;
                        if (outputStream2 == null) {
                            throw th;
                        }
                        outputStream2.close();
                        throw th;
                    }
                }
                try {
                    if (m19091s(requests)) {
                        C4344e0 c4344e0 = new C4344e0(requests.m19146n());
                        m19075F(requests, null, size, url2, c4344e0, zM19092t);
                        cVar = this;
                        url = url2;
                        OutputStream outputStream3 = bufferedOutputStream;
                        try {
                            c4346f0 = new C4346f0(outputStream3, requests, c4344e0.m19261i(), c4344e0.m19260h());
                            c4330v = requests;
                            zM19092t = zM19092t;
                            size = size;
                        } catch (Throwable th3) {
                            th = th3;
                            outputStream = outputStream3;
                            th = th;
                            outputStream2 = outputStream;
                            if (outputStream2 == null) {
                                throw th;
                            }
                            outputStream2.close();
                            throw th;
                        }
                    } else {
                        url = url2;
                        cVar = this;
                        c4346f0 = bufferedOutputStream;
                        c4330v = requests;
                    }
                    try {
                        cVar.m19075F(c4330v, c6114j, size, url, c4346f0, zM19092t);
                        c4346f0.close();
                        c6114j.m25944e();
                    } catch (Throwable th4) {
                        th = th4;
                        outputStream2 = c4346f0;
                        th = th;
                        if (outputStream2 == null) {
                            throw th;
                        }
                        outputStream2.close();
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    outputStream = bufferedOutputStream;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }

        /* JADX INFO: renamed from: N */
        public final HttpURLConnection m19101N(C4330V requests) throws Throwable {
            Intrinsics.checkNotNullParameter(requests, "requests");
            m19102O(requests);
            try {
                HttpURLConnection httpURLConnectionM19087g = null;
                try {
                    httpURLConnectionM19087g = m19087g(requests.size() == 1 ? new URL(requests.get(0).m19069x()) : new URL(C6120P.m26038h()));
                    m19100L(requests, httpURLConnectionM19087g);
                    return httpURLConnectionM19087g;
                } catch (IOException e10) {
                    C6124U.m26116r(httpURLConnectionM19087g);
                    throw new C5106z("could not construct request body", e10);
                } catch (JSONException e11) {
                    C6124U.m26116r(httpURLConnectionM19087g);
                    throw new C5106z("could not construct request body", e11);
                }
            } catch (MalformedURLException e12) {
                throw new C5106z("could not construct URL for request", e12);
            }
        }

        /* JADX INFO: renamed from: O */
        public final void m19102O(C4330V requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            Iterator<E> it = requests.iterator();
            while (it.hasNext()) {
                C4326Q c4326q = (C4326Q) it.next();
                if (EnumC4332X.GET == c4326q.m19065t() && C6124U.m26091e0(c4326q.m19066u().getString("fields"))) {
                    C6114J.a aVar = C6114J.f23131e;
                    EnumC4334Z enumC4334Z = EnumC4334Z.DEVELOPER_ERRORS;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("GET requests for /");
                    String strM19064r = c4326q.m19064r();
                    if (strM19064r == null) {
                        strM19064r = "";
                    }
                    sb2.append(strM19064r);
                    sb2.append(" should contain an explicit \"fields\" parameter.");
                    aVar.m25947a(enumC4334Z, 5, "Request", sb2.toString());
                }
            }
        }

        /* JADX INFO: renamed from: h */
        public final C4331W m19103h(C4326Q request) {
            Intrinsics.checkNotNullParameter(request, "request");
            List listM19106k = m19106k(request);
            if (listM19106k.size() == 1) {
                return (C4331W) listM19106k.get(0);
            }
            throw new C5106z("invalid state: expected a single response");
        }

        /* JADX INFO: renamed from: i */
        public final List m19104i(C4330V requests) throws Throwable {
            Exception exc;
            HttpURLConnection httpURLConnectionM19101N;
            List listM19110o;
            Intrinsics.checkNotNullParameter(requests, "requests");
            C6125V.m26148l(requests, "requests");
            HttpURLConnection httpURLConnection = null;
            try {
                httpURLConnectionM19101N = m19101N(requests);
                exc = null;
            } catch (Exception e10) {
                exc = e10;
                httpURLConnectionM19101N = null;
            } catch (Throwable th) {
                th = th;
                C6124U.m26116r(httpURLConnection);
                throw th;
            }
            try {
                if (httpURLConnectionM19101N != null) {
                    listM19110o = m19110o(httpURLConnectionM19101N, requests);
                } else {
                    List listM19163a = C4331W.f17314i.m19163a(requests.m19149s(), null, new C5106z(exc));
                    m19099G(requests, listM19163a);
                    listM19110o = listM19163a;
                }
                C6124U.m26116r(httpURLConnectionM19101N);
                return listM19110o;
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = httpURLConnectionM19101N;
                C6124U.m26116r(httpURLConnection);
                throw th;
            }
        }

        /* JADX INFO: renamed from: j */
        public final List m19105j(Collection requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            return m19104i(new C4330V(requests));
        }

        /* JADX INFO: renamed from: k */
        public final List m19106k(C4326Q... requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            return m19105j(AbstractC7967j.m34449I0(requests));
        }

        /* JADX INFO: renamed from: l */
        public final AsyncTaskC4329U m19107l(C4330V requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            C6125V.m26148l(requests, "requests");
            AsyncTaskC4329U asyncTaskC4329U = new AsyncTaskC4329U(requests);
            asyncTaskC4329U.executeOnExecutor(C4322M.m19022u(), new Void[0]);
            return asyncTaskC4329U;
        }

        /* JADX INFO: renamed from: m */
        public final AsyncTaskC4329U m19108m(Collection requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            return m19107l(new C4330V(requests));
        }

        /* JADX INFO: renamed from: n */
        public final AsyncTaskC4329U m19109n(C4326Q... requests) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            return m19108m(AbstractC7967j.m34449I0(requests));
        }

        /* JADX INFO: renamed from: o */
        public final List m19110o(HttpURLConnection connection, C4330V requests) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(requests, "requests");
            List listM19166f = C4331W.f17314i.m19166f(connection, requests);
            C6124U.m26116r(connection);
            int size = requests.size();
            if (size == listM19166f.size()) {
                m19099G(requests, listM19166f);
                C4457k.f18041f.m19871e().m19861l();
                return listM19166f;
            }
            C8014J c8014j = C8014J.f30729a;
            String str = String.format(Locale.US, "Received %d responses while expecting %d", Arrays.copyOf(new Object[]{Integer.valueOf(listM19166f.size()), Integer.valueOf(size)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
            throw new C5106z(str);
        }

        /* JADX INFO: renamed from: x */
        public final C4326Q m19111x(C4335a c4335a, String str, b bVar) {
            return new C4326Q(c4335a, str, null, null, bVar, null, 32, null);
        }

        /* JADX INFO: renamed from: y */
        public final C4326Q m19112y(C4335a c4335a, final d dVar) {
            return new C4326Q(c4335a, "me", null, null, new b(dVar) { // from class: com.facebook.T
                @Override // com.facebook.C4326Q.b
                /* JADX INFO: renamed from: a */
                public final void mo19030a(C4331W c4331w) {
                    C4326Q.c.m19096z(null, c4331w);
                }
            }, null, 32, null);
        }

        private c() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.Q$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface d {
        /* JADX INFO: renamed from: a */
        void m19113a(JSONObject jSONObject, C4331W c4331w);
    }

    /* JADX INFO: renamed from: com.facebook.Q$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface e {
        /* JADX INFO: renamed from: a */
        void mo19114a(String str, String str2);
    }

    /* JADX INFO: renamed from: com.facebook.Q$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Parcelable {

        /* JADX INFO: renamed from: a */
        private final String f17292a;

        /* JADX INFO: renamed from: b */
        private final Parcelable f17293b;

        /* JADX INFO: renamed from: c */
        public static final b f17291c = new b(null);
        public static final Parcelable.Creator<f> CREATOR = new a();

        /* JADX INFO: renamed from: com.facebook.Q$f$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public f createFromParcel(Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new f(source, (DefaultConstructorMarker) null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public f[] newArray(int i10) {
                return new f[i10];
            }
        }

        /* JADX INFO: renamed from: com.facebook.Q$f$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b {
            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private b() {
            }
        }

        public /* synthetic */ f(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
            this(parcel);
        }

        /* JADX INFO: renamed from: a */
        public final String m19115a() {
            return this.f17292a;
        }

        /* JADX INFO: renamed from: b */
        public final Parcelable m19116b() {
            return this.f17293b;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int i10) {
            Intrinsics.checkNotNullParameter(out, "out");
            out.writeString(this.f17292a);
            out.writeParcelable(this.f17293b, i10);
        }

        public f(Parcelable parcelable, String str) {
            this.f17292a = str;
            this.f17293b = parcelable;
        }

        private f(Parcel parcel) {
            this.f17292a = parcel.readString();
            this.f17293b = parcel.readParcelable(C4322M.m19014m().getClassLoader());
        }
    }

    /* JADX INFO: renamed from: com.facebook.Q$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class g implements e {

        /* JADX INFO: renamed from: a */
        private final OutputStream f17294a;

        /* JADX INFO: renamed from: b */
        private final C6114J f17295b;

        /* JADX INFO: renamed from: c */
        private boolean f17296c;

        /* JADX INFO: renamed from: d */
        private final boolean f17297d;

        public g(OutputStream outputStream, C6114J c6114j, boolean z10) {
            Intrinsics.checkNotNullParameter(outputStream, "outputStream");
            this.f17294a = outputStream;
            this.f17295b = c6114j;
            this.f17296c = true;
            this.f17297d = z10;
        }

        /* JADX INFO: renamed from: b */
        private final RuntimeException m19119b() {
            return new IllegalArgumentException("value is not a supported type.");
        }

        @Override // com.facebook.C4326Q.e
        /* JADX INFO: renamed from: a */
        public void mo19114a(String key, String value) throws IOException {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            m19123f(key, null, null);
            m19126i("%s", value);
            m19128k();
            C6114J c6114j = this.f17295b;
            if (c6114j != null) {
                c6114j.m25943d("    " + key, value);
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m19120c(String format, Object... args) throws IOException {
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(args, "args");
            if (this.f17297d) {
                OutputStream outputStream = this.f17294a;
                C8014J c8014j = C8014J.f30729a;
                Locale locale = Locale.US;
                Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
                String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
                String strEncode = URLEncoder.encode(str, "UTF-8");
                Intrinsics.checkNotNullExpressionValue(strEncode, "encode(String.format(Loc… format, *args), \"UTF-8\")");
                byte[] bytes = strEncode.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes);
                return;
            }
            if (this.f17296c) {
                OutputStream outputStream2 = this.f17294a;
                Charset charset = Charsets.UTF_8;
                byte[] bytes2 = "--".getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
                outputStream2.write(bytes2);
                OutputStream outputStream3 = this.f17294a;
                byte[] bytes3 = C4326Q.f17272p.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes3, "this as java.lang.String).getBytes(charset)");
                outputStream3.write(bytes3);
                OutputStream outputStream4 = this.f17294a;
                byte[] bytes4 = "\r\n".getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes4, "this as java.lang.String).getBytes(charset)");
                outputStream4.write(bytes4);
                this.f17296c = false;
            }
            OutputStream outputStream5 = this.f17294a;
            C8014J c8014j2 = C8014J.f30729a;
            Object[] objArrCopyOf2 = Arrays.copyOf(args, args.length);
            String str2 = String.format(format, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
            Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
            byte[] bytes5 = str2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes5, "this as java.lang.String).getBytes(charset)");
            outputStream5.write(bytes5);
        }

        /* JADX INFO: renamed from: d */
        public final void m19121d(String key, Bitmap bitmap) throws IOException {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            m19123f(key, key, "image/png");
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, this.f17294a);
            m19126i("", new Object[0]);
            m19128k();
            C6114J c6114j = this.f17295b;
            if (c6114j != null) {
                c6114j.m25943d("    " + key, "<Image>");
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m19122e(String key, byte[] bytes) throws IOException {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            m19123f(key, key, "content/unknown");
            this.f17294a.write(bytes);
            m19126i("", new Object[0]);
            m19128k();
            C6114J c6114j = this.f17295b;
            if (c6114j != null) {
                C8014J c8014j = C8014J.f30729a;
                String str = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(bytes.length)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
                c6114j.m25943d("    " + key, str);
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m19123f(String str, String str2, String str3) throws IOException {
            if (this.f17297d) {
                OutputStream outputStream = this.f17294a;
                C8014J c8014j = C8014J.f30729a;
                String str4 = String.format("%s=", Arrays.copyOf(new Object[]{str}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "format(format, *args)");
                byte[] bytes = str4.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes);
                return;
            }
            m19120c("Content-Disposition: form-data; name=\"%s\"", str);
            if (str2 != null) {
                m19120c("; filename=\"%s\"", str2);
            }
            m19126i("", new Object[0]);
            if (str3 != null) {
                m19126i("%s: %s", "Content-Type", str3);
            }
            m19126i("", new Object[0]);
        }

        /* JADX INFO: renamed from: g */
        public final void m19124g(String key, Uri contentUri, String str) throws IOException {
            int iM26114q;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(contentUri, "contentUri");
            if (str == null) {
                str = "content/unknown";
            }
            m19123f(key, key, str);
            if (this.f17294a instanceof C4344e0) {
                ((C4344e0) this.f17294a).m19259g(C6124U.m26046A(contentUri));
                iM26114q = 0;
            } else {
                iM26114q = C6124U.m26114q(C4322M.m19014m().getContentResolver().openInputStream(contentUri), this.f17294a);
            }
            m19126i("", new Object[0]);
            m19128k();
            C6114J c6114j = this.f17295b;
            if (c6114j != null) {
                C8014J c8014j = C8014J.f30729a;
                String str2 = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iM26114q)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(locale, format, *args)");
                c6114j.m25943d("    " + key, str2);
            }
        }

        /* JADX INFO: renamed from: h */
        public final void m19125h(String key, ParcelFileDescriptor descriptor, String str) throws IOException {
            int iM26114q;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            if (str == null) {
                str = "content/unknown";
            }
            m19123f(key, key, str);
            OutputStream outputStream = this.f17294a;
            if (outputStream instanceof C4344e0) {
                ((C4344e0) outputStream).m19259g(descriptor.getStatSize());
                iM26114q = 0;
            } else {
                iM26114q = C6124U.m26114q(new ParcelFileDescriptor.AutoCloseInputStream(descriptor), this.f17294a);
            }
            m19126i("", new Object[0]);
            m19128k();
            C6114J c6114j = this.f17295b;
            if (c6114j != null) {
                C8014J c8014j = C8014J.f30729a;
                String str2 = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iM26114q)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(locale, format, *args)");
                c6114j.m25943d("    " + key, str2);
            }
        }

        /* JADX INFO: renamed from: i */
        public final void m19126i(String format, Object... args) throws IOException {
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(args, "args");
            m19120c(format, Arrays.copyOf(args, args.length));
            if (this.f17297d) {
                return;
            }
            m19120c("\r\n", new Object[0]);
        }

        /* JADX INFO: renamed from: j */
        public final void m19127j(String key, Object obj, C4326Q c4326q) throws IOException {
            Intrinsics.checkNotNullParameter(key, "key");
            Closeable closeable = this.f17294a;
            if (closeable instanceof InterfaceC4351g0) {
                Intrinsics.m34620e(closeable, "null cannot be cast to non-null type com.facebook.RequestOutputStream");
                ((InterfaceC4351g0) closeable).mo19258c(c4326q);
            }
            c cVar = C4326Q.f17270n;
            if (cVar.m19095w(obj)) {
                mo19114a(key, cVar.m19072C(obj));
                return;
            }
            if (obj instanceof Bitmap) {
                m19121d(key, (Bitmap) obj);
                return;
            }
            if (obj instanceof byte[]) {
                m19122e(key, (byte[]) obj);
                return;
            }
            if (obj instanceof Uri) {
                m19124g(key, (Uri) obj, null);
                return;
            }
            if (obj instanceof ParcelFileDescriptor) {
                m19125h(key, (ParcelFileDescriptor) obj, null);
                return;
            }
            if (!(obj instanceof f)) {
                throw m19119b();
            }
            f fVar = (f) obj;
            Parcelable parcelableM19116b = fVar.m19116b();
            String strM19115a = fVar.m19115a();
            if (parcelableM19116b instanceof ParcelFileDescriptor) {
                m19125h(key, (ParcelFileDescriptor) parcelableM19116b, strM19115a);
            } else {
                if (!(parcelableM19116b instanceof Uri)) {
                    throw m19119b();
                }
                m19124g(key, (Uri) parcelableM19116b, strM19115a);
            }
        }

        /* JADX INFO: renamed from: k */
        public final void m19128k() throws IOException {
            if (!this.f17297d) {
                m19126i("--%s", C4326Q.f17272p);
                return;
            }
            OutputStream outputStream = this.f17294a;
            byte[] bytes = "&".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            outputStream.write(bytes);
        }

        /* JADX INFO: renamed from: l */
        public final void m19129l(String key, JSONArray requestJsonArray, Collection requests) throws JSONException, IOException {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(requestJsonArray, "requestJsonArray");
            Intrinsics.checkNotNullParameter(requests, "requests");
            Closeable closeable = this.f17294a;
            if (!(closeable instanceof InterfaceC4351g0)) {
                String string = requestJsonArray.toString();
                Intrinsics.checkNotNullExpressionValue(string, "requestJsonArray.toString()");
                mo19114a(key, string);
                return;
            }
            Intrinsics.m34620e(closeable, "null cannot be cast to non-null type com.facebook.RequestOutputStream");
            InterfaceC4351g0 interfaceC4351g0 = (InterfaceC4351g0) closeable;
            m19123f(key, null, null);
            m19120c("[", new Object[0]);
            Iterator it = requests.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                int i11 = i10 + 1;
                C4326Q c4326q = (C4326Q) it.next();
                JSONObject jSONObject = requestJsonArray.getJSONObject(i10);
                interfaceC4351g0.mo19258c(c4326q);
                if (i10 > 0) {
                    m19120c(",%s", jSONObject.toString());
                } else {
                    m19120c("%s", jSONObject.toString());
                }
                i10 = i11;
            }
            m19120c("]", new Object[0]);
            C6114J c6114j = this.f17295b;
            if (c6114j != null) {
                String string2 = requestJsonArray.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "requestJsonArray.toString()");
                c6114j.m25943d("    " + key, string2);
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.Q$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h implements e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ArrayList f17298a;

        h(ArrayList arrayList) {
            this.f17298a = arrayList;
        }

        @Override // com.facebook.C4326Q.e
        /* JADX INFO: renamed from: a */
        public void mo19114a(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            ArrayList arrayList = this.f17298a;
            C8014J c8014j = C8014J.f30729a;
            String str = String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{key, URLEncoder.encode(value, "UTF-8")}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
            arrayList.add(str);
        }
    }

    static {
        char[] charArray = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "this as java.lang.String).toCharArray()");
        StringBuilder sb2 = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt(11) + 30;
        for (int i10 = 0; i10 < iNextInt; i10++) {
            sb2.append(charArray[secureRandom.nextInt(charArray.length)]);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "buffer.toString()");
        f17272p = string;
        f17274r = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    }

    public C4326Q() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX INFO: renamed from: A */
    private final boolean m19031A() {
        if (Intrinsics.m34617b(C4322M.m19026y(), "instagram.com")) {
            return !m19049z();
        }
        return true;
    }

    /* JADX INFO: renamed from: B */
    public static final C4326Q m19032B(C4335a c4335a, String str, JSONObject jSONObject, b bVar) {
        return f17270n.m19097A(c4335a, str, jSONObject, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final void m19033C(JSONArray jSONArray, Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.f17279d;
        if (str != null) {
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, str);
            jSONObject.put("omit_response_on_success", this.f17281f);
        }
        String str2 = this.f17280e;
        if (str2 != null) {
            jSONObject.put("depends_on", str2);
        }
        String strM19067v = m19067v();
        jSONObject.put("relative_url", strM19067v);
        jSONObject.put(FirebaseAnalytics.Param.METHOD, this.f17286k);
        C4335a c4335a = this.f17276a;
        if (c4335a != null) {
            C6114J.f23131e.m25950d(c4335a.m19194m());
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.f17282g.keySet().iterator();
        while (it.hasNext()) {
            Object obj = this.f17282g.get(it.next());
            if (f17270n.m19094v(obj)) {
                C8014J c8014j = C8014J.f30729a;
                String str3 = String.format(Locale.ROOT, "%s%d", Arrays.copyOf(new Object[]{"file", Integer.valueOf(map.size())}, 2));
                Intrinsics.checkNotNullExpressionValue(str3, "format(locale, format, *args)");
                arrayList.add(str3);
                map.put(str3, new a(this, obj));
            }
        }
        if (!arrayList.isEmpty()) {
            jSONObject.put("attached_files", TextUtils.join(",", arrayList));
        }
        JSONObject jSONObject2 = this.f17278c;
        if (jSONObject2 != null) {
            ArrayList arrayList2 = new ArrayList();
            f17270n.m19073D(jSONObject2, strM19067v, new h(arrayList2));
            jSONObject.put("body", TextUtils.join("&", arrayList2));
        }
        jSONArray.put(jSONObject);
    }

    /* JADX INFO: renamed from: M */
    private final boolean m19034M() {
        String strM19045n = m19045n();
        boolean zQ = strM19045n != null ? StringsKt.m34864Q(strM19045n, "|", false, 2, null) : false;
        if (strM19045n == null || !StringsKt.m35015K(strM19045n, "IG", false, 2, null) || zQ || !m19049z()) {
            return (m19031A() || zQ) ? false : true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m19036b(b bVar, C4331W response) {
        Intrinsics.checkNotNullParameter(response, "response");
        JSONObject jSONObjectM19159c = response.m19159c();
        JSONObject jSONObjectOptJSONObject = jSONObjectM19159c != null ? jSONObjectM19159c.optJSONObject("__debug__") : null;
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("messages") : null;
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i10);
                String strOptString = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("message") : null;
                String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("type") : null;
                String strOptString3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("link") : null;
                if (strOptString != null && strOptString2 != null) {
                    EnumC4334Z enumC4334Z = EnumC4334Z.GRAPH_API_DEBUG_INFO;
                    if (Intrinsics.m34617b(strOptString2, "warning")) {
                        enumC4334Z = EnumC4334Z.GRAPH_API_DEBUG_WARNING;
                    }
                    if (!C6124U.m26091e0(strOptString3)) {
                        strOptString = strOptString + " Link: " + strOptString3;
                    }
                    C6114J.a aVar = C6114J.f23131e;
                    String TAG = f17271o;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    aVar.m25948b(enumC4334Z, TAG, strOptString);
                }
            }
        }
        if (bVar != null) {
            bVar.mo19030a(response);
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m19043i() {
        Bundle bundle = this.f17282g;
        if (m19034M()) {
            bundle.putString("access_token", m19046p());
        } else {
            String strM19045n = m19045n();
            if (strM19045n != null) {
                bundle.putString("access_token", strM19045n);
            }
        }
        if (!bundle.containsKey("access_token") && C6124U.m26091e0(C4322M.m19020s())) {
            Log.w(f17271o, "Starting with v13 of the SDK, a client token must be embedded in your client code before making Graph API calls. Visit https://developers.facebook.com/docs/android/getting-started#client-token to learn how to implement this change.");
        }
        bundle.putString("sdk", "android");
        bundle.putString("format", "json");
        if (C4322M.m18981L(EnumC4334Z.GRAPH_API_DEBUG_INFO)) {
            bundle.putString("debug", "info");
        } else if (C4322M.m18981L(EnumC4334Z.GRAPH_API_DEBUG_WARNING)) {
            bundle.putString("debug", "warning");
        }
    }

    /* JADX INFO: renamed from: j */
    private final String m19044j(String str, boolean z10) {
        if (!z10 && this.f17286k == EnumC4332X.POST) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (String str2 : this.f17282g.keySet()) {
            Object obj = this.f17282g.get(str2);
            if (obj == null) {
                obj = "";
            }
            c cVar = f17270n;
            if (cVar.m19095w(obj)) {
                builderBuildUpon.appendQueryParameter(str2, cVar.m19072C(obj).toString());
            } else if (this.f17286k != EnumC4332X.GET) {
                C8014J c8014j = C8014J.f30729a;
                String str3 = String.format(Locale.US, "Unsupported parameter type for GET request: %s", Arrays.copyOf(new Object[]{obj.getClass().getSimpleName()}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(locale, format, *args)");
                throw new IllegalArgumentException(str3);
            }
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uriBuilder.toString()");
        return string;
    }

    /* JADX INFO: renamed from: n */
    private final String m19045n() {
        C4335a c4335a = this.f17276a;
        if (c4335a != null) {
            if (!this.f17282g.containsKey("access_token")) {
                String strM19194m = c4335a.m19194m();
                C6114J.f23131e.m25950d(strM19194m);
                return strM19194m;
            }
        } else if (!this.f17282g.containsKey("access_token")) {
            return m19046p();
        }
        return this.f17282g.getString("access_token");
    }

    /* JADX INFO: renamed from: p */
    private final String m19046p() {
        String strM19015n = C4322M.m19015n();
        String strM19020s = C4322M.m19020s();
        if (strM19015n.length() <= 0 || strM19020s.length() <= 0) {
            C6124U.m26105l0(f17271o, "Warning: Request without access token missing application ID or client token.");
            return null;
        }
        return strM19015n + '|' + strM19020s;
    }

    /* JADX INFO: renamed from: s */
    private final String m19047s() {
        if (f17274r.matcher(this.f17277b).matches()) {
            return this.f17277b;
        }
        C8014J c8014j = C8014J.f30729a;
        String str = String.format("%s/%s", Arrays.copyOf(new Object[]{this.f17284i, this.f17277b}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return str;
    }

    /* JADX INFO: renamed from: y */
    private final String m19048y(String str) {
        if (!m19031A()) {
            str = C6120P.m26036f();
        }
        C8014J c8014j = C8014J.f30729a;
        String str2 = String.format("%s/%s", Arrays.copyOf(new Object[]{str, m19047s()}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        return str2;
    }

    /* JADX INFO: renamed from: z */
    private final boolean m19049z() {
        if (this.f17277b == null) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("^/?");
        sb2.append(C4322M.m19015n());
        sb2.append("/?.*");
        return this.f17287l || Pattern.matches(sb2.toString(), this.f17277b) || Pattern.matches("^/?app/?.*", this.f17277b);
    }

    /* JADX INFO: renamed from: D */
    public final void m19050D(C4335a c4335a) {
        this.f17276a = c4335a;
    }

    /* JADX INFO: renamed from: E */
    public final void m19051E(final b bVar) {
        if (C4322M.m18981L(EnumC4334Z.GRAPH_API_DEBUG_INFO) || C4322M.m18981L(EnumC4334Z.GRAPH_API_DEBUG_WARNING)) {
            this.f17285j = new b() { // from class: com.facebook.P
                @Override // com.facebook.C4326Q.b
                /* JADX INFO: renamed from: a */
                public final void mo19030a(C4331W c4331w) {
                    C4326Q.m19036b(bVar, c4331w);
                }
            };
        } else {
            this.f17285j = bVar;
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m19052F(boolean z10) {
        this.f17287l = z10;
    }

    /* JADX INFO: renamed from: G */
    public final void m19053G(JSONObject jSONObject) {
        this.f17278c = jSONObject;
    }

    /* JADX INFO: renamed from: H */
    public final void m19054H(String str) {
        this.f17277b = str;
    }

    /* JADX INFO: renamed from: I */
    public final void m19055I(EnumC4332X enumC4332X) {
        if (this.f17288m != null && enumC4332X != EnumC4332X.GET) {
            throw new C5106z("Can't change HTTP method on request with overridden URL.");
        }
        if (enumC4332X == null) {
            enumC4332X = EnumC4332X.GET;
        }
        this.f17286k = enumC4332X;
    }

    /* JADX INFO: renamed from: J */
    public final void m19056J(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<set-?>");
        this.f17282g = bundle;
    }

    /* JADX INFO: renamed from: K */
    public final void m19057K(Object obj) {
        this.f17283h = obj;
    }

    /* JADX INFO: renamed from: L */
    public final void m19058L(String str) {
        this.f17284i = str;
    }

    /* JADX INFO: renamed from: k */
    public final C4331W m19059k() {
        return f17270n.m19103h(this);
    }

    /* JADX INFO: renamed from: l */
    public final AsyncTaskC4329U m19060l() {
        return f17270n.m19109n(this);
    }

    /* JADX INFO: renamed from: m */
    public final C4335a m19061m() {
        return this.f17276a;
    }

    /* JADX INFO: renamed from: o */
    public final b m19062o() {
        return this.f17285j;
    }

    /* JADX INFO: renamed from: q */
    public final JSONObject m19063q() {
        return this.f17278c;
    }

    /* JADX INFO: renamed from: r */
    public final String m19064r() {
        return this.f17277b;
    }

    /* JADX INFO: renamed from: t */
    public final EnumC4332X m19065t() {
        return this.f17286k;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{Request: ");
        sb2.append(" accessToken: ");
        Object obj = this.f17276a;
        if (obj == null) {
            obj = "null";
        }
        sb2.append(obj);
        sb2.append(", graphPath: ");
        sb2.append(this.f17277b);
        sb2.append(", graphObject: ");
        sb2.append(this.f17278c);
        sb2.append(", httpMethod: ");
        sb2.append(this.f17286k);
        sb2.append(", parameters: ");
        sb2.append(this.f17282g);
        sb2.append("}");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return string;
    }

    /* JADX INFO: renamed from: u */
    public final Bundle m19066u() {
        return this.f17282g;
    }

    /* JADX INFO: renamed from: v */
    public final String m19067v() {
        if (this.f17288m != null) {
            throw new C5106z("Can't override URL for a batch request");
        }
        String strM19048y = m19048y(C6120P.m26038h());
        m19043i();
        Uri uri = Uri.parse(m19044j(strM19048y, true));
        C8014J c8014j = C8014J.f30729a;
        String str = String.format("%s?%s", Arrays.copyOf(new Object[]{uri.getPath(), uri.getQuery()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return str;
    }

    /* JADX INFO: renamed from: w */
    public final Object m19068w() {
        return this.f17283h;
    }

    /* JADX INFO: renamed from: x */
    public final String m19069x() {
        String str = this.f17288m;
        if (str != null) {
            return String.valueOf(str);
        }
        String str2 = this.f17277b;
        String strM19048y = m19048y((this.f17286k == EnumC4332X.POST && str2 != null && StringsKt.m35021v(str2, "/videos", false, 2, null)) ? C6120P.m26040j() : C6120P.m26039i(C4322M.m19026y()));
        m19043i();
        return m19044j(strM19048y, false);
    }

    public /* synthetic */ C4326Q(C4335a c4335a, String str, Bundle bundle, EnumC4332X enumC4332X, b bVar, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : c4335a, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : bundle, (i10 & 8) != 0 ? null : enumC4332X, (i10 & 16) != 0 ? null : bVar, (i10 & 32) != 0 ? null : str2);
    }

    public C4326Q(C4335a c4335a, String str, Bundle bundle, EnumC4332X enumC4332X, b bVar, String str2) {
        this.f17281f = true;
        this.f17276a = c4335a;
        this.f17277b = str;
        this.f17284i = str2;
        m19051E(bVar);
        m19055I(enumC4332X);
        if (bundle != null) {
            this.f17282g = new Bundle(bundle);
        } else {
            this.f17282g = new Bundle();
        }
        if (this.f17284i == null) {
            this.f17284i = C4322M.m19025x();
        }
    }
}
