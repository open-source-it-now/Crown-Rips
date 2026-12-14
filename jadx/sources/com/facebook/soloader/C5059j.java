package com.facebook.soloader;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: com.facebook.soloader.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5059j implements InterfaceC5057h {

    /* JADX INFO: renamed from: a */
    private InputStream f20150a;

    /* JADX INFO: renamed from: b */
    private final ZipEntry f20151b;

    /* JADX INFO: renamed from: c */
    private final ZipFile f20152c;

    /* JADX INFO: renamed from: d */
    private final long f20153d;

    /* JADX INFO: renamed from: e */
    private boolean f20154e = true;

    /* JADX INFO: renamed from: f */
    private long f20155f = 0;

    public C5059j(ZipFile zipFile, ZipEntry zipEntry) throws IOException {
        this.f20152c = zipFile;
        this.f20151b = zipEntry;
        this.f20153d = zipEntry.getSize();
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        this.f20150a = inputStream;
        if (inputStream != null) {
            return;
        }
        throw new IOException(zipEntry.getName() + "'s InputStream is null");
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC5057h m22174c(long j10) throws IOException {
        InputStream inputStream = this.f20150a;
        if (inputStream == null) {
            throw new IOException(this.f20151b.getName() + "'s InputStream is null");
        }
        long j11 = this.f20155f;
        if (j10 == j11) {
            return this;
        }
        long j12 = this.f20153d;
        if (j10 > j12) {
            j10 = j12;
        }
        if (j10 >= j11) {
            inputStream.skip(j10 - j11);
        } else {
            inputStream.close();
            InputStream inputStream2 = this.f20152c.getInputStream(this.f20151b);
            this.f20150a = inputStream2;
            if (inputStream2 == null) {
                throw new IOException(this.f20151b.getName() + "'s InputStream is null");
            }
            inputStream2.skip(j10);
        }
        this.f20155f = j10;
        return this;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.f20150a;
        if (inputStream != null) {
            inputStream.close();
            this.f20154e = false;
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f20154e;
    }

    @Override // com.facebook.soloader.InterfaceC5057h
    /* JADX INFO: renamed from: r0 */
    public int mo22172r0(ByteBuffer byteBuffer, long j10) throws IOException {
        if (this.f20150a == null) {
            throw new IOException("InputStream is null");
        }
        int iRemaining = byteBuffer.remaining();
        long j11 = this.f20153d - j10;
        if (j11 <= 0) {
            return -1;
        }
        int i10 = (int) j11;
        if (iRemaining > i10) {
            iRemaining = i10;
        }
        m22174c(j10);
        if (byteBuffer.hasArray()) {
            this.f20150a.read(byteBuffer.array(), 0, iRemaining);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        } else {
            byte[] bArr = new byte[iRemaining];
            this.f20150a.read(bArr, 0, iRemaining);
            byteBuffer.put(bArr, 0, iRemaining);
        }
        this.f20155f += (long) iRemaining;
        return iRemaining;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        return mo22172r0(byteBuffer, this.f20155f);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException("ElfZipFileChannel doesn't support write");
    }
}
