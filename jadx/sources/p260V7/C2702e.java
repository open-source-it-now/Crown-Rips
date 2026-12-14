package p260V7;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.AbstractC8555n;
import okio.AbstractC8560s;
import okio.C8549h;
import okio.InterfaceC8538F;
import okio.InterfaceC8551j;
import p462l8.AbstractC8202g;

/* JADX INFO: renamed from: V7.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2702e extends ResponseBody {

    /* JADX INFO: renamed from: a */
    private final ResponseBody f9518a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2700c f9519b;

    /* JADX INFO: renamed from: c */
    private final Lazy f9520c;

    /* JADX INFO: renamed from: V7.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC8555n {

        /* JADX INFO: renamed from: a */
        private long f9521a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C2702e f9522b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC8538F interfaceC8538F, C2702e c2702e) {
            super(interfaceC8538F);
            this.f9522b = c2702e;
        }

        @Override // okio.AbstractC8555n, okio.InterfaceC8538F
        public long read(C8549h sink, long j10) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            long j11 = super.read(sink, j10);
            this.f9521a += j11 != -1 ? j11 : 0L;
            this.f9522b.f9519b.mo10458c(this.f9521a, this.f9522b.f9518a.getContentLength());
            return j11;
        }
    }

    public C2702e(ResponseBody responseBody, InterfaceC2700c progressListener) {
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        Intrinsics.checkNotNullParameter(progressListener, "progressListener");
        this.f9518a = responseBody;
        this.f9519b = progressListener;
        this.f9520c = AbstractC8202g.m35228a(new Function0() { // from class: V7.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C2702e.m10463i(this.f9517a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final InterfaceC8551j m10463i(C2702e c2702e) {
        return AbstractC8560s.m37040d(c2702e.m10465o(c2702e.f9518a.getBodySource()));
    }

    /* JADX INFO: renamed from: j */
    private final InterfaceC8551j m10464j() {
        return (InterfaceC8551j) this.f9520c.getValue();
    }

    /* JADX INFO: renamed from: o */
    private final InterfaceC8538F m10465o(InterfaceC8538F interfaceC8538F) {
        return new a(interfaceC8538F, this);
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentLength */
    public long getContentLength() {
        return this.f9518a.getContentLength();
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentType */
    public MediaType get$contentType() {
        return this.f9518a.get$contentType();
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: source */
    public InterfaceC8551j getBodySource() {
        return m10464j();
    }
}
