package p256V3;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.AbstractC8544c;
import okio.AbstractC8555n;
import okio.C8549h;
import okio.InterfaceC8538F;
import okio.InterfaceC8551j;

/* JADX INFO: renamed from: V3.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2651i extends ResponseBody {

    /* JADX INFO: renamed from: a */
    private final ResponseBody f9372a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2649g f9373b;

    /* JADX INFO: renamed from: c */
    private InterfaceC8551j f9374c;

    /* JADX INFO: renamed from: d */
    private long f9375d;

    /* JADX INFO: renamed from: V3.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC8555n {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C2651i f9376a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC8538F interfaceC8538F, C2651i c2651i) {
            super(interfaceC8538F);
            this.f9376a = c2651i;
        }

        @Override // okio.AbstractC8555n, okio.InterfaceC8538F
        public long read(C8549h sink, long j10) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            long j11 = super.read(sink, j10);
            C2651i c2651i = this.f9376a;
            if (j11 != -1) {
                c2651i.f9375d += j11;
            }
            c2651i.f9373b.mo10255a(c2651i.f9375d, c2651i.f9372a.getContentLength(), j11 == -1);
            return j11;
        }
    }

    public C2651i(ResponseBody responseBody, InterfaceC2649g progressListener) {
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        Intrinsics.checkNotNullParameter(progressListener, "progressListener");
        this.f9372a = responseBody;
        this.f9373b = progressListener;
    }

    /* JADX INFO: renamed from: j */
    private final InterfaceC8538F m10264j(InterfaceC8538F interfaceC8538F) {
        return new a(interfaceC8538F, this);
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentLength */
    public long getContentLength() {
        return this.f9372a.getContentLength();
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentType */
    public MediaType get$contentType() {
        return this.f9372a.get$contentType();
    }

    /* JADX INFO: renamed from: o */
    public final long m10265o() {
        return this.f9375d;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: source */
    public InterfaceC8551j getBodySource() {
        if (this.f9374c == null) {
            this.f9374c = AbstractC8544c.m36920a().m36916b(m10264j(this.f9372a.getBodySource()));
        }
        InterfaceC8551j interfaceC8551j = this.f9374c;
        if (interfaceC8551j != null) {
            return interfaceC8551j;
        }
        Intrinsics.m34635t("bufferedSource");
        return null;
    }
}
