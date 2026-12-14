package p099I2;

import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import com.facebook.imagepipeline.producers.AbstractC4382C;
import com.facebook.imagepipeline.producers.AbstractC4413d;
import com.facebook.imagepipeline.producers.AbstractC4417f;
import com.facebook.imagepipeline.producers.InterfaceC4401U;
import com.facebook.imagepipeline.producers.InterfaceC4410b0;
import com.facebook.imagepipeline.producers.InterfaceC4433n;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p135L2.C1302b;
import p462l8.AbstractC8213r;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: I2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0931b extends AbstractC4413d {

    /* JADX INFO: renamed from: d */
    private static final a f2930d = new a(null);

    /* JADX INFO: renamed from: a */
    private final Call.Factory f2931a;

    /* JADX INFO: renamed from: b */
    private final Executor f2932b;

    /* JADX INFO: renamed from: c */
    private final CacheControl f2933c;

    /* JADX INFO: renamed from: I2.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: I2.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC4382C {

        /* JADX INFO: renamed from: f */
        public long f2934f;

        /* JADX INFO: renamed from: g */
        public long f2935g;

        /* JADX INFO: renamed from: h */
        public long f2936h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC4433n consumer, InterfaceC4410b0 producerContext) {
            super(consumer, producerContext);
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        }
    }

    /* JADX INFO: renamed from: I2.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC4417f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Call f2937a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C0931b f2938b;

        c(Call call, C0931b c0931b) {
            this.f2937a = call;
            this.f2938b = c0931b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static final void m3533f(Call call) {
            call.cancel();
        }

        @Override // com.facebook.imagepipeline.producers.InterfaceC4412c0
        /* JADX INFO: renamed from: a */
        public void mo3534a() {
            if (!Intrinsics.m34617b(Looper.myLooper(), Looper.getMainLooper())) {
                this.f2937a.cancel();
                return;
            }
            Executor executor = this.f2938b.f2932b;
            final Call call = this.f2937a;
            executor.execute(new Runnable() { // from class: I2.c
                @Override // java.lang.Runnable
                public final void run() {
                    C0931b.c.m3533f(call);
                }
            });
        }
    }

    /* JADX INFO: renamed from: I2.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements Callback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ b f2939a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C0931b f2940b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC4401U.a f2941c;

        d(b bVar, C0931b c0931b, InterfaceC4401U.a aVar) {
            this.f2939a = bVar;
            this.f2940b = c0931b;
            this.f2941c = aVar;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e10) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e10, "e");
            this.f2940b.m3521m(call, e10, this.f2941c);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            this.f2939a.f2935g = SystemClock.elapsedRealtime();
            ResponseBody responseBodyBody = response.body();
            if (responseBodyBody == null) {
                C0931b c0931b = this.f2940b;
                c0931b.m3521m(call, c0931b.m3522n("Response body null: " + response, response), this.f2941c);
                return;
            }
            C0931b c0931b2 = this.f2940b;
            InterfaceC4401U.a aVar = this.f2941c;
            b bVar = this.f2939a;
            try {
                try {
                    if (response.isSuccessful()) {
                        C1302b c1302bM4877c = C1302b.f4290c.m4877c(response.header("Content-Range"));
                        if (c1302bM4877c != null && (c1302bM4877c.f4292a != 0 || c1302bM4877c.f4293b != Integer.MAX_VALUE)) {
                            bVar.m19481j(c1302bM4877c);
                            bVar.m19480i(8);
                        }
                        aVar.mo19605b(responseBodyBody.byteStream(), responseBodyBody.getContentLength() < 0 ? 0 : (int) responseBodyBody.getContentLength());
                    } else {
                        c0931b2.m3521m(call, c0931b2.m3522n("Unexpected HTTP code " + response, response), aVar);
                    }
                } catch (Exception e10) {
                    c0931b2.m3521m(call, e10, aVar);
                }
                Unit unit = Unit.f30640a;
                AbstractC9148c.m39313a(responseBodyBody, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(responseBodyBody, th);
                    throw th2;
                }
            }
        }
    }

    public /* synthetic */ C0931b(Call.Factory factory, Executor executor, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(factory, executor, (i10 & 4) != 0 ? true : z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final void m3521m(Call call, Exception exc, InterfaceC4401U.a aVar) {
        if (call.getCanceled()) {
            aVar.mo19604a();
        } else {
            aVar.onFailure(exc);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final IOException m3522n(String str, Response response) {
        return new IOException(str, C0933d.f2943c.m3535a(response));
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4401U
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public b mo3526e(InterfaceC4433n consumer, InterfaceC4410b0 context) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(context, "context");
        return new b(consumer, context);
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4401U
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void mo3525d(b fetchState, InterfaceC4401U.a callback) {
        Intrinsics.checkNotNullParameter(fetchState, "fetchState");
        Intrinsics.checkNotNullParameter(callback, "callback");
        fetchState.f2934f = SystemClock.elapsedRealtime();
        Uri uriM19478g = fetchState.m19478g();
        Intrinsics.checkNotNullExpressionValue(uriM19478g, "getUri(...)");
        try {
            Request.Builder builder = new Request.Builder().url(uriM19478g.toString()).get();
            CacheControl cacheControl = this.f2933c;
            if (cacheControl != null) {
                builder.cacheControl(cacheControl);
            }
            C1302b c1302bM10916b = fetchState.m19473b().mo19653h().m10916b();
            if (c1302bM10916b != null) {
                builder.addHeader("Range", c1302bM10916b.m4872f());
            }
            Request requestBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
            m3529k(fetchState, callback, requestBuild);
        } catch (Exception e10) {
            callback.onFailure(e10);
        }
    }

    /* JADX INFO: renamed from: k */
    protected void m3529k(b fetchState, InterfaceC4401U.a callback, Request request) {
        Intrinsics.checkNotNullParameter(fetchState, "fetchState");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(request, "request");
        Call callNewCall = this.f2931a.newCall(request);
        fetchState.m19473b().mo19654i(new c(callNewCall, this));
        callNewCall.enqueue(new d(fetchState, this, callback));
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4401U
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Map mo3524c(b fetchState, int i10) {
        Intrinsics.checkNotNullParameter(fetchState, "fetchState");
        return AbstractC7944L.m34336l(AbstractC8213r.m35247a("queue_time", String.valueOf(fetchState.f2935g - fetchState.f2934f)), AbstractC8213r.m35247a("fetch_time", String.valueOf(fetchState.f2936h - fetchState.f2935g)), AbstractC8213r.m35247a("total_time", String.valueOf(fetchState.f2936h - fetchState.f2934f)), AbstractC8213r.m35247a("image_size", String.valueOf(i10)));
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4401U
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void mo3523a(b fetchState, int i10) {
        Intrinsics.checkNotNullParameter(fetchState, "fetchState");
        fetchState.f2936h = SystemClock.elapsedRealtime();
    }

    public C0931b(Call.Factory callFactory, Executor cancellationExecutor, boolean z10) {
        Intrinsics.checkNotNullParameter(callFactory, "callFactory");
        Intrinsics.checkNotNullParameter(cancellationExecutor, "cancellationExecutor");
        this.f2931a = callFactory;
        this.f2932b = cancellationExecutor;
        this.f2933c = z10 ? new CacheControl.Builder().noStore().build() : null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0931b(OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        ExecutorService executorService = okHttpClient.dispatcher().executorService();
        Intrinsics.checkNotNullExpressionValue(executorService, "executorService(...)");
        this(okHttpClient, executorService, false, 4, null);
    }
}
