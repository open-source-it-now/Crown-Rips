package p004A3;

import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: A3.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0010e {

    /* JADX INFO: renamed from: a */
    public static final C0010e f63a = new C0010e();

    /* JADX INFO: renamed from: A3.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Callback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InspectorNetworkRequestListener f64a;

        a(InspectorNetworkRequestListener inspectorNetworkRequestListener) {
            this.f64a = inspectorNetworkRequestListener;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e10) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e10, "e");
            if (call.getCanceled()) {
                return;
            }
            this.f64a.onError(e10.getMessage());
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            Headers headers = response.getHeaders();
            HashMap map = new HashMap();
            for (String str : headers.names()) {
                map.put(str, headers.get(str));
            }
            this.f64a.onHeaders(response.getCode(), map);
            try {
                ResponseBody body = response.getBody();
                InspectorNetworkRequestListener inspectorNetworkRequestListener = this.f64a;
                if (body != null) {
                    try {
                        InputStream inputStreamByteStream = body.byteStream();
                        byte[] bArr = new byte[8192];
                        while (true) {
                            try {
                                int i10 = inputStreamByteStream.read(bArr);
                                if (i10 == -1) {
                                    break;
                                } else {
                                    inspectorNetworkRequestListener.onData(new String(bArr, 0, i10, Charsets.UTF_8));
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AbstractC9148c.m39313a(inputStreamByteStream, th);
                                    throw th2;
                                }
                            }
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                AbstractC9148c.m39313a(body, th);
                                throw th3;
                            }
                        }
                        Unit unit = Unit.f30640a;
                        AbstractC9148c.m39313a(inputStreamByteStream, null);
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                inspectorNetworkRequestListener.onCompletion();
                Unit unit2 = Unit.f30640a;
                AbstractC9148c.m39313a(body, null);
            } catch (IOException e10) {
                this.f64a.onError(e10.getMessage());
            }
        }
    }

    private C0010e() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m21a(String url, InspectorNetworkRequestListener listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            C0006a.f53a.m16a().newCall(new Request.Builder().url(url).build()).enqueue(new a(listener));
        } catch (IllegalArgumentException unused) {
            listener.onError("Not a valid URL: " + url);
        }
    }
}
