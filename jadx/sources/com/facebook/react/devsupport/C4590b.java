package com.facebook.react.devsupport;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.AbstractC8544c;
import okio.C8549h;
import okio.InterfaceC8537E;
import okio.InterfaceC8551j;
import org.json.JSONException;
import org.json.JSONObject;
import p016B3.InterfaceC0142c;
import p110J1.AbstractC1026a;
import p353d3.AbstractC6007a;
import p555t3.C9036b;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: com.facebook.react.devsupport.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4590b {

    /* JADX INFO: renamed from: c */
    public static final b f18529c = new b(null);

    /* JADX INFO: renamed from: a */
    private final OkHttpClient f18530a;

    /* JADX INFO: renamed from: b */
    private Call f18531b;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: c */
        public static final C9574a f18532c = new C9574a(null);

        /* JADX INFO: renamed from: a */
        private String f18533a;

        /* JADX INFO: renamed from: b */
        private int f18534b;

        /* JADX INFO: renamed from: com.facebook.react.devsupport.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9574a {
            public /* synthetic */ C9574a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C9574a() {
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m20339a(int i10) {
            this.f18534b = i10;
        }

        /* JADX INFO: renamed from: b */
        public final void m20340b(String str) {
            this.f18533a = str;
        }

        /* JADX INFO: renamed from: c */
        public final String m20341c() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(ImagesContract.URL, this.f18533a);
                jSONObject.put("filesChangedCount", this.f18534b);
                return jSONObject.toString();
            } catch (JSONException e10) {
                AbstractC1026a.m3960k("BundleDownloader", "Can't serialize bundle info: ", e10);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final void m20344c(String str, Headers headers, a aVar) {
            aVar.m20340b(str);
            String str2 = headers.get("X-Metro-Files-Changed-Count");
            if (str2 != null) {
                try {
                    aVar.m20339a(Integer.parseInt(str2));
                } catch (NumberFormatException e10) {
                    aVar.m20339a(-2);
                    AbstractC1026a.m3960k("BundleDownloader", "Can't populate bundle info: ", e10);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final boolean m20345d(InterfaceC8551j interfaceC8551j, File file) throws IOException {
            InterfaceC8537E interfaceC8537EM36917c = AbstractC8544c.m36920a().m36917c(file);
            try {
                interfaceC8551j.mo36880s1(interfaceC8537EM36917c);
                AbstractC9148c.m39313a(interfaceC8537EM36917c, null);
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(interfaceC8537EM36917c, th);
                    throw th2;
                }
            }
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Callback {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC0142c f18536b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ File f18537c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ a f18538d;

        c(InterfaceC0142c interfaceC0142c, File file, a aVar) {
            this.f18536b = interfaceC0142c;
            this.f18537c = file;
            this.f18538d = aVar;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e10) {
            Call call2;
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e10, "e");
            if (C4590b.this.f18531b == null || ((call2 = C4590b.this.f18531b) != null && call2.getCanceled())) {
                C4590b.this.f18531b = null;
                return;
            }
            C4590b.this.f18531b = null;
            String url = call.request().getUrl().getUrl();
            this.f18536b.onFailure(C9036b.f33891b.m38741a(url, "Could not connect to development server.", "URL: " + url, e10));
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
        
            if (r8.getCanceled() == true) goto L10;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v1 */
        /* JADX WARN: Type inference failed for: r8v14, types: [okhttp3.Response] */
        /* JADX WARN: Type inference failed for: r8v15, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r8v16 */
        /* JADX WARN: Type inference failed for: r8v17 */
        /* JADX WARN: Type inference failed for: r8v18 */
        /* JADX WARN: Type inference failed for: r8v19 */
        /* JADX WARN: Type inference failed for: r8v2, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r8v3 */
        /* JADX WARN: Type inference failed for: r8v4, types: [okhttp3.Call] */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r8v9 */
        @Override // okhttp3.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onResponse(Call call, Response response) throws IOException {
            ?? r10;
            Throwable th;
            ?? r11;
            ?? r12;
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            C4590b c4590b = C4590b.this;
            File file = this.f18537c;
            a aVar = this.f18538d;
            InterfaceC0142c interfaceC0142c = this.f18536b;
            try {
                r10 = c4590b.f18531b;
                try {
                    if (r10 != 0) {
                        Call call2 = c4590b.f18531b;
                        if (call2 != null) {
                            try {
                            } catch (Throwable th2) {
                                th = th2;
                                r11 = response;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    AbstractC9148c.m39313a(r11, th);
                                    throw th3;
                                }
                            }
                        }
                        c4590b.f18531b = null;
                        String url = response.getRequest().getUrl().getUrl();
                        String strHeader$default = Response.header$default(response, "content-type", null, 2, null);
                        if (strHeader$default == null) {
                            strHeader$default = "";
                        }
                        Matcher matcher = Pattern.compile("multipart/mixed;.*boundary=\"([^\"]+)\"").matcher(strHeader$default);
                        if (strHeader$default.length() <= 0 || !matcher.find()) {
                            r10 = response;
                            ResponseBody body = r10.getBody();
                            if (body != null) {
                                try {
                                    c4590b.m20336f(url, r10.getCode(), r10.getHeaders(), body.getBodySource(), file, aVar, interfaceC0142c);
                                } catch (Throwable th4) {
                                    try {
                                        throw th4;
                                    } catch (Throwable th5) {
                                        AbstractC9148c.m39313a(body, th4);
                                        throw th5;
                                    }
                                }
                            }
                            Unit unit = Unit.f30640a;
                            AbstractC9148c.m39313a(body, null);
                            r12 = r10;
                        } else {
                            String str = (String) AbstractC6007a.m25537c(matcher.group(1));
                            Intrinsics.m34619d(str);
                            try {
                                c4590b.m20337g(url, response, str, file, aVar, interfaceC0142c);
                                r12 = response;
                            } catch (Throwable th6) {
                                th = th6;
                                r10 = response;
                                th = th;
                                r11 = r10;
                                throw th;
                            }
                        }
                        Unit unit2 = Unit.f30640a;
                        AbstractC9148c.m39313a(r12, null);
                        return;
                    }
                    c4590b.f18531b = null;
                    AbstractC9148c.m39313a(response, null);
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
                r10 = response;
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements C4623o0.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Response f18539a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C4590b f18540b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f18541c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ File f18542d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ a f18543e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ InterfaceC0142c f18544f;

        d(Response response, C4590b c4590b, String str, File file, a aVar, InterfaceC0142c interfaceC0142c) {
            this.f18539a = response;
            this.f18540b = c4590b;
            this.f18541c = str;
            this.f18542d = file;
            this.f18543e = aVar;
            this.f18544f = interfaceC0142c;
        }

        @Override // com.facebook.react.devsupport.C4623o0.a
        /* JADX INFO: renamed from: a */
        public void mo20346a(Map headers, long j10, long j11) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            if (Intrinsics.m34617b("application/javascript", headers.get("Content-Type"))) {
                InterfaceC0142c interfaceC0142c = this.f18544f;
                long j12 = UserVerificationMethods.USER_VERIFY_ALL;
                interfaceC0142c.mo573a("Downloading", Integer.valueOf((int) (j10 / j12)), Integer.valueOf((int) (j11 / j12)), null);
            }
        }

        @Override // com.facebook.react.devsupport.C4623o0.a
        /* JADX INFO: renamed from: b */
        public void mo20347b(Map headers, C8549h body, boolean z10) throws IOException {
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(body, "body");
            if (z10) {
                int code = this.f18539a.getCode();
                if (headers.containsKey("X-Http-Status")) {
                    code = Integer.parseInt((String) headers.getOrDefault("X-Http-Status", "0"));
                }
                this.f18540b.m20336f(this.f18541c, code, Headers.INSTANCE.m40468deprecated_of((Map<String, String>) headers), body, this.f18542d, this.f18543e, this.f18544f);
                return;
            }
            if (headers.containsKey("Content-Type") && Intrinsics.m34617b(headers.get("Content-Type"), "application/json")) {
                try {
                    JSONObject jSONObject = new JSONObject(body.mo36875l1());
                    this.f18544f.mo573a(jSONObject.has("status") ? jSONObject.getString("status") : "Bundling", jSONObject.has("done") ? Integer.valueOf(jSONObject.getInt("done")) : null, jSONObject.has("total") ? Integer.valueOf(jSONObject.getInt("total")) : null, jSONObject.has("percent") ? Integer.valueOf(jSONObject.getInt("percent")) : null);
                } catch (JSONException e10) {
                    AbstractC1026a.m3959j("ReactNative", "Error parsing progress JSON. " + e10);
                }
            }
        }
    }

    public C4590b(OkHttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.f18530a = client;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final void m20336f(String str, int i10, Headers headers, InterfaceC8551j interfaceC8551j, File file, a aVar, InterfaceC0142c interfaceC0142c) throws IOException {
        if (i10 == 200) {
            if (aVar != null) {
                f18529c.m20344c(str, headers, aVar);
            }
            File file2 = new File(file.getPath() + ".tmp");
            if (!f18529c.m20345d(interfaceC8551j, file2) || file2.renameTo(file)) {
                interfaceC0142c.onSuccess();
                return;
            }
            throw new IOException("Couldn't rename " + file2 + " to " + file);
        }
        String strMo36875l1 = interfaceC8551j.mo36875l1();
        C9036b c9036bM38743c = C9036b.f33891b.m38743c(str, strMo36875l1);
        if (c9036bM38743c != null) {
            interfaceC0142c.onFailure(c9036bM38743c);
            return;
        }
        String str2 = "The development server returned response error code: " + i10 + "\n\nURL: " + str + "\n\nBody:\n" + strMo36875l1;
        Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        interfaceC0142c.onFailure(new C9036b(str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final void m20337g(String str, Response response, String str2, File file, a aVar, InterfaceC0142c interfaceC0142c) {
        if (response.getBody() == null) {
            interfaceC0142c.onFailure(new C9036b(StringsKt.m35001j("\n                    Error while reading multipart response.\n\n                    Response body was empty: " + response.getCode() + "\n\n                    URL: " + str + "\n\n\n                    ")));
            return;
        }
        ResponseBody body = response.getBody();
        InterfaceC8551j bodySource = body != null ? body.getBodySource() : null;
        if (bodySource == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (new C4623o0(bodySource, str2).m20391d(new d(response, this, str, file, aVar, interfaceC0142c))) {
            return;
        }
        interfaceC0142c.onFailure(new C9036b(StringsKt.m35001j("\n                    Error while reading multipart response.\n\n                    Response code: " + response.getCode() + "\n\n                    URL: " + str + "\n\n\n                    ")));
    }

    /* JADX INFO: renamed from: e */
    public final void m20338e(InterfaceC0142c callback, File outputFile, String str, a aVar, Request.Builder requestBuilder) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        Intrinsics.checkNotNullParameter(requestBuilder, "requestBuilder");
        if (str == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Call callNewCall = this.f18530a.newCall(requestBuilder.url(str).addHeader("Accept", "multipart/mixed").build());
        this.f18531b = callNewCall;
        if (callNewCall == null) {
            throw new IllegalStateException("Required value was null.");
        }
        callNewCall.enqueue(new c(callback, outputFile, aVar));
    }
}
