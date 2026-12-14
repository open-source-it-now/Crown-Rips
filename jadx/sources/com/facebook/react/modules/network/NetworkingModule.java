package com.facebook.react.modules.network;

import android.content.Context;
import android.net.Uri;
import android.support.v4.media.session.AbstractC3267b;
import android.util.Base64;
import com.facebook.fbreact.specs.NativeNetworkingAndroidSpec;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.JavaNetCookieJar;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.AbstractC8544c;
import okio.C8552k;
import okio.C8557p;
import p110J1.AbstractC1026a;
import p160N3.InterfaceC1700a;
import p256V3.C2646d;
import p256V3.C2647e;
import p256V3.C2648f;
import p256V3.C2651i;
import p256V3.C2652j;
import p256V3.C2654l;
import p256V3.InterfaceC2643a;
import p256V3.InterfaceC2644b;
import p256V3.InterfaceC2649g;
import p605x3.C9327a;
import p631z3.C9483a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\f\b\u0007\u0018\u0000 v2\u00020\u0001:\u0004wxyzB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fB#\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\u000fB!\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\u0010B\u001b\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015Je\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$J#\u0010'\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b'\u0010(J'\u0010+\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b/\u0010.J\u000f\u00100\u001a\u00020\"H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b2\u0010.J1\u00106\u001a\u0004\u0018\u0001052\u0006\u00103\u001a\u00020\u001a2\u0006\u00104\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b6\u00107J%\u0010;\u001a\u0004\u0018\u00010:2\b\u00108\u001a\u0004\u0018\u00010\u001a2\b\u00109\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\"H\u0016¢\u0006\u0004\b=\u00101J\u000f\u0010>\u001a\u00020\"H\u0016¢\u0006\u0004\b>\u00101J\u0017\u0010C\u001a\u00020\"2\u0006\u0010@\u001a\u00020?H\u0000¢\u0006\u0004\bA\u0010BJ\u0017\u0010G\u001a\u00020\"2\u0006\u0010@\u001a\u00020DH\u0000¢\u0006\u0004\bE\u0010FJ\u0017\u0010K\u001a\u00020\"2\u0006\u0010@\u001a\u00020HH\u0000¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u00020\"2\u0006\u0010@\u001a\u00020?H\u0000¢\u0006\u0004\bL\u0010BJ\u0017\u0010O\u001a\u00020\"2\u0006\u0010@\u001a\u00020DH\u0000¢\u0006\u0004\bN\u0010FJ\u0017\u0010Q\u001a\u00020\"2\u0006\u0010@\u001a\u00020HH\u0000¢\u0006\u0004\bP\u0010JJ[\u0010U\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010S\u001a\u00020R2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010T\u001a\u00020R2\u0006\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\bU\u0010VJ]\u0010W\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001dH\u0007¢\u0006\u0004\bW\u0010XJ\u0017\u0010Y\u001a\u00020\"2\u0006\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010]\u001a\u00020\"2\u0006\u0010\\\u001a\u00020[H\u0017¢\u0006\u0004\b]\u0010^J\u0019\u0010`\u001a\u00020\"2\b\u0010_\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b`\u0010aJ\u0017\u0010c\u001a\u00020\"2\u0006\u0010b\u001a\u00020RH\u0016¢\u0006\u0004\bc\u0010ZR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010dR\u0014\u0010f\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010hR\u0018\u0010j\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00180l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020D0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020?0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010qR\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020H0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010qR\u0016\u0010t\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010u¨\u0006{"}, m34231d2 = {"Lcom/facebook/react/modules/network/NetworkingModule;", "Lcom/facebook/fbreact/specs/NativeNetworkingAndroidSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "", "defaultUserAgent", "Lokhttp3/OkHttpClient;", "client", "", "", "networkInterceptorCreators", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Lokhttp3/OkHttpClient;Ljava/util/List;)V", "context", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Lokhttp3/OkHttpClient;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/util/List;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/ReadableMap;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "extractOrGenerateDevToolsRequestId", "(Lcom/facebook/react/bridge/ReadableMap;)Ljava/lang/String;", FirebaseAnalytics.Param.METHOD, ImagesContract.URL, "", "requestId", "Lcom/facebook/react/bridge/ReadableArray;", "headers", "responseType", "", "useIncrementalUpdates", "timeout", "withCredentials", NetworkingModule.REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID, "", "sendRequestInternalReal", "(Ljava/lang/String;Ljava/lang/String;ILcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZIZLjava/lang/String;)V", "Lokhttp3/RequestBody;", "requestBody", "wrapRequestBodyWithProgressEmitter", "(Lokhttp3/RequestBody;I)Lokhttp3/RequestBody;", "Lokhttp3/ResponseBody;", "responseBody", "readWithProgress", "(ILjava/lang/String;Lokhttp3/ResponseBody;)V", "addRequest", "(I)V", "removeRequest", "cancelAllRequests", "()V", "cancelRequest", "body", "contentType", "Lokhttp3/MultipartBody$Builder;", "constructMultipartBody", "(Lcom/facebook/react/bridge/ReadableArray;Ljava/lang/String;ILjava/lang/String;)Lokhttp3/MultipartBody$Builder;", "headersArray", "requestData", "Lokhttp3/Headers;", "extractHeaders", "(Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;)Lokhttp3/Headers;", "initialize", "invalidate", "Lcom/facebook/react/modules/network/NetworkingModule$d;", "handler", "addUriHandler$ReactAndroid_release", "(Lcom/facebook/react/modules/network/NetworkingModule$d;)V", "addUriHandler", "Lcom/facebook/react/modules/network/NetworkingModule$b;", "addRequestBodyHandler$ReactAndroid_release", "(Lcom/facebook/react/modules/network/NetworkingModule$b;)V", "addRequestBodyHandler", "Lcom/facebook/react/modules/network/NetworkingModule$c;", "addResponseHandler$ReactAndroid_release", "(Lcom/facebook/react/modules/network/NetworkingModule$c;)V", "addResponseHandler", "removeUriHandler$ReactAndroid_release", "removeUriHandler", "removeRequestBodyHandler$ReactAndroid_release", "removeRequestBodyHandler", "removeResponseHandler$ReactAndroid_release", "removeResponseHandler", "", "requestIdAsDouble", "timeoutAsDouble", "sendRequest", "(Ljava/lang/String;Ljava/lang/String;DLcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZDZ)V", "sendRequestInternal", "(Ljava/lang/String;Ljava/lang/String;ILcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZIZ)V", "abortRequest", "(D)V", "Lcom/facebook/react/bridge/Callback;", "callback", "clearCookies", "(Lcom/facebook/react/bridge/Callback;)V", "eventName", "addListener", "(Ljava/lang/String;)V", "count", "removeListeners", "Lokhttp3/OkHttpClient;", "LV3/d;", "cookieHandler", "LV3/d;", "Ljava/lang/String;", "LV3/a;", "cookieJarContainer", "LV3/a;", "", "requestIds", "Ljava/util/Set;", "", "requestBodyHandlers", "Ljava/util/List;", "uriHandlers", "responseHandlers", "shuttingDown", "Z", "Companion", "d", "b", "c", "a", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
@InterfaceC1700a(name = "Networking")
public final class NetworkingModule extends NativeNetworkingAndroidSpec {
    private static final int CHUNK_TIMEOUT_NS = 100000000;
    private static final String CONTENT_ENCODING_HEADER_NAME = "content-encoding";
    private static final String CONTENT_TYPE_HEADER_NAME = "content-type";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int MAX_CHUNK_SIZE_BETWEEN_FLUSHES = 8192;
    public static final String NAME = "Networking";
    private static final String REQUEST_BODY_KEY_BASE64 = "base64";
    private static final String REQUEST_BODY_KEY_FORMDATA = "formData";
    private static final String REQUEST_BODY_KEY_STRING = "string";
    private static final String REQUEST_BODY_KEY_URI = "uri";
    private static final String REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID = "devToolsRequestId";
    private static final String TAG = "Networking";
    private static final String USER_AGENT_HEADER_NAME = "user-agent";
    private static InterfaceC2644b customClientBuilder;
    private final OkHttpClient client;
    private final C2646d cookieHandler;
    private InterfaceC2643a cookieJarContainer;
    private final String defaultUserAgent;
    private final List<InterfaceC4743b> requestBodyHandlers;
    private final Set<Integer> requestIds;
    private final List<InterfaceC4744c> responseHandlers;
    private boolean shuttingDown;
    private final List<InterfaceC4745d> uriHandlers;

