package com.facebook.react.devsupport;

import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p004A3.C0006a;
import p016B3.InterfaceC0147h;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: com.facebook.react.devsupport.p0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4625p0 {

    /* JADX INFO: renamed from: b */
    private static final a f18627b = new a(null);

    /* JADX INFO: renamed from: a */
    private final OkHttpClient f18628a;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.p0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final String m20394b(String str) {
            C8014J c8014j = C8014J.f30729a;
            String str2 = String.format(Locale.US, "%s://%s/status", Arrays.copyOf(new Object[]{C0006a.f53a.m18c(str), str}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.p0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Callback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC0147h f18629a;

        b(InterfaceC0147h interfaceC0147h) {
            this.f18629a = interfaceC0147h;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e10) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e10, "e");
            AbstractC1026a.m3944F("ReactNative", "The packager does not seem to be running as we got an IOException requesting its status: " + e10.getMessage());
            this.f18629a.mo613a(false);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            if (!response.isSuccessful()) {
                AbstractC1026a.m3959j("ReactNative", "Got non-success http code from packager when requesting status: " + response.getCode());
                this.f18629a.mo613a(false);
                return;
            }
            ResponseBody body = response.getBody();
            if (body == null) {
                AbstractC1026a.m3959j("ReactNative", "Got null body response from packager when requesting status");
                this.f18629a.mo613a(false);
                return;
            }
            String strString = body.string();
            if (Intrinsics.m34617b("packager-status:running", strString)) {
                this.f18629a.mo613a(true);
                return;
            }
            AbstractC1026a.m3959j("ReactNative", "Got unexpected response from packager when requesting status: " + strString);
            this.f18629a.mo613a(false);
        }
    }

    public C4625p0(OkHttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.f18628a = client;
    }

    /* JADX INFO: renamed from: a */
    public final void m20392a(String host, InterfaceC0147h callback) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f18628a.newCall(new Request.Builder().url(f18627b.m20394b(host)).build()).enqueue(new b(callback));
    }
}
