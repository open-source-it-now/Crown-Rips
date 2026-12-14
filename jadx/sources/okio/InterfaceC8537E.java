package okio;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: renamed from: okio.E */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8537E extends Closeable, Flushable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();

    C8539G timeout();

    void write(C8549h c8549h, long j10);
}
