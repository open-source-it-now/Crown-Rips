package p127K6;

import com.squareup.zstd.okio.OkioZstd;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpHeaders;
import okio.AbstractC8560s;
import okio.C8557p;
import okio.InterfaceC8551j;
import p613xb.C9360b;

/* JADX INFO: renamed from: K6.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1243r implements Interceptor {

    /* JADX INFO: renamed from: a */
    public static final C1243r f4092a = new C1243r();

    private C1243r() {
    }

    /* JADX INFO: renamed from: a */
    public final Response m4664a(Response response) {
        ResponseBody responseBodyBody;
        String strHeader$default;
        InterfaceC8551j interfaceC8551jM37040d;
        Intrinsics.checkNotNullParameter(response, "response");
        if (HttpHeaders.promisesBody(response) && (responseBodyBody = response.body()) != null && (strHeader$default = Response.header$default(response, "Content-Encoding", null, 2, null)) != null) {
            String lowerCase = strHeader$default.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != 3152) {
                if (iHashCode != 3189082) {
                    if (iHashCode == 3748713 && lowerCase.equals("zstd")) {
                        interfaceC8551jM37040d = AbstractC8560s.m37040d(OkioZstd.zstdDecompress(responseBodyBody.getSource()));
                        return response.newBuilder().removeHeader("Content-Encoding").removeHeader("Content-Length").body(ResponseBody.INSTANCE.create(interfaceC8551jM37040d, responseBodyBody.get$contentType(), -1L)).build();
                    }
                } else if (lowerCase.equals("gzip")) {
                    interfaceC8551jM37040d = AbstractC8560s.m37040d(new C8557p(responseBodyBody.getSource()));
                    return response.newBuilder().removeHeader("Content-Encoding").removeHeader("Content-Length").body(ResponseBody.INSTANCE.create(interfaceC8551jM37040d, responseBodyBody.get$contentType(), -1L)).build();
                }
            } else if (lowerCase.equals("br")) {
                interfaceC8551jM37040d = AbstractC8560s.m37040d(AbstractC8560s.m37046j(new C9360b(responseBodyBody.getSource().mo36853C())));
                return response.newBuilder().removeHeader("Content-Encoding").removeHeader("Content-Length").body(ResponseBody.INSTANCE.create(interfaceC8551jM37040d, responseBodyBody.get$contentType(), -1L)).build();
            }
        }
        return response;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        if (request.header("Accept-Encoding") == null) {
            request = request.newBuilder().header("Accept-Encoding", "zstd, br, gzip").build();
        }
        return m4664a(chain.proceed(request));
    }
}
