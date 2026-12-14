package p163N6;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.RequestBody;
import okio.AbstractC8554m;
import okio.C8549h;
import okio.InterfaceC8537E;

/* JADX INFO: renamed from: N6.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1718c extends AbstractC8554m {

    /* JADX INFO: renamed from: a */
    private final RequestBody f5614a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1717b f5615b;

    /* JADX INFO: renamed from: c */
    private long f5616c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1718c(InterfaceC8537E sink, RequestBody requestBody, InterfaceC1717b progressListener) {
        super(sink);
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(progressListener, "progressListener");
        this.f5614a = requestBody;
        this.f5615b = progressListener;
    }

    @Override // okio.AbstractC8554m, okio.InterfaceC8537E
    public void write(C8549h source, long j10) {
        Intrinsics.checkNotNullParameter(source, "source");
        super.write(source, j10);
        long j11 = this.f5616c + j10;
        this.f5616c = j11;
        this.f5615b.mo6651a(j11, this.f5614a.contentLength());
    }
}
