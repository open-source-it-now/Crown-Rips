package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: okio.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8567z implements InterfaceC8550i {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8537E f32321a;

    /* JADX INFO: renamed from: b */
    public final C8549h f32322b;

    /* JADX INFO: renamed from: c */
    public boolean f32323c;

    public C8567z(InterfaceC8537E sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.f32321a = sink;
        this.f32322b = new C8549h();
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: A1 */
    public InterfaceC8550i mo36945A1(long j10) {
        if (this.f32323c) {
            throw new IllegalStateException("closed");
        }
        this.f32322b.mo36945A1(j10);
        return mo36984l0();
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: B0 */
    public InterfaceC8550i mo36947B0(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        if (this.f32323c) {
            throw new IllegalStateException("closed");
        }
        this.f32322b.mo36947B0(string);
        return mo36984l0();
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: C1 */
    public OutputStream mo36949C1() {
        return new a();
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: N */
    public InterfaceC8550i mo36957N() {
        if (this.f32323c) {
            throw new IllegalStateException("closed");
        }
        long size = this.f32322b.size();
        if (size > 0) {
            this.f32321a.write(this.f32322b, size);
        }
        return this;
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: N0 */
    public InterfaceC8550i mo36958N0(String string, int i10, int i11) {
        Intrinsics.checkNotNullParameter(string, "string");
        if (this.f32323c) {
            throw new IllegalStateException("closed");
        }
        this.f32322b.mo36958N0(string, i10, i11);
        return mo36984l0();
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: P0 */
    public long mo36961P0(InterfaceC8538F source) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = 0;
        while (true) {
            long j11 = source.read(this.f32322b, 8192L);
            if (j11 == -1) {
                return j10;
            }
            j10 += j11;
            mo36984l0();
        }
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: Q0 */
    public InterfaceC8550i mo36963Q0(long j10) {
        if (this.f32323c) {
            throw new IllegalStateException("closed");
        }
        this.f32322b.mo36963Q0(j10);
        return mo36984l0();
    }

    @Override // okio.InterfaceC8537E, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f32323c) {
            return;
        }
        if (this.f32322b.size() > 0) {
            InterfaceC8537E interfaceC8537E = this.f32321a;
            C8549h c8549h = this.f32322b;
            interfaceC8537E.write(c8549h, c8549h.size());
        }
        th = null;
        try {
            this.f32321a.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.f32323c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.InterfaceC8550i, okio.InterfaceC8537E, java.io.Flushable
    public void flush() {
        if (this.f32323c) {
            throw new IllegalStateException("closed");
        }
        if (this.f32322b.size() > 0) {
            InterfaceC8537E interfaceC8537E = this.f32321a;
            C8549h c8549h = this.f32322b;
            interfaceC8537E.write(c8549h, c8549h.size());
        }
        this.f32321a.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f32323c;
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: l */
    public C8549h mo36999l() {
        return this.f32322b;
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: l0 */
    public InterfaceC8550i mo36984l0() {
        if (this.f32323c) {
            throw new IllegalStateException("closed");
        }
        long jM36986o = this.f32322b.m36986o();
        if (jM36986o > 0) {
            this.f32321a.write(this.f32322b, jM36986o);
        }
        return this;
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: p1 */
    public InterfaceC8550i mo36988p1(C8552k byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        if (this.f32323c) {
            throw new IllegalStateException("closed");
        }
        this.f32322b.mo36988p1(byteString);
        return mo36984l0();
    }

    @Override // okio.InterfaceC8537E
    public C8539G timeout() {
        return this.f32321a.timeout();
    }

    public String toString() {
        return "buffer(" + this.f32321a + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f32323c) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f32322b.write(source);
        mo36984l0();
        return iWrite;
    }

    @Override // okio.InterfaceC8550i
    public InterfaceC8550i writeByte(int i10) {
        if (this.f32323c) {
            throw new IllegalStateException("closed");
        }
        this.f32322b.writeByte(i10);
        return mo36984l0();
    }

    @Override // okio.InterfaceC8550i
    public InterfaceC8550i writeInt(int i10) {
        if (this.f32323c) {
            throw new IllegalStateException("closed");
        }
        this.f32322b.writeInt(i10);
        return mo36984l0();
    }

    @Override // okio.InterfaceC8550i
    public InterfaceC8550i writeShort(int i10) {
        if (this.f32323c) {
            throw new IllegalStateException("closed");
        }
        this.f32322b.writeShort(i10);
        return mo36984l0();
    }

    /* JADX INFO: renamed from: okio.z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends OutputStream {
        a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws Throwable {
            C8567z.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            C8567z c8567z = C8567z.this;
            if (c8567z.f32323c) {
                return;
            }
            c8567z.flush();
        }

        public String toString() {
            return C8567z.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i10) throws IOException {
            C8567z c8567z = C8567z.this;
            if (c8567z.f32323c) {
                throw new IOException("closed");
            }
            c8567z.f32322b.writeByte((byte) i10);
            C8567z.this.mo36984l0();
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int i10, int i11) throws IOException {
            Intrinsics.checkNotNullParameter(data, "data");
            C8567z c8567z = C8567z.this;
            if (!c8567z.f32323c) {
                c8567z.f32322b.write(data, i10, i11);
                C8567z.this.mo36984l0();
                return;
            }
            throw new IOException("closed");
        }
    }

    @Override // okio.InterfaceC8537E
    public void write(C8549h source, long j10) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.f32323c) {
            this.f32322b.write(source, j10);
            mo36984l0();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.InterfaceC8550i
    public InterfaceC8550i write(byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.f32323c) {
            this.f32322b.write(source);
            return mo36984l0();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.InterfaceC8550i
    public InterfaceC8550i write(byte[] source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.f32323c) {
            this.f32322b.write(source, i10, i11);
            return mo36984l0();
        }
        throw new IllegalStateException("closed");
    }
}
