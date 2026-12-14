package p631z3;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;

/* JADX INFO: renamed from: z3.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9483a {

    /* JADX INFO: renamed from: a */
    public static final C9483a f35479a = new C9483a();

    private C9483a() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m40336a(OkHttpClient client, Object tag) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Dispatcher dispatcher = client.getDispatcher();
        for (Call call : dispatcher.queuedCalls()) {
            if (Intrinsics.m34617b(tag, call.request().tag())) {
                call.cancel();
                return;
            }
        }
        for (Call call2 : dispatcher.runningCalls()) {
            if (Intrinsics.m34617b(tag, call2.request().tag())) {
                call2.cancel();
                return;
            }
        }
    }
}
