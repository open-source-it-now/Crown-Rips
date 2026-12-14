package okio;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: okio.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8543b {

    /* JADX INFO: renamed from: a */
    public static final C8543b f32267a = new C8543b();

    private C8543b() {
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC8550i m36915a(InterfaceC8537E sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return AbstractC8560s.m37039c(sink);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC8551j m36916b(InterfaceC8538F source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return AbstractC8560s.m37040d(source);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC8537E m36917c(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return AbstractC8561t.m37052e(file, false, 1, null);
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC8537E m36918d(OutputStream outputStream) {
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        return AbstractC8560s.m37042f(outputStream);
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC8538F m36919e(InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        return AbstractC8560s.m37046j(inputStream);
    }
}
