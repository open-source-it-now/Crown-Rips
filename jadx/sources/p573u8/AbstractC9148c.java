package p573u8;

import java.io.Closeable;
import java.io.IOException;
import p462l8.AbstractC8196a;

/* JADX INFO: renamed from: u8.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9148c {
    /* JADX INFO: renamed from: a */
    public static final void m39313a(Closeable closeable, Throwable th) throws IOException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                AbstractC8196a.m35223a(th, th2);
            }
        }
    }
}
