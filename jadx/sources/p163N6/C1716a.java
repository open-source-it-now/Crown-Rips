package p163N6;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.AbstractC8560s;
import okio.InterfaceC8550i;

/* JADX INFO: renamed from: N6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1716a extends RequestBody {

    /* JADX INFO: renamed from: a */
    private final RequestBody f5612a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1717b f5613b;

    public C1716a(RequestBody requestBody, InterfaceC1717b progressListener) {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(progressListener, "progressListener");
        this.f5612a = requestBody;
        this.f5613b = progressListener;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        return this.f5612a.contentLength();
    }

    @Override // okhttp3.RequestBody
    /* JADX INFO: renamed from: contentType */
    public MediaType get$contentType() {
        return this.f5612a.get$contentType();
    }

    @Override // okhttp3.RequestBody
    public void writeTo(InterfaceC8550i sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        InterfaceC8550i interfaceC8550iM37039c = AbstractC8560s.m37039c(new C1718c(sink, this, this.f5613b));
        this.f5612a.writeTo(interfaceC8550iM37039c);
        interfaceC8550iM37039c.flush();
    }
}
