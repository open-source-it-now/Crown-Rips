package p323aa;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import kotlin.jvm.internal.Intrinsics;
import okio.C8547f;

/* JADX INFO: renamed from: aa.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3246f extends C8547f {

    /* JADX INFO: renamed from: a */
    private final Socket f11516a;

    public C3246f(Socket socket) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        this.f11516a = socket;
    }

    @Override // okio.C8547f
    protected IOException newTimeoutException(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // okio.C8547f
    protected void timedOut() {
        try {
            this.f11516a.close();
        } catch (AssertionError e10) {
            if (!AbstractC3247g.m12584b(e10)) {
                throw e10;
            }
            AbstractC3247g.f11517a.log(Level.WARNING, "Failed to close timed out socket " + this.f11516a, (Throwable) e10);
        } catch (Exception e11) {
            AbstractC3247g.f11517a.log(Level.WARNING, "Failed to close timed out socket " + this.f11516a, (Throwable) e11);
        }
    }
}
