package p004A3;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import p256V3.C2648f;

/* JADX INFO: renamed from: A3.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0006a {

    /* JADX INFO: renamed from: a */
    public static final C0006a f53a = new C0006a();

    /* JADX INFO: renamed from: b */
    private static final OkHttpClient f54b;

    /* JADX INFO: renamed from: c */
    private static final OkHttpClient f55c;

    static {
        OkHttpClient.Builder builderNewBuilder = C2648f.m10254f().newBuilder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient okHttpClientBuild = builderNewBuilder.connectTimeout(5L, timeUnit).writeTimeout(0L, TimeUnit.MILLISECONDS).readTimeout(0L, TimeUnit.MINUTES).build();
        f54b = okHttpClientBuild;
        f55c = okHttpClientBuild.newBuilder().connectTimeout(10L, timeUnit).writeTimeout(10L, timeUnit).build();
    }

    private C0006a() {
    }

    /* JADX INFO: renamed from: a */
    public final OkHttpClient m16a() {
        return f54b;
    }

    /* JADX INFO: renamed from: b */
    public final OkHttpClient m17b() {
        return f55c;
    }

    /* JADX INFO: renamed from: c */
    public final String m18c(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return StringsKt.m35021v(host, ":443", false, 2, null) ? "https" : "http";
    }

    /* JADX INFO: renamed from: d */
    public final String m19d(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return StringsKt.m35021v(host, ":443", false, 2, null) ? "wss" : "ws";
    }
}
