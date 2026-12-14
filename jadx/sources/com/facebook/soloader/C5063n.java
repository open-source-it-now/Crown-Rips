package com.facebook.soloader;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* JADX INFO: renamed from: com.facebook.soloader.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C5063n implements Closeable {

    /* JADX INFO: renamed from: a */
    private final FileOutputStream f20167a;

    /* JADX INFO: renamed from: b */
    private final FileLock f20168b;

    private C5063n(File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        this.f20167a = fileOutputStream;
        try {
            FileLock fileLockLock = fileOutputStream.getChannel().lock();
            if (fileLockLock == null) {
                fileOutputStream.close();
            }
            this.f20168b = fileLockLock;
        } catch (Throwable th) {
            this.f20167a.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C5063n m22179c(File file) {
        return new C5063n(file);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            FileLock fileLock = this.f20168b;
            if (fileLock != null) {
                fileLock.release();
            }
        } finally {
            this.f20167a.close();
        }
    }
}
