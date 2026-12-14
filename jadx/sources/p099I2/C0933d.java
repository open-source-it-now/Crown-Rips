package p099I2;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.Response;

/* JADX INFO: renamed from: I2.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0933d extends Exception {

    /* JADX INFO: renamed from: c */
    public static final a f2943c = new a(null);

    /* JADX INFO: renamed from: a */
    private final Integer f2944a;

    /* JADX INFO: renamed from: b */
    private final Headers f2945b;

    /* JADX INFO: renamed from: I2.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C0933d m3535a(Response response) {
            Intrinsics.checkNotNullParameter(response, "response");
            Response responseNetworkResponse = response.networkResponse();
            Integer numValueOf = responseNetworkResponse != null ? Integer.valueOf(responseNetworkResponse.code()) : null;
            Response responseNetworkResponse2 = response.networkResponse();
            return new C0933d(numValueOf, responseNetworkResponse2 != null ? responseNetworkResponse2.headers() : null);
        }

        private a() {
        }
    }

    public C0933d(Integer num, Headers headers) {
        this.f2944a = num;
        this.f2945b = headers;
    }
}
