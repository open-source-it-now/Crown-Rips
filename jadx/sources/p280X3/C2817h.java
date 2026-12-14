package p280X3;

import android.os.Handler;
import android.os.Looper;
import java.nio.channels.ClosedChannelException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.C8552k;
import p004A3.C0006a;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: X3.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2817h extends WebSocketListener {

    /* JADX INFO: renamed from: i */
    private static final a f10101i = new a(null);

    /* JADX INFO: renamed from: j */
    private static final String f10102j;

    /* JADX INFO: renamed from: a */
    private final String f10103a;

    /* JADX INFO: renamed from: b */
    private c f10104b;

    /* JADX INFO: renamed from: c */
    private final b f10105c;

    /* JADX INFO: renamed from: d */
    private final Handler f10106d;

    /* JADX INFO: renamed from: e */
    private final OkHttpClient f10107e;

    /* JADX INFO: renamed from: f */
    private boolean f10108f;

    /* JADX INFO: renamed from: g */
    private boolean f10109g;

    /* JADX INFO: renamed from: h */
    private WebSocket f10110h;

    /* JADX INFO: renamed from: X3.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: X3.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo11026a();

        /* JADX INFO: renamed from: b */
        void mo11027b();
    }

    /* JADX INFO: renamed from: X3.h$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo11003a(C8552k c8552k);

        /* JADX INFO: renamed from: b */
        void mo11004b(String str);
    }

    static {
        String simpleName = C2817h.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        f10102j = simpleName;
    }

    public C2817h(String url, c cVar, b bVar) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f10103a = url;
        this.f10104b = cVar;
        this.f10105c = bVar;
        this.f10106d = new Handler(Looper.getMainLooper());
        this.f10107e = C0006a.f53a.m17b();
    }

    /* JADX INFO: renamed from: b */
    private final void m11018b(String str, Throwable th) {
        AbstractC1026a.m3960k(f10102j, "Error occurred, shutting down websocket connection: " + str, th);
        m11019d();
    }

    /* JADX INFO: renamed from: d */
    private final void m11019d() {
        try {
            WebSocket webSocket = this.f10110h;
            if (webSocket != null) {
                webSocket.close(1000, "End of session");
            }
        } catch (Exception unused) {
        }
        this.f10110h = null;
    }

    /* JADX INFO: renamed from: f */
    private final synchronized void m11020f() {
        if (!this.f10108f) {
            m11024e();
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m11021g() {
        if (this.f10108f) {
            throw new IllegalStateException("Can't reconnect closed client");
        }
        if (!this.f10109g) {
            AbstractC1026a.m3944F(f10102j, "Couldn't connect to \"" + this.f10103a + "\", will silently retry");
            this.f10109g = true;
        }
        this.f10106d.postDelayed(new Runnable() { // from class: X3.g
            @Override // java.lang.Runnable
            public final void run() {
                C2817h.m11022h(this.f10100a);
            }
        }, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m11022h(C2817h c2817h) {
        c2817h.m11020f();
    }

    /* JADX INFO: renamed from: c */
    public final void m11023c() {
        this.f10108f = true;
        m11019d();
        this.f10104b = null;
        b bVar = this.f10105c;
        if (bVar != null) {
            bVar.mo11026a();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m11024e() {
        if (this.f10108f) {
            throw new IllegalStateException("Can't connect closed client");
        }
        this.f10107e.newWebSocket(new Request.Builder().url(this.f10103a).build(), this);
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m11025i(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        WebSocket webSocket = this.f10110h;
        if (webSocket == null) {
            throw new ClosedChannelException();
        }
        webSocket.send(message);
    }

    @Override // okhttp3.WebSocketListener
    public synchronized void onClosed(WebSocket webSocket, int i10, String reason) {
        try {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.f10110h = null;
            if (!this.f10108f) {
                b bVar = this.f10105c;
                if (bVar != null) {
                    bVar.mo11026a();
                }
                m11021g();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // okhttp3.WebSocketListener
    public synchronized void onFailure(WebSocket webSocket, Throwable t10, Response response) {
        try {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(t10, "t");
            if (this.f10110h != null) {
                m11018b("Websocket exception", t10);
            }
            if (!this.f10108f) {
                b bVar = this.f10105c;
                if (bVar != null) {
                    bVar.mo11026a();
                }
                m11021g();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // okhttp3.WebSocketListener
    public synchronized void onMessage(WebSocket webSocket, String text) {
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        Intrinsics.checkNotNullParameter(text, "text");
        c cVar = this.f10104b;
        if (cVar != null) {
            cVar.mo11004b(text);
        }
    }

    @Override // okhttp3.WebSocketListener
    public synchronized void onOpen(WebSocket webSocket, Response response) {
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        Intrinsics.checkNotNullParameter(response, "response");
        this.f10110h = webSocket;
        this.f10109g = false;
        b bVar = this.f10105c;
        if (bVar != null) {
            bVar.mo11027b();
        }
    }

    @Override // okhttp3.WebSocketListener
    public synchronized void onMessage(WebSocket webSocket, C8552k bytes) {
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        c cVar = this.f10104b;
        if (cVar != null) {
            cVar.mo11003a(bytes);
        }
    }
}
