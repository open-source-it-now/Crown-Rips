package okio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import kotlin.jvm.internal.Intrinsics;
import p323aa.C3246f;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: okio.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC8561t {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC8537E m37048a(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        return AbstractC8560s.m37042f(new FileOutputStream(file, true));
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC8537E m37049b(File file, boolean z10) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        return AbstractC8560s.m37042f(new FileOutputStream(file, z10));
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC8537E m37050c(OutputStream outputStream) {
        Intrinsics.checkNotNullParameter(outputStream, "<this>");
        return new C8564w(outputStream, new C8539G());
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC8537E m37051d(Socket socket) throws IOException {
        Intrinsics.checkNotNullParameter(socket, "<this>");
        C3246f c3246f = new C3246f(socket);
        OutputStream outputStream = socket.getOutputStream();
        Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
        return c3246f.sink(new C8564w(outputStream, c3246f));
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ InterfaceC8537E m37052e(File file, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return AbstractC8560s.m37041e(file, z10);
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC8538F m37053f(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        return new C8559r(new FileInputStream(file), C8539G.NONE);
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC8538F m37054g(InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        return new C8559r(inputStream, new C8539G());
    }

    /* JADX INFO: renamed from: h */
    public static final InterfaceC8538F m37055h(Socket socket) throws IOException {
        Intrinsics.checkNotNullParameter(socket, "<this>");
        C3246f c3246f = new C3246f(socket);
        InputStream inputStream = socket.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        return c3246f.source(new C8559r(inputStream, c3246f));
    }
}
