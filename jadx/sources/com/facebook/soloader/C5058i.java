package com.facebook.soloader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: renamed from: com.facebook.soloader.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5058i implements InterfaceC5057h {

    /* JADX INFO: renamed from: a */
    private File f20147a;

    /* JADX INFO: renamed from: b */
    private FileInputStream f20148b;

    /* JADX INFO: renamed from: c */
    private FileChannel f20149c;

    public C5058i(File file) {
        this.f20147a = file;
        m22173c();
    }

    /* JADX INFO: renamed from: c */
    public void m22173c() {
        FileInputStream fileInputStream = new FileInputStream(this.f20147a);
        this.f20148b = fileInputStream;
        this.f20149c = fileInputStream.getChannel();
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f20148b.close();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f20149c.isOpen();
    }

    @Override // com.facebook.soloader.InterfaceC5057h
    /* JADX INFO: renamed from: r0 */
    public int mo22172r0(ByteBuffer byteBuffer, long j10) {
        return this.f20149c.read(byteBuffer, j10);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        return this.f20149c.read(byteBuffer);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        return this.f20149c.write(byteBuffer);
    }
}
