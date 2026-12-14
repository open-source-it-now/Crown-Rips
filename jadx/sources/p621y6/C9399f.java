package p621y6;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import p190P9.InterfaceC2013n;
import p462l8.AbstractC8209n;
import p462l8.C8208m;

/* JADX INFO: renamed from: y6.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9399f implements Callback {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ InterfaceC2013n f35263a;

    public C9399f(InterfaceC2013n interfaceC2013n) {
        this.f35263a = interfaceC2013n;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException e10) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(e10, "e");
        if (this.f35263a.isCancelled()) {
            return;
        }
        InterfaceC2013n interfaceC2013n = this.f35263a;
        C8208m.a aVar = C8208m.f31136b;
        interfaceC2013n.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(e10)));
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        this.f35263a.resumeWith(C8208m.m35233b(response));
    }
}
