package p256V3;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.AbstractC8544c;
import okio.InterfaceC8537E;
import okio.InterfaceC8550i;

/* JADX INFO: renamed from: V3.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2650h extends RequestBody {

    /* JADX INFO: renamed from: a */
    private final RequestBody f9367a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2649g f9368b;

    /* JADX INFO: renamed from: c */
    private long f9369c;

    public C2650h(RequestBody requestBody, InterfaceC2649g progressListener) {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(progressListener, "progressListener");
        this.f9367a = requestBody;
        this.f9368b = progressListener;
    }

    /* JADX INFO: renamed from: c */
    private final InterfaceC8537E m10257c(InterfaceC8550i interfaceC8550i) {
        return AbstractC8544c.m36920a().m36918d(new a(interfaceC8550i.mo36949C1()));
    }

    /* JADX INFO: renamed from: b */
    public final RequestBody m10258b() {
        return this.f9367a;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        if (this.f9369c == 0) {
            this.f9369c = this.f9367a.contentLength();
        }
        return this.f9369c;
    }

    @Override // okhttp3.RequestBody
    /* JADX INFO: renamed from: contentType */
    public MediaType get$contentType() {
        return this.f9367a.get$contentType();
    }

    @Override // okhttp3.RequestBody
    public void writeTo(InterfaceC8550i sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        InterfaceC8550i interfaceC8550iM36915a = AbstractC8544c.m36920a().m36915a(m10257c(sink));
        contentLength();
        this.f9367a.writeTo(interfaceC8550iM36915a);
        interfaceC8550iM36915a.flush();
    }

    /* JADX INFO: renamed from: V3.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends FilterOutputStream {

        /* JADX INFO: renamed from: a */
        private long f9370a;

        a(OutputStream outputStream) {
            super(outputStream);
        }

        /* JADX INFO: renamed from: c */
        public final void m10259c() {
            long j10 = this.f9370a;
            long jContentLength = C2650h.this.contentLength();
            C2650h.this.f9368b.mo10255a(j10, jContentLength, j10 == jContentLength);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] data, int i10, int i11) throws IOException {
            Intrinsics.checkNotNullParameter(data, "data");
            super.write(data, i10, i11);
            this.f9370a += (long) i11;
            m10259c();
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i10) throws IOException {
            super.write(i10);
            this.f9370a++;
            m10259c();
        }
    }
}
