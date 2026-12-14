package com.squareup.zstd.okio;

import com.squareup.zstd.Zstd;
import com.squareup.zstd.ZstdCompressor;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okio.C8539G;
import okio.C8549h;
import okio.InterfaceC8537E;
import okio.InterfaceC8550i;
import p462l8.AbstractC8196a;
import p585v8.AbstractC9251a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0016\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, m34231d2 = {"Lcom/squareup/zstd/okio/ZstdCompressSink;", "Lokio/E;", "Lokio/i;", "sink", "Lcom/squareup/zstd/ZstdCompressor;", "compressor", "<init>", "(Lokio/i;Lcom/squareup/zstd/ZstdCompressor;)V", "", "mode", "", "compress", "(I)V", "Lokio/h;", "source", "", "byteCount", "write", "(Lokio/h;J)V", "flush", "()V", "close", "Lokio/G;", "timeout", "()Lokio/G;", "Lokio/i;", "Lcom/squareup/zstd/ZstdCompressor;", "inputBuffer", "Lokio/h;", "Lokio/h$a;", "inputCursor", "Lokio/h$a;", "outputCursor", "", "closed", "Z", "zstd-kmp-okio_release"}, m34232k = 1, m34233mv = {2, 2, 0}, m34235xi = 48)
public final class ZstdCompressSink implements InterfaceC8537E {
    public boolean closed;
    private final ZstdCompressor compressor;
    private final C8549h inputBuffer;
    private final C8549h.a inputCursor;
    private final C8549h.a outputCursor;
    public final InterfaceC8550i sink;

