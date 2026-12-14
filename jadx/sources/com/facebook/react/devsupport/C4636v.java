package com.facebook.react.devsupport;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.provider.Settings;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.modules.systeminfo.C4764a;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import p004A3.C0006a;
import p016B3.InterfaceC0142c;
import p016B3.InterfaceC0147h;
import p110J1.AbstractC1026a;
import p220S3.InterfaceC2303a;
import p280X3.AbstractC2813d;
import p280X3.C2812c;
import p280X3.C2815f;
import p280X3.C2817h;
import p280X3.RunnableC2811b;
import p431j4.C7758d;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: com.facebook.react.devsupport.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4636v {

    /* JADX INFO: renamed from: j */
    private static final b f18651j = new b(null);

    /* JADX INFO: renamed from: a */
    private final InterfaceC2303a f18652a;

    /* JADX INFO: renamed from: b */
    private final Context f18653b;

    /* JADX INFO: renamed from: c */
    private final C2815f f18654c;

    /* JADX INFO: renamed from: d */
    private final OkHttpClient f18655d;

    /* JADX INFO: renamed from: e */
    private final C4590b f18656e;

    /* JADX INFO: renamed from: f */
    private final C4625p0 f18657f;

    /* JADX INFO: renamed from: g */
    private final String f18658g;

    /* JADX INFO: renamed from: h */
    private C2812c f18659h;

    /* JADX INFO: renamed from: i */
    private InterfaceC4599f0 f18660i;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum a {
        BUNDLE("bundle"),
        MAP("map");


        /* JADX INFO: renamed from: e */
        private static final /* synthetic */ EnumEntries f18664e = AbstractC8800a.m37687a(m20439a());

        /* JADX INFO: renamed from: a */
        private final String f18665a;

        a(String str) {
            this.f18665a = str;
        }

        /* JADX INFO: renamed from: b */
        public final String m20440b() {
            return this.f18665a;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.v$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final String m20442b(String str) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                messageDigest.reset();
                try {
                    Charset charsetForName = Charset.forName("UTF-8");
                    Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                    byte[] bytes = str.getBytes(charsetForName);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    byte[] bArrDigest = messageDigest.digest(bytes);
                    C8014J c8014j = C8014J.f30729a;
                    String str2 = String.format("%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x", Arrays.copyOf(new Object[]{Byte.valueOf(bArrDigest[0]), Byte.valueOf(bArrDigest[1]), Byte.valueOf(bArrDigest[2]), Byte.valueOf(bArrDigest[3]), Byte.valueOf(bArrDigest[4]), Byte.valueOf(bArrDigest[5]), Byte.valueOf(bArrDigest[6]), Byte.valueOf(bArrDigest[7]), Byte.valueOf(bArrDigest[8]), Byte.valueOf(bArrDigest[9]), Byte.valueOf(bArrDigest[10]), Byte.valueOf(bArrDigest[11]), Byte.valueOf(bArrDigest[12]), Byte.valueOf(bArrDigest[13]), Byte.valueOf(bArrDigest[14]), Byte.valueOf(bArrDigest[15]), Byte.valueOf(bArrDigest[16]), Byte.valueOf(bArrDigest[17]), Byte.valueOf(bArrDigest[18]), Byte.valueOf(bArrDigest[19])}, 20));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    return str2;
                } catch (UnsupportedEncodingException e10) {
                    throw new AssertionError("This environment doesn't support UTF-8 encoding", e10);
                }
            } catch (NoSuchAlgorithmException e11) {
                throw new AssertionError("Could not get standard SHA-256 algorithm", e11);
            }
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.v$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo20327a();

        /* JADX INFO: renamed from: b */
        void mo20328b();

        /* JADX INFO: renamed from: c */
        void mo20329c();

        /* JADX INFO: renamed from: d */
        void mo20330d();

        /* JADX INFO: renamed from: e */
        Map mo20331e();
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.v$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AsyncTask {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... params) {
            Intrinsics.checkNotNullParameter(params, "params");
            InterfaceC4599f0 interfaceC4599f0 = C4636v.this.f18660i;
            if (interfaceC4599f0 != null) {
                interfaceC4599f0.closeQuietly();
            }
            C4636v.this.f18660i = null;
            return null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.v$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e extends AsyncTask {
        e() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... params) {
            Intrinsics.checkNotNullParameter(params, "params");
            C2812c c2812c = C4636v.this.f18659h;
            if (c2812c != null) {
                c2812c.m11005f();
            }
            C4636v.this.f18659h = null;
            return null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.v$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Callback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ReactContext f18668a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f18669b;

        f(ReactContext reactContext, String str) {
            this.f18668a = reactContext;
            this.f18669b = str;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e10) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e10, "e");
            ReactContext reactContext = this.f18668a;
            String str = this.f18669b;
            if (str == null) {
                str = "openDebugger error";
            }
            C7758d.m33787d(reactContext, str);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.v$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g extends AsyncTask {
        g() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... params) {
            Intrinsics.checkNotNullParameter(params, "params");
            String str = (String) C4764a.m20709f(C4636v.this.f18653b).get("deviceName");
            if (str == null) {
                AbstractC1026a.m3944F("ReactNative", "Could not get device name from Inspector Host Metadata.");
                return null;
            }
            C4636v c4636v = C4636v.this;
            CxxInspectorPackagerConnection cxxInspectorPackagerConnection = new CxxInspectorPackagerConnection(C4636v.this.m20427s(), str, C4636v.this.f18658g);
            cxxInspectorPackagerConnection.connect();
            c4636v.f18660i = cxxInspectorPackagerConnection;
            return null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.v$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h extends AsyncTask {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ c f18671a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f18672b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C4636v f18673c;

        /* JADX INFO: renamed from: com.facebook.react.devsupport.v$h$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a extends AbstractC2813d {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ c f18674a;

            a(c cVar) {
                this.f18674a = cVar;
            }

            @Override // p280X3.InterfaceC2818i
            /* JADX INFO: renamed from: a */
            public void mo11028a(Object obj) {
                this.f18674a.mo20329c();
            }
        }

        /* JADX INFO: renamed from: com.facebook.react.devsupport.v$h$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b extends AbstractC2813d {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ c f18675a;

            b(c cVar) {
                this.f18675a = cVar;
            }

            @Override // p280X3.InterfaceC2818i
            /* JADX INFO: renamed from: a */
            public void mo11028a(Object obj) {
                this.f18675a.mo20328b();
            }
        }

        /* JADX INFO: renamed from: com.facebook.react.devsupport.v$h$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class c implements C2817h.b {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ c f18676a;

            c(c cVar) {
                this.f18676a = cVar;
            }

            @Override // p280X3.C2817h.b
            /* JADX INFO: renamed from: a */
            public void mo11026a() {
                this.f18676a.mo20330d();
            }

            @Override // p280X3.C2817h.b
            /* JADX INFO: renamed from: b */
            public void mo11027b() {
                this.f18676a.mo20327a();
            }
        }

        h(c cVar, String str, C4636v c4636v) {
            this.f18671a = cVar;
            this.f18672b = str;
            this.f18673c = c4636v;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... backgroundParams) {
            Intrinsics.checkNotNullParameter(backgroundParams, "backgroundParams");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("reload", new a(this.f18671a));
            linkedHashMap.put("devMenu", new b(this.f18671a));
            Map mapMo20331e = this.f18671a.mo20331e();
            if (mapMo20331e != null) {
                linkedHashMap.putAll(mapMo20331e);
            }
            linkedHashMap.putAll(new RunnableC2811b().m10994e());
            c cVar = new c(this.f18671a);
            if (this.f18672b == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C4636v c4636v = this.f18673c;
            C2812c c2812c = new C2812c(this.f18672b, this.f18673c.f18654c, linkedHashMap, cVar);
            c2812c.m11006g();
            c4636v.f18659h = c2812c;
            return null;
        }
    }

    public C4636v(InterfaceC2303a settings, Context applicationContext, C2815f packagerConnectionSettings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(packagerConnectionSettings, "packagerConnectionSettings");
        this.f18652a = settings;
        this.f18653b = applicationContext;
        this.f18654c = packagerConnectionSettings;
        OkHttpClient okHttpClientM16a = C0006a.f53a.m16a();
        this.f18655d = okHttpClientM16a;
        this.f18656e = new C4590b(okHttpClientM16a);
        this.f18657f = new C4625p0(okHttpClientM16a);
        String packageName = applicationContext.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        this.f18658g = packageName;
    }

    /* JADX INFO: renamed from: k */
    private final String m20422k(String str, a aVar, String str2, boolean z10, boolean z11) {
        boolean zM20425p = m20425p();
        StringBuilder sb2 = new StringBuilder();
        C2815f c2815f = this.f18654c;
        for (Map.Entry entry : c2815f.m11016h(c2815f.m11011c()).entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            if (str4.length() != 0) {
                sb2.append("&" + str3 + "=" + Uri.encode(str4));
            }
        }
        C8014J c8014j = C8014J.f30729a;
        String str5 = String.format(Locale.US, "%s://%s/%s.%s?platform=android&dev=%s&lazy=%s&minify=%s&app=%s&modulesOnly=%s&runModule=%s", Arrays.copyOf(new Object[]{C0006a.f53a.m18c(str2), str2, str, aVar.m20440b(), Boolean.valueOf(zM20425p), Boolean.valueOf(zM20425p), Boolean.valueOf(m20428t()), this.f18658g, z10 ? "true" : "false", z11 ? "true" : "false"}, 10));
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        return str5 + (InspectorFlags.getFuseboxEnabled() ? "&excludeSource=true&sourcePaths=url-server" : "") + ((Object) sb2);
    }

    /* JADX INFO: renamed from: l */
    static /* synthetic */ String m20423l(C4636v c4636v, String str, a aVar, String str2, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createBundleURL");
        }
        if ((i10 & 4) != 0) {
            str2 = c4636v.f18654c.m11012d();
        }
        String str3 = str2;
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        boolean z12 = z10;
        if ((i10 & 16) != 0) {
            z11 = true;
        }
        return c4636v.m20422k(str, aVar, str3, z12, z11);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m20424o(C4636v c4636v, InterfaceC0142c interfaceC0142c, File file, String str, C4590b.a aVar, Request.Builder builder, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: downloadBundleFromURL");
        }
        if ((i10 & 16) != 0) {
            builder = new Request.Builder();
        }
        c4636v.m20432n(interfaceC0142c, file, str, aVar, builder);
    }

    /* JADX INFO: renamed from: p */
    private final boolean m20425p() {
        return this.f18652a.mo9024f();
    }

    /* JADX INFO: renamed from: r */
    private final String m20426r() {
        String str = this.f18658g;
        String string = Settings.Secure.getString(this.f18653b.getContentResolver(), "android_id");
        C8014J c8014j = C8014J.f30729a;
        String str2 = String.format(Locale.US, "android-%s-%s-%s", Arrays.copyOf(new Object[]{str, string, InspectorFlags.getFuseboxEnabled() ? "fusebox" : "legacy"}, 3));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return f18651j.m20442b(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final String m20427s() {
        C8014J c8014j = C8014J.f30729a;
        String str = String.format(Locale.US, "%s://%s/inspector/device?name=%s&app=%s&device=%s&profiling=%b", Arrays.copyOf(new Object[]{C0006a.f53a.m18c(this.f18654c.m11012d()), this.f18654c.m11012d(), Uri.encode(C4764a.m20708e()), Uri.encode(this.f18658g), Uri.encode(m20426r()), Boolean.valueOf(InspectorFlags.getIsProfilingBuild())}, 6));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: t */
    private final boolean m20428t() {
        return this.f18652a.mo9022d();
    }

    /* JADX INFO: renamed from: i */
    public final void m20429i() {
        new d().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* JADX INFO: renamed from: j */
    public final void m20430j() {
        new e().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* JADX INFO: renamed from: m */
    public final void m20431m() {
        InterfaceC4599f0 interfaceC4599f0 = this.f18660i;
        if (interfaceC4599f0 != null) {
            interfaceC4599f0.sendEventToAllConnections("{ \"id\":1,\"method\":\"Debugger.disable\" }");
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m20432n(InterfaceC0142c callback, File outputFile, String str, C4590b.a aVar, Request.Builder requestBuilder) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        Intrinsics.checkNotNullParameter(requestBuilder, "requestBuilder");
        this.f18656e.m20338e(callback, outputFile, str, aVar, requestBuilder);
    }

    /* JADX INFO: renamed from: q */
    public String m20433q(String jsModulePath) {
        Intrinsics.checkNotNullParameter(jsModulePath, "jsModulePath");
        return m20423l(this, jsModulePath, a.BUNDLE, this.f18654c.m11012d(), false, false, 24, null);
    }

    /* JADX INFO: renamed from: u */
    public String m20434u(String mainModuleName) {
        Intrinsics.checkNotNullParameter(mainModuleName, "mainModuleName");
        return m20423l(this, mainModuleName, a.BUNDLE, null, false, false, 28, null);
    }

    /* JADX INFO: renamed from: v */
    public void m20435v(InterfaceC0147h callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f18657f.m20392a(this.f18654c.m11012d(), callback);
    }

    /* JADX INFO: renamed from: w */
    public final void m20436w(ReactContext reactContext, String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        C8014J c8014j = C8014J.f30729a;
        String str3 = String.format(Locale.US, "%s://%s/open-debugger?device=%s", Arrays.copyOf(new Object[]{C0006a.f53a.m18c(this.f18654c.m11012d()), this.f18654c.m11012d(), Uri.encode(m20426r())}, 3));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        sb2.append(str3);
        if (str2 != null) {
            sb2.append("&panel=" + Uri.encode(str2));
        }
        Request.Builder builder = new Request.Builder();
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.f18655d.newCall(builder.url(string).method("POST", RequestBody.INSTANCE.create((MediaType) null, "")).build()).enqueue(new f(reactContext, str));
    }

    /* JADX INFO: renamed from: x */
    public final void m20437x() {
        if (this.f18660i != null) {
            AbstractC1026a.m3944F("ReactNative", "Inspector connection already open, nooping.");
        } else {
            new g().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m20438y(String str, c commandListener) {
        Intrinsics.checkNotNullParameter(commandListener, "commandListener");
        if (this.f18659h != null) {
            AbstractC1026a.m3944F("ReactNative", "Packager connection already open, nooping.");
        } else {
            new h(commandListener, str, this).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }
}
