package p256V3;

import android.content.Context;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cache;
import okhttp3.OkHttpClient;

/* JADX INFO: renamed from: V3.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2648f {

    /* JADX INFO: renamed from: a */
    public static final C2648f f9365a = new C2648f();

    /* JADX INFO: renamed from: b */
    private static OkHttpClient f9366b;

    private C2648f() {
    }

    /* JADX INFO: renamed from: a */
    public static final OkHttpClient m10249a() {
        return m10251c().build();
    }

    /* JADX INFO: renamed from: b */
    public static final OkHttpClient m10250b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return m10252d(context).build();
    }

    /* JADX INFO: renamed from: c */
    public static final OkHttpClient.Builder m10251c() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return builder.connectTimeout(0L, timeUnit).readTimeout(0L, timeUnit).writeTimeout(0L, timeUnit).cookieJar(new C2653k());
    }

    /* JADX INFO: renamed from: d */
    public static final OkHttpClient.Builder m10252d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return m10253e(context, 10485760);
    }

    /* JADX INFO: renamed from: e */
    public static final OkHttpClient.Builder m10253e(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        OkHttpClient.Builder builderM10251c = m10251c();
        return i10 == 0 ? builderM10251c : builderM10251c.cache(new Cache(new File(context.getCacheDir(), "http-cache"), i10));
    }

    /* JADX INFO: renamed from: f */
    public static final OkHttpClient m10254f() {
        OkHttpClient okHttpClient = f9366b;
        if (okHttpClient != null) {
            return okHttpClient;
        }
        OkHttpClient okHttpClientM10249a = m10249a();
        f9366b = okHttpClientM10249a;
        return okHttpClientM10249a;
    }
}
