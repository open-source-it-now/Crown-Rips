package com.squareup.zstd.okio;

import com.squareup.zstd.Zstd;
import com.squareup.zstd.ZstdDecompressor;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okio.C8539G;
import okio.C8549h;
import okio.InterfaceC8538F;
import okio.InterfaceC8551j;
import p462l8.AbstractC8196a;
import p585v8.AbstractC9251a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, m34231d2 = {"Lcom/squareup/zstd/okio/ZstdDecompressSource;", "Lokio/F;", "Lokio/j;", "source", "Lcom/squareup/zstd/ZstdDecompressor;", "decompressor", "<init>", "(Lokio/j;Lcom/squareup/zstd/ZstdDecompressor;)V", "", "refillIfNecessary", "()V", "Lokio/h;", "sink", "", "byteCount", "read", "(Lokio/h;J)J", "close", "Lokio/G;", "timeout", "()Lokio/G;", "Lokio/j;", "Lcom/squareup/zstd/ZstdDecompressor;", "Lokio/h$a;", "inputCursor", "Lokio/h$a;", "outputBuffer", "Lokio/h;", "outputCursor", "lastDecompressResult", "J", "", "closed", "Z", "zstd-kmp-okio_release"}, m34232k = 1, m34233mv = {2, 2, 0}, m34235xi = 48)
public final class ZstdDecompressSource implements InterfaceC8538F {
    public boolean closed;
    private final ZstdDecompressor decompressor;
    private final C8549h.a inputCursor;
    private long lastDecompressResult;
    private final C8549h outputBuffer;
    private final C8549h.a outputCursor;
    public final InterfaceC8551j source;

    public ZstdDecompressSource(InterfaceC8551j source, ZstdDecompressor decompressor) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(decompressor, "decompressor");
        this.source = source;
        this.decompressor = decompressor;
        this.inputCursor = new C8549h.a();
        this.outputBuffer = new C8549h();
        this.outputCursor = new C8549h.a();
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:? A[LOOP:0: B:2:0x0000->B:75:?, LOOP_END, SYNTHETIC] */
    private final void refillIfNecessary() throws Throwable {
        long j10;
        Throwable th;
        String errorName;
        Throwable th2;
        while (this.outputBuffer.mo36864b0()) {
            long jDecompressStream = 0;
            if (!this.source.mo36861X0(1L)) {
                if (this.lastDecompressResult != 0) {
                    throw new EOFException("EOF before end of stream");
                }
                return;
            }
            C8549h.a aVarM36981g1 = this.outputBuffer.m36981g1(this.outputCursor);
            try {
                long size = this.outputBuffer.size();
                aVarM36981g1.m36993c(1);
                C8549h.a aVarM36951H1 = this.source.mo36874l().m36951H1(this.inputCursor);
                th = null;
                try {
                    aVarM36951H1.m36995h();
                    ZstdDecompressor zstdDecompressor = this.decompressor;
                    byte[] bArr = aVarM36981g1.f32283e;
                    Intrinsics.m34619d(bArr);
                    int i10 = aVarM36981g1.f32285i;
                    int i11 = aVarM36981g1.f32284f;
                    byte[] bArr2 = aVarM36951H1.f32283e;
                    Intrinsics.m34619d(bArr2);
                    jDecompressStream = zstdDecompressor.decompressStream(bArr, i10, i11, bArr2, aVarM36951H1.f32285i, aVarM36951H1.f32284f);
                    Unit unit = Unit.f30640a;
                    if (aVarM36951H1 != null) {
                        try {
                            aVarM36951H1.close();
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                    }
                    th2 = null;
                } catch (Throwable th4) {
                    j10 = jDecompressStream;
                    if (aVarM36951H1 != null) {
                        try {
                            aVarM36951H1.close();
                        } catch (Throwable th5) {
                            try {
                                AbstractC8196a.m35223a(th4, th5);
                            } catch (Throwable th6) {
                                th = th6;
                                Throwable th7 = th;
                                if (aVarM36981g1 != null) {
                                    try {
                                        aVarM36981g1.close();
                                    } catch (Throwable th8) {
                                        AbstractC8196a.m35223a(th7, th8);
                                    }
                                }
                                th = th7;
                                jDecompressStream = j10;
                            }
                        }
                    }
                    th2 = th4;
                    jDecompressStream = j10;
                }
                if (th2 != null) {
                    throw th2;
                }
                this.source.skip(this.decompressor.inputBytesProcessed);
                aVarM36981g1.m36996i(size + ((long) this.decompressor.outputBytesProcessed));
                if (aVarM36981g1 != null) {
                    try {
                        aVarM36981g1.close();
                    } catch (Throwable th9) {
                        th = th9;
                    }
                }
                if (th == null) {
                    throw th;
                }
                this.lastDecompressResult = jDecompressStream;
                errorName = Zstd.getErrorName(jDecompressStream);
                if (errorName == null) {
                    throw new IOException("zstd decompress failed: " + errorName);
                }
            } catch (Throwable th10) {
                th = th10;
                j10 = jDecompressStream;
            }
            Throwable th11 = th;
            if (aVarM36981g1 != null) {
                aVarM36981g1.close();
            }
            th = th11;
            jDecompressStream = j10;
            if (th == null) {
                throw th;
            }
            this.lastDecompressResult = jDecompressStream;
            errorName = Zstd.getErrorName(jDecompressStream);
            if (errorName == null) {
                throw new IOException("zstd decompress failed: " + errorName);
            }
        }
    }

    @Override // okio.InterfaceC8538F, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        Throwable th;
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.outputBuffer.m36982h();
        InterfaceC8551j interfaceC8551j = this.source;
        try {
            ZstdDecompressor zstdDecompressor = this.decompressor;
            try {
                Unit unit = Unit.f30640a;
                th = null;
                AbstractC9251a.m39692a(zstdDecompressor, null);
                if (interfaceC8551j != null) {
                    try {
                        interfaceC8551j.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AbstractC9251a.m39692a(zstdDecompressor, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            if (interfaceC8551j != null) {
                try {
                    interfaceC8551j.close();
                } catch (Throwable th6) {
                    AbstractC8196a.m35223a(th, th6);
                }
            }
        }
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.InterfaceC8538F
    public long read(C8549h sink, long byteCount) throws Throwable {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (byteCount == 0) {
            return 0L;
        }
        refillIfNecessary();
        return this.outputBuffer.read(sink, byteCount);
    }

    @Override // okio.InterfaceC8538F
    public C8539G timeout() {
        return this.source.timeout();
    }
}