    /* JADX INFO: renamed from: com.facebook.react.modules.network.NetworkingModule$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final void m20697c(OkHttpClient.Builder builder) {
            NetworkingModule.access$getCustomClientBuilder$cp();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public final boolean m20698e(long j10, long j11) {
            return j11 + ((long) NetworkingModule.CHUNK_TIMEOUT_NS) < j10;
        }

        /* JADX INFO: renamed from: d */
        public final void m20699d(InterfaceC2644b interfaceC2644b) {
            NetworkingModule.access$setCustomClientBuilder$cp(interfaceC2644b);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.modules.network.NetworkingModule$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC4743b {
        /* JADX INFO: renamed from: a */
        boolean mo20573a(ReadableMap readableMap);

        /* JADX INFO: renamed from: b */
        RequestBody mo20574b(ReadableMap readableMap, String str);
    }

    /* JADX INFO: renamed from: com.facebook.react.modules.network.NetworkingModule$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC4744c {
        /* JADX INFO: renamed from: a */
        WritableMap mo20575a(byte[] bArr);

        /* JADX INFO: renamed from: b */
        boolean mo20576b(String str);
    }

    /* JADX INFO: renamed from: com.facebook.react.modules.network.NetworkingModule$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC4745d {
        /* JADX INFO: renamed from: a */
        Pair mo20577a(Uri uri);

