package expo.modules.filesystem;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.AbstractC8560s;
import okio.InterfaceC8550i;
import p462l8.AbstractC8202g;

/* JADX INFO: renamed from: expo.modules.filesystem.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C6264b extends RequestBody {

    /* JADX INFO: renamed from: a */
    private final RequestBody f23850a;

    /* JADX INFO: renamed from: b */
    private final Function2 f23851b;

    /* JADX INFO: renamed from: c */
    private final Lazy f23852c;

    public C6264b(RequestBody requestBody, Function2 progressListener) {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(progressListener, "progressListener");
        this.f23850a = requestBody;
        this.f23851b = progressListener;
        this.f23852c = AbstractC8202g.m35228a(new Function0() { // from class: expo.modules.filesystem.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(C6264b.m26850b(this.f23849a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final long m26850b(C6264b c6264b) {
        return c6264b.f23850a.contentLength();
    }

    /* JADX INFO: renamed from: c */
    private final long m26851c() {
        return ((Number) this.f23852c.getValue()).longValue();
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        return m26851c();
    }

    @Override // okhttp3.RequestBody
    /* JADX INFO: renamed from: contentType */
    public MediaType get$contentType() {
        return this.f23850a.get$contentType();
    }

    @Override // okhttp3.RequestBody
    public void writeTo(InterfaceC8550i sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        InterfaceC8550i interfaceC8550iM37039c = AbstractC8560s.m37039c(new C6265c(sink, m26851c(), this.f23851b));
        this.f23850a.writeTo(interfaceC8550iM37039c);
        interfaceC8550iM37039c.flush();
    }
}
