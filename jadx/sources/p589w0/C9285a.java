package p589w0;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9285a {

    /* JADX INFO: renamed from: e */
    public static final a f34857e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final Map f34858f = new HashMap();

    /* JADX INFO: renamed from: a */
    private final boolean f34859a;

    /* JADX INFO: renamed from: b */
    private final File f34860b;

    /* JADX INFO: renamed from: c */
    private final Lock f34861c;

    /* JADX INFO: renamed from: d */
    private FileChannel f34862d;

    /* JADX INFO: renamed from: w0.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final Lock m39781b(String str) {
            Lock lock;
            synchronized (C9285a.f34858f) {
                try {
                    Map map = C9285a.f34858f;
                    Object reentrantLock = map.get(str);
                    if (reentrantLock == null) {
                        reentrantLock = new ReentrantLock();
                        map.put(str, reentrantLock);
                    }
                    lock = (Lock) reentrantLock;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return lock;
        }

        private a() {
        }
    }

    public C9285a(String name, File file, boolean z10) {
        File file2;
        Intrinsics.checkNotNullParameter(name, "name");
        this.f34859a = z10;
        if (file != null) {
            file2 = new File(file, name + ".lck");
        } else {
            file2 = null;
        }
        this.f34860b = file2;
        this.f34861c = f34857e.m39781b(name);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m39777c(C9285a c9285a, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = c9285a.f34859a;
        }
        c9285a.m39778b(z10);
    }

    /* JADX INFO: renamed from: b */
    public final void m39778b(boolean z10) {
        this.f34861c.lock();
        if (z10) {
            try {
                File file = this.f34860b;
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(this.f34860b).getChannel();
                channel.lock();
                this.f34862d = channel;
            } catch (IOException e10) {
                this.f34862d = null;
                Log.w("SupportSQLiteLock", "Unable to grab file lock.", e10);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m39779d() {
        try {
            FileChannel fileChannel = this.f34862d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f34861c.unlock();
    }
}
