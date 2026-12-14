package p134L1;

import java.io.IOException;
import java.io.OutputStream;
import p098I1.AbstractC0929p;

/* JADX INFO: renamed from: L1.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1299k extends OutputStream {
    /* JADX INFO: renamed from: c */
    public abstract InterfaceC1296h mo4864c();

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        try {
            super.close();
        } catch (IOException e10) {
            AbstractC0929p.m3514a(e10);
        }
    }

    public abstract int size();
}
