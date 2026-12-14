package expo.modules.fetch;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.net.URLConnection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.AbstractC8560s;
import okio.InterfaceC8551j;
import p127K6.C1231f;

/* JADX INFO: renamed from: expo.modules.fetch.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6228b implements Interceptor {

    /* JADX INFO: renamed from: b */
    public static final a f23736b = new a(null);

    /* JADX INFO: renamed from: a */
    private final WeakReference f23737a;

    /* JADX INFO: renamed from: expo.modules.fetch.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final URL m26706a(URL url) {
            Intrinsics.checkNotNullParameter(url, "url");
            if (!Intrinsics.m34617b(url.getProtocol(), "file")) {
                return url;
            }
            return new URL("http://filesystem.local" + url.getPath());
        }

        private a() {
        }
    }

    public C6228b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f23737a = new WeakReference(context);
    }

    /* JADX INFO: renamed from: b */
    private final Response m26702b(Request request) {
        return new Response.Builder().request(request).protocol(Protocol.HTTP_1_1).code(404).message("File not found").body(ResponseBody.INSTANCE.create("File not found", MediaType.INSTANCE.get("text/plain"))).build();
    }

    /* JADX INFO: renamed from: c */
    private final MediaType m26703c(String str) {
        String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(str);
        if (strGuessContentTypeFromName == null) {
            strGuessContentTypeFromName = "application/octet-stream";
        }
        MediaType.Companion companion = MediaType.INSTANCE;
        MediaType mediaType = companion.parse(strGuessContentTypeFromName);
        return mediaType == null ? companion.get("application/octet-stream") : mediaType;
    }

    /* JADX INFO: renamed from: d */
    private final String m26704d(HttpUrl httpUrl) {
        return StringsKt.m35011G(httpUrl.getUrl(), "http://filesystem.local", "file://", false, 4, null);
    }

    /* JADX INFO: renamed from: a */
    public final ResponseBody m26705a(Context context, String fileName) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        InputStream inputStreamOpen = context.getAssets().open(fileName);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        return ResponseBody.Companion.create$default(ResponseBody.INSTANCE, AbstractC8560s.m37040d(AbstractC8560s.m37046j(inputStreamOpen)), m26703c(fileName), 0L, 2, null);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws C1231f {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        String strM26704d = m26704d(request.url());
        if (!StringsKt.m35015K(strM26704d, "file://", false, 2, null)) {
            return chain.proceed(request);
        }
        if (StringsKt.m35015K(strM26704d, "file:///android_asset/", false, 2, null)) {
            String strZ0 = StringsKt.m34915z0(strM26704d, "file:///android_asset/");
            Context context = (Context) this.f23737a.get();
            if (context == null) {
                throw new C1231f();
            }
            try {
                return new Response.Builder().request(request).protocol(Protocol.HTTP_1_1).code(200).message("OK").body(m26705a(context, strZ0)).build();
            } catch (IOException unused) {
                return m26702b(request);
            }
        }
        String strSubstring = strM26704d.substring(7);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        File file = new File(strSubstring);
        if (!file.exists()) {
            return m26702b(request);
        }
        ResponseBody.Companion companion = ResponseBody.INSTANCE;
        InterfaceC8551j interfaceC8551jM37040d = AbstractC8560s.m37040d(AbstractC8560s.m37045i(file));
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return new Response.Builder().request(request).protocol(Protocol.HTTP_1_1).code(200).message("OK").body(companion.create(interfaceC8551jM37040d, m26703c(name), file.length())).build();
    }
}
