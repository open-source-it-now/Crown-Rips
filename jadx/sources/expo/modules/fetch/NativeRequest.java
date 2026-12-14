package expo.modules.fetch;

import com.google.android.gms.common.internal.ImagesContract;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import p127K6.AbstractC1236k;
import p127K6.AbstractC1240o;
import p259V6.C2676d;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, m34231d2 = {"Lexpo/modules/fetch/NativeRequest;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "LV6/d;", "appContext", "Lexpo/modules/fetch/NativeResponse;", "response", "<init>", "(LV6/d;Lexpo/modules/fetch/NativeResponse;)V", "Lokhttp3/OkHttpClient;", "client", "Ljava/net/URL;", ImagesContract.URL, "Lexpo/modules/fetch/NativeRequestInit;", "requestInit", "", "requestBody", "", "k1", "(Lokhttp3/OkHttpClient;Ljava/net/URL;Lexpo/modules/fetch/NativeRequestInit;[B)V", "f1", "()V", "c", "Lexpo/modules/fetch/NativeResponse;", "g1", "()Lexpo/modules/fetch/NativeResponse;", "Lexpo/modules/fetch/c;", "d", "Lexpo/modules/fetch/c;", "requestHolder", "Lokhttp3/Call;", "e", "Lokhttp3/Call;", "task", "expo_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class NativeRequest extends SharedObject {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final NativeResponse response;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final C6229c requestHolder;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Call task;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeRequest(C2676d appContext, NativeResponse response) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(response, "response");
        this.response = response;
        this.requestHolder = new C6229c(null);
    }

    /* JADX INFO: renamed from: f1 */
    public final void m26673f1() {
        Call call = this.task;
        if (call == null) {
            return;
        }
        call.cancel();
        this.response.m26690J1();
    }

    /* JADX INFO: renamed from: g1, reason: from getter */
    public final NativeResponse getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: k1 */
    public final void m26675k1(OkHttpClient client, URL url, NativeRequestInit requestInit, byte[] requestBody) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(requestInit, "requestInit");
        OkHttpClient.Builder builderNewBuilder = client.newBuilder();
        if (requestInit.getCredentials() != NativeRequestCredentials.INCLUDE) {
            builderNewBuilder.cookieJar(CookieJar.NO_COOKIES);
        }
        if (requestInit.getRedirect() != NativeRequestRedirect.FOLLOW) {
            builderNewBuilder.followRedirects(false);
            builderNewBuilder.followSslRedirects(false);
        }
        OkHttpClient okHttpClientBuild = builderNewBuilder.build();
        this.response.m26696T1(requestInit.getRedirect());
        Headers headersM4658a = AbstractC1240o.m4658a(requestInit.getHeaders());
        String str = headersM4658a.get("Content-Type");
        Request requestBuild = new Request.Builder().headers(headersM4658a).method(requestInit.getMethod(), AbstractC1236k.m4652a(requestInit.getMethod(), requestBody, str != null ? MediaType.INSTANCE.parse(str) : null)).url(C6228b.f23736b.m26706a(url)).build();
        this.requestHolder.m26707a(requestBuild);
        Call callNewCall = okHttpClientBuild.newCall(requestBuild);
        this.task = callNewCall;
        if (callNewCall != null) {
            callNewCall.enqueue(this.response);
        }
        this.response.m26695R1();
    }
}