    public ZstdCompressSink(InterfaceC8550i sink, ZstdCompressor compressor) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(compressor, "compressor");
        this.sink = sink;
        this.compressor = compressor;
        this.inputBuffer = new C8549h();
        this.inputCursor = new C8549h.a();
        this.outputCursor = new C8549h.a();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x00fe A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x009e A[Catch: all -> 0x009b, TRY_LEAVE, TryCatch #7 {all -> 0x009b, blocks: (B:38:0x008d, B:42:0x009e), top: B:93:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:79:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final void compress(int mode) throws Throwable {
        long size;
        long j10;
        Throwable th;
        long j11;
        Throwable th2;
        String errorName;
        long jCompressStream2;
        Throwable th3;
        Throwable th4;
        long j12 = 0;
        if (mode == 0) {
            size = this.inputBuffer.m36986o();
            if (size == 0) {
                return;
            }
        } else {
            size = this.inputBuffer.size();
        }
        while (true) {
            C8549h.a aVarM36981g1 = this.sink.mo36999l().m36981g1(this.outputCursor);
            try {
                long size2 = this.sink.mo36999l().size();
                aVarM36981g1.m36993c(1);
                th2 = null;
                try {
                    if (size > j12) {
                        C8549h.a aVarM36951H1 = this.inputBuffer.m36951H1(this.inputCursor);
                        try {
                            aVarM36951H1.m36995h();
                            ZstdCompressor zstdCompressor = this.compressor;
                            byte[] bArr = aVarM36981g1.f32283e;
                            Intrinsics.m34619d(bArr);
                            int i10 = aVarM36981g1.f32285i;
                            int i11 = aVarM36981g1.f32284f;
                            byte[] bArr2 = aVarM36951H1.f32283e;
                            Intrinsics.m34619d(bArr2);
                            j10 = j12;
                            try {
                                jCompressStream2 = zstdCompressor.compressStream2(bArr, i10, i11, bArr2, aVarM36951H1.f32285i, aVarM36951H1.f32284f, mode);
                                try {
                                    Unit unit = Unit.f30640a;
                                    if (aVarM36951H1 != null) {
                                        try {
                                            aVarM36951H1.close();
                                        } catch (Throwable th5) {
                                            th4 = th5;
                                        }
                                    }
                                    th4 = null;
                                } catch (Throwable th6) {
                                    j11 = jCompressStream2;
                                    th3 = th6;
                                    if (aVarM36951H1 != null) {
                                        try {
                                            aVarM36951H1.close();
                                        } catch (Throwable th7) {
                                            AbstractC8196a.m35223a(th3, th7);
                                        }
                                    }
                                    th4 = th3;
                                    jCompressStream2 = j11;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                th3 = th;
                                j11 = j10;
                                if (aVarM36951H1 != null) {
                                    aVarM36951H1.close();
                                }
                                th4 = th3;
                                jCompressStream2 = j11;
                                if (th4 == null) {
                                    throw th4;
                                }
                                try {
                                    int i12 = this.compressor.inputBytesProcessed;
                                    size -= (long) i12;
                                    this.inputBuffer.skip(i12);
                                    j11 = jCompressStream2;
                                    aVarM36981g1.m36996i(size2 + ((long) this.compressor.outputBytesProcessed));
                                    if (aVarM36981g1 != null) {
                                        try {
                                            aVarM36981g1.close();
                                        } catch (Throwable th9) {
                                            th2 = th9;
                                        }
                                    }
                                } catch (Throwable th10) {
                                    th = th10;
                                    j11 = jCompressStream2;
                                    th = th;
                                    if (aVarM36981g1 != null) {
                                        try {
                                            aVarM36981g1.close();
                                        } catch (Throwable th11) {
                                            AbstractC8196a.m35223a(th, th11);
                                        }
                                    }
                                    th2 = th;
                                }
                                if (th2 == null) {
                                    throw th2;
                                }
                                this.sink.mo36984l0();
                                errorName = Zstd.getErrorName(j11);
                                if (errorName == null) {
                                    throw new IOException("zstd compress failed: " + errorName);
                                }
                                if (mode == 0) {
                                    if (size == j10) {
                                        return;
                                    }
                                } else if (size == j10) {
                                    continue;
                                }
                                j12 = j10;
                                th = th10;
                                j11 = jCompressStream2;
                                th = th;
                                if (aVarM36981g1 != null) {
                                    aVarM36981g1.close();
                                }
                                th2 = th;
                                if (th2 == null) {
                                    throw th2;
                                }
                                this.sink.mo36984l0();
                                errorName = Zstd.getErrorName(j11);
                                if (errorName == null) {
                                    throw new IOException("zstd compress failed: " + errorName);
                                }
                                if (mode == 0) {
                                    if (size == j10) {
                                        return;
                                    }
                                } else if (size == j10) {
                                    continue;
                                }
                                j12 = j10;
                            }
                        } catch (Throwable th12) {
                            th = th12;
                            j10 = j12;
                        }
                        if (th4 == null) {
                            throw th4;
                        }
                        int i13 = this.compressor.inputBytesProcessed;
                        size -= (long) i13;
                        this.inputBuffer.skip(i13);
                        th = th10;
                        j11 = jCompressStream2;
                        th = th;
                        if (aVarM36981g1 != null) {
                            aVarM36981g1.close();
                        }
                        th2 = th;
                        if (th2 == null) {
                            throw th2;
                        }
                        this.sink.mo36984l0();
                        errorName = Zstd.getErrorName(j11);
                        if (errorName == null) {
                            throw new IOException("zstd compress failed: " + errorName);
                        }
                        if (mode == 0) {
                            if (size == j10) {
                                return;
                            }
                        } else if (size == j10 && j11 == j10) {
                            return;
                        }
                        j12 = j10;
                    } else {
                        j10 = j12;
                        try {
                            ZstdCompressor zstdCompressor2 = this.compressor;
                            byte[] bArr3 = aVarM36981g1.f32283e;
                            Intrinsics.m34619d(bArr3);
                            jCompressStream2 = zstdCompressor2.compressStream2(bArr3, aVarM36981g1.f32285i, aVarM36981g1.f32284f, OkioZstd.getEmptyByteArray(), 0, 0, mode);
                        } catch (Throwable th13) {
                            th = th13;
                            th = th;
                            j11 = j10;
                            if (aVarM36981g1 != null) {
                                aVarM36981g1.close();
                            }
                            th2 = th;
                        }
                    }
                    aVarM36981g1.m36996i(size2 + ((long) this.compressor.outputBytesProcessed));
                    if (aVarM36981g1 != null) {
                        aVarM36981g1.close();
                    }
                } catch (Throwable th14) {
                    th = th14;
                }
                j11 = jCompressStream2;
            } catch (Throwable th15) {
                th = th15;
                j10 = j12;
            }
            if (th2 == null) {
                throw th2;
            }
            this.sink.mo36984l0();
            errorName = Zstd.getErrorName(j11);
            if (errorName == null) {
                throw new IOException("zstd compress failed: " + errorName);
            }
            if (mode == 0) {
                if (size == j10) {
                    return;
                }
            } else if (size == j10) {
                continue;
            }
            j12 = j10;
        }
    }

    @Override // okio.InterfaceC8537E, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.closed) {
            return;
        }
        this.closed = true;
        InterfaceC8550i interfaceC8550i = this.sink;
        try {
            ZstdCompressor zstdCompressor = this.compressor;
            try {
                compress(2);
                Unit unit = Unit.f30640a;
                th = null;
                AbstractC9251a.m39692a(zstdCompressor, null);
                if (interfaceC8550i != null) {
                    try {
                        interfaceC8550i.close();
                    } catch (Throwable th) {
                        th = th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC9251a.m39692a(zstdCompressor, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            if (interfaceC8550i != null) {
                try {
                    interfaceC8550i.close();
                } catch (Throwable th5) {
                    AbstractC8196a.m35223a(th, th5);
                }
            }
        }
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.InterfaceC8537E, java.io.Flushable
    public void flush() throws Throwable {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        compress(1);
        this.sink.flush();
    }

    @Override // okio.InterfaceC8537E
    public C8539G timeout() {
        return this.sink.timeout();
    }

    @Override // okio.InterfaceC8537E
    public void write(C8549h source, long byteCount) throws Throwable {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        this.inputBuffer.write(source, byteCount);
        compress(0);
    }
}