        /* JADX INFO: renamed from: b */
        boolean mo20578b(Uri uri, String str);
    }

    /* JADX INFO: renamed from: com.facebook.react.modules.network.NetworkingModule$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4746e implements Interceptor {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f18921a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ReactApplicationContext f18922b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18923c;

        public C4746e(String str, ReactApplicationContext reactApplicationContext, int i10) {
            this.f18921a = str;
            this.f18922b = reactApplicationContext;
            this.f18923c = i10;
        }

        @Override // okhttp3.Interceptor
        public final Response intercept(Interceptor.Chain chain) {
            Intrinsics.checkNotNullParameter(chain, "chain");
            Response responseProceed = chain.proceed(chain.request());
            ResponseBody body = responseProceed.getBody();
            if (body == null) {
                throw new IllegalStateException("Required value was null.");
            }
            return responseProceed.newBuilder().body(new C2651i(body, new C4747f(this.f18921a, this.f18922b, this.f18923c))).build();
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.modules.network.NetworkingModule$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4747f implements InterfaceC2649g {

        /* JADX INFO: renamed from: a */
        private long f18924a = System.nanoTime();

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f18925b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ReactApplicationContext f18926c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f18927d;

        C4747f(String str, ReactApplicationContext reactApplicationContext, int i10) {
            this.f18925b = str;
            this.f18926c = reactApplicationContext;
            this.f18927d = i10;
        }

        @Override // p256V3.InterfaceC2649g
        /* JADX INFO: renamed from: a */
        public void mo10255a(long j10, long j11, boolean z10) {
            long jNanoTime = System.nanoTime();
            if ((z10 || NetworkingModule.INSTANCE.m20698e(jNanoTime, this.f18924a)) && !Intrinsics.m34617b(this.f18925b, "text")) {
                C2647e.m10243f(this.f18926c, this.f18927d, j10, j11);
                this.f18924a = jNanoTime;
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.modules.network.NetworkingModule$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4748g implements Callback {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f18929b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ReactApplicationContext f18930c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f18931d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f18932e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ boolean f18933f;

        C4748g(int i10, ReactApplicationContext reactApplicationContext, String str, String str2, boolean z10) {
            this.f18929b = i10;
            this.f18930c = reactApplicationContext;
            this.f18931d = str;
            this.f18932e = str2;
            this.f18933f = z10;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e10) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e10, "e");
            if (NetworkingModule.this.shuttingDown) {
                return;
            }
            NetworkingModule.this.removeRequest(this.f18929b);
            String message = e10.getMessage();
            if (message == null) {
                message = "Error while executing request: " + e10.getClass().getSimpleName();
            }
            C2647e.m10246i(this.f18930c, this.f18929b, this.f18931d, message, e10);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            if (NetworkingModule.this.shuttingDown) {
                return;
            }
            NetworkingModule.this.removeRequest(this.f18929b);
            ReactApplicationContext reactApplicationContext = this.f18930c;
            int i10 = this.f18929b;
            String str = this.f18931d;
            String url = response.getRequest().getUrl().getUrl();
            int code = response.getCode();
            Map mapM10239b = C2647e.m10239b(response.getHeaders());
            ResponseBody body = response.getBody();
            C2647e.m10248k(reactApplicationContext, i10, str, url, code, mapM10239b, body != null ? body.getContentLength() : 0L);
            try {
                try {
                    ResponseBody body2 = response.getBody();
                    if (body2 == null) {
                        C2647e.m10246i(this.f18930c, this.f18929b, this.f18931d, "Response body is null", null);
                        return;
                    }
                    if (StringsKt.m35022w("gzip", Response.header$default(response, "Content-Encoding", null, 2, null), true)) {
                        C8557p c8557p = new C8557p(body2.getBodySource());
                        String strHeader$default = Response.header$default(response, "Content-Type", null, 2, null);
                        body2 = ResponseBody.INSTANCE.create(strHeader$default != null ? MediaType.INSTANCE.m40496deprecated_parse(strHeader$default) : null, -1L, AbstractC8544c.m36920a().m36916b(c8557p));
                    }
                    ResponseBody responseBody = body2;
                    if (responseBody == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    for (InterfaceC4744c interfaceC4744c : NetworkingModule.this.responseHandlers) {
                        if (interfaceC4744c.mo20576b(this.f18932e)) {
                            byte[] bArrBytes = responseBody.bytes();
                            C2647e.m10241d(this.f18930c, this.f18929b, this.f18931d, interfaceC4744c.mo20575a(bArrBytes), bArrBytes);
                            C2647e.m10247j(this.f18930c, this.f18929b, this.f18931d, responseBody.getContentLength());
                            return;
                        }
                    }
                    if (this.f18933f && Intrinsics.m34617b(this.f18932e, "text")) {
                        NetworkingModule.this.readWithProgress(this.f18929b, this.f18931d, responseBody);
                        C2647e.m10247j(this.f18930c, this.f18929b, this.f18931d, responseBody.getContentLength());
                        return;
                    }
                    String strString = "";
                    if (Intrinsics.m34617b(this.f18932e, "text")) {
                        try {
                            strString = responseBody.string();
                        } catch (IOException e10) {
                            if (!StringsKt.m35022w(response.getRequest().getMethod(), "HEAD", true)) {
                                C2647e.m10246i(this.f18930c, this.f18929b, this.f18931d, e10.getMessage(), e10);
                            }
                        }
                    } else if (Intrinsics.m34617b(this.f18932e, NetworkingModule.REQUEST_BODY_KEY_BASE64)) {
                        strString = Base64.encodeToString(responseBody.bytes(), 2);
                    }
                    C2647e.m10242e(this.f18930c, this.f18929b, this.f18931d, strString, this.f18932e);
                    C2647e.m10247j(this.f18930c, this.f18929b, this.f18931d, responseBody.getContentLength());
                } catch (OutOfMemoryError unused) {
                    C2647e.m10246i(this.f18930c, this.f18929b, this.f18931d, "Out of memory while processing network response", null);
                }
            } catch (IOException e11) {
                C2647e.m10246i(this.f18930c, this.f18929b, this.f18931d, e11.getMessage(), e11);
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.modules.network.NetworkingModule$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4749h implements InterfaceC2649g {

        /* JADX INFO: renamed from: a */
        private long f18934a = System.nanoTime();

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ReactApplicationContext f18935b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18936c;

        C4749h(ReactApplicationContext reactApplicationContext, int i10) {
            this.f18935b = reactApplicationContext;
            this.f18936c = i10;
        }

        @Override // p256V3.InterfaceC2649g
        /* JADX INFO: renamed from: a */
        public void mo10255a(long j10, long j11, boolean z10) {
            long jNanoTime = System.nanoTime();
            if (z10 || NetworkingModule.INSTANCE.m20698e(jNanoTime, this.f18934a)) {
                C2647e.m10244g(this.f18935b, this.f18936c, j10, j11);
                this.f18934a = jNanoTime;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkingModule(ReactApplicationContext reactContext, String str, OkHttpClient client, List<Object> list) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(client, "client");
        this.cookieHandler = new C2646d();
        this.requestIds = new HashSet();
        this.requestBodyHandlers = new ArrayList();
        this.uriHandlers = new ArrayList();
        this.responseHandlers = new ArrayList();
        if (list != null) {
            OkHttpClient.Builder builderNewBuilder = client.newBuilder();
            Iterator<Object> it = list.iterator();
            if (it.hasNext()) {
                AbstractC3267b.m12643a(it.next());
                throw null;
            }
            client = builderNewBuilder.build();
        }
        this.client = client;
        CookieJar cookieJar = client.getCookieJar();
        this.cookieJarContainer = cookieJar instanceof InterfaceC2643a ? (InterfaceC2643a) cookieJar : null;
        this.defaultUserAgent = str;
    }

    public static final /* synthetic */ InterfaceC2644b access$getCustomClientBuilder$cp() {
        return null;
    }

    private final synchronized void addRequest(int requestId) {
        this.requestIds.add(Integer.valueOf(requestId));
    }

    private final synchronized void cancelAllRequests() {
        try {
            Iterator<Integer> it = this.requestIds.iterator();
            while (it.hasNext()) {
                cancelRequest(it.next().intValue());
            }
            this.requestIds.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void cancelRequest(int requestId) {
        C9483a.m40336a(this.client, Integer.valueOf(requestId));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final MultipartBody.Builder constructMultipartBody(ReadableArray body, String contentType, int requestId, String devToolsRequestId) {
        MediaType mediaTypeM40496deprecated_parse;
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        MultipartBody.Builder builder = new MultipartBody.Builder(null, 1, 0 == true ? 1 : 0);
        MediaType mediaTypeM40496deprecated_parse2 = MediaType.INSTANCE.m40496deprecated_parse(contentType);
        if (mediaTypeM40496deprecated_parse2 == null) {
            C2647e.m10246i(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Invalid media type.", null);
            return null;
        }
        builder.setType(mediaTypeM40496deprecated_parse2);
        int size = body.size();
        for (int i10 = 0; i10 < size; i10++) {
            ReadableMap map = body.getMap(i10);
            if (map == null) {
                C2647e.m10246i(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Unrecognized FormData part.", null);
                return null;
            }
            Headers headersExtractHeaders = extractHeaders(map.getArray("headers"), null);
            if (headersExtractHeaders == null) {
                C2647e.m10246i(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Missing or invalid header format for FormData part.", null);
                return null;
            }
            String str = headersExtractHeaders.get(CONTENT_TYPE_HEADER_NAME);
            if (str != null) {
                mediaTypeM40496deprecated_parse = MediaType.INSTANCE.m40496deprecated_parse(str);
                headersExtractHeaders = headersExtractHeaders.newBuilder().removeAll(CONTENT_TYPE_HEADER_NAME).build();
            } else {
                mediaTypeM40496deprecated_parse = null;
            }
            if (map.hasKey(REQUEST_BODY_KEY_STRING) && map.getString(REQUEST_BODY_KEY_STRING) != null) {
                String string = map.getString(REQUEST_BODY_KEY_STRING);
                if (string == null) {
                    string = "";
                }
                builder.addPart(headersExtractHeaders, RequestBody.INSTANCE.create(mediaTypeM40496deprecated_parse, string));
            } else if (!map.hasKey(REQUEST_BODY_KEY_URI) || map.getString(REQUEST_BODY_KEY_URI) == null) {
                C2647e.m10246i(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Unrecognized FormData part.", null);
                Unit unit = Unit.f30640a;
            } else {
                if (mediaTypeM40496deprecated_parse == null) {
                    C2647e.m10246i(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Binary FormData part needs a content-type header.", null);
                    return null;
                }
                String string2 = map.getString(REQUEST_BODY_KEY_URI);
                if (string2 == null) {
                    C2647e.m10246i(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Body must have a valid file uri", null);
                    return null;
                }
                ReactApplicationContext reactApplicationContext = getReactApplicationContext();
                Intrinsics.checkNotNullExpressionValue(reactApplicationContext, "getReactApplicationContext(...)");
                InputStream inputStreamM10274h = C2654l.m10274h(reactApplicationContext, string2);
                if (inputStreamM10274h == null) {
                    C2647e.m10246i(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, "Could not retrieve file for uri " + string2, null);
                    return null;
                }
                builder.addPart(headersExtractHeaders, C2654l.m10269c(mediaTypeM40496deprecated_parse, inputStreamM10274h));
            }
        }
        return builder;
    }

    private final Headers extractHeaders(ReadableArray headersArray, ReadableMap requestData) {
        String str;
        if (headersArray == null) {
            return null;
        }
        Headers.Builder builder = new Headers.Builder();
        int size = headersArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            ReadableArray array = headersArray.getArray(i10);
            if (array != null && array.size() == 2) {
                String string = array.getString(0);
                if (string != null) {
                    string = AbstractC4750a.f18937a.m20700a(string);
                }
                String string2 = array.getString(1);
                if (string != null && string2 != null) {
                    builder.addUnsafeNonAscii(string, string2);
                }
            }
            return null;
        }
        if (builder.get(USER_AGENT_HEADER_NAME) == null && (str = this.defaultUserAgent) != null) {
            builder.add(USER_AGENT_HEADER_NAME, str);
        }
        if (requestData == null || !requestData.hasKey(REQUEST_BODY_KEY_STRING)) {
            builder.removeAll(CONTENT_ENCODING_HEADER_NAME);
        }
        return builder.build();
    }

    private final String extractOrGenerateDevToolsRequestId(ReadableMap data) {
        String string = (data != null && data.hasKey(REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID) && data.getType(REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID) == ReadableType.String) ? data.getString(REQUEST_DATA_KEY_DEVTOOLS_REQUEST_ID) : null;
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void readWithProgress(int requestId, String devToolsRequestId, ResponseBody responseBody) throws IOException {
        long jM10265o;
        Charset charset;
        long contentLength = -1;
        try {
            Intrinsics.m34620e(responseBody, "null cannot be cast to non-null type com.facebook.react.modules.network.ProgressResponseBody");
            C2651i c2651i = (C2651i) responseBody;
            jM10265o = c2651i.m10265o();
            try {
                contentLength = c2651i.getContentLength();
            } catch (ClassCastException unused) {
            }
        } catch (ClassCastException unused2) {
            jM10265o = -1;
        }
        long j10 = contentLength;
        long j11 = jM10265o;
        if (responseBody.get$contentType() == null) {
            charset = StandardCharsets.UTF_8;
        } else {
            MediaType mediaType = responseBody.get$contentType();
            charset = mediaType != null ? mediaType.charset(StandardCharsets.UTF_8) : null;
            if (charset == null) {
                throw new IllegalStateException(("Null character set for Content-Type: " + responseBody.get$contentType()).toString());
            }
        }
        Intrinsics.m34619d(charset);
        C2652j c2652j = new C2652j(charset);
        InputStream inputStreamByteStream = responseBody.byteStream();
        try {
            byte[] bArr = new byte[MAX_CHUNK_SIZE_BETWEEN_FLUSHES];
            ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
            while (true) {
                int i10 = inputStreamByteStream.read(bArr);
                if (i10 == -1) {
                    inputStreamByteStream.close();
                    return;
                }
                C2647e.m10245h(reactApplicationContextIfActiveOrWarn, requestId, devToolsRequestId, c2652j.m10266a(bArr, i10), j11, j10);
            }
        } catch (Throwable th) {
            inputStreamByteStream.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void removeRequest(int requestId) {
        this.requestIds.remove(Integer.valueOf(requestId));
    }

    /* JADX WARN: Code duplicated, block: B:136:0x029e  */
    /* JADX WARN: Code duplicated, block: B:137:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:140:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:142:0x02b7  */
    private final void sendRequestInternalReal(String method, String url, int requestId, ReadableArray headers, ReadableMap data, String responseType, boolean useIncrementalUpdates, int timeout, boolean withCredentials, String devToolsRequestId) {
        int i10;
        String str;
        ReactApplicationContext reactApplicationContext;
        InterfaceC4743b next;
        String str2;
        RequestBody requestBodyM10273g;
        Request requestBuild;
        String strM10238a;
        RequestBody body;
        long jContentLength;
        Charset charset;
        String str3;
        int i11;
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        try {
            Uri uri = Uri.parse(url);
            for (InterfaceC4745d interfaceC4745d : this.uriHandlers) {
                try {
                    Intrinsics.m34619d(uri);
                    if (interfaceC4745d.mo20578b(uri, responseType)) {
                        Pair pairMo20577a = interfaceC4745d.mo20577a(uri);
                        WritableMap writableMap = (WritableMap) pairMo20577a.getFirst();
                        byte[] bArr = (byte[]) pairMo20577a.getSecond();
                        byte[] bytes = writableMap.toString().getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        long length = bytes.length;
                        i10 = requestId;
                        ReactApplicationContext reactApplicationContext2 = reactApplicationContextIfActiveOrWarn;
                        try {
                            C2647e.m10248k(reactApplicationContext2, i10, devToolsRequestId, url, 200, AbstractC7944L.m34333i(), length);
                            reactApplicationContext = reactApplicationContext2;
                            i11 = i10;
                            str3 = devToolsRequestId;
                            try {
                                C2647e.m10241d(reactApplicationContext, i11, str3, writableMap, bArr);
                                C2647e.m10247j(reactApplicationContext, i11, str3, length);
                                return;
                            } catch (IOException e10) {
                                e = e10;
                            }
                        } catch (IOException e11) {
                            e = e11;
                            reactApplicationContext = reactApplicationContext2;
                            str3 = devToolsRequestId;
                        }
                    } else {
                        reactApplicationContextIfActiveOrWarn = reactApplicationContextIfActiveOrWarn;
                    }
                } catch (IOException e12) {
                    e = e12;
                    str3 = devToolsRequestId;
                    reactApplicationContext = reactApplicationContextIfActiveOrWarn;
                    i11 = requestId;
                }
                i10 = i11;
                str = str3;
                C2647e.m10246i(reactApplicationContext, i10, str, e.getMessage(), e);
                return;
            }
            ReactApplicationContext reactApplicationContext3 = reactApplicationContextIfActiveOrWarn;
            try {
                Request.Builder builderUrl = new Request.Builder().url(url == null ? "" : url);
                if (requestId != 0) {
                    builderUrl.tag(Integer.valueOf(requestId));
                }
                OkHttpClient.Builder builderNewBuilder = this.client.newBuilder();
                INSTANCE.m20697c(builderNewBuilder);
                if (!withCredentials) {
                    builderNewBuilder.cookieJar(CookieJar.NO_COOKIES);
                }
                if (useIncrementalUpdates) {
                    builderNewBuilder.addNetworkInterceptor(new C4746e(responseType, reactApplicationContext3, requestId));
                }
                if (timeout != this.client.getCallTimeoutMillis()) {
                    builderNewBuilder.callTimeout(timeout, TimeUnit.MILLISECONDS);
                }
                OkHttpClient okHttpClientBuild = builderNewBuilder.build();
                Headers headersExtractHeaders = extractHeaders(headers, data);
                if (headersExtractHeaders == null) {
                    C2647e.m10246i(reactApplicationContext3, requestId, devToolsRequestId, "Unrecognized headers format", null);
                    return;
                }
                String str4 = headersExtractHeaders.get(CONTENT_TYPE_HEADER_NAME);
                String str5 = headersExtractHeaders.get(CONTENT_ENCODING_HEADER_NAME);
                builderUrl.headers(headersExtractHeaders);
                if (data == null) {
                    next = null;
                    break;
                }
                Iterator<InterfaceC4743b> it = this.requestBodyHandlers.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!next.mo20573a(data));
                if (data != null) {
                    Locale locale = Locale.ROOT;
                    String lowerCase = method.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (!Intrinsics.m34617b(lowerCase, "get")) {
                        String lowerCase2 = method.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        if (!Intrinsics.m34617b(lowerCase2, "head")) {
                            if (next != null) {
                                requestBodyM10273g = next.mo20574b(data, str4);
                            } else if (data.hasKey(REQUEST_BODY_KEY_STRING)) {
                                if (str4 == null) {
                                    C2647e.m10246i(reactApplicationContext3, requestId, devToolsRequestId, "Payload is set but no content-type header specified", null);
                                    return;
                                }
                                String string = data.getString(REQUEST_BODY_KEY_STRING);
                                MediaType mediaTypeM40496deprecated_parse = MediaType.INSTANCE.m40496deprecated_parse(str4);
                                if (C2654l.m10275i(str5)) {
                                    requestBodyM10273g = (mediaTypeM40496deprecated_parse == null || string == null) ? null : C2654l.m10270d(mediaTypeM40496deprecated_parse, string);
                                    if (requestBodyM10273g == null) {
                                        C2647e.m10246i(reactApplicationContext3, requestId, devToolsRequestId, "Failed to gzip request body", null);
                                        return;
                                    }
                                } else {
                                    if (mediaTypeM40496deprecated_parse == null) {
                                        charset = StandardCharsets.UTF_8;
                                    } else {
                                        charset = mediaTypeM40496deprecated_parse.charset(StandardCharsets.UTF_8);
                                        if (charset == null) {
                                            throw new IllegalStateException("Required value was null.");
                                        }
                                    }
                                    if (string == null) {
                                        C2647e.m10246i(reactApplicationContext3, requestId, devToolsRequestId, "Received request but body was empty", null);
                                        return;
                                    }
                                    RequestBody.Companion companion = RequestBody.INSTANCE;
                                    Intrinsics.m34619d(charset);
                                    byte[] bytes2 = string.getBytes(charset);
                                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                                    requestBodyM10273g = RequestBody.Companion.create$default(companion, mediaTypeM40496deprecated_parse, bytes2, 0, 0, 12, (Object) null);
                                }
                            } else if (data.hasKey(REQUEST_BODY_KEY_BASE64)) {
                                if (str4 == null) {
                                    C2647e.m10246i(reactApplicationContext3, requestId, devToolsRequestId, "Payload is set but no content-type header specified", null);
                                    return;
                                }
                                String string2 = data.getString(REQUEST_BODY_KEY_BASE64);
                                if (string2 == null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                MediaType mediaTypeM40496deprecated_parse2 = MediaType.INSTANCE.m40496deprecated_parse(str4);
                                if (mediaTypeM40496deprecated_parse2 == null) {
                                    C2647e.m10246i(reactApplicationContext3, requestId, devToolsRequestId, "Invalid content type specified: " + str4, null);
                                    return;
                                }
                                C8552k c8552kM37016a = C8552k.f32288d.m37016a(string2);
                                if (c8552kM37016a == null) {
                                    C2647e.m10246i(reactApplicationContext3, requestId, devToolsRequestId, "Request body base64 string was invalid", null);
                                    return;
                                }
                                requestBodyM10273g = RequestBody.INSTANCE.create(mediaTypeM40496deprecated_parse2, c8552kM37016a);
                            } else if (data.hasKey(REQUEST_BODY_KEY_URI)) {
                                if (str4 == null) {
                                    C2647e.m10246i(reactApplicationContext3, requestId, devToolsRequestId, "Payload is set but no content-type header specified", null);
                                    return;
                                }
                                String string3 = data.getString(REQUEST_BODY_KEY_URI);
                                if (string3 == null) {
                                    C2647e.m10246i(reactApplicationContext3, requestId, devToolsRequestId, "Request body URI field was set but null", null);
                                    return;
                                }
                                ReactApplicationContext reactApplicationContext4 = getReactApplicationContext();
                                Intrinsics.checkNotNullExpressionValue(reactApplicationContext4, "getReactApplicationContext(...)");
                                InputStream inputStreamM10274h = C2654l.m10274h(reactApplicationContext4, string3);
                                if (inputStreamM10274h == null) {
                                    C2647e.m10246i(reactApplicationContext3, requestId, devToolsRequestId, "Could not retrieve file for uri " + string3, null);
                                    return;
                                }
                                requestBodyM10273g = C2654l.m10269c(MediaType.INSTANCE.m40496deprecated_parse(str4), inputStreamM10274h);
                            } else if (data.hasKey(REQUEST_BODY_KEY_FORMDATA)) {
                                if (str4 == null) {
                                    str4 = "multipart/form-data";
                                }
                                ReadableArray array = data.getArray(REQUEST_BODY_KEY_FORMDATA);
                                if (array == null) {
                                    C2647e.m10246i(reactApplicationContext3, requestId, devToolsRequestId, "Received request but form data was empty", null);
                                    return;
                                }
                                str2 = null;
                                MultipartBody.Builder builderConstructMultipartBody = constructMultipartBody(array, str4, requestId, devToolsRequestId);
                                if (builderConstructMultipartBody == null) {
                                    return;
                                } else {
                                    requestBodyM10273g = builderConstructMultipartBody.build();
                                }
                            } else {
                                str2 = null;
                                requestBodyM10273g = C2654l.m10273g(method);
                            }
                            str2 = null;
                        }
                        builderUrl.method(method, wrapRequestBodyWithProgressEmitter(requestBodyM10273g, requestId));
                        addRequest(requestId);
                        requestBuild = builderUrl.build();
                        String url2 = requestBuild.getUrl().getUrl();
                        String method2 = requestBuild.getMethod();
                        Map mapM10239b = C2647e.m10239b(requestBuild.getHeaders());
                        if (C9327a.f34962b) {
                            strM10238a = C2647e.m10238a(requestBuild.getBody());
                        } else {
                            strM10238a = str2;
                        }
                        body = requestBuild.getBody();
                        if (body != null) {
                            jContentLength = body.contentLength();
                        } else {
                            jContentLength = 0;
                        }
                        C2647e.m10240c(devToolsRequestId, url2, method2, mapM10239b, strM10238a, jContentLength);
                        okHttpClientBuild.newCall(requestBuild).enqueue(new C4748g(requestId, reactApplicationContext3, devToolsRequestId, responseType, useIncrementalUpdates));
                    }
                    str2 = null;
                } else {
                    str2 = null;
                }
                requestBodyM10273g = C2654l.m10273g(method);
                builderUrl.method(method, wrapRequestBodyWithProgressEmitter(requestBodyM10273g, requestId));
                addRequest(requestId);
                requestBuild = builderUrl.build();
                String url3 = requestBuild.getUrl().getUrl();
                String method3 = requestBuild.getMethod();
                Map mapM10239b2 = C2647e.m10239b(requestBuild.getHeaders());
                if (C9327a.f34962b) {
                    strM10238a = C2647e.m10238a(requestBuild.getBody());
                } else {
                    strM10238a = str2;
                }
                body = requestBuild.getBody();
                if (body != null) {
                    jContentLength = body.contentLength();
                } else {
                    jContentLength = 0;
                }
                C2647e.m10240c(devToolsRequestId, url3, method3, mapM10239b2, strM10238a, jContentLength);
                okHttpClientBuild.newCall(requestBuild).enqueue(new C4748g(requestId, reactApplicationContext3, devToolsRequestId, responseType, useIncrementalUpdates));
            } catch (Exception e13) {
                C2647e.m10246i(reactApplicationContext3, requestId, devToolsRequestId, e13.getMessage(), e13);
            }
        } catch (IOException e14) {
            e = e14;
            i10 = requestId;
            str = devToolsRequestId;
            reactApplicationContext = reactApplicationContextIfActiveOrWarn;
        }
    }

    public static final void setCustomClientBuilder(InterfaceC2644b interfaceC2644b) {
        INSTANCE.m20699d(interfaceC2644b);
    }

    private final RequestBody wrapRequestBodyWithProgressEmitter(RequestBody requestBody, int requestId) {
        if (requestBody == null) {
            return null;
        }
        return C2654l.m10271e(requestBody, new C4749h(getReactApplicationContextIfActiveOrWarn(), requestId));
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void abortRequest(double requestIdAsDouble) {
        int i10 = (int) requestIdAsDouble;
        cancelRequest(i10);
        removeRequest(i10);
    }

    public final void addRequestBodyHandler$ReactAndroid_release(InterfaceC4743b handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.requestBodyHandlers.add(handler);
    }

    public final void addResponseHandler$ReactAndroid_release(InterfaceC4744c handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.responseHandlers.add(handler);
    }

    public final void addUriHandler$ReactAndroid_release(InterfaceC4745d handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.uriHandlers.add(handler);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    @ReactMethod
    public void clearCookies(com.facebook.react.bridge.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.cookieHandler.m10234d(callback);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        InterfaceC2643a interfaceC2643a = this.cookieJarContainer;
        if (interfaceC2643a != null) {
            interfaceC2643a.mo10228b(new JavaNetCookieJar(this.cookieHandler));
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        this.shuttingDown = true;
        cancelAllRequests();
        this.cookieHandler.m10235f();
        InterfaceC2643a interfaceC2643a = this.cookieJarContainer;
        if (interfaceC2643a != null) {
            interfaceC2643a.mo10227a();
        }
        this.requestBodyHandlers.clear();
        this.responseHandlers.clear();
        this.uriHandlers.clear();
    }

    public final void removeRequestBodyHandler$ReactAndroid_release(InterfaceC4743b handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.requestBodyHandlers.remove(handler);
    }

    public final void removeResponseHandler$ReactAndroid_release(InterfaceC4744c handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.responseHandlers.remove(handler);
    }

    public final void removeUriHandler$ReactAndroid_release(InterfaceC4745d handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.uriHandlers.remove(handler);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void sendRequest(String method, String url, double requestIdAsDouble, ReadableArray headers, ReadableMap data, String responseType, boolean useIncrementalUpdates, double timeoutAsDouble, boolean withCredentials) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        int i10 = (int) requestIdAsDouble;
        int i11 = (int) timeoutAsDouble;
        String strExtractOrGenerateDevToolsRequestId = extractOrGenerateDevToolsRequestId(data);
        try {
            sendRequestInternalReal(method, url, i10, headers, data, responseType, useIncrementalUpdates, i11, withCredentials, strExtractOrGenerateDevToolsRequestId);
        } catch (Throwable th) {
            AbstractC1026a.m3960k("Networking", "Failed to send url request: " + url, th);
            C2647e.m10246i(getReactApplicationContextIfActiveOrWarn(), i10, strExtractOrGenerateDevToolsRequestId, th.getMessage(), th);
        }
    }

    public final void sendRequestInternal(String method, String url, int requestId, ReadableArray headers, ReadableMap data, String responseType, boolean useIncrementalUpdates, int timeout, boolean withCredentials) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        sendRequestInternalReal(method, url, requestId, headers, data, responseType, useIncrementalUpdates, timeout, withCredentials, extractOrGenerateDevToolsRequestId(data));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetworkingModule(ReactApplicationContext context, String str, OkHttpClient client) {
        this(context, str, client, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(client, "client");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(ReactApplicationContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this(context, null, C2648f.m10250b(applicationContext), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(ReactApplicationContext context, List<Object> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this(context, null, C2648f.m10250b(applicationContext), list);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkingModule(ReactApplicationContext context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this(context, str, C2648f.m10250b(applicationContext), null);
    }

    public static final /* synthetic */ void access$setCustomClientBuilder$cp(InterfaceC2644b interfaceC2644b) {
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void addListener(String eventName) {
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void removeListeners(double count) {
    }
}
